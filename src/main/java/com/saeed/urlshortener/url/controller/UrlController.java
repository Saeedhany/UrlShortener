package com.saeed.urlshortener.url.controller;


import com.saeed.urlshortener.dtos.CreateLinkRequest;
import com.saeed.urlshortener.dtos.CreateLinkResponse;
import com.saeed.urlshortener.dtos.RetrieveLinkResponse;
import com.saeed.urlshortener.dtos.VisitsDto;
import com.saeed.urlshortener.url.Service.IUrlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class UrlController {


    private final IUrlService service;


    @GetMapping("/health")
    public ResponseEntity<Map<String,String>> checkHealth(){

        Map<String,String> response = Map.of("status","ok");

        return ResponseEntity.ok(response);
    }


    @PostMapping("/links")
    public ResponseEntity<CreateLinkResponse> createLink (@RequestBody@Valid CreateLinkRequest request){

        CreateLinkResponse response = service.createLink(request);

       return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("/links/{code}")
    public ResponseEntity<RetrieveLinkResponse> getLink(@PathVariable String code){

        RetrieveLinkResponse response = service.findByCode(code);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/links/{code}")
    public ResponseEntity<Void> deleteLink(@PathVariable String code){

        service.deleteLink(code);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/links/{code}/visits")
    public ResponseEntity<VisitsDto> recordVisit(@PathVariable String code){

       VisitsDto response = service.recordVisit(code);

        return ResponseEntity.ok(response);
    }


}
