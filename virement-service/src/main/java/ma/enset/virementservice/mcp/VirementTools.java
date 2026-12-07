package ma.enset.virementservice.mcp;

import ma.enset.virementservice.query.VirementEntity;
import ma.enset.virementservice.query.VirementRepository;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class VirementTools {

    private final VirementRepository repository;

    public VirementTools(VirementRepository repository) {
        this.repository = repository;
    }

    @Tool(description = "Retourne la liste de tous les virements avec leur état")
    public List<VirementEntity> getAllVirements() {
        return repository.findAll();
    }

    @Bean
    public static ToolCallbackProvider virementToolProvider(@org.springframework.context.annotation.Lazy VirementTools tools) {
        return MethodToolCallbackProvider.builder().toolObjects(tools).build();
    }
}