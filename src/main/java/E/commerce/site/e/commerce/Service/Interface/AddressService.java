package E.commerce.site.e.commerce.Service.Interface;

import E.commerce.site.e.commerce.dto.AddressDto;
import E.commerce.site.e.commerce.dto.Response;

public interface AddressService {


    Response saveAndUpdateAddress(AddressDto addressDto);
}
