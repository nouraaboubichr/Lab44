package config;

import dao.DaoApi;
import dao.IDao;
import org.springframework.context.annotation.*;

@Configuration
@Profile("alias")
public class DaoAliasConfig {
    @Bean(name = "dao")
    @Primary
    public IDao daoAlias(DaoApi target) {
        return target;
    }
}
