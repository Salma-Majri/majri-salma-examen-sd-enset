package ma.enset.beneficiaireservice.commonapi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
public class BeneficiaireCreatedEvent {
    private String beneficiaryId;
    private String nom;
    private String prenom;
    private String rib;
    private PersonType type;
}