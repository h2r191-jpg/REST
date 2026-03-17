package education.rest.service;

import education.rest.exception.InvalidCredentials;
import education.rest.exception.UnauthorizedUser;
import education.rest.repository.Authorities;
import education.rest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import education.rest.domain.User;
import java.util.List;

@Service
public class AuthorizationService {
    private final UserRepository userRepository;

    @Autowired
    public AuthorizationService(UserRepository userRepository) {

        this.userRepository = userRepository;
    }

    public List<Authorities> getAuthorities(User user) {
        if (isEmpty(user.getUsername()) || isEmpty(user.getPassword())) {
            throw new InvalidCredentials("User name or password is empty");
        }

        List<Authorities> userAuthorities = userRepository.getUserAuthorities(user.getUsername(), user.getPassword());
        if (isEmpty(userAuthorities)) {
            throw new UnauthorizedUser("Unknown user " + user.getUsername());
        }
        return userAuthorities;
    }

    private boolean isEmpty(String str) {

        return str == null || str.isEmpty();
    }

    private boolean isEmpty(List<?> list) {

        return list == null || list.isEmpty();
    }

    public List<Authorities> getAuthorities(String user, String password) {
        User userDto = new User(user, password, null);
        return getAuthorities(userDto);
    }
}

