
package org.example;

import java.util.List;
import java.util.stream.Collectors;

public class OrderService {

    public List<Product> searchProduct(
            List<Product> products, String keyword) {

        return products.stream()
                .filter(product ->
                        product.getName().contains(keyword))
                .collect(Collectors.toList());
    }
}
