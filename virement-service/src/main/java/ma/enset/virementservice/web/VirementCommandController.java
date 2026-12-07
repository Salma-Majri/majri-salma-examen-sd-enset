package ma.enset.virementservice.web;

import lombok.AllArgsConstructor;
import ma.enset.virementservice.commonapi.CreateVirementCommand;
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
        String id = UUID.randomUUID().toString();
        return commandGateway.send(new CreateVirementCommand(
                id,
                request.getBeneficiaryId(),
                request.getRibSource(),
                request.getMontant(),
                request.getDescription(),
                request.getDateVirement() != null ? request.getDateVirement() : new Date(),
                request.getType()
        ));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception exception) {
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}