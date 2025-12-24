package ru.filatov.webforms.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.filatov.webforms.entity.AcademicGroup;

public interface AcademicGroupRepository extends JpaRepository<AcademicGroup, Long> {
}
