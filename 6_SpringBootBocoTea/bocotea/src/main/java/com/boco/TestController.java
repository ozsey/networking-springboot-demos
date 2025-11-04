package com.boco;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.*;

@Path("/api")
public class TestController {

    private static Map<String, User> users = new HashMap<>();
    private static List<Category> categories = new ArrayList<>();
    private static List<Product> products = new ArrayList<>();
    private static List<Cart> cartItems = new ArrayList<>();
    private static Set<String> loggedInUsers = new HashSet<>();

    static {
        // Initial categories
        categories.add(new Category() {{ setId(1); setName("Tea"); }});
        categories.add(new Category() {{ setId(2); setName("Coffee"); }});

        // Initial products
        products.add(new Product() {{ setId(1); setName("Green Tea"); setCategoryId(1); setPrice(10.0); }});
        products.add(new Product() {{ setId(2); setName("Black Tea"); setCategoryId(1); setPrice(12.0); }});
    }

    // 1. Register
    @POST
    @Path("/auth/register")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response register(User user) {
        if (users.containsKey(user.getUsername())) {
            return Response.status(Response.Status.CONFLICT).entity("User already exists").build();
        }
        users.put(user.getUsername(), user);
        return Response.status(Response.Status.CREATED).entity(user).build();
    }

    // 2. Login
    @POST
    @Path("/auth/login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(User user) {
        User existingUser = users.get(user.getUsername());
        if (existingUser != null && existingUser.getPassword().equals(user.getPassword())) {
            loggedInUsers.add(user.getUsername());
            return Response.ok(existingUser).build();
        }
        return Response.status(Response.Status.UNAUTHORIZED).entity("Invalid credentials").build();
    }

    // 3. List Categories
    @GET
    @Path("/categories")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Category> getCategories() {
        return categories;
    }

    // 4. List Products
    @GET
    @Path("/products")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Product> getProducts() {
        return products;
    }

    // 5. List Products by Category
    @GET
    @Path("/products/{categoryId}")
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

    // 6. Add to Cart
    @POST
    @Path("/cart/add")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addToCart(Cart cartItem, @HeaderParam("username") String username) {
        if (!loggedInUsers.contains(username)) {
            return Response.status(Response.Status.UNAUTHORIZED).entity("User must be logged in to add to cart").build();
        }
        cartItems.add(cartItem);
        return Response.status(Response.Status.CREATED).entity(cartItem).build();
    }

    // 7. Get Cart Items for User
    @GET
    @Path("/cart/user/{userId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Cart> getCartItems(@PathParam("userId") int userId) {
        List<Cart> userCartItems = new ArrayList<>();
        for (Cart item : cartItems) {
            if (item.getUserId() == userId) {
                userCartItems.add(item);
            }
        }
        return userCartItems;
    }

    // 8. Place Order (checkout)
    @POST
    @Path("/order/checkout")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response checkout(@HeaderParam("username") String username) {
        if (!loggedInUsers.contains(username)) {
            return Response.status(Response.Status.UNAUTHORIZED).entity("User must be logged in to checkout").build();
        }
        // Clear the cart items for the user (not implemented in this example)
        return Response.ok("Order placed successfully").build();
    }

    // 9. Logout
    @POST
    @Path("/auth/logout")
    @Produces(MediaType.APPLICATION_JSON)
    public Response logout(@HeaderParam("username") String username) {
        loggedInUsers.remove(username);
        return Response.ok("User logged out successfully").build();
    }

    // 10. View Order History (assuming we store order history, not implemented here)
    @GET
    @Path("/orders/user/{userId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getOrderHistory(@PathParam("userId") int userId) {
        // Dummy response, replace with actual order history retrieval
        return Response.ok("Order history for user " + userId).build();
    }
}