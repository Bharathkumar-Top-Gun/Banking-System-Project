package com.TopGun.user_service.Service;

import com.TopGun.user_service.Entity.User;
import com.TopGun.user_service.Repository.UserRepository;
import com.netflix.discovery.converters.Auto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    public User saveUser(User user){
        return userRepository.save(user);
    }
    
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
    
    public Optional<User> getUserById(Long id){
        return userRepository.findById(id);
    }
    
    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }
    
}
