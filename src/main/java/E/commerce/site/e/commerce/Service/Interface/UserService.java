package E.commerce.site.e.commerce.Service.Interface;

import E.commerce.site.e.commerce.dto.LoginRequest;
import E.commerce.site.e.commerce.dto.Response;
import E.commerce.site.e.commerce.dto.UserDto;
import E.commerce.site.e.commerce.entity.User;
import org.apache.http.auth.InvalidCredentialsException;

public interface UserService {


    Response registerUser(UserDto registrationRequest);

    Response loginUser(LoginRequest loginRequest) throws InvalidCredentialsException;

    Response getAllUsers();

    User getLoginUser();

    Response getUserInfoAndOrderHistroy();
}
