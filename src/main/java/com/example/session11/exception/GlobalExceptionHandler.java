package com.example.session11.exception;


import com.example.session11.dto.ApiResponseError;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ApiResponseError handleException(Exception e) {

        log.error("Lỗi hệ thống xảy ra: ", e);

        return new ApiResponseError(
                "INTERNAL_ERROR",
                "Có lỗi xảy ra, vui lòng thử lại sau"
        );
    }
}
