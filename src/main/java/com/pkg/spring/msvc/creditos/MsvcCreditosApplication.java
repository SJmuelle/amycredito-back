package com.pkg.spring.msvc.creditos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class MsvcCreditosApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvcCreditosApplication.class, args);
	}

	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/wikode").allowedOrigins("http://localhost:8090");
			}
		};
	}

	@Configuration
	class WebSecurityConfig extends WebSecurityConfigurerAdapter {

		@Override
		public void configure(HttpSecurity http) throws Exception {
			http.cors().and().csrf().disable().authorizeRequests()
					.antMatchers(HttpMethod.POST, "/wikode/**").permitAll()
					.antMatchers(HttpMethod.GET, "/wikode/**").permitAll()
					.antMatchers(HttpMethod.PUT, "/wikode/**").permitAll()
					.antMatchers(HttpMethod.DELETE, "/api/**").permitAll()
					.anyRequest().authenticated();
		}
	}
}
