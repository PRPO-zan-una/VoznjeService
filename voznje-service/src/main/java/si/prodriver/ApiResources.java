package si.prodriver;

import si.prodriver.model.Voznja;
import si.prodriver.model.VoznjaInput;
import si.prodriver.model.VoznjeStatistika;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class ApiResources implements VoznjeApi{

    @Override
    public VoznjeStatistika uporabnikUporabnikIdAvtoAvtoIdVoznjeGet(UUID uporabnikId, UUID avtoId, LocalDate od,
            LocalDate _do) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'uporabnikUporabnikIdAvtoAvtoIdVoznjeGet'");
    }

    @Override
    public Voznja uporabnikUporabnikIdAvtoAvtoIdVoznjePost(UUID uporabnikId, UUID avtoId,
            @Valid @NotNull VoznjaInput voznjaInput) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'uporabnikUporabnikIdAvtoAvtoIdVoznjePost'");
    }

    
}
