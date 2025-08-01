package borislavk.gestione_eventi.payload;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class EventoResponseDto {
    private Long id;
    private String titolo;
    private String descrizione;
    private String locazione;
    private LocalDateTime dataEvento;
    private int postiTotali;
    private int postiDisponibili;
    private String creatoreDelUsername;
}
