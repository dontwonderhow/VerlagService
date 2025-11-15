package hdi.verlagservice.ports.in;

import hdi.verlagservice.domain.Buch;
import hdi.verlagservice.domain.Verlag;

import java.util.List;

public interface FindAllVerlaegeUseCase {
    List<Verlag> execute();
}
