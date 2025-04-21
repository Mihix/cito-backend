package E.commerce.site.e.commerce.Service.Implementation;


import E.commerce.site.e.commerce.Service.Interface.UserService;
import E.commerce.site.e.commerce.Specifications.OrderitemSpecifications;
import E.commerce.site.e.commerce.dto.OrderItemDto;
import E.commerce.site.e.commerce.dto.OrderRequest;
import E.commerce.site.e.commerce.dto.Response;
import E.commerce.site.e.commerce.entity.Order;
import E.commerce.site.e.commerce.entity.Orderitem;
import E.commerce.site.e.commerce.entity.Product;
import E.commerce.site.e.commerce.entity.User;
import E.commerce.site.e.commerce.enums.Orderstatus;
import E.commerce.site.e.commerce.exception.NotFoundException;
import E.commerce.site.e.commerce.mapper.EntityDtoMapper;
import E.commerce.site.e.commerce.repository.OrderItemRepo;
import E.commerce.site.e.commerce.repository.OrderItemService;
import E.commerce.site.e.commerce.repository.OrderRepo;
import E.commerce.site.e.commerce.repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OderItemServiceImpl implements OrderItemService {

    private final OrderRepo orderRepo;
    private final OrderItemRepo orderItemRepo;
    private final ProductRepo productRepo;
    private final UserService userService;
    private final EntityDtoMapper entityDtoMapper;


    @Override
    public Response placeOrder(OrderRequest orderRequest) {
        User user = userService.getLoginUser();
        //map oder request items to oder items

        List<Orderitem> orderitems = orderRequest.getItems().stream().map(orderItemRequest -> {
            Product product = productRepo.findById(orderItemRequest.getProductId())
                    .orElseThrow(()-> new NotFoundException("Product Not Found"));
            Orderitem orderitem = new Orderitem();
            orderitem.setProduct(product);
            orderitem.setQuantity(orderItemRequest.getQuantity());
            orderitem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(orderItemRequest.getQuantity()))); //set the prices
            //according to the quantity
            orderitem.setStatus(Orderstatus.PENDING);
            orderitem.setUser(user);
            return orderitem;
        }).collect(Collectors.toList());

        //calculate the total price

        BigDecimal totalPrice = orderRequest.getTotalPrice() != null && orderRequest.getTotalPrice().compareTo(BigDecimal.ZERO) > 0
                ? orderRequest.getTotalPrice()
                :orderitems.stream().map(Orderitem :: getPrice).reduce(BigDecimal.ZERO,BigDecimal::add);

        //create Order entity
        Order order = new Order();
        order.setOrderitemList(orderitems);
        order.setTotalPrice(totalPrice);


        //set the order refernce each orderitem
            orderitems.forEach(orderitem -> orderitem.setOrder(order));

            orderRepo.save(order);

            return Response.builder()
                    .status(200)
                    .message("Order was successfully completed")
                    .build();

    }

    @Override
    public Response updateOrderItemStatus(Long orderItemId, String status) {
        Orderitem orderitem = orderItemRepo.findById(orderItemId).orElseThrow(() -> new NotFoundException("Order Item Not found"));

        orderitem.setStatus(Orderstatus.valueOf(status.toUpperCase()));
       orderItemRepo.save(orderitem);
        return Response.builder()
                .status(200)
                .message("Order status updated succesfully")
                .build();
    }

    @Override
    public Response filterOrderItems(Orderstatus status, LocalDateTime startDate, LocalDateTime endDate, Long itemId, Pageable pageable) {
        Specification<Orderitem> spec = Specification.where(OrderitemSpecifications.hasStatus(status))
                .and(OrderitemSpecifications.createdBetween(startDate,endDate))
                .and(OrderitemSpecifications.hasitemId(itemId));

        Page<Orderitem> orderitemPage = orderItemRepo.findAll(spec,pageable);
        if(orderitemPage.isEmpty()){
            throw new NotFoundException("No Order Found");
        }
        List<OrderItemDto> orderItemDtos = orderitemPage.getContent().stream()
                .map(entityDtoMapper :: mapOrderItemtoToDtoPlusProductAndUser)
                .collect(Collectors.toList());

        return Response.builder()
                .status(200)
                .orderItemList(orderItemDtos)
                .totlaPage(orderitemPage.getTotalPages())
                .totalElement(orderitemPage.getTotalElements())
                .build();
    }
}
