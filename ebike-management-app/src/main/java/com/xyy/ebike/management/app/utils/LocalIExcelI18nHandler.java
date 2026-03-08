package com.xyy.ebike.management.app.utils;

import cn.afterturn.easypoi.handler.inter.IExcelI18nHandler;
import com.xyy.common.utils.ApplicationContextHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

import java.util.Locale;

/**
 * @author liu'li'yi
 * @description 导入导出国际化处理
 * @date 2021/11/30 15:46
 */
@Slf4j
public class LocalIExcelI18nHandler implements IExcelI18nHandler {
    
    @Override
    public String getLocaleName(String name) {
        if (name == null) {
            return null;
        } else {
            try {
                ApplicationContext applicationContext = ApplicationContextHelper.getApplicationContext();
                if (applicationContext == null) {
                    return name;
                } else {
                    boolean containsMessageSource = applicationContext.containsBean("messageSource");
                    if (!containsMessageSource) {
                        return name;
                    } else {
                        MessageSource messageSource = (MessageSource) applicationContext.getBean(MessageSource.class);
                        Locale locale = LocaleContextHolder.getLocale();
                        return messageSource.getMessage(name, (Object[]) null, "", locale);
                    }
                }
            } catch (Exception var5) {
                log.warn("getLocaleMessage exception:{}", var5.getMessage());
                return name;
            }
        }
    }
}
