package guru.springframework.spring7di.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile({"DEV", "default"})
@Service("FauxService")
public class FauxServiceDev implements FauxService {
    @Override
    public String dataSource() {
        return "Dev Data Source";
    }
}
