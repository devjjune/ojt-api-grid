package study.weather.service.impl;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import study.weather.model.WetherReqVO;
import study.weather.model.WetherResultVO;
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
	
	/**
	 * 기상 정보를 조회한다. 
	 * 
	 * @param wetherReqVO 시작일, 종료일, 관측소 번호, 조회 페이지 번호
	 * @return 현재 페이지 목록과 전체 데이터 수
	 */
	@Override
	public WetherResultVO selectListWether(WetherReqVO wetherReqVO) {
		
		String apiUrl = buildApiUrl(wetherReqVO);
		String jsonResponse = callApi(apiUrl);
		WetherResultVO wetherResultVO = createResult(jsonResponse);
		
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
		apiUrl.append(ENDPOINT)
			.append("?serviceKey=" + apiKey)
			.append("&pageNo=" + pgeNo)
			.append("&numOfRows=10")
			.append("&dataType=JSON")
			.append("&dataCd=ASOS")
			.append("&dateCd=DAY")
			.append("&startDt=" + wetherReqVO.getBgnde())
			.append("&endDt=" + wetherReqVO.getEndde())
			.append("&stnIds=" + wetherReqVO.getObsrvtNo());
		
		egovLogger.debug("기상청 API URL: {}", apiUrl.toString());
			
		return apiUrl.toString();
	}
	
	/**
	 * API URL로 기상청 API를 호출해서 응답 JSON 문자열을 돌려준다. 
	 * 
	 * @param apiUrl API 요청 URL
	 * @return 응답 JSON 문자열
	 */
	private String callApi(String apiUrl) {
		
		String jsonResponse = restTemplate.getForObject(apiUrl, String.class);
		
		egovLogger.debug("기상청 API 응답: {}", jsonResponse);
		
		return jsonResponse;
	}
	
	/**
	 * 한 페이지의 목록을 WetherResultVO에 담아 totalCount와 함께 돌려준다. 
	 * 
	 * @param jsonResponse 응답 JSON 문자열
	 * @return 현재 페이지 목록과 전체 데이터 수
	 */
	private WetherResultVO createResult(String jsonResponse) {
		// TODO 응답 해석 구현
		
		return new WetherResultVO();
	}
}
