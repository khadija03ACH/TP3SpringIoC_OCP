package config;

import dao.DaoApi;
import dao.DaoFile;
import dao.DaoImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DaoAliasConfig {

    // Exemple : aliaser "dao" vers DaoApi
    @Bean(name = "dao")
    public dao.IDao daoAlias() {
        return new DaoApi(); // ou return new DaoFile(); ou new DaoImpl();
    }

    // Variante recommandée si tu veux récupérer bean existant du contexte :
    // @Bean(name="dao")
    // public dao.IDao daoAlias(DaoApi daoApi) {
    //     return daoApi;
    // }
}
