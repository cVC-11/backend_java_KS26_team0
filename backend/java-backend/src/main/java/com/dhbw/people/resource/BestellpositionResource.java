package com.dhbw.people.resource;

import com.dhbw.people.entity.Bestellposition;
import com.dhbw.people.repository.BestellpositionRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/bestellpositionen")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BestellpositionResource {

    @Inject
    BestellpositionRepository bestellpositionRepository;

    @GET
    public List<Bestellposition> getAllBestellpositionen() {
        return bestellpositionRepository.listAll();
    }

    @GET
    @Path("/{id}")
    public Bestellposition getBestellpositionById(@PathParam("id") Long id) {
        return bestellpositionRepository.findById(id);
    }
}