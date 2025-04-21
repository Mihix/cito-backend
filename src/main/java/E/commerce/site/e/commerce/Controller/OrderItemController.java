package E.commerce.site.e.commerce.Controller;

import E.commerce.site.e.commerce.dto.OrderRequest;
import E.commerce.site.e.commerce.dto.Response;
import E.commerce.site.e.commerce.enums.Orderstatus;
import E.commerce.site.e.commerce.repository.OrderItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Locale;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderItemController {
    private final OrderItemService orderItemService;

    @PostMapping("/create")
    public ResponseEntity<Response> placeOrder(@RequestBody OrderRequest orderRequest){
        return ResponseEntity.ok(orderItemService.placeOrder(orderRequest));
    }
    @PutMapping("/update-item-status/{orderItemId}")
    public ResponseEntity<Response> updateOrderItemStatus(@PathVariable Long orderItemId,@RequestParam String status){
        return ResponseEntity.ok(orderItemService.updateOrderItemStatus(orderItemId,status));
    }

    //මෙම කේතය Spring Framework එකේදී HTTP request එකකින් query parameters දෙකක් ලබා
    // ගන්නේ කෙසේද යන්න පෙන්වනවා. මෙහිදී startDate සහ endDate යන parameters දෙක ලබා ගන්නවා.
    // මෙම parameters දෙක optional වන අතර (required = false), ඒවා ISO 8601 date-time
    // format එකේදී ලබා දීමට අපේක්ෂා කරනවා.

    //defaultValue යනු Spring Framework එකේ @RequestParam annotation එකේ attribute එකක්.
    // එයින් අදහස් කරන්නේ, HTTP request එකේ එන query parameter එකක් නොමැතිනම්
    // (නැත්තම් එය null වුවහොත්), එම parameter එකට default (පෙරනිමි) අගයක් assign කරන්නේ කුමක්ද යන්නයි

@GetMapping("/filter")
@PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Response>filterOrderItem(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)LocalDateTime endDate,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long itemId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "1000") int size

    ){
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        //Java එකේ ternary operator (? :) භාවිතා කරමින්,
        // status variable එක null දැයි පරීක්ෂා කරනවා.
        // status null නොවේ නම්, එය Orderstatus enum
        // එකේ අගයක් ලෙස convert කරනවා. null නම්,
        // orderStatus variable එකට null assign කරනවා.
        Orderstatus orderStatus = status != null ? Orderstatus.valueOf(status.toUpperCase()) : null;

        return ResponseEntity.ok(orderItemService.filterOrderItems(orderStatus, startDate, endDate, itemId, pageable));

    }


}
