package E.commerce.site.e.commerce.Specifications;

import E.commerce.site.e.commerce.entity.Orderitem;
import E.commerce.site.e.commerce.enums.Orderstatus;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class OrderitemSpecifications {


    //specifications to filter order items  by status
    public static Specification<Orderitem>hasStatus(Orderstatus status){
        return ((root, query, criteriaBuilder) ->
                status != null ? criteriaBuilder.equal(root.get("status"),status) : null);
    }


    //specifications to filter order items by date range
    public static Specification<Orderitem>createdBetween(LocalDateTime startDate,LocalDateTime endDate){
        return((root, query, criteriaBuilder) -> {
            if(startDate != null && endDate != null ){
                return criteriaBuilder.between(root.get("createdAt"),startDate,endDate);
            }else if(startDate != null){
                return  criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"),startDate);
            }else if (endDate != null){
                    return criteriaBuilder.lessThanOrEqualTo(root.get("createdAt"),endDate);
            }else{
                return null;
            }
        });
    }


 //Generate specifications to filter orderitems by item id

    public static Specification<Orderitem> hasitemId(Long itemId){
        return ((root, query, criteriaBuilder) ->
                itemId != null ? criteriaBuilder.equal(root.get("id"),itemId): null);
    }
}
