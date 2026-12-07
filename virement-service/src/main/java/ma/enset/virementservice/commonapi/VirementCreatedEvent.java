package ma.enset.virementservice.commonapi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.virementservice.commonapi.VirementType;

import java.util.Date;

@Data @AllArgsConstructor @NoArgsConstructor
public class VirementCreatedEvent {
    private String virementId;
    private String beneficiaryId;
    private String ribSource;
    private double montant;
    private String description;
    private Date dateVirement;
    private VirementType type;
}