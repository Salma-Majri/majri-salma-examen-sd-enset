package ma.enset.beneficiaireservice.commonapi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data @AllArgsConstructor @NoArgsConstructor
public class CreateBeneficiaireCommand {
    @TargetAggregateIdentifier
    private String beneficiaryId;
    private String nom;
    private String prenom;
    private String rib;
    private PersonType type;
}