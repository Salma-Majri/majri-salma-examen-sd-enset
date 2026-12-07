package ma.enset.virementservice.commonapi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
public class VirementStateUpdatedEvent {
    private String virementId;
    private VirementState newState;
}