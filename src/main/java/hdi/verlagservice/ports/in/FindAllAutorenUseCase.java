package hdi.verlagservice.ports.in;

import hdi.verlagservice.domain.Autor;

import java.util.List;

public interface FindAllAutorenUseCase {
    List<Autor> execute();
}
