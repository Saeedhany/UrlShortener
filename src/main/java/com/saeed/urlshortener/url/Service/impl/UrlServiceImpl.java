package com.saeed.urlshortener.url.Service.impl;

import com.saeed.urlshortener.Entity.UrlEntity;
import com.saeed.urlshortener.dtos.*;
import com.saeed.urlshortener.exception.CodeGenerationFailedException;
import com.saeed.urlshortener.exception.SlugIsAlreadyInUse;
import com.saeed.urlshortener.exception.UrlNotFoundException;
import com.saeed.urlshortener.repository.UrlEntityRepository;
import com.saeed.urlshortener.url.Service.IUrlService;
import com.saeed.urlshortener.utility.ShortCodeGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public  class UrlServiceImpl implements IUrlService {


    private final UrlEntityRepository repository;

    @Override
    public CreateLinkResponse createLink(CreateLinkRequest request) {

        UrlEntity url = new UrlEntity();

       return prepareAndSaveUrl(request, url);

    }

    @Override
    public RetrieveLinkResponse findByCode(String code) {

            return retrieveLink(code);

    }


    @Override
    public void deleteLink(String code) {

        UrlEntity url = repository.findByCode(code)
                .orElseThrow( () -> new UrlNotFoundException("Code " + code + " is not found!"));

        repository.delete(url);


    }

    @Override
    public VisitsDto recordVisit(String code) {

        return addVisit(code);
    }


    @Override
    public SearchLinksResponse searchLinks(String code, int page, int pageSize) {

        return searchLogic(code, page, pageSize);
    }




    private CreateLinkResponse prepareAndSaveUrl(CreateLinkRequest request, UrlEntity url){

        UrlEntity url1 = repository.findByUrl(request.url());

        if(url1 != null){
            return EntityToDto(url1);
        }



        if(request.code() != null){
             boolean codeFound = repository.findByCode(request.code())
                     .isPresent();

             if (codeFound)
                throw new SlugIsAlreadyInUse("this slug is used");
        }


        BeanUtils.copyProperties(request,url);

        if (request.code() == null){

            int attempts = 0;
            int maxAttempts = 10;
            boolean isAvailable = false;
            String code = ShortCodeGenerator.generate();

            while (attempts < maxAttempts) {

                if (!repository.existsByCode(code)){
                    isAvailable = true;
                    break;
                }
                code = ShortCodeGenerator.generate();
                attempts++;
            }
            if(!isAvailable)
                throw new CodeGenerationFailedException("Failed to generate a code please try again");

            url.setCode(code);

        }


        repository.save(url);

        return EntityToDto(url);


    }

    private CreateLinkResponse EntityToDto(UrlEntity url){

        CreateLinkResponse response = new CreateLinkResponse(
                url.getId(),
                url.getUrl(),
                url.getCode(),
                url.getClicks(),
                url.getCreatedAt()
                ,url.getUpdatedAt()
        );

        return response;

    }

    private RetrieveLinkResponse retrieveLink(String code){


        UrlEntity url = repository.findByCode(code)
                .orElseThrow( () -> new UrlNotFoundException("Code " + code + " is not found!"));

        return toRetrieveLinkDto(url);

    }


    private RetrieveLinkResponse toRetrieveLinkDto(UrlEntity url){

        RetrieveLinkResponse response =
                new RetrieveLinkResponse(
                        url.getId(),
                        url.getUrl(),
                        url.getCode(),
                        url.getClicks(),
                        url.getCreatedAt(),
                        url.getUpdatedAt()
                );

        return response;
    }

    private VisitsDto addVisit(String code){

        UrlEntity url = repository.findByCode(code)
                .orElseThrow( () -> new UrlNotFoundException("Code " + code + " is not found!"));

        int clicks = url.getClicks()+1;

        url.setClicks(clicks);

        repository.save(url);

        return new VisitsDto(url.getId(),
                url.getUrl(),
                url.getCode(),
                url.getClicks(),
                url.getCreatedAt(),
                url.getUpdatedAt());

    }


    private SearchLinksResponse searchLogic(String code, int page, int pageSize){
        Pageable pageable = PageRequest.of(
                page-1,
                pageSize,
                Sort.by(Sort.Direction.DESC, "createdAt")
        );

        Page<UrlEntity> links;

        if(code==null || code.isBlank()){

            links = repository.findAll(pageable);
        }else{

            links = repository.findByCodeContaining(pageable, code);

        }

        Page<RetrieveLinkResponse> linkResponses =
                links.map(this::toRetrieveLinkDto);



        return new SearchLinksResponse(linkResponses.getContent(),
                linkResponses.getNumber() + 1,
                linkResponses.getSize(),
                linkResponses.getTotalElements(),
                linkResponses.getTotalPages()
        );
    }


}
