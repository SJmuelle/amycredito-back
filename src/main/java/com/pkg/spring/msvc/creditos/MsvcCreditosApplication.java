package com.pkg.spring.msvc.creditos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.CrossOrigin;

import static org.springframework.security.web.util.matcher.AntPathRequestMatcher.antMatcher;


@EnableScheduling
@SpringBootApplication
public class MsvcCreditosApplication extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(MsvcCreditosApplication.class);
	}

	public static void main(String[] args) {
		SpringApplication.run(MsvcCreditosApplication.class, args);
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.cors().and().csrf().disable()
				.authorizeHttpRequests(authorize -> authorize
						.requestMatchers(HttpMethod.POST,"/auth/v1/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/auth/v1/***").permitAll()
					//	.requestMatchers(HttpMethod.GET,"/generic/v1/**").permitAll()
					//	.requestMatchers(HttpMethod.GET,"/cliente/v1/**").permitAll()
					//	.requestMatchers(HttpMethod.GET,"/ciudad/v1/**").permitAll()
					//	.requestMatchers(HttpMethod.POST,"/form/v1/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/**").permitAll()
					//	.requestMatchers(HttpMethod.GET,"/barrio/v1/**").permitAll()
					//	.requestMatchers(HttpMethod.POST,"/documents/v1/**").permitAll()
				//		.requestMatchers(HttpMethod.GET,"/documents/v1/**").permitAll()
						.requestMatchers(HttpMethod.GET,"/**").permitAll()
					//	.requestMatchers(antMatcher(HttpMethod.GET,"/wikode/**")).permitAll()
						/*.requestMatchers(HttpMethod.POST,"/cliente/v1/**").permitAll()
						.requestMatchers(HttpMethod.GET,"/cliente/v1/**").permitAll()
						.requestMatchers(HttpMethod.GET,"/cliente/v1/***").permitAll()
						.requestMatchers(HttpMethod.GET,"/documents/v1/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/documents/v1/**").permitAll()
						.requestMatchers(HttpMethod.GET,"/form/v1/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/form/v1/**").permitAll()
						.requestMatchers(HttpMethod.PUT,"/form/v1/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/plan-pago/v1/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/pagos/v1/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/archivo-digital/v1/**").permitAll()
						.requestMatchers(HttpMethod.GET,"/archivo-digital/v1/**").permitAll()
						.requestMatchers(HttpMethod.PUT,"/archivo-digital/v1/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/categoria-archivo/v1/**").permitAll()
						.requestMatchers(HttpMethod.GET,"/categoria-archivo/v1/**").permitAll()
						.requestMatchers(HttpMethod.PUT,"/categoria-archivo/v1/**").permitAll()
						.requestMatchers(HttpMethod.GET,"/departamento/v1/**").permitAll()
						.requestMatchers(HttpMethod.GET,"/ciudad/v1/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/estado-credito/v1/**").permitAll()
						.requestMatchers(HttpMethod.GET,"/estado-credito/v1/**").permitAll()
						.requestMatchers(HttpMethod.PUT,"/estado-credito/v1/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/linea-negocio/v1/**").permitAll()
						.requestMatchers(HttpMethod.GET,"/linea-negocio/v1/**").permitAll()
						.requestMatchers(HttpMethod.PUT,"/linea-negocio/v1/**").permitAll()
						.requestMatchers(HttpMethod.GET,"/tipo-formula/v1/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/usuario/v1/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/auth/v1/**").permitAll()*/
						.anyRequest().authenticated()
				)
				.formLogin(Customizer.withDefaults());
		return http.build();

	}

}
