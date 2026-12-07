package ma.enset.beneficiaireservice.web;

import lombok.AllArgsConstructor;
import ma.enset.beneficiaireservice.query.BeneficiaireEntity;
import ma.enset.beneficiaireservice.query.GetAllBeneficiairesQuery;
import ma.enset.beneficiaireservice.query.GetBeneficiaireByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/beneficiaires")
@AllArgsConstructor
public class BeneficiaireQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<BeneficiaireEntity>> getAllBeneficiaires() {
        return queryGateway.query(
                new GetAllBeneficiairesQuery(),
                ResponseTypes.multipleInstancesOf(BeneficiaireEntity.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<BeneficiaireEntity> getBeneficiaireById(@PathVariable String id) {
        return queryGateway.query(
                new GetBeneficiaireByIdQuery(id),
                ResponseTypes.instanceOf(BeneficiaireEntity.class)
        );
    }
}