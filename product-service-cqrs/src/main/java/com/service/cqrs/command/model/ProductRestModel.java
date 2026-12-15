package com.service.cqrs.command.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ProductRestModel { // DTO

    private String productId;
    private String name;
    private BigDecimal price;
    private Integer cant;
}
