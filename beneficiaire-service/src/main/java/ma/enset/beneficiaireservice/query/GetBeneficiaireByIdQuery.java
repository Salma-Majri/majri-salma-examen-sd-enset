package ma.enset.beneficiaireservice.query;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
public class GetBeneficiaireByIdQuery {
    private String beneficiaryId;
}