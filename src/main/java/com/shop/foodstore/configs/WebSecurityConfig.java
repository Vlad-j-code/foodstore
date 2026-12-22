package com.shop.foodstore.configs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.rememberme.JdbcTokenRepositoryImpl;
import org.springframework.security.web.authentication.rememberme.PersistentTokenRepository;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    private static final String LOGIN_URL = "/login";

    private final DataSource dataSource;

    public WebSecurityConfig(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    private static final String USERS_QUERY = "select email, password, active from user where email=?";
    private static final String ROLES_QUERY = "select u.email, u.role from user u where u.email=?";


    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) {

        // Setting Service to find User in the database.
        auth.jdbcAuthentication()
                .usersByUsernameQuery(USERS_QUERY)
                .authoritiesByUsernameQuery(ROLES_QUERY)
                .dataSource(dataSource);
    }

    @Bean
    public SecurityFilterChain configure(HttpSecurity http) {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/css/**","/home", LOGIN_URL, "/logout", "/register/**", "/all-products/**",
                    "/fruits-vegetables/**", "/meat-seafood/**", "/breakfast-cereal/**", "/dairy-eggs/**", "/candy/**").permitAll()
                .requestMatchers("/profile/**", "/cart/**", "/checkout/**", "/orders/**").hasAnyAuthority("USER", "ADMIN")
                .anyRequest().hasAuthority("ADMIN"))
            // Config for Login Form
            .formLogin(form -> form
                .loginPage(LOGIN_URL)
                .failureUrl(LOGIN_URL + "?error=true")
                .defaultSuccessUrl("/home", true)
                .usernameParameter("email")
                .passwordParameter("password"))
            .logout(logout -> logout
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .logoutUrl("/logout")
                .logoutSuccessUrl(LOGIN_URL))
            .rememberMe(rememberMe -> rememberMe
                .tokenRepository(persistentTokenRepository())
                .tokenValiditySeconds(60 * 60));
        return http.build();
    }

    @Bean
    public PersistentTokenRepository persistentTokenRepository() {
        JdbcTokenRepositoryImpl db = new JdbcTokenRepositoryImpl();
        db.setDataSource(dataSource);
        return db;
    }

}
