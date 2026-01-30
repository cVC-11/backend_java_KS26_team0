package com.dhbw.people.resource;

import com.dhbw.people.entity.Bestellung;
import com.dhbw.people.repository.BestellungRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/bestellungen")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BestellungResource {

    @Inject
    BestellungRepository bestellungRepository;

    @GET
    public List<Bestellung> getAllBestellungen() {
        return bestellungRepository.listAll();
    }

    @GET
    @Path("/{id}")
    public Bestellung getBestellungById(@PathParam("id") Long id) {
        return bestellungRepository.findById(id);
    }
}