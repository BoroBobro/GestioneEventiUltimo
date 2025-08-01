package borislavk.gestione_eventi.services;


import borislavk.gestione_eventi.entities.Evento;
import borislavk.gestione_eventi.entities.User;
import borislavk.gestione_eventi.exeptions.NotFoundException;
import borislavk.gestione_eventi.payload.EventoRequestDto;
import borislavk.gestione_eventi.payload.EventoResponseDto;
import borislavk.gestione_eventi.repositories.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service

public class EventoService {
    private EventRepository eventRepository;

    public EventoService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public EventoResponseDto createEvento(EventoRequestDto dto, User creator) {
        Evento evento = Evento.builder().titolo(dto.getTitolo()).descrizione(dto.getDescrizione()).locazione(dto.getLocazione()).dataEvento(dto.getDataEvento()).postiTotali(dto.getPostiTotali()).postiDisponibili(dto.getPostiTotali()).creator(creator).build();
        Evento saved = eventRepository.save(evento);
        return mapToDto(saved);
    }

    public List<EventoResponseDto> getAllEventi() {
        return eventRepository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }


    public EventoResponseDto updateEvento(Long id, EventoRequestDto dto, User user) {
        Evento evento = eventRepository.findById(id).orElseThrow(() -> new NotFoundException("Evento non registrato!"));

        if (!evento.getCreator().getId().equals(user.getId())) {
            throw new NotFoundException("Non sei l'organizzatore dell'evento");
        }
        evento.setTitolo(dto.getTitolo());
        evento.setDescrizione(dto.getDescrizione());
        evento.setLocazione(dto.getLocazione());
        evento.setDataEvento(dto.getDataEvento());
        evento.setPostiTotali(dto.getPostiTotali());
        evento.setPostiDisponibili(dto.getPostiTotali());

        return mapToDto(eventRepository.save(evento));
    }

    public void deleteEvento(Long id, User user) {
        Evento evento = eventRepository.findById(id).orElseThrow(() -> new NotFoundException("Evento non trovato!"));
        if (!evento.getCreator().getId().equals(user.getId())) {
            throw new NotFoundException("Non sei l'organizzatore dell'evento!");
        }
    }

    private EventoResponseDto mapToDto(Evento evento) {
        return EventoResponseDto.builder().id(evento.getId())
                .titolo(evento.getTitolo())
                .descrizione(evento.getDescrizione())
                .locazione(evento.getLocazione())
                .dataEvento(evento.getDataEvento())
                .postiTotali(evento.getPostiTotali())
                .postiDisponibili(evento.getPostiDisponibili())
                .creatoreDelUsername(evento.getCreator().getUsername())
                .build();
    }
}
