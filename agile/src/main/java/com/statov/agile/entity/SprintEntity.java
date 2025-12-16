package com.statov.agile.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sprint")
@Getter
@NoArgsConstructor
public class SprintEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title")
    @Setter
    private String title;

    @Column(name = "description")
    @Setter
    private String description;

    @Column(name = "start_date")
    @Setter
    private LocalDate startDate;

    @Column(name = "release_date")
    @Setter
    private LocalDate endDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "release_id")
    @Setter
    private ReleaseEntity releaseEntity;

    @OneToMany(mappedBy = "sprintEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TaskEntity> taskEntities = new ArrayList<>();

    public SprintEntity(String title, String description, LocalDate startDate, LocalDate endDate) {
        this.title = title;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public void addTask(TaskEntity taskEntity) {
        taskEntity.setSprintEntity(this);
        taskEntities.add(taskEntity);
    }

}
