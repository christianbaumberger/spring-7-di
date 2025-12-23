package guru.springframework.spring7di.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("UAT")
@Service("FauxService")
public class FauxServiceUat implements FauxService {
    @Override
    public String dataSource() {
        return "Uat Data Source";
    }
}
