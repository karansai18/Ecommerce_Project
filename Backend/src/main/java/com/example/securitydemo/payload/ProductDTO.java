package com.example.securitydemo.payload;

// import com.example.securitydemo.model.Category;
// import com.example.securitydemo.model.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private Long productId;
    private String productName;
    private String image;
    private String description;
    private Integer quantity;
    private double price;
    private double discount;
    private double specialPrice;
    public Long getProductId()
    {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public @NotBlank @Size(min = 3, message = "Product name must contain atleast 3 characters") String getProductName() {
        return productName;
    }

    public void setProductName(@NotBlank @Size(min = 3, message = "Product name must contain atleast 3 characters") String productName) {
        this.productName = productName;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public @NotBlank @Size(min = 6, message = "Product description must contain atleast 6 characters") String getDescription() {
        return description;
    }

    public void setDescription(@NotBlank @Size(min = 6, message = "Product description must contain atleast 6 characters") String description) {
        this.description = description;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getSpecialPrice() {
        return specialPrice;
    }

    public void setSpecialPrice(double specialPrice) {
        this.specialPrice = specialPrice;
    }


}
