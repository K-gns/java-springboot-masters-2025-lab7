package ru.filatov.webforms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "ACADEMICGROUPS")
public class AcademicGroup {

    @Id
    @GeneratedValue
    private long id;

    @Column(name = "group name")
    private String groupName; // Например: "РИМ-240950"

    @Column(name = "curator")
    private String curator; // ФИО куратора
}
