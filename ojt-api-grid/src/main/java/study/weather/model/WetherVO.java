package study.weather.model;

/**
 * 관측일별 기상 정보를 담는 VO
 *
 * @author 황지윤
 * @version 1.0
 * @since 2026.12.01
 */
public class WetherVO {

    /** 관측 일자 (YYYY-MM-DD, API tm) */
    private String obsrDe;

    /** 관측소명 (API stnNm) */
    private String obsrvtNm;
    
    /** 관측소 번호 (3자리 이내 숫자, 예: 108, API stnIds) */
    private String obsrvtNo;

    /** 평균 기온 (℃, API avgTa) */
    private Double avrgTmprt;

    /** 최저 기온 (℃, API minTa) */
    private Double lwetTmprt;

    /** 최고 기온 (℃, API maxTa) */
    private Double topTmprt;

    /** 일강수량 (mm, API sumRn) */
    private Double rnfl;

    /** 평균 풍속 (m/s, API avgWs) */
    private Double avrgPblmrl;

    /** 평균 상대 습도 (%, API avgRhm) */
    private Double avrgPartnHd;

    public String getObsrDe() { return obsrDe; }
    public void setObsrDe(String obsrDe) { this.obsrDe = obsrDe; }

    public String getObsrvtNm() { return obsrvtNm; }
    public void setObsrvtNm(String obsrvtNm) { this.obsrvtNm = obsrvtNm; }
    
    public String getObsrvtNo() { return obsrvtNo; }
    public void setObsrvtNo(String obsrvtNo) { this.obsrvtNo = obsrvtNo; }

    public Double getAvrgTmprt() { return avrgTmprt; }
    public void setAvrgTmprt(Double avrgTmprt) { this.avrgTmprt = avrgTmprt; }

    public Double getLwetTmprt() { return lwetTmprt; }
    public void setLwetTmprt(Double lwetTmprt) { this.lwetTmprt = lwetTmprt; }

    public Double getTopTmprt() { return topTmprt; }
    public void setTopTmprt(Double topTmprt) { this.topTmprt = topTmprt; }

    public Double getRnfl() { return rnfl; }
    public void setRnfl(Double rnfl) { this.rnfl = rnfl; }

    public Double getAvrgPblmrl() { return avrgPblmrl; }
    public void setAvrgPblmrl(Double avrgPblmrl) { this.avrgPblmrl = avrgPblmrl; }

    public Double getAvrgPartnHd() { return avrgPartnHd; }
    public void setAvrgPartnHd(Double avrgPartnHd) { this.avrgPartnHd = avrgPartnHd; }
}
