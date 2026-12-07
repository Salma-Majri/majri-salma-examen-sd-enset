package ma.enset.virementservice.commonapi;

import lombok.*;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data @AllArgsConstructor @NoArgsConstructor
public class UpdateVirementStateCommand {
    @TargetAggregateIdentifier
    private String virementId;
    private VirementState newState;
}