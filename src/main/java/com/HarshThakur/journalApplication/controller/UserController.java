package com.HarshThakur.journalApplication.controller;

import com.HarshThakur.journalApplication.Repository.UserRepository;
import com.HarshThakur.journalApplication.entity.User;
import com.HarshThakur.journalApplication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
        @Autowired
        private UserService userService;

        @Autowired
        private UserRepository userRepository;



        @PutMapping
        public ResponseEntity<?> updateUser(@RequestBody User user){
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
             User userInDb =   userService.findbyusername(username);
             userInDb.setUsername(user.getUsername());
             userInDb.setPassword(user.getPassword());
             userService.saveNewUser(userInDb);


             return new ResponseEntity<>(HttpStatus.NO_CONTENT);

        }
        @DeleteMapping("/user")
        public ResponseEntity<?> deleteUser(){
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            userRepository.deleteByUsername(authentication.getName());
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }



}

