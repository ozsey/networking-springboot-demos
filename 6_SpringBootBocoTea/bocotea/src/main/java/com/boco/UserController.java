package com.boco;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import java.util.HashMap;
import java.util.Map;

@Path("/auth")
public class UserController {
    private static Map<String, User> users = new HashMap<>();

    @POST
    @Path("/register")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response register(User user) {
        if (users.containsKey(user.getUsername())) {
            return Response.status(Response.Status.CONFLICT).entity("User already exists").build();
        }
        users.put(user.getUsername(), user);
        return Response.status(Response.Status.CREATED).entity(user).build();
    }

    @POST
    @Path("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(User user) {
        User existingUser = users.get(user.getUsername());
        if (existingUser != null && existingUser.getPassword().equals(user.getPassword())) {
            return Response.ok(existingUser).build();
        }
        return Response.status(Response.Status.UNAUTHORIZED).entity("Invalid credentials").build();
    }
}
