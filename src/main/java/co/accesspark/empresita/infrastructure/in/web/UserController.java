package co.accesspark.empresita.infrastructure.in.web;

import co.accesspark.empresita.application.UserUseCase;
import co.accesspark.empresita.domain.model.User;
import co.accesspark.empresita.domain.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("user")
@RequiredArgsConstructor
public class UserController {
    private final UserUseCase userUseCase;

    @PostMapping
    public ResponseEntity<User> save(@RequestBody UserDto userDto) {
        User user = new User();
        user.setName(userDto.getName());
        user.setCity(userDto.getCity());
        user.setAge(userDto.getAge());
        return ResponseEntity.ok(userUseCase.save(user));
    }
}
