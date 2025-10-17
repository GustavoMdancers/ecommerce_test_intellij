package br.unibh.sdm.ecommerce.controller;

import br.unibh.sdm.ecommerce.entity.StoreEntity;
import io.awspring.cloud.dynamodb.DynamoDbTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/store")
public class StoreController {

    private DynamoDbTemplate dynamoDbTemplate;

    public StoreController(DynamoDbTemplate dynamoDbTemplate) {
        this.dynamoDbTemplate = dynamoDbTemplate;
    }

    @PostMapping
    public ResponseEntity<Void> save(@RequestBody itemDTO itemDTO) {

        var entity = StoreEntity.fromItem(itemDTO);

        dynamoDbTemplate.save(entity);

        return ResponseEntity.ok().build();
    }
}
