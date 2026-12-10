package com.saeed.urlshortener.url.controller;


import com.saeed.urlshortener.dtos.*;
import com.saeed.urlshortener.url.Service.IUrlService;
import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class UrlController {


    private final IUrlService service;


    @GetMapping("/health")
    @Tool(name = "checkHealth", description = "checks server health")
    public ResponseEntity<Map<String,String>> checkHealth(){

        Map<String,String> response = Map.of("status","ok");

        return ResponseEntity.ok(response);
    }


    @PostMapping("/links")
    @Tool(name = "createLink", description = "Create a new Link by sending url and code is optional")
    public ResponseEntity<CreateLinkResponse> createLink (@RequestBody@Valid CreateLinkRequest request){

        CreateLinkResponse response = service.createLink(request);

       return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("/links/{code}")
    @Tool(name = "retrieveLink", description = "Get one link by code")
    public ResponseEntity<RetrieveLinkResponse> getLink(@PathVariable String code){

        RetrieveLinkResponse response = service.findByCode(code);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/links/{code}")
    @Tool(name = "DeleteLink", description = "Delete one Link by code")
    public ResponseEntity<Void> deleteLink(@PathVariable String code){

        service.deleteLink(code);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/links/{code}/visits")
    @Tool(name = "recordVisit", description = "Increment the number of visits for a specific code")
    public ResponseEntity<VisitsDto> recordVisit(@PathVariable String code){

       VisitsDto response = service.recordVisit(code);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/links")
    @Validated
    @Tool(name = "searchLinks", description = "search about link by its code or retrieve all")
    public ResponseEntity<SearchLinksResponse> searchLinks(@RequestParam(required = false) String code,
                                                           @RequestParam @Min(value = 1, message = "page value must start from 1") int page,
                                                           @RequestParam @Min(value = 1, message = "pageSize value must start from 1")
                                                               @Max(value = 100, message = " max pageSize value is 100")
                                                               int pageSize){


        SearchLinksResponse response = service.searchLinks(code, page, pageSize);

        return ResponseEntity.ok(response);

    }


}
