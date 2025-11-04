package com.boco;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.List;

@Path("/categories")
public class CategoryController {
    private static List<Category> categories = new ArrayList<>();

    static {
        categories.add(new Category() {{ setId(1); setName("Tea"); }});
        categories.add(new Category() {{ setId(2); setName("Coffee"); }});
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Category> getCategories() {
        return categories;
    }
}

