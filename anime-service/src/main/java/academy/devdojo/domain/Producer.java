package academy.devdojo.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@NoArgsConstructor
@ToString
@AllArgsConstructor
public class Producer {
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(nullable = false)
    private Long id;
    @JsonProperty("name")
    @Column(nullable = false, unique = true)
    private String name;
    @Column(nullable = false)
    private LocalDateTime createdAt;


    public Producer withId(Long id) {
        return this.id == id ? this : new Producer(id, this.name, this.createdAt);
    }

    public Producer withName(String name) {
        return this.name == name ? this : new Producer(this.id, name, this.createdAt);
    }

    public Producer withCreatedAt(LocalDateTime createdAt) {
        return this.createdAt == createdAt ? this : new Producer(this.id, this.name, createdAt);
    }
}