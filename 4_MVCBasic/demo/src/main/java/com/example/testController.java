package com.example;

import java.util.ArrayList;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/demo")
public class testController {
    @GET
    @Path("/getData")
    @Produces(MediaType.APPLICATION_JSON)
    
    public ArrayList<testModel> getData() throws ClassNotFoundException {
        ArrayList<testModel> tmn = new ArrayList<>();
        int[] id = { 1, 2 };
        String[] nama = { "Sastro", "Sembronowati" };
        for (int i = 0; i < nama.length; i++) {
            testModel tm = new testModel();
            tm.setId(id[i]);
            tm.setNama(nama[i]);
            tmn.add(tm);
        }
        return tmn;
    }
    @POST
    @Path("/postData")
    @Produces(MediaType.APPLICATION_JSON)
    public Response inputData(modelBarang mbrg) {
        String result = "Data Sudah Masuk : " 
                + mbrg.getNamaBarang()
                + " (Id: " + mbrg.getKodeBarang() + ")";
        return Response.status(201).entity(result).build();
    }
    @POST
    @Path("/cek")
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(modelBarang mbrg) {
        boolean result;
        if (mbrg.getKodeBarang() == 0 || mbrg.getNamaBarang().isEmpty()) {
            result = false;
        } else {
            result = true;
        }
        return Response.status(201).entity(result).build();
    }
}