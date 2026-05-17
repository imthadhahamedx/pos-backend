package com.devstack.POS.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
@Entity
@Builder
@Table(name = "order_details")
public class OrderDetailsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "order_details_id")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @Column(name = "order_id")
    private OrderEntity order;

    @ManyToOne(fetch = FetchType.LAZY)
    @Column(name = "product_id")
    private ProductEntity product;

    @Column(name = "unit_price")
    private Double unitPrice;

    private Integer qty;

}
