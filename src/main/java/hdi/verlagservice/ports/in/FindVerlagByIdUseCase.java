package hdi.verlagservice.ports.in;

import hdi.verlagservice.domain.Verlag;

import java.util.List;

public interface FindVerlagByIdUseCase {
    List<Verlag> execute(int id);
}
