package E.commerce.site.e.commerce.Service.Implementation;

import E.commerce.site.e.commerce.Security.JwtUtils;
import E.commerce.site.e.commerce.Service.Interface.UserService;
import E.commerce.site.e.commerce.dto.LoginRequest;
import E.commerce.site.e.commerce.dto.Response;
import E.commerce.site.e.commerce.dto.UserDto;
import E.commerce.site.e.commerce.entity.User;
import E.commerce.site.e.commerce.enums.UserRole;
import E.commerce.site.e.commerce.exception.NotFoundException;
import E.commerce.site.e.commerce.mapper.EntityDtoMapper;
import E.commerce.site.e.commerce.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.auth.InvalidCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;

    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    private final EntityDtoMapper entityDtoMapper;

    @Override
    public Response registerUser(UserDto registrationRequest) {
        UserRole role = UserRole.USER;

        if (registrationRequest.getRole() != null && registrationRequest.getRole().equalsIgnoreCase("admin")) {
            role = UserRole.ADMIN;
        }

        User user = User.builder()
                .name(registrationRequest.getName())
                .email(registrationRequest.getEmail())
                .password(passwordEncoder.encode(registrationRequest.getPassword()))
                .phoneNumber(registrationRequest.getPhoneNumber())
                .role(role)
                .build();

        User savedUser = userRepo.save(user);
        System.out.println(savedUser);
        UserDto userDto = entityDtoMapper.mapUserDtoBasic(savedUser);

        return Response.builder()
                .status(200)
                .user(userDto)
                .message("User Successfully added")
                .build();
    }




    @Override
    public Response loginUser(LoginRequest loginRequest) throws InvalidCredentialsException {
        User user = userRepo.findByEmail(loginRequest.getEmail()).orElseThrow(()-> new NotFoundException("Email not found"));
        if(!passwordEncoder.matches(loginRequest.getPassword(),user.getPassword())){
            throw new InvalidCredentialsException("Password does not match");
        }
        String token = jwtUtils.generateToken(user);
        return Response.builder()
                .status(200)
                .message("User Successfully Logged In")
                .token(token)
                .expirationTime("6 Month")
                .role(user.getRole().name())
                .build();
    }

    @Override
    public Response getAllUsers() {

        List<User> users = userRepo.findAll();
        List<UserDto> userDtos = users.stream()
                .map(entityDtoMapper:: mapUserDtoBasic)
                .toList();

        return Response.builder()
                .status(200)
                .userList(userDtos)
                .build();
    }

    @Override
    public User getLoginUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        log.info("User Email is " + email);
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found"));

    }

    @Override
    public Response getUserInfoAndOrderHistroy() {
        User user = getLoginUser();
        UserDto userDto = entityDtoMapper.mapUserToDtoPlusAddressAndOrderHistroy(user);

        return Response.builder()
                .status(200)
                .user(userDto)
                .build();


    }
}
