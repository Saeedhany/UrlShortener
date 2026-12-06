package com.saeed.urlshortener.exception;

public class SlugIsAlreadyInUse extends RuntimeException {
    public SlugIsAlreadyInUse(String message) {
        super(message);
    }
}
