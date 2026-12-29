package academy.devdojo.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@Builder
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@NoArgsConstructor
@ToString
public class Anime {
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(nullable = false)
    private Long id;
    @JsonProperty("name")
    @Column(nullable = false, unique = true)
    private String name;


    public Anime withId(Long id) {
        return this.id == id ? this : new Anime(id, this.name);
    }

    public Anime withName(String name) {
        return this.name == name ? this : new Anime(this.id, name);
    }
}
