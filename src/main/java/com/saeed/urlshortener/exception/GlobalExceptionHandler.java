package com.saeed.urlshortener.exception;


import com.saeed.urlshortener.dtos.ErrorResponseDto;
import com.saeed.urlshortener.exception.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    @ExceptionHandler(SlugIsAlreadyInUse.class)
    public ResponseEntity<ErrorResponseDto> handleSlugInUse(SlugIsAlreadyInUse exception){

        ErrorResponseDto errorResponse = new ErrorResponseDto(exception.getMessage(), 409);

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(errorResponse);
    }

    @ExceptionHandler(CodeGenerationFailedException.class)
    public ResponseEntity<ErrorResponseDto> handleCodeGenerationFailed(CodeGenerationFailedException exception){

        ErrorResponseDto errorResponse = new ErrorResponseDto(exception.getMessage(), 500);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(errorResponse);
    }

    @ExceptionHandler(UrlNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleUrlNotFoundException(UrlNotFoundException exception){

        ErrorResponseDto errorResponse = new ErrorResponseDto(exception.getMessage(), 404);

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(errorResponse);
    }


}
