package com.service.cqrs.command.aggregate;

import com.service.cqrs.command.commands.CreateProductCommand;
import com.service.cqrs.command.events.ProductCreatedEvent;
import org.axonframework.eventsourcing.annotation.EventSourcingHandler;
import org.axonframework.eventsourcing.annotation.reflection.EntityCreator;
import org.axonframework.extension.spring.stereotype.EventSourced;
import org.axonframework.messaging.commandhandling.annotation.CommandHandler;
import org.axonframework.messaging.eventhandling.gateway.EventAppender;

import java.math.BigDecimal;

@EventSourced(tagKey = "Product")
public class ProductAggregate {

    private String productId;
    private String name;
    private BigDecimal price;
    private Integer cant;

    @EntityCreator
    public ProductAggregate(){
    }

    // receive the command
    @CommandHandler
    public static void handle(CreateProductCommand command, EventAppender eventAppender){
        ProductCreatedEvent event = ProductCreatedEvent.builder()
                .productId(command.getProductId())
                .name(command.getName())
                .price(command.getPrice())
                .cant(command.getCant())
                .build();

        eventAppender.append(event); // registry event

    }

    // receive the event
    @EventSourcingHandler
    public void on(ProductCreatedEvent event){
        this.productId = event.getProductId();
        this.name = event.getName();
        this.price = event.getPrice();
        this.cant = event.getCant();

    }
}
