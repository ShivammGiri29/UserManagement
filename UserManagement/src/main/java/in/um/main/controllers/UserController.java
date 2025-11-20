package in.um.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import in.um.main.dto.UserCreateUpdateDto;
import in.um.main.dto.UserResponseDto;
import in.um.main.services.UserService;

@RestController
public class UserController {

    private UserService userservice;

    @Autowired
    public UserController(UserService userservice) {
        this.userservice = userservice;
    }

    // ADD USER
    @PostMapping("/")
    public UserResponseDto AddUser(@RequestBody UserCreateUpdateDto dto) {
        return userservice.addUser(dto);
    }

    // GET ALL USERS
    @GetMapping("/")
    public List<UserResponseDto> getAllUser() {
        return userservice.getAllUser();
    }

    // GET USER BY ID
    @GetMapping("/{id}")
    public UserResponseDto getUserById(@PathVariable("id") int id) {
        return userservice.getUserById(id);
    }

    // UPDATE USER
    @PutMapping("/{id}")
    public UserResponseDto updateUser(
            @PathVariable("id") int id,
            @RequestBody UserCreateUpdateDto dto) {

        return userservice.updateUserById(id, dto);
    }

    // DELETE USER
    @DeleteMapping("/{id}")
    public UserResponseDto deleteUser(@PathVariable("id") int id) {
        return userservice.deleteUserById(id);
    }
}
