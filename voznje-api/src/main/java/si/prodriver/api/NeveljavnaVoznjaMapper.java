package si.prodriver.api;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import si.prodriver.services.NeveljavnaVoznjaException;

@Provider
public class NeveljavnaVoznjaMapper implements ExceptionMapper<NeveljavnaVoznjaException> {

    @Override
    public Response toResponse(NeveljavnaVoznjaException exception) {
        NapakaOdgovor napaka = new NapakaOdgovor(
                400,
                "Bad Request",
                exception.getMessage()
        );

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(napaka)
                .build();
    }
}