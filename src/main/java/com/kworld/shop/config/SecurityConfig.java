package com.kworld.shop.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;

@Configuration  //설정파일
@RequiredArgsConstructor
public class SecurityConfig {

        // private final CustomUserDetailsService customUserDetailsService;

        // @Bean
        // public DaoAuthenticationProvider authenticationProvider() {
        // DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        // authProvider.setUserDetailsService(customUserDetailsService);
        // authProvider.setPasswordEncoder(passwordEncoder());
        // return authProvider;
        // }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
                http
                .csrf(csrf -> csrf.disable())  //개발용은 disable로 함
                .authorizeHttpRequests(auth -> auth
                                .requestMatchers("/", "/login/**", "/css/**", "/js/**", "/img/**")
                                .permitAll()
                                .requestMatchers("/gogo").hasRole("USER") // USER 권한 필요
                                .requestMatchers("/admin").hasRole("ADMIN") // ADMIN 권한 필요
                                .anyRequest().authenticated() // 그 외 모든 요청 인증 필요
                )
                .formLogin(login -> login
                                .loginPage("/login/login") // 커스텀 로그인 페이지 (get방식)
                                .loginProcessingUrl("/login") // POST 로그인 처리 URL
                                .defaultSuccessUrl("/", true) // 로그인 성공 시 이동
                                .failureUrl("/login/login?error") // 로그인 실패 시 이동
                                .permitAll())
                .logout(logout -> logout
                                .logoutUrl("/logout") // 로그아웃 요청 URL
                                .logoutSuccessUrl("/") // 로그아웃 후 리다이렉트
                                .invalidateHttpSession(true) // 세션 무효화
                                .deleteCookies("JSESSIONID") // JSESSIONID 쿠키 삭제
                                .permitAll()

                );
                // .authenticationProvider(authenticationProvider());

                return http.build();
        }
}
