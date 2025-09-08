package uh2c.nibras.ms_production_scientifique.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import uh2c.nibras.ms_production_scientifique.entities.Ouvrage;

public interface OuvrageRepository extends JpaRepository <Ouvrage, Long> {
}
