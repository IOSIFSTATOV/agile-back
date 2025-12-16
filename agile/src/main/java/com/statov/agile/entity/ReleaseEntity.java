package com.statov.agile.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "release")
@Getter
@NoArgsConstructor
public class ReleaseEntity {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title")
    @Setter
    private String title;

    @Column(name = "version")
    @Setter
    private String version;

    @Column(name = "description")
    @Setter
    private String description;

    @ManyToOne
    @JoinColumn(name = "status_id", nullable = false)
    @Setter
    private ReleaseStatusEntity status;

    @Column(name = "start_date")
    @Setter
    private LocalDate startDate;

    @Column(name = "end_date")
    @Setter
    private LocalDate endDate;

    @OneToMany(mappedBy = "releaseEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SprintEntity> sprintEntities = new ArrayList<>();

    public ReleaseEntity(String title, String version, String description, ReleaseStatusEntity status, LocalDate startDate, LocalDate endDate) {
        this.title = title;
        this.version = version;
        this.description = description;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public void addSprint(SprintEntity sprintEntity) {
        sprintEntity.setReleaseEntity(this);
        sprintEntities.add(sprintEntity);
    }

}
