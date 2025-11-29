package com.HarshThakur.journalApplication.controller;

import com.HarshThakur.journalApplication.entity.User;
import com.HarshThakur.journalApplication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static javafx.scene.input.KeyCode.H;

@RestController
@RequestMapping("/admin")
public class adminController {
    @Autowired
    private UserService userService;
    @GetMapping("/all-user")
    public ResponseEntity<?> getAllUser(){
        List<User> all = userService.getAll();
        if(all!=null && !all.isEmpty()) {
            return new ResponseEntity<>(all, HttpStatus.OK);

        }        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
