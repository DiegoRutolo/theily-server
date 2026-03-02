package eu.rutolo.theily.theily_server.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import eu.rutolo.theily.theily_server.service.exception.NoDataException;
import eu.rutolo.theily.theily_server.service.exception.NotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(Exception.class)
	public ProblemDetail handleException(Exception e) {
		return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
	}

	@ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
	@ExceptionHandler(NoDataException.class)
	public ProblemDetail handleException(NoDataException e) {
		return ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, e.getMessage());
	}

    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
	@ExceptionHandler(NotFoundException.class)
	public ProblemDetail handleException(NotFoundException e) {
		return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
	}

}
