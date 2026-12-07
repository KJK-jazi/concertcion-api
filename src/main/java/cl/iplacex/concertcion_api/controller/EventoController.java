package cl.iplacex.concertcion_api.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import cl.iplacex.concertcion_api.model.Evento;
import cl.iplacex.concertcion_api.repository.IEventoRepository;

@RestController
public class EventoController {

    @Autowired
    private IEventoRepository repository;

    @GetMapping("/")
    public String inicio() {
        return "API Concertcion funcionando correctamente";
    }

    @GetMapping("/eventos")
    public List<Evento> obtenerEventos() {
        return repository.findAll();
    }

    @GetMapping("/eventos/{id}")
    public Optional<Evento> obtenerEventoPorId(@PathVariable String id) {
        return repository.findById(id);
    }

    @PostMapping("/eventos")
    public Evento guardarEvento(@RequestBody Evento evento) {
        return repository.save(evento);
    }

    @PutMapping("/eventos/{id}")
    public Evento actualizarEvento(@PathVariable String id, @RequestBody Evento evento) {

        evento.setId(id);

        return repository.save(evento);
    }

    @DeleteMapping("/eventos/{id}")
    public String eliminarEvento(@PathVariable String id) {

        repository.deleteById(id);

        return "Evento eliminado correctamente";
    }
}