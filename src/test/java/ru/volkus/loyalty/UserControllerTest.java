package ru.volkus.loyalty;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import ru.volkus.loyalty.userController.User;
import ru.volkus.loyalty.userController.UserRepository;

//import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author Vladimir Kazakov
 */
@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class UserControllerTest {
    private final String API_V_1_USERS = "/api/v1/users";

    @Autowired
    TestRestTemplate testRestTemplate;

    @Autowired
    UserRepository userRepository;

    @BeforeEach
    void clean() {
        userRepository.deleteAll();
    }

    @Test
    public void postUser_whenUserIsValid_receiveOK() {
        User user = createValidUser();
        ResponseEntity<Object> objectResponseEntity = testRestTemplate.postForEntity(API_V_1_USERS, user, Object.class);
        assertEquals(objectResponseEntity.getStatusCode(), HttpStatus.OK);
    }

    @Test
    public void postUser_whenUserIsValid_userSavedToDB() {
        User user = createValidUser();
        testRestTemplate.postForEntity(API_V_1_USERS, user, Object.class);
        assertEquals(userRepository.count(), 1l);
    }

    @Test
    public void postUser_whenUserIsValid_receiveSavedUser() {
        User user = createValidUser();
        ResponseEntity<User> objectResponseEntity = testRestTemplate.postForEntity(API_V_1_USERS, user, User.class);
        User savedUser = objectResponseEntity.getBody();
        System.out.println(savedUser);
        assertNotEquals(objectResponseEntity.getBody().getId(), user.getId());
    }

    private User createValidUser() {
        User user = new User();
        user.setName("test");
        user.setDisplayName("test");
        user.setPhoneNumber("+79112345678");
        user.setPassword("userPass44");
        return user;
    }

}
