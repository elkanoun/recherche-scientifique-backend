package uh2c.nibras.ms_production_scientifique.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import uh2c.nibras.ms_production_scientifique.entities.Convention;

public interface ConventionRepository extends JpaRepository <Convention, Long> {
}
