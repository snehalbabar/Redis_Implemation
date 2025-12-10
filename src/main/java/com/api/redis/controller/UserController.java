package com.api.redis.controller;

import com.api.redis.dto.UserDto;
import com.api.redis.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserDto userDto;

    //create user
    @PostMapping
    public User createUser(@RequestBody User user){
        user.setUserId(UUID.randomUUID().toString());
        return userDto.save(user);

    }

    //get single user
    @GetMapping("/{userId}")
    public User getUser(@PathVariable String userId){
        return userDto.get(userId);
    }

    //find all user
    @GetMapping
    public List<User> getAllUser(){

        Map<Object, Object> allUsers = userDto.FinalAll();
        return allUsers.values().stream().map(value -> (User) value).collect(Collectors.toList());
        // return userDto.FinalAll();
    }

    //delete user
    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable String userId){

        userDto.delete(userId);
    }

    @PutMapping("/{userId}")
    public User UpdateUser(@PathVariable String userId, @RequestBody User user){

        user.setUserId(userId);

        User exsitingUser = userDto.get(userId);
        if(exsitingUser == null){
            throw new RuntimeException("user is not found with id" + userId);
        }

        exsitingUser.setName(user.getName());
        exsitingUser.setPhone(user.getPhone());
        exsitingUser.setEmail(user.getEmail());
        return userDto.update(exsitingUser);
    }

}
