package hdi.verlagservice.application;

import hdi.verlagservice.domain.Autor;
import hdi.verlagservice.ports.in.FindAllAutorenUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AutorenHandler implements FindAllAutorenUseCase {

    @Override
    public List<Autor> execute() {
        return null;
    }
}
