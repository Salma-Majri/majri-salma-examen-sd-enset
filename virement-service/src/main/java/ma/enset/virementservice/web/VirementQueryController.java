package ma.enset.virementservice.web;

import lombok.AllArgsConstructor;
import ma.enset.virementservice.query.GetAllVirementsQuery;
import ma.enset.virementservice.query.GetVirementByIdQuery;
import ma.enset.virementservice.query.VirementEntity;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/virements")
@AllArgsConstructor
public class VirementQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<VirementEntity>> getAllVirements() {
        return queryGateway.query(
                new GetAllVirementsQuery(),
                ResponseTypes.multipleInstancesOf(VirementEntity.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<VirementEntity> getVirementById(@PathVariable String id) {
        return queryGateway.query(
                new GetVirementByIdQuery(id),
                ResponseTypes.instanceOf(VirementEntity.class)
        );
    }
}