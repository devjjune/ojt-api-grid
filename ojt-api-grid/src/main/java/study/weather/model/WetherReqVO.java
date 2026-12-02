package study.weather.model;

/**
 * 조회 요청 파라미터를 담는 VO
 *
 * @author 황지윤
 * @version 1.0
 * @since 2026.12.01
 */
public class WetherReqVO {

    /** 조회 기간의 시작일 (YYYYMMDD, API startDt) */
    private String bgnde;

    /** 조회 기간의 종료일 (YYYYMMDD, 전일까지 조회 가능, API endDt) */
    private String endde;

    /** 관측소 번호 (3자리 이내 숫자, 예: 108, API stnIds) */
    private String obsrvtNo;

    /** 조회 페이지 번호 (최초 조회 시 1, API pageNo) */
    private int pgeNo;

    public String getBgnde() { return bgnde; }
    public void setBgnde(String bgnde) { this.bgnde = bgnde; }

    public String getEndde() { return endde; }
    public void setEndde(String endde) { this.endde = endde; }

    public String getObsrvtNo() { return obsrvtNo; }
    public void setObsrvtNo(String obsrvtNo) { this.obsrvtNo = obsrvtNo; }

    public int getPgeNo() { return pgeNo; }
    public void setPgeNo(int pgeNo) { this.pgeNo = pgeNo; }
}
