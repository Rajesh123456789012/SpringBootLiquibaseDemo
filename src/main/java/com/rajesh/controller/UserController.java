package com.rajesh.controller;

import com.rajesh.model.User;
import com.rajesh.service.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@AllArgsConstructor(onConstructor = @__(@Autowired))
@RequestMapping(path = "/user")
@Slf4j
public class UserController {

    private UserService userService;

    @PostMapping("/save")
    public String saveEmployeeDetails(@RequestBody User user) {


        return userService.saveEmployeeDetails(user);
    }

    @GetMapping("/allUsers")
    public List<User> getAllEmps(){
        log.info("STart: get all employees");
        return userService.getAllUsers();
    }
}
