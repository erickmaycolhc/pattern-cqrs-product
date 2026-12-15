package com.service.cqrs.command.events;

import com.service.cqrs.command.data.Product;
import com.service.cqrs.command.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.eventhandling.annotation.EventHandler;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductEventsHandler {

    private final ProductRepository productRepository;

    @EventHandler
    public void on(ProductCreatedEvent productCreatedEvent){
        Product product = new Product();
        BeanUtils.copyProperties(productCreatedEvent, product);
        productRepository.save(product);

    }

}
