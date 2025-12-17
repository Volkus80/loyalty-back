package ru.volkus.loyalty.userController;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

/**
 * @author Vladimir Kazakov
 */
@Data
@Entity(name = "users")
public class User {
    @Id
    @GeneratedValue
    private long id;
    private String name;
    private String displayName;
    private String phoneNumber;
    private String password;
}
