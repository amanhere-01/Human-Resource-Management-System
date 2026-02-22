package hrms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import hrms.entity.JobPosition;

public interface JobPositonDao extends JpaRepository<JobPosition, Integer> {
   
	Optional<JobPosition> findByTitle(String title);


}
