package E.commerce.site.e.commerce.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal totalPrice;

    @OneToMany(mappedBy = "order" ,fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Orderitem> orderitemList;

    @Column(name = "createdAt")
    private final LocalDateTime createdAt = LocalDateTime.now();

}


//cascade = CascadeType.ALL -  if u delete a order , delete the all of orders