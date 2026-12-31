package study.weather.service.impl;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import study.weather.mapper.WetherMapper;
import study.weather.model.WetherReqVO;
import study.weather.model.WetherResultVO;
import study.weather.model.WetherVO;
import study.weather.service.WetherService;

/**
 * 기상 정보 제공 업무 구현 클래스
 * 
 * @author 황지윤
 * @version 1.0
 * @since 2026.12.02
 *
 */
@Service("wetherService")
public class WetherServiceImpl extends EgovAbstractServiceImpl implements WetherService {

	private static final String ENDPOINT = "http://apis.data.go.kr/1360000/AsosDalyInfoService/getWthrDataList";

	@Value("${wether.api.key}")
	private String apiKey;

	@Resource(name = "restTemplate")
	private RestTemplate restTemplate;

	private final ObjectMapper mapper = new ObjectMapper();

	@Resource(name = "wetherMapper")
	private WetherMapper wetherMapper;

	/**
	 * 기상 정보를 조회한다. DB에 있으면 DB에서, 없으면 기상청 API로 받아 저장한 뒤 돌려준다. 
	 * 
	 * @param wetherReqVO 시작일, 종료일, 관측소 번호, 조회 페이지 번호
	 * @return 기간 전체 목록과 전체 데이터 수
	 * @throws Exception 호출, 응답 파싱, 결과 코드 오류 시
	 */
	@Override
	public WetherResultVO selectListWether(WetherReqVO wetherReqVO) throws Exception {

		List<WetherVO> wetherList = wetherMapper.selectWetherList(wetherReqVO);

		if (!wetherList.isEmpty()) {
			WetherResultVO wetherResultVO = new WetherResultVO();
			wetherResultVO.setWetherList(wetherList);
			wetherResultVO.setAllCo(wetherList.size());

			return wetherResultVO;
		}

		return fetchAndSaveWether(wetherReqVO);
	}
	
	/**
	 * 기상청 API로 조회한 데이터를 DB에 저장하고 돌려준다.  
	 * 
	 * @param wetherReqVO 시작일, 종료일, 관측소 번호, 조회 페이지 번호
	 * @return 기간 전체 목록과 전체 데이터 수
	 * @throws Exception 호출, 응답 파싱, 결과 코드 오류 시
	 */
	private WetherResultVO fetchAndSaveWether(WetherReqVO wetherReqVO) throws Exception {
		
		String apiUrl = buildApiUrl(wetherReqVO);
		String jsonResponse = callApi(apiUrl);
		WetherResultVO wetherResultVO = createResult(jsonResponse);

		for (WetherVO wether : wetherResultVO.getWetherList()) {
			wetherMapper.insertWether(wether);
		}

		return wetherResultVO;
	}

	/**
	 * wetherReqVO 안의 값과 고정 파라미터로 API 요청 URL을 만들어 돌려준다.
	 * 
	 * @param wetherReqVO 시작일, 종료일, 관측소 번호, 조회 페이지 번호
	 * @return API 요청 URL
	 */
	private String buildApiUrl(WetherReqVO wetherReqVO) {

		int pgeNo = wetherReqVO.getPgeNo();

		if (pgeNo < 1) {
			pgeNo = 1;
		}

		StringBuilder apiUrl = new StringBuilder();
		apiUrl.append(ENDPOINT).append("?serviceKey=" + apiKey).append("&pageNo=" + pgeNo).append("&numOfRows=999")
				.append("&dataType=JSON").append("&dataCd=ASOS").append("&dateCd=DAY")
				.append("&startDt=" + wetherReqVO.getBgnde()).append("&endDt=" + wetherReqVO.getEndde())
				.append("&stnIds=" + wetherReqVO.getObsrvtNo());

		egovLogger.debug("기상청 API 요청: 시작일={}, 종료일={}, 관측소={}, 페이지={}", wetherReqVO.getBgnde(), wetherReqVO.getEndde(),
				wetherReqVO.getObsrvtNo(), pgeNo);

		return apiUrl.toString();
	}

	/**
	 * API URL로 기상청 API를 호출해서 응답 JSON 문자열을 돌려준다.
	 * 
	 * @param apiUrl API 요청 URL
	 * @return 응답 JSON 문자열
	 * @throws Exception 호출 실패 시
	 */
	private String callApi(String apiUrl) throws Exception {
		try {
			String jsonResponse = restTemplate.getForObject(apiUrl, String.class);

			egovLogger.debug("기상청 API 응답: {}", jsonResponse);

			return jsonResponse;
		} catch (RestClientException e) {
			egovLogger.error("기상청 API 호출 실패", e);
			throw processException("fail.wether.api", e);
		}
	}

	/**
	 * 한 페이지의 목록을 WetherResultVO에 담아 totalCount와 함께 돌려준다.
	 * 
	 * @param jsonResponse 응답 JSON 문자열
	 * @return 현재 페이지 목록과 전체 데이터 수
	 * @throws Exception 응답이 올바른 JSON이 아닐 때, 결과 코드가 정상이 아닐 때
	 */
	private WetherResultVO createResult(String jsonResponse) throws Exception {

		WetherResultVO wetherResultVO = new WetherResultVO();
		List<WetherVO> wethers = new ArrayList<>();

		JsonNode root;

		try {

			root = mapper.readTree(jsonResponse);

		} catch (JsonProcessingException e) {

			egovLogger.error("올바르지 않은 JSON 응답", e);
			throw processException("fail.wether.api", e);
		}

		String resultCode = root.path("response").path("header").path("resultCode").asText();
		if (!resultCode.equals("00")) {
			egovLogger.error("기상청 API 결과 오류: resultCode={}", resultCode);
			throw processException("fail.wether.api");
		}

		int allCo = root.path("response").path("body").path("totalCount").asInt();

		JsonNode item = root.path("response").path("body").path("items").path("item");
		for (JsonNode wether : item) {
			WetherVO wetherVO = new WetherVO();

			wetherVO.setObsrDe(wether.path("tm").asText());
			wetherVO.setObsrvtNm(wether.path("stnNm").asText());
		    wetherVO.setObsrvtNo(wether.path("stnId").asText());
			wetherVO.setAvrgTmprt(parseDoubleOrNull(wether.path("avgTa")));
			wetherVO.setLwetTmprt(parseDoubleOrNull(wether.path("minTa")));
			wetherVO.setTopTmprt(parseDoubleOrNull(wether.path("maxTa")));
			wetherVO.setRnfl(parseDoubleOrNull(wether.path("sumRn")));
			wetherVO.setAvrgPblmrl(parseDoubleOrNull(wether.path("avgWs")));
			wetherVO.setAvrgPartnHd(parseDoubleOrNull(wether.path("avgRhm")));

			wethers.add(wetherVO);
		}

		wetherResultVO.setWetherList(wethers);
		wetherResultVO.setAllCo(allCo);

		return wetherResultVO;
	}

	/**
	 * 노드가 비었거나, JSON null이거나, 글자가 비었으면 null로 변환한다.
	 * 
	 * @param node 개별 날짜 노드에서 꺼낸 값 노드
	 * @return Double로 변환한 값, 없으면 null
	 */
	private Double parseDoubleOrNull(JsonNode node) {
		if (node.isMissingNode() || node.isNull() || node.asText().isEmpty()) {
			return null;
		}
		return node.asDouble();
	}
}
