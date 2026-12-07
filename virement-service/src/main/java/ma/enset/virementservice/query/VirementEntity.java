package ma.enset.virementservice.query;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.virementservice.commonapi.VirementState;
import ma.enset.virementservice.commonapi.VirementType;

import java.util.Date;

@Entity
@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class VirementEntity {
    @Id
    private String virementId;
    private String beneficiaryId;
    private String ribSource;
    private double montant;
    private String description;
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateVirement;
    @Enumerated(EnumType.STRING)
    private VirementType type;
    @Enumerated(EnumType.STRING)
    private VirementState etat;
}