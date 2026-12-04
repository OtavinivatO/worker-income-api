package com.devsuperior.Worker.repositories;

import com.devsuperior.Worker.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
