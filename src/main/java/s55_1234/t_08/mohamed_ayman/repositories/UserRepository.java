package s55_1234.t_08.mohamed_ayman.repositories;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;
import s55_1234.t_08.mohamed_ayman.models.User;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Repository
public class UserRepository {
    private List<User> users;
    private java.io.File jsonFile;




    public UserRepository() {
        InputStream inputStream = getClass().getResourceAsStream("/users.json");
        if (inputStream == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Unable to read users.json");
        }
        try {
            this.jsonFile = new java.io.File(getClass().getResource("/users.json").toURI());
        } catch (Exception e) {
            this.jsonFile = new java.io.File("/data/users.json");
        }
        ObjectMapper objectMapper = new ObjectMapper();
        this.users = objectMapper.readValue(inputStream, new TypeReference<List<User>>() {});
    }

    public List<User> findAll(){
        return this.users;
    }
    public Optional<User> findById(String id){
        for(User u : this.users){
            if (u.getId().equals(id)){
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }

    public Optional<User> findByUsername(String username){
        for(User u : this.users){
            if (u.getUsername().equalsIgnoreCase(username)){
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }

    public User save(User user){
        user.setId(UUID.randomUUID().toString());
        this.users.add(user);
        new ObjectMapper().writeValue(jsonFile, users);
        return user;
    }

    public Optional<User> update(String id, User updated) {
        Optional<User> existingUserOptional = findById(id);

        if (existingUserOptional.isEmpty()) {
            return Optional.empty();
        }

        User existingUser = existingUserOptional.get();

        existingUser.setUsername(updated.getUsername());
        existingUser.setEmail(updated.getEmail());
        existingUser.setCreatedAt(updated.getCreatedAt());
        new ObjectMapper().writeValue(jsonFile, users);
        return Optional.of(existingUser);
    }

    public boolean deleteById(String id){

        boolean removed = this.users.removeIf(user -> user.getId().equals(id));

        if (removed){
            new ObjectMapper().writeValue(jsonFile, users);
        }
        return removed;

    }




}
