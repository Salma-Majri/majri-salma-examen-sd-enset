package ma.enset.virementservice.query;

import lombok.AllArgsConstructor;
import ma.enset.virementservice.commonapi.VirementCreatedEvent;
import ma.enset.virementservice.commonapi.VirementState;
import ma.enset.virementservice.commonapi.VirementStateUpdatedEvent;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class VirementProjection {

    private final VirementRepository virementRepository;

    @EventHandler
    public void on(VirementCreatedEvent event) {
        virementRepository.save(VirementEntity.builder()
                .virementId(event.getVirementId())
                .beneficiaryId(event.getBeneficiaryId())
                .ribSource(event.getRibSource())
                .montant(event.getMontant())
                .description(event.getDescription())
                .dateVirement(event.getDateVirement())
                .type(event.getType())
                .etat(VirementState.PENDING)
                .build());
    }

    @EventHandler
    public void on(VirementStateUpdatedEvent event) {
        virementRepository.findById(event.getVirementId()).ifPresent(virement -> {
            virement.setEtat(event.getNewState());
            virementRepository.save(virement);
        });
    }

    @QueryHandler
    public List<VirementEntity> handle(GetAllVirementsQuery query) {
        return virementRepository.findAll();
    }

    @QueryHandler
    public VirementEntity handle(GetVirementByIdQuery query) {
        return virementRepository.findById(query.getVirementId())
                .orElseThrow(() -> new RuntimeException("Virement introuvable : " + query.getVirementId()));
    }
}