//package com.example.securitydemo.Controller;
//
//import com.example.securitydemo.Security.Jwt.AuthEntryPointJwt;
//import com.example.securitydemo.Security.Jwt.AuthTokenFilter;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.JdbcUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//import javax.sql.DataSource;
//
//@Configuration
//@EnableWebSecurity
//@EnableMethodSecurity
//public class SecurityConfig {
//    @Autowired
//
//    DataSource datasource; // database link from application.properties
//
//    @Autowired
//    private AuthEntryPointJwt unauthorizeHandler;
//
//
//    @Bean
//    public AuthTokenFilter authenticationJwtTokenFilter()
//    {
//
//        return new AuthTokenFilter();
//    }
//
//    @Bean
//    SecurityFilterChain defaultSecurityChain(HttpSecurity http )
//    {
//        http.authorizeHttpRequests((requests)->requests.requestMatchers("/h2-console/**").permitAll().
//                requestMatchers("/signin").permitAll().anyRequest().authenticated());
//        http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
////        http.httpBasic(Customizer.withDefaults());
//        // here we are making /sign page as unauthenticated so that it should be accesded
//
//
//        // if there is any unauthorize request we are using this custom handler
//        http.exceptionHandling(exception->
//                exception.authenticationEntryPoint(unauthorizeHandler)
//
//        );
//        http.headers(headers->headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin));
//        http.csrf(AbstractHttpConfigurer::disable);
//
//        http.addFilterBefore(authenticationJwtTokenFilter(), UsernamePasswordAuthenticationFilter.class);
//        //
//        return http.build();
//    }
//    @Bean
//
//    public UserDetailsService userDetailsService() {
//        UserDetails user1 = User.withUsername("user1").
//
//                password("password1").
//
//                roles("USER").build();
//
//
//        UserDetails admin = User.withUsername("admin").
//
//                password("adminpassword").
//
//                roles("ADMIN").build();
//
//        JdbcUserDetailsManager userdetailmanager = new JdbcUserDetailsManager(datasource);
//
//        userdetailmanager.createUser(user1);
//
//        userdetailmanager.createUser(admin);
//
//        return userdetailmanager;
//    }
//
//// Now this user data will be stored in database not on Inmemory
//
//// return new InMemoryUserDetailsManager(user1,admin);
//
//
//
//// A schema is required for in memory database check it out ask gpt
//        @Bean
//        public PasswordEncoder passwordEncoder()
//        {
//            return new BCryptPasswordEncoder();
//
//        }
//
//
//        //
//
//        @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration builder)
//        {
//            return builder.getAuthenticationManager();
//        }
//
//}
//
//
//
//
