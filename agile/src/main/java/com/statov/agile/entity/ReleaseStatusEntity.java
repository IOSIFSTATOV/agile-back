package com.statov.agile.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "release_status")
@Getter
@Setter
@NoArgsConstructor
public class ReleaseStatusEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    public ReleaseStatusEntity(String name) {
        this.name = name;
    }

}
