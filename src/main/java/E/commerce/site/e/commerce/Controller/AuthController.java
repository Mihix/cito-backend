package E.commerce.site.e.commerce.Controller;


import E.commerce.site.e.commerce.Service.Interface.UserService;
import E.commerce.site.e.commerce.dto.LoginRequest;
import E.commerce.site.e.commerce.dto.Response;
import E.commerce.site.e.commerce.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.apache.http.auth.InvalidCredentialsException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping ("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<Response> registerUser(@RequestBody UserDto registrationRequest){
        return ResponseEntity.ok(userService.registerUser(registrationRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<Response> loginUser(@RequestBody LoginRequest loginRequest) throws InvalidCredentialsException {
        return ResponseEntity.ok(userService.loginUser(loginRequest));
    }

}
