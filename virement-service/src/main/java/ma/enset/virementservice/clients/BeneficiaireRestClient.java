package ma.enset.virementservice.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "beneficiaire-service", url = "http://localhost:8081")
public interface BeneficiaireRestClient {
    @GetMapping("/queries/beneficiaires/{id}")
    BeneficiaireModel getBeneficiaireById(@PathVariable("id") String id);
}