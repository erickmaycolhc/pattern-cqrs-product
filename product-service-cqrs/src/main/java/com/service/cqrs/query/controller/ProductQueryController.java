package com.service.cqrs.query.controller;

import com.service.cqrs.command.model.ProductRestModel;
import com.service.cqrs.query.queries.GetProductQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.queryhandling.gateway.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public List<ProductRestModel> listProducts(){
        GetProductQuery getProductQuery = new GetProductQuery();
        return queryGateway
                .queryMany(getProductQuery, ProductRestModel.class, null)
                .join();
    }

}
