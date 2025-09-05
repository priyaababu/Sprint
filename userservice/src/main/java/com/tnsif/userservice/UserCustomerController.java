package com.tnsif.userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usercustomers")
public class UserCustomerController {

    @Autowired
    
    private UserCustomerService userService;

    @PostMapping
    public UserCustomer createUser(@RequestBody UserCustomer user) {
        return userService.createUser(user);
    }

    @GetMapping
    public List<UserCustomer> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserCustomer getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public UserCustomer updateUser(@PathVariable Long id, @RequestBody UserCustomer user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully!";
    }
}
