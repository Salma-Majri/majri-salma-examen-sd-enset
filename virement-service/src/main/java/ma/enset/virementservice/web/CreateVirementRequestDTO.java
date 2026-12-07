package ma.enset.virementservice.web;

import lombok.Data;
import ma.enset.virementservice.commonapi.VirementType;

import java.util.Date;

@Data
public class CreateVirementRequestDTO {
    private String beneficiaryId;
    private String ribSource;
    private double montant;
    private String description;
    private Date dateVirement;
    private VirementType type;
}