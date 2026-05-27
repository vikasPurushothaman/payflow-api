package com.payflow.payflow_api.controller;


import com.payflow.payflow_api.DTO.CreateUserDto;
import com.payflow.payflow_api.entity.User;
import com.payflow.payflow_api.exception.UserExpection;
import com.payflow.payflow_api.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    private UsersService usersService;


    @PostMapping("/users")
    public User createUser(@RequestBody CreateUserDto request) throws UserExpection {
        System.out.println(request);
      return  usersService.createUser(request);
    }

    @GetMapping("/users")
    public List<User> fetchUsers() throws UserExpection{
        return usersService.fetchUsersService();
    }


    @GetMapping("/users/{id}")
    public User fetchUser(@PathVariable Long id) throws  UserExpection{

        return usersService.fetchUser(id);

    }


}
