package E.commerce.site.e.commerce.Service.Implementation;


import E.commerce.site.e.commerce.Service.Interface.AddressService;
import E.commerce.site.e.commerce.Service.Interface.UserService;
import E.commerce.site.e.commerce.dto.AddressDto;
import E.commerce.site.e.commerce.dto.Response;
import E.commerce.site.e.commerce.entity.Address;
import E.commerce.site.e.commerce.entity.User;
import E.commerce.site.e.commerce.repository.AddressRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepo addressRepo;
    private final UserService userService;


    @Override
    public Response saveAndUpdateAddress(AddressDto addressDto) {
        User user = userService.getLoginUser();
        Address address = user.getAddress();

        if(address == null){
            address = new Address();
            address.setUser(user);

        }
        if (addressDto.getStreet() != null) address.setStreet(addressDto.getStreet());
        if (addressDto.getCity() != null) address.setCity(addressDto.getCity());
        if (addressDto.getState() != null) address.setState(addressDto.getState());
        if (addressDto.getZipCode() != null) address.setZipcode(addressDto.getZipCode());
        if (addressDto.getCountry() != null) address.setCountry(addressDto.getCountry());


        addressRepo.save(address);


        String message = (user.getAddress() == null ) ? "Address succesfully created" : "Address Updated";

        return Response.builder()
                .status(200)
                .message(message)
                .build();
    }
}
