package com.dhbw.people.resource;

import com.dhbw.people.entity.Kunde;
import com.dhbw.people.repository.KundeRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/kunden")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class KundeResource {

    @Inject
    KundeRepository kundeRepository;

    @GET
    public List<Kunde> getAllKunden() {
        return kundeRepository.listAll();
    }

    @GET
    @Path("/{id}")
    public Kunde getKundeById(@PathParam("id") Long id) {
        return kundeRepository.findById(id);
    }
}

