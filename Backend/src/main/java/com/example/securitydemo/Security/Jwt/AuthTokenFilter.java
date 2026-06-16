package com.example.securitydemo.Security.Jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
@Component
public class AuthTokenFilter extends OncePerRequestFilter {

    // this is custom filter that you have created intercepting the request and taking control into your hand
    // here what we have done is we took request,response object updated securitycontext and then again telling spring security to continue filterchain
    @Autowired
    private JwtUtils jwtutils;
    @Autowired
    private UserDetailsService userDetailsService;
    private static final Logger logger = LoggerFactory.getLogger(AuthTokenFilter.class);


    @Override
    //this class is executed for every request
    // OncePerRequestFilter class contains doFilterInternal method with httprequest and response arguments
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException
    {
        try
        {
            String jwt = parseJwt(request);
            if(jwt!=null && jwtutils.validateJwtToken(jwt))
            {
                String username=jwtutils.getUserNameFromJwtToken(jwt);
                UserDetails userdetails=userDetailsService.loadUserByUsername(username);
                // creating authentication object and this authentication object needs to be set in security context to mark this request as authenticated

                UsernamePasswordAuthenticationToken authentication =  new UsernamePasswordAuthenticationToken(userdetails,null,userdetails.getAuthorities());

//                7️⃣ Why UsernamePasswordAuthenticationToken?
//
//                Even though we are using JWT authentication, Spring Security still needs an Authentication object to store user information.
                // userdetails.getAuthorities() give what roles and rules user has
                authentication.setDetails(
                         new WebAuthenticationDetailsSource().buildDetails(request));
                // attaching request details in authobject

                // now we need to tell spring security we have the authentication object this user is authenticated
                SecurityContextHolder.getContext().setAuthentication(authentication);
                //used to set the security context
            }
        }
        catch(Exception e)
        {
            logger.error("Cannot set the user authentication:{}",e);
        }
        // done with custom filter now give chance to spring security to perform inbuilt filterchain
        filterChain.doFilter(request,response);

        /// here what we have done is we took request,response object updated securitycontext and then again telling spring security to continue filterchain

    }
    public String parseJwt(HttpServletRequest request)
    {
        String jwt = jwtutils.getJwtFromCookies(request);
        return jwt;
    }

}
