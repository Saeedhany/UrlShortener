package com.saeed.urlshortener.url.Service;

import com.saeed.urlshortener.dtos.*;

public interface IUrlService {


    CreateLinkResponse createLink(CreateLinkRequest request);

    RetrieveLinkResponse findByCode(String code);

    void deleteLink(String code);

    VisitsDto recordVisit(String code);

    SearchLinksResponse searchLinks(String code, int page, int pageSize);
}
