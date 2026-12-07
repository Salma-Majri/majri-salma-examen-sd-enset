package ma.enset.beneficiaireservice.query;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.beneficiaireservice.commonapi.PersonType;

@Entity
@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class BeneficiaireEntity {
    @Id
    private String beneficiaryId;
    private String nom;
    private String prenom;
    private String rib;
    @Enumerated(EnumType.STRING)
    private PersonType type;
}