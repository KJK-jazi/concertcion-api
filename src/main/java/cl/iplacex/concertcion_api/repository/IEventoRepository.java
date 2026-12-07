package cl.iplacex.concertcion_api.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import cl.iplacex.concertcion_api.model.Evento;

public interface IEventoRepository extends MongoRepository<Evento, String> {

}