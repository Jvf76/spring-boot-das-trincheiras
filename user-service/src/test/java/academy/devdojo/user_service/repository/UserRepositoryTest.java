package academy.devdojo.user_service.repository;

import academy.devdojo.user_service.commons.UserUtils;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@DataJpaTest
@Import(UserUtils.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Transactional(propagation = Propagation.NOT_SUPPORTED)
class UserRepositoryTest {

    @Autowired
    private UserRepository repository;
    @Autowired
    private UserUtils userUtils;

    @Test
    @DisplayName("save creates a user")
    @AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
    @Order(1)
    void save_CreatesUser_WhenSucessful() {
        var userToSave = userUtils.newUserToPersist();
        System.out.println(userToSave.getId());
        var userSaved = repository.save(userToSave);

        Assertions.assertThat(userSaved).hasNoNullFieldsOrProperties();
        Assertions.assertThat(userSaved.getId()).isEqualTo(1l);

    }

    @Test
    @DisplayName("findAll returns list with all users")
    @Order(2)
    void findAll_ReturnsAllUsers_WhenSuccessful() {
        var users = repository.findAll();

        Assertions.assertThat(users).isNotEmpty();
    }

}