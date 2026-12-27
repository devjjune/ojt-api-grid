package study.weather.mapper;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import study.weather.model.WetherReqVO;
import study.weather.model.WetherVO;

@Mapper("wetherMapper")
public interface WetherMapper {

	/**
	 * 조회 조건에 맞는 기상 정보 목록을 조회한다.
	 * 
	 * @param wetherReqVO 시작일, 종료일, 관측소 번호
	 * @return 기상 정보 목록
	 */
	List<WetherVO> selectWetherList(WetherReqVO wetherReqVO);

	/**
	 * 기상 정보 한 건을 등록한다.
	 * 
	 * @param wetherVO 등록할 기상 정보
	 * @return 등록된 행 수
	 */
	int insertWether(WetherVO wetherVO);

}
