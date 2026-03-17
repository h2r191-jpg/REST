package education.rest.domain;

import education.rest.repository.Authorities;
import jakarta.validation.constraints.*;

import java.util.List;
import java.util.Objects;

public class User {
    // Проверка длины имени пользователя
    @NotBlank
    @Size(min = 4, max = 10)
    private String username;

    // Проверка длины пароля
    @Min(8)
    @Max(20)
    private String password;

    // Проверка списка прав
    private List<Authorities> authorities;

    public User() {
    }

    public User(String username, String password, List<Authorities> authorities) {
        this.username = username;
        this.password = password;
        this.authorities = authorities;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Authorities> getAuthorities() {
        return authorities;
    }

    public void setAuthorities(List<Authorities> authorities) {
        this.authorities = authorities;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(username, user.username) && Objects.equals
                (password, user.password) && Objects.equals(authorities, user.authorities);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, password, authorities);
    }
}
