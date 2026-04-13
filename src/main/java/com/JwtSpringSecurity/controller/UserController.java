package com.JwtSpringSecurity.controller;

import com.JwtSpringSecurity.entity.AuthRequest;
import com.JwtSpringSecurity.entity.UserEntity;
import com.JwtSpringSecurity.jwt.JwtService;
import com.JwtSpringSecurity.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserEntity user){
        try{
            userService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("User Register Successfully");
        } catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("User Register Failed: "+e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserEntity user){
        try{
            Authentication auth = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            user.getUsername(),
                            user.getPassword()
                    )
            );
            return ResponseEntity.status(HttpStatus.OK)
                    .body("Welcome "+auth.getName());
        } catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Login Failed: "+e.getMessage());
        }
    }

    @PostMapping("/generateToken")
    public String generateToken(@RequestBody AuthRequest authRequest){
        try{
            Authentication authenticate = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getUsername(),
                            authRequest.getPassword()
                    )
            );
            if(authenticate.isAuthenticated()){
                String role = authenticate
                        .getAuthorities()
                        .iterator()
                        .next()
                        .getAuthority()
                        //we should always use prefix ROLE_ . This should be use when we want to inform spring security about the role. But don't add when passing in JWT
                        .replace("ROLE_", "");
                return jwtService.buildToken(authRequest.getUsername(), role);
            }
            return "Invalid Credentials";
        } catch(Exception e){
            e.printStackTrace();
            return "Generate Token Failed: "+e.getMessage();
        }
    }
}
