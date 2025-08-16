package com.JWT.learning.enteties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data //It will  give the builder
@NoArgsConstructor
@AllArgsConstructor
@Table
public class UserRole {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO;
    @Column(name="role_id")
    private long roleId;

    private String name;

}
