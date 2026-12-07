package ma.enset.beneficiaireservice.query;

import lombok.AllArgsConstructor;
import ma.enset.beneficiaireservice.commonapi.BeneficiaireCreatedEvent;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BeneficiaireProjection {

    private final BeneficiaireRepository beneficiaireRepository;

    @EventHandler
    public void on(BeneficiaireCreatedEvent event) {
        BeneficiaireEntity entity = BeneficiaireEntity.builder()
                .beneficiaryId(event.getBeneficiaryId())
                .nom(event.getNom())
                .prenom(event.getPrenom())
                .rib(event.getRib())
                .type(event.getType())
                .build();
        beneficiaireRepository.save(entity);
    }

    @QueryHandler
    public List<BeneficiaireEntity> handle(GetAllBeneficiairesQuery query) {
        return beneficiaireRepository.findAll();
    }

    @QueryHandler
    public BeneficiaireEntity handle(GetBeneficiaireByIdQuery query) {
        return beneficiaireRepository.findById(query.getBeneficiaryId())
                .orElseThrow(() -> new RuntimeException("Bénéficiaire introuvable : " + query.getBeneficiaryId()));
    }
}