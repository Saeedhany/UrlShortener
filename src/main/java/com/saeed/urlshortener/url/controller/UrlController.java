package com.saeed.urlshortener.url.controller;


import com.saeed.urlshortener.dtos.CreateLinkRequest;
import com.saeed.urlshortener.dtos.CreateLinkResponse;
import com.saeed.urlshortener.dtos.RetrieveLinkResponse;
import com.saeed.urlshortener.url.Service.IUrlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/links")
public class UrlController {


    private final IUrlService service;

    @PostMapping()
    public ResponseEntity<CreateLinkResponse> createLink (@RequestBody@Valid CreateLinkRequest request){

        CreateLinkResponse response = service.createLink(request);

       return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("/{code}")
    public ResponseEntity<RetrieveLinkResponse> getLink(@PathVariable String code){

        RetrieveLinkResponse response = service.findByCode(code);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> deleteLink(@PathVariable String code){

        service.deleteLink(code);

        return ResponseEntity.noContent().build();
    }


}
