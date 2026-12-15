package study.weather.cmmn;

/**
 * 오류가 발생했을 때 화면에 돌려줄 오류 응답을 담는 VO
 * 
 * @author 황지윤
 * @version 1.0
 * @since 2026.12.13
 */
public class ErrorResponseVO {
	
	/** 오류 코드 (메시지 키, 예: fail.wether.api) */
	private String code;
	
	/** 사용자에게 보내줄 오류 메시지 */
	private String message;
	
	public String getCode() { return this.code; }
	public void setCode(String code) { this.code = code; }
	
	public String getMessage() { return this.message; }
	public void setMessage(String message) { this.message = message; }

}
