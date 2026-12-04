package com.devsuperior.Worker.repositories;

import com.devsuperior.Worker.entities.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkerRepository extends JpaRepository<Worker, Long> {
}
