package com.xSchool.Pro.xSchool.Pro.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			.authorizeHttpRequests(registry -> registry
				.requestMatchers("/css/**", "/js/**", "/images/**", "/webjars/**", "/favicon.ico").permitAll()
				.requestMatchers("/").permitAll()
				.requestMatchers("/students/**", "/teachers/**").hasAnyRole("ADMIN", "TEACHER")
				.anyRequest().authenticated()
			)
			.formLogin(form -> form.loginPage("/login").permitAll())
			.logout(Customizer.withDefaults());
		return http.build();
	}

	@Bean
	public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
		UserDetails admin = User.withUsername("admin")
			.password(passwordEncoder.encode("admin"))
			.roles("ADMIN")
			.build();
		UserDetails teacher = User.withUsername("teacher")
			.password(passwordEncoder.encode("teacher"))
			.roles("TEACHER")
			.build();
		UserDetails parent = User.withUsername("parent")
			.password(passwordEncoder.encode("parent"))
			.roles("PARENT")
			.build();
		UserDetails student = User.withUsername("student")
			.password(passwordEncoder.encode("student"))
			.roles("STUDENT")
			.build();
		return new InMemoryUserDetailsManager(admin, teacher, parent, student);
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}


