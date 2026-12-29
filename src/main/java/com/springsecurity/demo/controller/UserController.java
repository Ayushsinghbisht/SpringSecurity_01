package com.springsecurity.demo.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {


    @GetMapping("/get")
    public ResponseEntity<String> getUser()
    {
        return ResponseEntity.ok().header("good to know").body("done");
    }

//    @PostMapping("/api/user/register")
//    public ResponseEntity<UserDTO>register(UserDTO)
//    {
//
//    }
}
