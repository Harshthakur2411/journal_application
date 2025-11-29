package com.HarshThakur.journalApplication.controller;

import com.HarshThakur.journalApplication.entity.User;
import com.HarshThakur.journalApplication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class publicController {
    @Autowired
    private UserService userService;



    @GetMapping("/health")
    public String Health(){
        return "OK";
    }
    @PostMapping("/create-user")
    public void createUser(@RequestBody User user){
        userService.saveNewUser(user);
    }
}
