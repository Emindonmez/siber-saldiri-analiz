package com.siber.siberharita.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class GuvenlikAyarlari {

    @Bean
    public SecurityFilterChain guvenlikDuvari(HttpSecurity http) throws Exception {
        http
                // 1. CSRF Korumasını kapatıyoruz (Giriş yapamamanın en büyük sebebi budur)
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests((istekler) -> istekler
                        .requestMatchers("/css/**", "/js/**", "/resimler/**").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin((giris) -> giris
                        .loginPage("/giris") // Giriş sayfamızın görseli burada
                        .loginProcessingUrl("/giris") // Form buraya POST edilecek (ÖNEMLİ!)
                        .defaultSuccessUrl("/", true) // Başarılıysa ana sayfaya git
                        .permitAll()
                )
                .logout((cikis) -> cikis.permitAll());

        return http.build();
    }

    @Bean
    public UserDetailsService kullaniciServisi() {
        UserDetails kullanici = User.withDefaultPasswordEncoder()
                .username("emin")
                .password("1234??")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(kullanici);
    }
}