package config;

import dao.IDao;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import java.util.Map;

@Configuration
@Profile({"default", "property"})
@PropertySource("classpath:app.properties")
public class PropertyDrivenConfig {
    @Value("${dao.target:dao}")
    private String target;

    @Bean("selectedDao")
    @Primary
    @DependsOn("propertySourcesPlaceholderConfigurer")
    public IDao selectedDao(@Qualifier("candidate") Map<String, IDao> candidates) {
        IDao bean = candidates.get(target);
        if (bean == null) {
            throw new IllegalArgumentException("Implémentation inconnue : " + target
                    + " (dao|dao2|daoFile|daoApi)");
        }
        return bean;
    }

    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        return new PropertySourcesPlaceholderConfigurer();
    }
}
