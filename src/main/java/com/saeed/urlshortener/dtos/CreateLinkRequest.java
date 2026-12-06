package com.saeed.urlshortener.dtos;

import java.io.Serializable;

import com.saeed.urlshortener.validation.ValidUrl;
import jakarta.validation.constraints.*;

/**
 * DTO for {@link com.saeed.urlshortener.Entity.UrlEntity}
 */
public record CreateLinkRequest(
        @NotBlank
        @Size(max = 2048)
        @ValidUrl
        String url,


        @Size(min = 3, max = 20)
        @Pattern(
                regexp = "^[a-z0-9]+(-[a-z0-9]+)*$",
                message = "Slug can only contain lowercase letters, numbers, and hyphens, and cannot start or end with a hyphen"
        )
        String code) implements Serializable {
}