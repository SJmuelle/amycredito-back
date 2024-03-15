package com.pkg.spring.msvc.creditos;

import org.apache.catalina.Context;
import org.apache.catalina.connector.Connector;
import org.apache.tomcat.util.descriptor.web.SecurityCollection;
import org.apache.tomcat.util.descriptor.web.SecurityConstraint;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.servlet.server.ServletWebServerFactory;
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


/*	@Bean
	public ServletWebServerFactory servletContainer() {
		// Enable SSL Trafic
		TomcatServletWebServerFactory tomcat = new TomcatServletWebServerFactory() {
			@Override
			protected void postProcessContext(Context context) {
				SecurityConstraint securityConstraint = new SecurityConstraint();
				securityConstraint.setUserConstraint("CONFIDENTIAL");
				SecurityCollection collection = new SecurityCollection();
				collection.addPattern("/*");
				securityConstraint.addCollection(collection);
				context.addConstraint(securityConstraint);
			}
		};

		// Add HTTP to HTTPS redirect
		tomcat.addAdditionalTomcatConnectors(httpToHttpsRedirectConnector());

		return tomcat;
	}
*/
	/*
    We need to redirect from HTTP to HTTPS. Without SSL, this application used
    port 8082. With SSL it will use port 8443. So, any request for 8082 needs to be
    redirected to HTTPS on 8443.
     */
/*	private Connector httpToHttpsRedirectConnector() {
		Connector connector = new Connector(TomcatServletWebServerFactory.DEFAULT_PROTOCOL);
		connector.setScheme("http");
		connector.setPort(8080);
		connector.setSecure(false);
		connector.setRedirectPort(8443);
		return connector;
	}
*/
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
