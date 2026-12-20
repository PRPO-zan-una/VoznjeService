package si.prodriver.api;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import si.prodriver.api.model.Voznja;
import si.prodriver.api.model.VoznjaInput;
import si.prodriver.api.model.VoznjeStatistika;

@ApplicationScoped
public class VoznjeVir implements VoznjeApi {

    @Override
    public VoznjeStatistika getVoznjeStatistika(
            UUID uporabnikId,
            UUID avtoId,
            LocalDate od,
            LocalDate _do) {

        // TODO: Delegate to the journeys service.
        throw new UnsupportedOperationException(
                "Journey statistics retrieval is not implemented yet");
    }

    @Override
    public Voznja createVoznja(
            UUID uporabnikId,
            UUID avtoId,
            @Valid @NotNull VoznjaInput voznjaInput) {

        // TODO: Delegate to the journeys service.
        throw new UnsupportedOperationException(
                "Journey creation is not implemented yet");
    }
}
