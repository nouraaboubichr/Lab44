package config;

import dao.IDao;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;

@Configuration
@Profile("primary")
public class PrimaryConfig {
    @Bean("primaryDao")
    @Primary
    public IDao primaryDao(@Qualifier("dao2") IDao target) {
        return target;
    }
}
