package com.xyy.ebike.management.infrastructure.config.feign;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

@Component
public class FeignHeaderInterceptor implements RequestInterceptor {

    private static final String ACCEPT_LANGUAGE = "Accept-Language";

    @Override
    public void apply(RequestTemplate requestTemplate) {
        String language;
        RequestAttributes attributes = RequestContextHolder.getRequestAttributes();
        if(attributes != null){
            HttpServletRequest request = ((ServletRequestAttributes) attributes).getRequest();
            language = request.getHeader(ACCEPT_LANGUAGE);
        }else {
            language = LocaleContextHolder.getLocale().toLanguageTag();
        }
        requestTemplate.header(ACCEPT_LANGUAGE, language);
    }
}
