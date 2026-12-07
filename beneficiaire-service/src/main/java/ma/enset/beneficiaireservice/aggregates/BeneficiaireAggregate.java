package ma.enset.beneficiaireservice.aggregates;

import ma.enset.beneficiaireservice.commonapi.CreateBeneficiaireCommand;
import ma.enset.beneficiaireservice.commonapi.BeneficiaireCreatedEvent;
import ma.enset.beneficiaireservice.commonapi.PersonType;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class BeneficiaireAggregate {

    @AggregateIdentifier
    private String beneficiaryId;
    private String nom;
    private String prenom;
    private String rib;
    private PersonType type;

    public BeneficiaireAggregate() {
    }

    @CommandHandler
    public BeneficiaireAggregate(CreateBeneficiaireCommand command) {
        if (!validateRib(command.getRib())) {
            throw new IllegalArgumentException("Erreur métier : Le RIB fourni est invalide !");
        }

        AggregateLifecycle.apply(new BeneficiaireCreatedEvent(
                command.getBeneficiaryId(),
                command.getNom(),
                command.getPrenom(),
                command.getRib(),
                command.getType()
        ));
    }

    private boolean validateRib(String rib) {
        if (rib == null || rib.length() != 24) {
            return false;
        }
        return !rib.contains("0000");
    }

    @EventSourcingHandler
    public void on(BeneficiaireCreatedEvent event) {
        this.beneficiaryId = event.getBeneficiaryId();
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.rib = event.getRib();
        this.type = event.getType();
    }
}