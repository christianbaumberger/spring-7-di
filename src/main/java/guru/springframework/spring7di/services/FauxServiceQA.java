package guru.springframework.spring7di.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("QA")
@Service("FauxService")
public class FauxServiceQA implements FauxService {
    @Override
    public String dataSource() {
        return "QA Data Source";
    }
}
