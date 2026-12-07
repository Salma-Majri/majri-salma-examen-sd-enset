package ma.enset.beneficiaireservice.query;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaireRepository extends JpaRepository<BeneficiaireEntity, String> {
}