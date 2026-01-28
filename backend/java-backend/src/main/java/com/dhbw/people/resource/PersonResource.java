package com.dhbw.people.resource;

import com.dhbw.people.entity.Person;
import com.dhbw.people.repository.PersonRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/api/people")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "People", description = "CRUD operations for People")
public class PersonResource {

    @Inject
    PersonRepository personRepository;

    @GET
    @Operation(summary = "Get all people", description = "Retrieves a list of all people")
    @APIResponse(responseCode = "200", description = "List of people", 
                 content = @Content(schema = @Schema(implementation = Person.class)))
    public Response getAllPeople() {
        List<Person> people = personRepository.listAll();
        return Response.ok(people).build();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Get person by ID", description = "Retrieves a person by their ID")
    @APIResponse(responseCode = "200", description = "Person found", 
                 content = @Content(schema = @Schema(implementation = Person.class)))
    @APIResponse(responseCode = "404", description = "Person not found")
    public Response getPersonById(@PathParam("id") Long id) {
        Person person = personRepository.findById(id);
        if (person == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Person with id " + id + " not found")
                    .build();
        }
        return Response.ok(person).build();
    }

    @POST
    @Transactional
    @Operation(summary = "Create a new person", description = "Creates a new person")
    @APIResponse(responseCode = "201", description = "Person created", 
                 content = @Content(schema = @Schema(implementation = Person.class)))
    @APIResponse(responseCode = "400", description = "Invalid input")
    public Response createPerson(Person person) {
        if (person.id == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("ID is required")
                    .build();
        }
        
        Person existing = personRepository.findById(person.id);
        if (existing != null) {
            return Response.status(Response.Status.CONFLICT)
                    .entity("Person with id " + person.id + " already exists")
                    .build();
        }
        
        personRepository.persist(person);
        return Response.status(Response.Status.CREATED).entity(person).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    @Operation(summary = "Update a person", description = "Updates an existing person")
    @APIResponse(responseCode = "200", description = "Person updated", 
                 content = @Content(schema = @Schema(implementation = Person.class)))
    @APIResponse(responseCode = "404", description = "Person not found")
    public Response updatePerson(@PathParam("id") Long id, Person person) {
        Person existing = personRepository.findById(id);
        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Person with id " + id + " not found")
                    .build();
        }
        
        existing.firstName = person.firstName;
        existing.lastName = person.lastName;
        existing.birthday = person.birthday;
        existing.town = person.town;
        existing.country = person.country;
        existing.married = person.married;
        
        personRepository.persist(existing);
        return Response.ok(existing).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    @Operation(summary = "Delete a person", description = "Deletes a person by their ID")
    @APIResponse(responseCode = "204", description = "Person deleted")
    @APIResponse(responseCode = "404", description = "Person not found")
    public Response deletePerson(@PathParam("id") Long id) {
        Person person = personRepository.findById(id);
        if (person == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Person with id " + id + " not found")
                    .build();
        }
        
        personRepository.deleteById(id);
        return Response.noContent().build();
    }
}

