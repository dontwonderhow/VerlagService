package hdi.verlagservice.ports.in;

import hdi.verlagservice.domain.Buch;

import java.util.List;

public interface FindAllBuecherUseCase {
    List<Buch> execute();
}
