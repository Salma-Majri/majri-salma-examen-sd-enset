package ma.enset.virementservice.clients;

import lombok.Data;

@Data
public class BeneficiaireModel {
    private String beneficiaryId;
    private String nom;
    private String prenom;
    private String rib;
    private String type;
}