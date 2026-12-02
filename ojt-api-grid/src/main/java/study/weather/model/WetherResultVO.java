package study.weather.model;

import java.util.List;

/**
 * 조회 결과를 담는 VO (현재 페이지 목록과 전체 데이터 수)
 *
 * @author 황지윤
 * @version 1.0
 * @since 2026.12.02
 */
public class WetherResultVO {

    /** 현재 페이지의 일자별 기상 정보 목록 (최대 10건, API item) */
    private List<WetherVO> wetherList;

    /** 조회 조건에 맞는 전체 데이터 수 (API totalCount) */
    private int allCo;

    public List<WetherVO> getWetherList() { return wetherList; }
    public void setWetherList(List<WetherVO> wetherList) { this.wetherList = wetherList; }

    public int getAllCo() { return allCo; }
    public void setAllCo(int allCo) { this.allCo = allCo; }
}
