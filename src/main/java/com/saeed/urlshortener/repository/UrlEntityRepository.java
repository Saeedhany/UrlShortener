package com.saeed.urlshortener.repository;

import com.saeed.urlshortener.Entity.UrlEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlEntityRepository extends JpaRepository<UrlEntity, String> {


    UrlEntity findByUrl(String url);

   Optional<UrlEntity> findByCode(String code);


    boolean existsByCode(String generate);

    void deleteByCode(String code);

    Page<UrlEntity> findByCodeContaining(Pageable page , String code);

}