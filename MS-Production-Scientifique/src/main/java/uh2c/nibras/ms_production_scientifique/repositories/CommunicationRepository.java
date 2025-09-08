package uh2c.nibras.ms_production_scientifique.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import uh2c.nibras.ms_production_scientifique.entities.Communication;

public interface CommunicationRepository extends JpaRepository <Communication, Long> {
}
