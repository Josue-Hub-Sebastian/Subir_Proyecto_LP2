package com.cibertec.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.*;
import org.springframework.web.servlet.i18n.*;

import java.util.Locale;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // Establece el idioma por defecto
	@Bean
	public LocaleResolver localeResolver() {
	    SessionLocaleResolver slr = new SessionLocaleResolver();
	    slr.setDefaultLocale(Locale.forLanguageTag("es")); // Español por defecto, no encontre idioma chileno xdddd
	    return slr;
	}


    //Permite cambiar el idioma usando ?lang=
    @Bean
    public LocaleChangeInterceptor localeChangeInterceptor() {
        LocaleChangeInterceptor lci = new LocaleChangeInterceptor();
        lci.setParamName("lang"); // Usa el parámetro ?lang=
        return lci;
    }

    // Registra el interceptor 
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(localeChangeInterceptor());
    }
    //esto de aca si no lo quieren solo quitarlo y ya de verdad eso del idioma es muy extenso como para hacerlo haci que el propio google lo haga
}
