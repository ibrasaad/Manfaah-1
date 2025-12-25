package com.example.manfaaah.Controller;
import com.example.manfaaah.DtoIn.UserDtoIn;
import com.example.manfaaah.DtoOut.UserDtoOut;
import com.example.manfaaah.Model.User;
import com.example.manfaaah.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<List<UserDtoOut>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser( @RequestBody @Valid UserDtoIn userDtoIn) {
        userService.addUser(userDtoIn);
        return ResponseEntity.ok("User added");
    }

    @PutMapping("/update/{userId}")
    public ResponseEntity<?> updateUser(@PathVariable Integer userId, @RequestBody @Valid UserDtoIn userDtoIn) {
        userService.updateUser(userId, userDtoIn);
        return ResponseEntity.ok("User updated");
    }

    @DeleteMapping("/delete/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer userId) {
        userService.deleteUser(userId);
        return ResponseEntity.ok("User deleted");
    }
}
