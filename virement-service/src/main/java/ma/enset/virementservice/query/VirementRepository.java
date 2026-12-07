package ma.enset.virementservice.query;

import org.springframework.data.jpa.repository.JpaRepository;

public interface VirementRepository extends JpaRepository<VirementEntity, String> {
}