package education.rest.repository;

import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;

@Repository
public class UserRepository {

    public List<Authorities> getUserAuthorities(String user, String password) {
        if (user.equals("admin") && password.equals("password")) {
            return List.of(Authorities.READ, Authorities.WRITE, Authorities.DELETE);
        }
        if (user.equals("user") && password.equals("password")) {
            return List.of(Authorities.READ);
        }

        return Collections.emptyList();
    }

}
