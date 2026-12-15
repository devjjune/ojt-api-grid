package study.weather.cmmn;

import org.egovframe.rte.fdl.cmmn.exception.EgovBizException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * 모든 컨트롤러에서 올라온 예외를 한 곳에서 잡아 사용자에게 오류 응답(JSON)으로 돌려주는 전역 예외 처리 클래스
 * 
 * @author 황지윤
 * @version 1.0
 * @since 2026.12.13
 */
@ControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * 서비스에서 던진 업무 예외를 잡아 오류 응답 VO에 담고, 상태 코드 500으로 돌려준다. 
	 * 
	 * @param e 서비스에서 던진 업무 예외
	 * @return 오류 코드와 메시지를 담은 VO
	 */
	@ExceptionHandler(EgovBizException.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ResponseBody
	public ErrorResponseVO handleBizException(EgovBizException e) {

		ErrorResponseVO errorResponseVO = new ErrorResponseVO();

		errorResponseVO.setCode(e.getMessageKey());
		errorResponseVO.setMessage(e.getMessage());

		return errorResponseVO;
	}
}
