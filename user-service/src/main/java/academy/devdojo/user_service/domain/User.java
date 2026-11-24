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
    @Column(nullable = false,unique = true)
    private String email;
}
