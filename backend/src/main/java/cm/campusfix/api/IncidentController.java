package cm.campusfix.api;

import cm.campusfix.domain.*;
import cm.campusfix.repository.IncidentRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/incidents")
@CrossOrigin(originPatterns = {"http://localhost:[*]", "http://127.0.0.1:[*]"})
public class IncidentController {
    private final IncidentRepository repository;
    public IncidentController(IncidentRepository repository) { this.repository=repository; }

    public record CreateIncident(@NotBlank String title, @NotBlank String description, @NotBlank String location,
        @NotBlank String category, String priority, @NotBlank String reporter, String photo) {}
    public record UpdateStatus(IncidentStatus status) {}

    @GetMapping public List<Incident> list() { return repository.findAllByOrderByCreatedAtDesc(); }
    @GetMapping("/track/{token}") public Incident track(@PathVariable String token) {
        return repository.findByTrackingToken(token).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Incident create(@Valid @RequestBody CreateIncident input) {
        String priority = input.priority()==null ? "NORMALE" : input.priority().toUpperCase();
        if (!List.of("BASSE", "NORMALE", "HAUTE", "URGENTE").contains(priority)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Priorité invalide");
        return repository.save(new Incident(input.title().trim(), input.description().trim(), input.location().trim(), input.category().trim(), priority, input.reporter().trim(), input.photo()));
    }
    @PatchMapping("/{id}/status")
    public Incident updateStatus(@PathVariable Long id, @RequestBody UpdateStatus input) {
        Incident incident=repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
        if(input.status()==null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Statut requis");
        incident.setStatus(input.status()); return repository.save(incident);
    }
    @GetMapping("/stats") public Map<String,Long> stats() {
        return Map.of("total",repository.count(),"nouveau",repository.countByStatus(IncidentStatus.NOUVEAU),
            "enCours",repository.countByStatus(IncidentStatus.EN_COURS),"resolu",repository.countByStatus(IncidentStatus.RESOLU));
    }
}
