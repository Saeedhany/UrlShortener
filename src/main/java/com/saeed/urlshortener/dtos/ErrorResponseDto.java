package com.saeed.urlshortener.dtos;


public record ErrorResponseDto(
        String message,
        int status
) {}
