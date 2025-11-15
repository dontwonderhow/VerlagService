package hdi.verlagservice.application;

import hdi.verlagservice.domain.Verlag;
import hdi.verlagservice.ports.in.FindAllVerlaegeUseCase;
import hdi.verlagservice.ports.in.FindVerlagByIdUseCase;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VerlagHandler implements FindAllVerlaegeUseCase, FindVerlagByIdUseCase {
    @Override
    public List<Verlag> execute() {
        return null;
    }

    @Override
    public List<Verlag> execute(int id) {
        return null;
    }
}
