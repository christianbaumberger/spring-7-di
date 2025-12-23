package guru.springframework.spring7di.controllers;

import guru.springframework.spring7di.services.FauxService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;

@Controller
public class FauxController {
    private final FauxService fauxService;

    public FauxController(@Qualifier("FauxService") FauxService fauxService) {
        this.fauxService = fauxService;
    }

    public String getMessage() {
        return fauxService.dataSource();
    }
}
