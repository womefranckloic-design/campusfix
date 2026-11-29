package cm.campusfix.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
public class Incident {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 120) private String title;
    @Column(nullable = false, length = 1200) private String description;
    @Column(nullable = false, length = 100) private String location;
    @Column(nullable = false, length = 40) private String category;
    @Column(nullable = false, length = 20) private String priority;
    @Column(nullable = false, length = 80) private String reporter;
    @Column(unique = true, length = 36) private String trackingToken;
    @Column(length = 500000) private String photo;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 20) private IncidentStatus status = IncidentStatus.NOUVEAU;
    @Column(nullable = false) private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    protected Incident() {}
    public Incident(String title, String description, String location, String category, String priority, String reporter, String photo) {
        this.title=title; this.description=description; this.location=location; this.category=category;
        this.priority=priority; this.reporter=reporter; this.photo=photo; this.trackingToken=UUID.randomUUID().toString();
    }
    @PrePersist void prepare(){if(trackingToken==null)trackingToken=UUID.randomUUID().toString();}
    @PreUpdate void touch() { updatedAt=Instant.now(); }
    public Long getId(){return id;} public String getTitle(){return title;} public String getDescription(){return description;}
    public String getLocation(){return location;} public String getCategory(){return category;} public String getPriority(){return priority;}
    public String getReporter(){return reporter;} public String getPhoto(){return photo;} public IncidentStatus getStatus(){return status;}
    public String getTrackingToken(){return trackingToken;}
    public Instant getCreatedAt(){return createdAt;} public Instant getUpdatedAt(){return updatedAt;}
    public void setStatus(IncidentStatus status){this.status=status;}
}
