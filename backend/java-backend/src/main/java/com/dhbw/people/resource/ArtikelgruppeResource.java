package com.dhbw.people.resource;

import com.dhbw.people.entity.Artikelgruppe;
import com.dhbw.people.repository.ArtikelgruppeRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/artikelgruppen")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ArtikelgruppeResource {

    @Inject
    ArtikelgruppeRepository artikelgruppeRepository;

    @GET
    public List<Artikelgruppe> getAllArtikelgruppen() {
        return artikelgruppeRepository.listAll();
    }

    @GET
    @Path("/{id}")
    public Artikelgruppe getArtikelgruppeById(@PathParam("id") Long id) {
        return artikelgruppeRepository.findById(id);
    }
}
