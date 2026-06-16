package com.example.securitydemo.Security.Jwt;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.util.HashMap;
import java.util.*;
@Component
public class AuthEntryPointJwt implements AuthenticationEntryPoint {
    // This class going to return custom response
    // here we modify the response that user gets when his request is not authenticated we use this class using AuthenticationEntryPoint interface

    // if someone tries to access a protected api or route without logging in instead of showing blank page which is not user freindly this class returns clear json page error response contains details about what error has  happen
    // we are doing this with help of AuthenticationEntryPoint interface here we can access to commence method
    private static final Logger logger = LoggerFactory.getLogger("AuthEntryPoint.class");
    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException, ServletException 
    {

        logger.error("Unauthorized error:{}", authException.getMessage());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        final Map<String, Object> body = new HashMap<>();
        body.put("Status", HttpServletResponse.SC_UNAUTHORIZED);
        body.put("error", "Unauthorized");
        body.put("Message", authException.getMessage());
        body.put("path", request.getServletPath());

        final ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(response.getOutputStream(), body);

    }

}
