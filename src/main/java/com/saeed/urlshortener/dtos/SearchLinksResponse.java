package com.saeed.urlshortener.dtos;

import com.saeed.urlshortener.Entity.UrlEntity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for {@link UrlEntity}
 */
public record SearchLinksResponse(


        List<RetrieveLinkResponse> links,

        int page,

        int pageSize,

        long total,

        int totalPages

) implements Serializable {
}