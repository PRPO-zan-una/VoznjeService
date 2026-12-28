package si.prodriver.api;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import si.prodriver.services.VoznjaNeObstajaException;

@Provider
public class VoznjaNeObstajaMapper implements ExceptionMapper<VoznjaNeObstajaException> {

    @Override
    public Response toResponse(VoznjaNeObstajaException exception) {
        NapakaOdgovor napaka = new NapakaOdgovor(
                404,
                "Not Found",
                exception.getMessage()
        );

        return Response.status(Response.Status.NOT_FOUND)
                .entity(napaka)
                .build();
    }
}