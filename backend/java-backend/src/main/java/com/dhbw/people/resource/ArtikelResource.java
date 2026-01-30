package com.dhbw.people.resource;

import com.dhbw.people.entity.Artikel;
import com.dhbw.people.repository.ArtikelRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/artikel")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ArtikelResource {

    @Inject
    ArtikelRepository artikelRepository;

    @GET
    public List<Artikel> getAllArtikel() {
        return artikelRepository.listAll();
    }

    @GET
    @Path("/{id}")
    public Artikel getArtikelById(@PathParam("id") Long id) {
        return artikelRepository.findById(id);
    }
}
