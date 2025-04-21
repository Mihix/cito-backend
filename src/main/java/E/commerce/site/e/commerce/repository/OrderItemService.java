package E.commerce.site.e.commerce.repository;

import E.commerce.site.e.commerce.dto.OrderRequest;
import E.commerce.site.e.commerce.dto.Response;
import E.commerce.site.e.commerce.enums.Orderstatus;
import org.springframework.data.domain.Pageable;


import java.time.LocalDateTime;

public interface OrderItemService {


    Response placeOrder(OrderRequest orderRequest);

    Response updateOrderItemStatus(Long orderItemId,String status);

    Response filterOrderItems(Orderstatus status, LocalDateTime startDate, LocalDateTime endDate, Long itemId, Pageable pageable);
}
