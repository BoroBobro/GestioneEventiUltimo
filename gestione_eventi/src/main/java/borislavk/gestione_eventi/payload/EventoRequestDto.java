package borislavk.gestione_eventi.payload;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EventoRequestDto {
    @NotBlank
    private String titolo;

    @NotBlank
    private String descrizione;

    @NotBlank
    private String locazione;

    @Future
    private LocalDateTime dataEvento;

    @Min(1)
    private int postiTotali;
}
