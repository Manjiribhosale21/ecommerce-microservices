package com.E_commerce_System.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.E_commerce_System.Entity.User;
import com.E_commerce_System.Repository.UserRepository;
import com.E_commerce_System.util.JwtUtil;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // ✅ Register User
//    public String register(User user) {
//        userRepository.save(user);
//        return "User Registered ✅";
//    }
    @Autowired
    private BCryptPasswordEncoder encoder;
    
//below we apply BCrypt 
//    public String register(User user) {
//
//        user.setPassword(encoder.encode(user.getPassword()));  // ✅ encrypt
//
//        userRepository.save(user);
//
//        return "User Registered ✅";
//    }
    
    //here we add different authetincation according to role
    public String register(User user) {

        user.setPassword(encoder.encode(user.getPassword()));

        // ✅ if role not provided → default USER
        if (user.getRole() == null) {
            user.setRole("USER");
        }

        userRepository.save(user);

        return "User Registered ✅";
    }


    // ✅ Login
//    public String login(String username, String password) {
//
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        if (!user.getPassword().equals(password)) {
//            throw new RuntimeException("Invalid password");
//        }
//
//        return "Login successful ✅";
//    }
    @Autowired
    private JwtUtil jwtUtil;
   
//this is login without adding role and using BCrypt
//    public String login(String username, String password) {
//
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        if (!encoder.matches(password, user.getPassword())) {
//            throw new RuntimeException("Invalid password ❌");
//        }
//
//        return jwtUtil.generateToken(username);
//    }
    
    public String login(String username, String password) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(user.getUsername(), user.getRole()); // ✅
    }
}
