package th.mfu.boot;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    public static Map<String, User> users = new HashMap<String, User>();

    @PostMapping("/users")
    public ResponseEntity<String> registerUser(@RequestBody User user) {

      //TODO: remove below and complete this service to add new user to hashmap and return 201 Created 
      return ResponseEntity.notFound().build();
    }

    @GetMapping("/users")
    public ResponseEntity<Collection<User>> list() {
        
        //TODO: remove below and complete this service to return 200 OK with list of users in hashmap
        return ResponseEntity.notFound().build();
    }
}

