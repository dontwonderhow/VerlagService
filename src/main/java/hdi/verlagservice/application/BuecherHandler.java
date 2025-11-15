package hdi.verlagservice.application;

import hdi.verlagservice.domain.Buch;
import hdi.verlagservice.ports.in.FindAllBuecherUseCase;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BuecherHandler implements FindAllBuecherUseCase {
    @Override
    public List<Buch> execute() {
        return null;
    }
}
