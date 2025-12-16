package com.statov.agile.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "task")
@Getter
@NoArgsConstructor
public class TaskEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title")
    @Setter
    private String title;

    @Column(name = "type")
    @Setter
    private String type;

    @Column(name = "priority")
    @Setter
    private String priority;

    @Column(name = "status")
    @Setter
    private String status;

    @Column(name = "assignee")
    @Setter
    private String assignee;

    @Column(name = "reporter")
    @Setter
    private String reporter;

    @Column(name = "comments")
    @Setter
    private String comments;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sprint_id")
    @Setter
    private SprintEntity sprintEntity;

    public TaskEntity(String title,
                      String type,
                      String priority,
                      String status,
                      String assignee,
                      String reporter,
                      String comments) {
        this.title = title;
        this.type = type;
        this.priority = priority;
        this.status = status;
        this.assignee = assignee;
        this.reporter = reporter;
        this.comments = comments;
    }

}
