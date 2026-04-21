//package com.cg.controller;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.ResponseStatus;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.cg.security.AuthRequest;
//import com.cg.security.JwtService;
//import com.cg.dto.ErrorMessageDto;
//import com.cg.dto.LoginResponseDto;
//
//@CrossOrigin(origins = "http://localhost:4200")
//@RestController
//public class LoginController {
//
//	@Autowired
//	private AuthenticationManager authManager;
//	
//	@Autowired
//	private JwtService jwtService;
//	
//	@PostMapping("/generateToken")
//    public LoginResponseDto authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
//    	
//        Authentication authentication = authManager.authenticate(
//            new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
//        );
//        if (authentication.isAuthenticated()) {
//        	 List<String> roles = authentication.getAuthorities()
//                     .stream()
//                     //.map(e->e.getAuthority())
//                     .map(GrantedAuthority::getAuthority)
//                     .toList();
//        	 String token=jwtService.generateToken(authRequest.getUsername(), roles);
//        	 LoginResponseDto dto=new LoginResponseDto();
//        	 dto.setToken(token);
//        	 dto.setMsg("Authenticated");
//        	 dto.setTimestamp(LocalDateTime.now().toString());
//        	 dto.setUsername(authRequest.getUsername());
//        	 return dto;
//        } else {
//            throw new UsernameNotFoundException("Invalid user request!");
//        }
//    }
//	
//	@ExceptionHandler
//	@ResponseStatus(value=HttpStatus.FORBIDDEN)
//	public ErrorMessageDto handleUsernameNotFound(UsernameNotFoundException ex) {
//		ErrorMessageDto dto=new ErrorMessageDto();
//		dto.setErrMsg(ex.getMessage());
//		dto.setStatus(HttpStatus.FORBIDDEN.toString());
//		dto.setTimeStamp(LocalDateTime.now());
//		return dto;
//	}
//}



package com.cg.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import com.cg.security.AuthRequest;
import com.cg.security.JwtService;
import com.cg.dto.ErrorMessageDto;
import com.cg.dto.LoginResponseDto;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class LoginController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/generateToken")
    public LoginResponseDto authenticateAndGetToken(@RequestBody AuthRequest authRequest) {

        Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.getUsername(),
                        authRequest.getPassword()
                )
        );

        if (authentication.isAuthenticated()) {

            List<String> roles = authentication.getAuthorities()
                    .stream()
                    .map(GrantedAuthority::getAuthority)
                    .toList();

            String token = jwtService.generateToken(authRequest.getUsername(), roles);

            LoginResponseDto dto = new LoginResponseDto();
            dto.setToken(token);
            dto.setMsg("Authenticated");
            dto.setTimestamp(LocalDateTime.now().toString());
            dto.setUsername(authRequest.getUsername());

            return dto;
        } else {
            throw new UsernameNotFoundException("Invalid user request!");
        }
    }

    @ExceptionHandler
    @ResponseStatus(value = HttpStatus.FORBIDDEN)
    public ErrorMessageDto handleUsernameNotFound(UsernameNotFoundException ex) {
        ErrorMessageDto dto = new ErrorMessageDto();
        dto.setErrMsg(ex.getMessage());
        dto.setStatus(HttpStatus.FORBIDDEN.toString());
        dto.setTimeStamp(LocalDateTime.now());
        return dto;
    }
}