package s55_1234.t_08.mohamed_ayman.services;


import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import s55_1234.t_08.mohamed_ayman.models.User;
import s55_1234.t_08.mohamed_ayman.repositories.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public List<User> getAllUsers(){
        return this.userRepository.findAll();
    }
    public User createUser(User user){
        return this.userRepository.save(user);
    }
    public User updateUser(String id, User user){
        Optional<User> optionalUser = this.userRepository.update(id, user);
        if(optionalUser.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found!");
        }
        return optionalUser.get();
    }
    public void deleteUser(String id){
        boolean deleted = this.userRepository.deleteById(id);
        if (deleted){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found!");
        }
    }
    public User findUser(String id) {
        Optional<User> optionalUser = this.userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found!");
        }
        return optionalUser.get();
    }

    public User findUserByUsername(String username){
        Optional<User> optionalUser = this.userRepository.findByUsername(username);
        if(optionalUser.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found!");
        }
        return optionalUser.get();
    }


}
