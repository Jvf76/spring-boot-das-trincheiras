package academy.devdojo.user_service.domain;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@Builder
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@Entity
@ToString
public class User {
    @Column(nullable = false)
    private String firstName;
    @Column(nullable = false)
    private String lastName;
    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;
    @Column(nullable = false, unique = true)
    private String email;

    public User withFirstName(String firstName) {
        return this.firstName == firstName ? this : new User(firstName, this.lastName, this.id, this.email);
    }

    public User withLastName(String lastName) {
        return this.lastName == lastName ? this : new User(this.firstName, lastName, this.id, this.email);
    }

    public User withId(Long id) {
        return this.id == id ? this : new User(this.firstName, this.lastName, id, this.email);
    }

    public User withEmail(String email) {
        return this.email == email ? this : new User(this.firstName, this.lastName, this.id, email);
    }
}
