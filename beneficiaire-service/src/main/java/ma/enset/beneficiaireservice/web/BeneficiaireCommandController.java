package ma.enset.beneficiaireservice.web;

import lombok.AllArgsConstructor;
import ma.enset.beneficiaireservice.commonapi.CreateBeneficiaireCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/beneficiaires")
@AllArgsConstructor
public class BeneficiaireCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String> createBeneficiaire(@RequestBody CreateBeneficiaireRequestDTO request) {
        String id = UUID.randomUUID().toString();
        return commandGateway.send(new CreateBeneficiaireCommand(
                id,
                request.getNom(),
                request.getPrenom(),
                request.getRib(),
                request.getType()
        ));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception exception) {
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}