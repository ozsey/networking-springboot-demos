package com.boco;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;

@Path("/cart")
public class CartController {
    private static List<Cart> cartItems = new ArrayList<>();

    @POST
    @Path("/add")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addToCart(Cart cartItem) {
        cartItems.add(cartItem);
        return Response.status(Response.Status.CREATED).entity(cartItem).build();
    }

    @GET
    @Path("/user/{userId}")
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
}