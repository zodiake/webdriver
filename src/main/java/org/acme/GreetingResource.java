package org.acme;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.acme.domain.Developer;
import java.util.List;
import javax.sql.DataSource;

@Path("/hello")
public class GreetingResource {
    @Inject
    DataSource datasource;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Transactional
    public String hello() {
        new Developer().persist();
        return "Hello from Quarkus REST";
    }

    @GET
    @Path("/developers")
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    public List<Developer> getAllDevelopers() {
        return Developer.listAll();
    }
}
