//package com.example.securitydemo.Controller;
//
//import com.example.securitydemo.Security.Jwt.JwtUtils;
//import com.example.securitydemo.Security.Jwt.request.LoginRequest;
//import com.example.securitydemo.Security.Jwt.LoginResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.AuthenticationException;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//import java.util.*;
//import java.util.stream.Collectors;
//
//@RestController
//public class GreetingsController {
//    @Autowired
//    private AuthenticationManager authenticationManager;
//    private JwtUtils jwtutils;
//    @PostMapping("/signin")
//    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest)
//    {
//
//
//        Authentication authentication;
//        // authentication object
//        try
//        {
//            // Authentication manager it is a spring security class that handle the process of Authenticating the user its an inbuilt class
//            //Usernamepasswordauthenticationtoken class it represents us
//
//            authentication = authenticationManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),loginRequest.getPassword()));
//            // authenticate method validate the credentials and if they are valid it populate things like authentication details,roles and we pass it authenticate object
//
//        }
//        catch(AuthenticationException exception)
//        {
//            Map<String,Object> map = new HashMap<>();
//            map.put("message","Bad Credentials");
//            map.put("status",false);
//            return new ResponseEntity<Object>(map, HttpStatus.NOT_FOUND);
//        }
//       //if authentication is successfull we need to store in security context
//        SecurityContextHolder.getContext().setAuthentication(authentication);
//        //generate token from username because we need to return a response. response consist of username,jwttoken,roles
//        UserDetails userdetails = (UserDetails)authentication.getPrincipal();
//        String jwtToken = jwtutils.generateTokenFromUsername(userdetails);
//        List<String> roles = userdetails.getAuthorities().stream().map(item->item.getAuthority()).collect(Collectors.toList());
//        LoginResponse response = new LoginResponse(userdetails.getUsername(),roles,jwtToken);
//        return ResponseEntity.ok(response);
//
//    }
//
//}
