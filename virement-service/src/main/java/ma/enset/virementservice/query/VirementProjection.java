package ma.enset.virementservice.query;

import lombok.AllArgsConstructor;
import ma.enset.virementservice.commonapi.VirementCreatedEvent;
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
        VirementEntity entity = VirementEntity.builder()
                .virementId(event.getVirementId())
                .beneficiaryId(event.getBeneficiaryId())
                .ribSource(event.getRibSource())
                .montant(event.getMontant())
                .description(event.getDescription())
                .dateVirement(event.getDateVirement())
                .type(event.getType())
                .build();
        virementRepository.save(entity);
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