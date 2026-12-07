package ma.enset.virementservice.aggregates;

import ma.enset.virementservice.clients.BeneficiaireModel;
import ma.enset.virementservice.clients.BeneficiaireRestClient;
import ma.enset.virementservice.commonapi.CreateVirementCommand;
import ma.enset.virementservice.commonapi.VirementCreatedEvent;
import ma.enset.virementservice.commonapi.VirementType;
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
    private String beneficiaireId;
    private String ribSource;
    private double montant;
    private String description;
    private Date dateVirement;
    private VirementType type;

    public VirementAggregate() {
    }

    @CommandHandler
    public VirementAggregate(CreateVirementCommand command, BeneficiaireRestClient beneficiaireRestClient) {
        // 1. Validation du montant
        if (command.getMontant() <= 0) {
            throw new IllegalArgumentException("Erreur métier : Le montant du virement doit être strictement positif !");
        }

        // 2. Vérification de l'existence du bénéficiaire via OpenFeign
        BeneficiaireModel beneficiaire;
        try {
            beneficiaire = beneficiaireRestClient.getBeneficiaireById(command.getBeneficiaireId());
        } catch (Exception e) {
            throw new IllegalArgumentException("Erreur métier : Bénéficiaire introuvable ou service indisponible !");
        }

        if (beneficiaire == null || beneficiaire.getBeneficiaryId() == null) {
            throw new IllegalArgumentException("Erreur métier : Le bénéficiaire spécifié n'existe pas !");
        }

        // 3. Émission de l'événement si tout est valide
        AggregateLifecycle.apply(new VirementCreatedEvent(
                command.getVirementId(),
                command.getBeneficiaireId(),
                command.getRibSource(),
                command.getMontant(),
                command.getDescription(),
                command.getDateVirement() != null ? command.getDateVirement() : new Date(),
                command.getType()
        ));
    }

    @EventSourcingHandler
    public void on(VirementCreatedEvent event) {
        this.virementId = event.getVirementId();
        this.beneficiaireId = event.getBeneficiaryId();
        this.ribSource = event.getRibSource();
        this.montant = event.getMontant();
        this.description = event.getDescription();
        this.dateVirement = event.getDateVirement();
        this.type = event.getType();
    }
}