package academy.devdojo.user_service.service;

import academy.devdojo.exception.EmailAlreadyExistsException;
import academy.devdojo.exception.NotFoundExcpetion;
import academy.devdojo.user_service.domain.User;
import academy.devdojo.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;

    public List<User> findAll(String firstName){
        return firstName == null ? repository.findAll() : repository.findByFirstNameIgnoreCase(firstName);
    }

    public User findByIdOrThrowNotFound(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new NotFoundExcpetion("USER NOT FOUND"));
    }

    public User saved(User user){
        assertEmailDoesNotExist(user.getEmail());
        return repository.save(user);
    }

    public void delete(Long id){
        var user = findByIdOrThrowNotFound(id);
        repository.delete(user);
    }

    public void update(User userToUpdate){
        assertAnimeExists(userToUpdate.getId());
        assertEmailDoesNotExist(userToUpdate.getEmail(),userToUpdate.getId());
        repository.save(userToUpdate);
    }

    public void assertAnimeExists(Long id){
        findByIdOrThrowNotFound(id);
    }

    public void assertEmailDoesNotExist(String email){
        repository.findByEmail(email).ifPresent(this::throwEmailExistsException);}

    public void assertEmailDoesNotExist(String email, Long id){
        repository.findByEmailAndIdNot(email,id).ifPresent(this::throwEmailExistsException);
    }

    private  void throwEmailExistsException(User user) {
        throw new EmailAlreadyExistsException("E-mail %s already exists".formatted(user.getEmail()));
    }
}
