package ru.filatov.webforms.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.filatov.webforms.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
