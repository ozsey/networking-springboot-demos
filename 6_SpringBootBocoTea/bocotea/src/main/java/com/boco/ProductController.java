package com.boco;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.List;

@Path("/products")
public class ProductController {
    private static List<Product> products = new ArrayList<>();

    static {
        products.add(new Product() {{ setId(1); setName("Green Tea"); setCategoryId(1); setPrice(10.0); }});
        products.add(new Product() {{ setId(2); setName("Black Tea"); setCategoryId(1); setPrice(12.0); }});
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Product> getProducts() {
        return products;
    }

    @GET
    @Path("/{categoryId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Product> getProductsByCategory(@PathParam("categoryId") int categoryId) {
        List<Product> filteredProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.getCategoryId() == categoryId) {
                filteredProducts.add(product);
            }
        }
        return filteredProducts;
    }
}
