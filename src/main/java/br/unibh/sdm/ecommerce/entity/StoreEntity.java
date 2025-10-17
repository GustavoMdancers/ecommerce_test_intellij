package br.unibh.sdm.ecommerce.entity;

import br.unibh.sdm.ecommerce.controller.itemDTO;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbSortKey;

import java.util.Objects;
import java.util.UUID;

@DynamoDbBean
public class StoreEntity {

    private UUID itemID;
    private String itemName;
    private String itemDescription;
    private Double itemPrice;
    private Integer itemStock;

    public StoreEntity() {
    }

    public static StoreEntity fromItem(itemDTO itemDTO) {
        var entity = new StoreEntity();
        entity.setItemID(UUID.randomUUID());
        entity.setItemName(itemDTO.itemName());
        entity.setItemDescription(itemDTO.itemDescription());
        entity.setItemPrice(itemDTO.itemPrice());
        entity.setItemStock(itemDTO.itemStock());

        return entity;
    }

    public StoreEntity(Integer itemStock, Double itemPrice, String itemDescription, String itemName, UUID itemID) {
        this.itemStock = itemStock;
        this.itemPrice = itemPrice;
        this.itemDescription = itemDescription;
        this.itemName = itemName;
        this.itemID = itemID;
    }

    @Override
    public String toString() {
        return "StoreEntity{" +
                "itemID=" + itemID +
                ", itemName='" + itemName + '\'' +
                ", itemDescription='" + itemDescription + '\'' +
                ", itemPrice=" + itemPrice +
                ", itemStock=" + itemStock +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StoreEntity that = (StoreEntity) o;
        return Objects.equals(itemID, that.itemID) && Objects.equals(itemName, that.itemName) && Objects.equals(itemDescription, that.itemDescription) && Objects.equals(itemPrice, that.itemPrice) && Objects.equals(itemStock, that.itemStock);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemID, itemName, itemDescription, itemPrice, itemStock);
    }

    @DynamoDbSortKey
    @DynamoDbAttribute("itemID")
    public UUID getItemID() {
        return itemID;
    }

    public void setItemID(UUID itemID) {
        this.itemID = itemID;
    }

    @DynamoDbPartitionKey
    @DynamoDbAttribute("itemName")
    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    @DynamoDbAttribute("itemDescription")
    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    @DynamoDbAttribute("itemPrice")
    public Double getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(Double itemPrice) {
        this.itemPrice = itemPrice;
    }

    @DynamoDbAttribute("itemStock")
    public Integer getItemStock() {
        return itemStock;
    }

    public void setItemStock(Integer itemStock) {
        this.itemStock = itemStock;
    }
}
