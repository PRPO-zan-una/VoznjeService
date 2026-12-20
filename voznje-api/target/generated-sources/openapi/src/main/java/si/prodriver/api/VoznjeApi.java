package si.prodriver.api;

import java.time.LocalDate;
import java.util.UUID;
import si.prodriver.api.model.Voznja;
import si.prodriver.api.model.VoznjaInput;
import si.prodriver.api.model.VoznjeStatistika;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.ResponseStatus;



import java.io.InputStream;
import java.util.Map;
import java.util.List;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;


@Path("/uporabnik/{uporabnikId}/avto/{avtoId}/voznje")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-20T13:45:50.621884500+01:00[Europe/Budapest]", comments = "Generator version: 7.26.0")
public interface VoznjeApi {

    @POST
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @ResponseStatus(201)
    Voznja createVoznja(@PathParam("uporabnikId") UUID uporabnikId
,@PathParam("avtoId") UUID avtoId
,@Valid @NotNull VoznjaInput voznjaInput
);


    @GET
    @Produces({ "application/json" })
    @ResponseStatus(200)
    VoznjeStatistika getVoznjeStatistika(@PathParam("uporabnikId") UUID uporabnikId
,@PathParam("avtoId") UUID avtoId
,@QueryParam("od")   LocalDate od
,@QueryParam("do")   LocalDate _do
);

}
