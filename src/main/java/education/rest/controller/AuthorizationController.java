package education.rest.controller;

import education.rest.repository.Authorities;
import education.rest.service.AuthorizationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import education.rest.domain.User;

import java.util.List;

@RestController
public class AuthorizationController {
    private final AuthorizationService service;

    @Autowired
    public AuthorizationController(AuthorizationService service) {

        this.service = service;
    }

    /**
     * Оставил с первого задания
     */
//    @GetMapping("/authorize")
//    public List<Authorities> getAuthorities(
//            @RequestParam("user") String user,
//            @RequestParam("password") String password) {
//
//        // Создаем нового пользователя с пустыми значениями
//        User userDto = new User(user, password, null);
//
//        return service.getAuthorities(userDto);
//    }
    @GetMapping("/authorize")
    public List<Authorities> getAuthorities(
            @RequestParam("username") String username,
            @RequestParam("password") String password) {
        return service.getAuthorities(username, password);
    }

}