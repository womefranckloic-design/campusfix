package cm.campusfix.repository;

import cm.campusfix.domain.Incident;
import cm.campusfix.domain.IncidentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
    List<Incident> findAllByOrderByCreatedAtDesc();
    long countByStatus(IncidentStatus status);
    Optional<Incident> findByTrackingToken(String trackingToken);
}
