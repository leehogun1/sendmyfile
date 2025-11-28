package com.example.demo.SecurityConf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.demo.models.CustomUserDetails;
import com.example.demo.models.CustomUserDetailsService;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomUserDetailsService customUserDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder authBuilder = 
            http.getSharedObject(AuthenticationManagerBuilder.class);

        authBuilder
            .userDetailsService(customUserDetailsService)
            .passwordEncoder(passwordEncoder());

        return authBuilder.build();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .formLogin(form -> form
                .loginProcessingUrl("/login")
                .usernameParameter("username")
                .passwordParameter("password")
                .successHandler((req, res, auth) -> {
                    res.setContentType("application/json;charset=UTF-8");
                    res.getWriter().write("{\"status\":\"success\"}");
                })
                .failureHandler((req, res, ex) -> {
                    res.setContentType("application/json;charset=UTF-8");
                    res.getWriter().write("{\"status\":\"fail\",\"message\":\"아이디 또는 비밀번호가 틀렸습니다\"}");
                })
            )
            .logout(logout -> logout
            		.logoutUrl("/logout")
            		.logoutSuccessHandler((request, response, authentication) -> {
            	        // 현재 요청 URL 가져오기
            	        String referer = request.getHeader("Referer"); 
            	        if(referer == null) {
            	            referer = "/"; // 기본값
            	        }
            	        response.sendRedirect(referer);
            	    })
            		.invalidateHttpSession(true)
            		.deleteCookies("JSESSIONID")) // JSESSIONID :  세션 ID 쿠키 
            .authorizeHttpRequests(auth -> auth
            		.requestMatchers("/","/boardW", "/signup", "/aboutUs", "/test" , "/css/**", "/img/**","/login","/signup-Val","/login-Val",
            				"/scr/**", "/checkId","/board","/board/**","/boardRevise").permitAll()
                .anyRequest().authenticated()
            )
        	.sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED) // 여기서 세션 정책 설정
            );

        return http.build();
    }
}

