package ma.enset.virementservice.web;

import lombok.AllArgsConstructor;
import ma.enset.virementservice.commonapi.CreateVirementCommand;
import ma.enset.virementservice.commonapi.UpdateVirementStateCommand;
import ma.enset.virementservice.commonapi.VirementState;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/virements")
@AllArgsConstructor
public class VirementCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String> createVirement(@RequestBody CreateVirementRequestDTO request) {
        return commandGateway.send(new CreateVirementCommand(
                UUID.randomUUID().toString(),
                request.getBeneficiaryId(),
                request.getRibSource(),
                request.getMontant(),
                request.getDescription(),
                request.getDateVirement() != null ? request.getDateVirement() : new Date(),
                request.getType()));
    }

    @PutMapping("/{id}/etat")
    public CompletableFuture<Object> updateEtat(@PathVariable("id") String id,
                                                @RequestParam("etat") VirementState etat) {
        return commandGateway.send(new UpdateVirementStateCommand(id, etat));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception exception) {
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}