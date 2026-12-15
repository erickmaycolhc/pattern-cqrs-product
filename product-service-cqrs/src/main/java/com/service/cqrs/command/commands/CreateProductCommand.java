package com.service.cqrs.command.commands;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductCommand {

    @TargetEntityId
    private String productId;

    private String name;
    private BigDecimal price;
    private Integer cant;
}
