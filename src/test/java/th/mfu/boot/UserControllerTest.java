package th.mfu.boot;

import th.mfu.boot.UserController;

import org.apache.catalina.connector.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Collection;


import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class UserControllerTest {

    private UserController controller = new UserController();

    @Test
    public void testRegisterUser() {
        // Arrange
        User request = new User();
        request.setUsername("john");
        request.setEmail("john@example.com");

        // Act
        ResponseEntity<String> response = controller.registerUser(request);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("User registered successfully", response.getBody());

        

    }

    @Test
    public void testListUsers() {
        // Arrange

        User user1 = new User();
        user1.setUsername("john");
        user1.setEmail("john@example.com");

        User user2 = new User();
        user2.setUsername("jane");
        user2.setEmail("jane@example.com");

        // Act
        controller.registerUser(user2);
        controller.registerUser(user1);

        ResponseEntity<Collection<User>> response = controller.list();

        // Assert

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
    }
   
}