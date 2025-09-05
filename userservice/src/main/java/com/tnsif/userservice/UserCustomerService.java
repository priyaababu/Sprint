package com.tnsif.userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserCustomerService {

    @Autowired
    private UserCustomerRepository userRepository;

    // Create
    public UserCustomer createUser(UserCustomer user) {
        return userRepository.save(user);
    }

    // Get All
    public List<UserCustomer> getAllUsers() {
        return userRepository.findAll();
    }

    // Get By ID
    public UserCustomer getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // Update
    public UserCustomer updateUser(Long id, UserCustomer userDetails) {
        Optional<UserCustomer> optionalUser = userRepository.findById(id);
        if (optionalUser.isPresent()) {
            UserCustomer user = optionalUser.get();
            user.setName(userDetails.getName());
            user.setEmail(userDetails.getEmail());
            user.setPhone(userDetails.getPhone());
            user.setAddress(userDetails.getAddress());
            user.setUsername(userDetails.getUsername());
            user.setPassword(userDetails.getPassword());
            return userRepository.save(user);
        }
        return null;
    }

    // Delete
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
