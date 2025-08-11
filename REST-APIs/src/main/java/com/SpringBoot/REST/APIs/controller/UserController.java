package com.SpringBoot.REST.APIs.controller;


import com.SpringBoot.REST.APIs.entity.User;
import com.SpringBoot.REST.APIs.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/users")
public class UserController {

    private UserService userService;


    //Build create user RestApi
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
       User savedUser = userService.createUser(user);
       return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    //Build GetUserById REST api
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id)
    {
        User userId = userService.getById(id);
        return new ResponseEntity<>(userId,HttpStatus.OK);
    }

    //Build the Rest API to GetAllThe Users

    @GetMapping()
    public ResponseEntity<List<User>> getAllUser()
    {
        List<User> list = userService.getAllUsers();
        return new ResponseEntity<>(list,HttpStatus.OK);
    }
    //Build REST API to Update the user
    @PutMapping("{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,@RequestBody User user)
    {
        user.setId(id);
        User updatedUser = userService.updateUser(user);
        return new ResponseEntity<>(updatedUser,HttpStatus.OK);
    }

    //Build REST API to delete user
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id)
    {
        userService.deleteUser(id);
        return new ResponseEntity<>("User deleted successfully!",HttpStatus.OK);
    }
}
