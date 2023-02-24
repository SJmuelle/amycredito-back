package com.pkg.spring.msvc.creditos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.CrossOrigin;

import static org.springframework.security.web.util.matcher.AntPathRequestMatcher.antMatcher;


@SpringBootApplication
public class MsvcCreditosApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvcCreditosApplication.class, args);
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.cors().and().csrf().disable()
				//.securityMatcher("/wikode/**")
				.authorizeHttpRequests(authorize -> authorize
						.requestMatchers(antMatcher(HttpMethod.GET,"/wikode/**")).permitAll()
						//.requestMatchers("/generic/v1/**").permitAll()
						.requestMatchers(HttpMethod.GET,"/generic/v1/**").permitAll()
					//	.requestMatchers(antMatcher(HttpMethod.GET,"/generic/v1/**")).permitAll()
					//	.requestMatchers(antMatcher(HttpMethod.GET,"/generic/***")).permitAll()
						.anyRequest().authenticated()
				)
				.formLogin(Customizer.withDefaults());
		return http.build();

		/*http.cors().and().csrf().disable()
				.authorizeHttpRequests(authorize -> authorize
					//	.requestMatchers(antMatcher(HttpMethod.POST,"/wikode/**")).permitAll()
					//	.requestMatchers(antMatcher(HttpMethod.POST,"/generic/v1/**")).permitAll()
					//	.requestMatchers(antMatcher(HttpMethod.POST,"/generic/***")).permitAll()
						.requestMatchers(antMatcher(HttpMethod.GET,"/wikode/**")).permitAll()
						.requestMatchers(antMatcher(HttpMethod.GET,"/generic/v1/**")).permitAll()
						.requestMatchers(antMatcher(HttpMethod.GET,"/generic/***")).permitAll()
						.anyRequest().authenticated()
				).formLogin();
				//.formLogin(Customizer.withDefaults());*/

	}
/*	@Bean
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
	}*/
}
