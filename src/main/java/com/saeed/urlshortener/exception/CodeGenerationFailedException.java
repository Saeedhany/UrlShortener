package com.saeed.urlshortener.exception;

public class CodeGenerationFailedException extends RuntimeException {
    public CodeGenerationFailedException(String message) {
        super(message);
    }
}
