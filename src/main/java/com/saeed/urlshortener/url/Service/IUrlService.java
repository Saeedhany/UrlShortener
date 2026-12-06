package com.saeed.urlshortener.url.Service;

import com.saeed.urlshortener.dtos.CreateLinkRequest;
import com.saeed.urlshortener.dtos.CreateLinkResponse;
import com.saeed.urlshortener.dtos.RetrieveLinkResponse;

public interface IUrlService {


    CreateLinkResponse createLink(CreateLinkRequest request);

    RetrieveLinkResponse findByCode(String code);

    void deleteLink(String code);
}
