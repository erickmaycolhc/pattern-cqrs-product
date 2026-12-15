package com.service.cqrs.command.events;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.eventsourcing.annotation.EventTag;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductCreatedEvent {

    @EventTag(key = "Product")
    private String productId;

    private String name;
    private BigDecimal price;
    private Integer cant;
}
