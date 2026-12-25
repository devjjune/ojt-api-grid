package study.weather.controller;

import javax.annotation.Resource;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import study.weather.model.WetherReqVO;
import study.weather.model.WetherResultVO;
import study.weather.service.WetherService;

/**
 * 기상 정보에 대한 요청을 받는 컨트롤러
 * 
 * @author 황지윤
 * @version 1.0
 * @since 2026.12.03
 */
@Controller
@RequestMapping("/weather")
public class WetherController {

	@Resource(name = "wetherService")
	private WetherService wetherService;

	/**
	 * 서비스로부터 결과 VO를 받아 JSON으로 화면에 반환. 주소: /weather/list
	 * 
	 * @param wetherReqVO 조회 시작 날짜, 종료 날짜, 관측소 번호, 페이지 번호
	 * @return 응답 VO
	 * @throws Exception 호출, 응답 파싱, 결과 코드 오류 시
	 */
	@RequestMapping("/list")
	@ResponseBody
	public WetherResultVO selectListWether(WetherReqVO wetherReqVO) throws Exception {

		return wetherService.selectListWether(wetherReqVO);
	}
	
	@RequestMapping("/view")
	public String wetherView() {
		
		return "weather/wetherList";
	}
}
