package s55_1234.t_08.mohamed_ayman.controllers;

import org.springframework.web.bind.annotation.*;
import s55_1234.t_08.mohamed_ayman.models.User;
import s55_1234.t_08.mohamed_ayman.services.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping
    public List<User> getAllUsers(){
        return this.userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable String id){
        return this.userService.findUser(id);
    }

    @PostMapping
    public User createUser(@RequestBody User user){
        return this.userService.createUser(user);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable String id, @RequestBody User user){
        return this.userService.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable String id){
        this.userService.deleteUser(id);
    }

    @GetMapping("/search")
    public User findByUsername(@RequestParam String username){
        return this.userService.findUserByUsername(username);
    }


}
