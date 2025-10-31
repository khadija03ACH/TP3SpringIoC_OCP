package config;

import dao.DaoApi;
import dao.DaoFile;
import dao.DaoImpl;
import dao.DaoImpl2;
import dao.IDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;

@Configuration
@PropertySource("classpath:app.properties")
@ComponentScan(basePackages = {"dao", "metier"})
public class PropertyDrivenConfig {

    @Value("${dao.target}")
    private String daoTarget;

    @Bean(name = "dao")
    public IDao daoByProperty() {
        switch (daoTarget) {
            case "daoApi": return new DaoApi();              // getValue = 220
            case "daoFile": return new DaoFile();           // getValue = 180
            case "dao2": return new DaoImpl2();            // getValue = 150
            case "dao": default: return new DaoImpl();    // getValue = 100
        }
    }
}
