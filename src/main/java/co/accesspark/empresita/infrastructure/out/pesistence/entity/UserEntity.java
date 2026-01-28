package co.accesspark.empresita.infrastructure.out.pesistence.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nombre")
    private String name;
    @Column(name = "ciudad")
    private String city;
    @Column(name = "edad")
    private Integer age;
}
