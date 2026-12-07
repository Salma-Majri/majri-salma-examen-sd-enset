package ma.enset.virementservice.aggregates;

import ma.enset.virementservice.clients.BeneficiaireModel;
import ma.enset.virementservice.clients.BeneficiaireRestClient;
import ma.enset.virementservice.commonapi.*;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.Date;

@Aggregate
public class VirementAggregate {

    @AggregateIdentifier
    private String virementId;
    private double montant;
    private VirementState etat;

    public VirementAggregate() {
    }

    @CommandHandler
    public VirementAggregate(CreateVirementCommand command, BeneficiaireRestClient client) {
        if (command.getMontant() <= 100) {
            throw new IllegalArgumentException("Erreur métier : Le montant doit être strictement supérieur à 100 DH !");
        }
        if (!isSoldeSuffisant(command.getRibSource(), command.getMontant())) {
            throw new IllegalArgumentException("Erreur métier : Solde insuffisant !");
        }

        BeneficiaireModel beneficiaire;
        try {
            beneficiaire = client.getBeneficiaireById(command.getBeneficiaryId());
        } catch (Exception e) {
            throw new IllegalArgumentException("Erreur métier : Bénéficiaire introuvable ou service indisponible !");
        }
        if (beneficiaire == null || beneficiaire.getBeneficiaryId() == null) {
            throw new IllegalArgumentException("Erreur métier : Le bénéficiaire spécifié n'existe pas !");
        }

        AggregateLifecycle.apply(new VirementCreatedEvent(
                command.getVirementId(),
                command.getBeneficiaryId(),
                command.getRibSource(),
                command.getMontant(),
                command.getDescription(),
                command.getDateVirement() != null ? command.getDateVirement() : new Date(),
                command.getType()));
    }

    @CommandHandler
    public void handle(UpdateVirementStateCommand command) {
        if (etat != VirementState.PENDING || command.getNewState() == VirementState.PENDING) {
            throw new IllegalStateException("Transition interdite : " + etat + " -> " + command.getNewState());
        }
        AggregateLifecycle.apply(new VirementStateUpdatedEvent(command.getVirementId(), command.getNewState()));
    }

    @EventSourcingHandler
    public void on(VirementCreatedEvent event) {
        this.virementId = event.getVirementId();
        this.montant = event.getMontant();
        this.etat = VirementState.PENDING;
    }

    @EventSourcingHandler
    public void on(VirementStateUpdatedEvent event) {
        this.etat = event.getNewState();
    }

    // Simulation du service de vérification du solde
    private boolean isSoldeSuffisant(String rib, double montant) {
        double solde = 10000;
        return montant <= solde;
    }
}