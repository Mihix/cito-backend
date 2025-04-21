package E.commerce.site.e.commerce.mapper;


import E.commerce.site.e.commerce.dto.*;
import E.commerce.site.e.commerce.entity.*;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class EntityDtoMapper {

    //user Entity to user DTO


    public UserDto mapUserDtoBasic(User user){
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setPhoneNumber(user.getPhoneNumber());
        userDto.setEmail(user.getEmail());
        userDto.setRole(user.getRole().name());
        userDto.setName(user.getName());
        return userDto;
    }

    //Address Entity to adrressDTO

    public AddressDto mapAddressToDtoBasic(Address address){
        AddressDto addressDto = new AddressDto();
        addressDto.setId(address.getId());
        addressDto.setCity(address.getCity());
        addressDto.setStreet(address.getStreet());
        addressDto.setState(address.getState());
        addressDto.setCountry(address.getCountry());
        addressDto.setZipCode(address.getZipcode());
        return addressDto;
    }

    public CategoryDto mapCategoryItemToDtoBasic(Category category){
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(category.getId());
        categoryDto.setName(category.getName());
        return categoryDto;

    }
    //OrderItem to DTO basis

    public OrderItemDto mapOrderItemToBasic(Orderitem orderitem){
        OrderItemDto orderItemDto = new OrderItemDto();
        orderItemDto.setId(orderitem.getId());
        orderItemDto.setQuantity(orderitem.getQuantity());
        orderItemDto.setPrice(orderitem.getPrice());
        orderItemDto.setStatus(orderitem.getStatus().name());
        orderItemDto.setCreatedAt(orderitem.getCretedAt());
        return orderItemDto;
    }
    //Product to DTO Basic
    public ProductDto mapProductToDtoBasic(Product product){
        ProductDto productDto = new ProductDto();
        productDto.setId(product.getId());
        productDto.setName(product.getName());
        productDto.setDescription(product.getDescription());
        productDto.setPrice(product.getPrice());
        productDto.setImageUrl(product.getImageUrl());
        return productDto;
    }

    public UserDto mapUserToDtoPlusAddress(User user){
        System.out.println("mapUserToDtoPlusAddress is called");
        UserDto userDto = mapUserDtoBasic(user);

        if(user.getAddress() != null){
            AddressDto addressDto = mapAddressToDtoBasic(user.getAddress());
            userDto.setAddress(addressDto);
        }
        return userDto;
    }

    //orderItem to DTO plus product


    public OrderItemDto mapOrderItemToPlusProduct(Orderitem orderitem){
        OrderItemDto orderItemDto = mapOrderItemToBasic(orderitem);

        if(orderitem.getProduct() != null){
            ProductDto productDto = mapProductToDtoBasic(orderitem.getProduct());
            orderItemDto.setProduct(productDto);
        }
        return orderItemDto;
    }



    //OrderItem to DTO plus product and User
    public OrderItemDto mapOrderItemtoToDtoPlusProductAndUser(Orderitem orderitem){
        OrderItemDto orderItemDto = mapOrderItemToPlusProduct(orderitem);


        if(orderitem.getUser() != null){
            UserDto userDto = mapUserToDtoPlusAddress(orderitem.getUser());
            orderItemDto.setUser(userDto);
        }
        return orderItemDto;
    }

    //User to DTO with address and Order item Hostroy

    public UserDto mapUserToDtoPlusAddressAndOrderHistroy(User user){
        UserDto userDto = mapUserToDtoPlusAddress(user);

        if (user.getOrderitemList() != null && !user.getOrderitemList().isEmpty()) {
            userDto.setOrderItemList(user.getOrderitemList()
                    .stream()
                    .map(this::mapOrderItemToPlusProduct)
                    .collect(Collectors.toList()));
        }
        return userDto;
    }
}
//map the users to the product List