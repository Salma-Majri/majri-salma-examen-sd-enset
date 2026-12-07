package ma.enset.beneficiaireservice.web;

import lombok.Data;
import ma.enset.beneficiaireservice.commonapi.PersonType;

@Data
public class CreateBeneficiaireRequestDTO {
    private String nom;
    private String prenom;
    private String rib;
    private PersonType type;
}