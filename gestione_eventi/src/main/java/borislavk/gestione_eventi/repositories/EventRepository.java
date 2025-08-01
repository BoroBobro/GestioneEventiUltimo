package borislavk.gestione_eventi.repositories;

import borislavk.gestione_eventi.entities.Evento;
import borislavk.gestione_eventi.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Evento, Long> {
    List<Evento> findByCreator(User creator);
}
