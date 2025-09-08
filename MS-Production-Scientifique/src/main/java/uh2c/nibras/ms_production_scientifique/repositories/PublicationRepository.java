package uh2c.nibras.ms_production_scientifique.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import uh2c.nibras.ms_production_scientifique.entities.Publication;

public interface PublicationRepository extends JpaRepository<Publication, Long> {

}
