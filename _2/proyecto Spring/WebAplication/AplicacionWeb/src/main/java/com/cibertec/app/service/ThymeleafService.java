package com.cibertec.app.service;

import jakarta.servlet.ServletContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.util.Locale;
import java.util.Map;

@Service
public class ThymeleafService {

    @Autowired
    private TemplateEngine templateEngine;

    public String renderHtml(String templateName, Map<String, Object> model) {
        Context context = new Context(Locale.getDefault());
        context.setVariables(model);
        return templateEngine.process(templateName, context);
    }
}
/*para el pdf waza*/
