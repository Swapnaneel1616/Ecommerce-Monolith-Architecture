package com.app.ecom.controller;

import com.app.ecom.model.User;
import com.app.ecom.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {


    @Autowired
    private UserService userService;


    @GetMapping
    public ResponseEntity<?> getAllUsers(){
        return new ResponseEntity<>(userService.fetchAllUsers() ,HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> createUsers(@RequestBody User user){
        userService.addUser(user);
        return new ResponseEntity<>("User is created" , HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getUser(@PathVariable Long id){
        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(()-> ResponseEntity.notFound().build());
    }

    @PutMapping("{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id , @RequestBody User updateUser){
        boolean updated = userService.updateUser(id , updateUser);
        if(updated)
            return new ResponseEntity<>("USER UPDATED SUCCESFULLY " , HttpStatus.OK);
        return ResponseEntity.notFound().build();
    }

}
