package guru.springframework.spring7di.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("PROD")
@Service("FauxService")
public class FauxServiceProd implements FauxService {
    @Override
    public String dataSource() {
        return "Prod Data Source";
    }
}
