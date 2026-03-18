package com.tmdt.m3s11.exception;

import com.tmdt.m3s11.dto.ApiResponseError;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponseError handleException(Exception e) {

        // LOG FULL STACK TRACE
        log.error("Lỗi hệ thống xảy ra: ", e);

        // Không trả chi tiết lỗi ra client
        return new ApiResponseError(
                "Đã xảy ra lỗi hệ thống. Vui lòng thử lại sau.",
                500
        );
    }
}
