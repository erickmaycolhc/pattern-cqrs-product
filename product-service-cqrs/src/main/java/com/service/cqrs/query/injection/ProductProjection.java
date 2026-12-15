package com.service.cqrs.query.injection;

import com.service.cqrs.command.data.Product;
import com.service.cqrs.command.model.ProductRestModel;
import com.service.cqrs.command.repository.ProductRepository;
import com.service.cqrs.query.queries.GetProductQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.queryhandling.annotation.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProductProjection {

    private final ProductRepository productRepository;

    @QueryHandler
    public List<ProductRestModel> handle(GetProductQuery getProductQuery){

        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(product -> ProductRestModel
                        .builder()
                        .name(product.getName())
                        .price(product.getPrice())
                        .cant(product.getCant())
                        .build()
                ).collect(Collectors.toList()); // list mutable
    }

}
