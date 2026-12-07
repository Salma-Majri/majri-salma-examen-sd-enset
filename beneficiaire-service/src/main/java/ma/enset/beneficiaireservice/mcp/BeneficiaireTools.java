package ma.enset.beneficiaireservice.mcp;

import ma.enset.beneficiaireservice.query.BeneficiaireEntity;
import ma.enset.beneficiaireservice.query.BeneficiaireRepository;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class BeneficiaireTools {

    private final BeneficiaireRepository repository;

    public BeneficiaireTools(BeneficiaireRepository repository) {
        this.repository = repository;
    }

    @Tool(description = "Retourne la liste de tous les bénéficiaires")
    public List<BeneficiaireEntity> getAllBeneficiaires() {
        return repository.findAll();
    }

    @Bean
    public static ToolCallbackProvider beneficiaireToolProvider(@org.springframework.context.annotation.Lazy BeneficiaireTools tools) {
        return MethodToolCallbackProvider.builder().toolObjects(tools).build();
    }
}