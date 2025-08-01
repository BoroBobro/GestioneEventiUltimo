package borislavk.gestione_eventi.controllers;

import borislavk.gestione_eventi.entities.User;
import borislavk.gestione_eventi.enums.Role;
import borislavk.gestione_eventi.payload.EventoRequestDto;
import borislavk.gestione_eventi.payload.EventoResponseDto;
import borislavk.gestione_eventi.services.EventoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/evento")
public class EventoController {

    private EventoService eventoService;

    public EventoController(EventoService eventService) {
        this.eventoService = eventoService;
    }

    @PostMapping
    public ResponseEntity<EventoResponseDto> createEvent(
            @Validated @RequestBody EventoRequestDto dto,
            @AuthenticationPrincipal User user
    ) {
        if (user.getRole() != Role.ORGANIZER) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(eventoService.createEvento(dto, user));
    }

    @GetMapping
    public List<EventoResponseDto> listEvents() {
        return eventoService.getAllEventi();
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventoResponseDto> updateEvent(
            @PathVariable Long id,
            @Validated @RequestBody EventoRequestDto dto,
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.ok(eventoService.updateEvento(id, dto, user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(
            @PathVariable Long id,
            @AuthenticationPrincipal User user
    ) {
        eventoService.deleteEvento(id, user);
        return ResponseEntity.noContent().build();
    }
}
