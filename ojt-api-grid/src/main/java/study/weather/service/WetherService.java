package study.weather.service;

import com.fasterxml.jackson.core.JsonProcessingException;

import study.weather.model.WetherReqVO;
import study.weather.model.WetherResultVO;

/** 기상 정보 제공 업무를 정의한 Service 인터페이스
 * 
 * @author 황지윤
 * @version 1.0
 * @since 2026.12.02
 */
public interface WetherService {
	
	/**
	 * 기상 정보를 조회한다. 
	 * 
	 * @param wetherReqVO 시작일, 종료일, 관측소 번호, 조회 페이지 번호
	 * @return 현재 페이지 목록과 전체 데이터 수
	 * @throws JsonProcessingException 
	 */
	WetherResultVO selectListWether(WetherReqVO wetherReqVO) throws JsonProcessingException;
}
