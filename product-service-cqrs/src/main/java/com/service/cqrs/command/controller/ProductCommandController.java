package com.service.cqrs.command.controller;

import com.service.cqrs.command.commands.CreateProductCommand;
import com.service.cqrs.command.model.ProductRestModel;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public String saveProduct(@RequestBody ProductRestModel productRestModel){
        CreateProductCommand createProductCommand = CreateProductCommand.builder()
                .productId(UUID.randomUUID().toString())
                .name(productRestModel.getName())
                .price(productRestModel.getPrice())
                .cant(productRestModel.getCant())
                .build();

        commandGateway.sendAndWait(createProductCommand);
        return createProductCommand.getProductId();
    }
}
