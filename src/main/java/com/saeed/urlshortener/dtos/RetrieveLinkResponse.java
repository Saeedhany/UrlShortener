package com.saeed.urlshortener.dtos;

import com.saeed.urlshortener.Entity.UrlEntity;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO for {@link UrlEntity}
 */
public record RetrieveLinkResponse(String id, String url, String code, int clicks, LocalDateTime createdAt,
                                   LocalDateTime updatedAt) implements Serializable {
}