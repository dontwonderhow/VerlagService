package hdi.verlagservice.adapters.in.web;

import hdi.verlagservice.adapters.in.VerlagApi;
import hdi.verlagservice.adapters.in.model.AutorResponse;
import hdi.verlagservice.adapters.in.model.BuchResponse;
import hdi.verlagservice.adapters.in.model.VerlagResponse;
import hdi.verlagservice.adapters.in.web.mapper.AutorMapper;
import hdi.verlagservice.ports.in.FindAllAutorenUseCase;
import hdi.verlagservice.ports.in.FindAllBuecherUseCase;
import hdi.verlagservice.ports.in.FindAllVerlaegeUseCase;
import hdi.verlagservice.ports.in.FindVerlagByIdUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class VerlagApiControllerImpl implements VerlagApi {

    private final FindAllAutorenUseCase findAllAutorenUseCase;
    private final FindAllBuecherUseCase findAllBuecherUseCase;
    private final FindAllVerlaegeUseCase findAllVerlaegeUseCase;
    private final FindVerlagByIdUseCase findVerlagByIdUseCase;
    private final AutorMapper autorenMapper;

    @Override
    public ResponseEntity<List<AutorResponse>> autorenGet() {
        return ResponseEntity.ok(findAllAutorenUseCase.execute().stream().map(autorenMapper::toResponse).toList());
    }

    @Override
    public ResponseEntity<List<BuchResponse>> buecherGet() {
        return null;
    }

    @Override
    public ResponseEntity<List<VerlagResponse>> verlaegeGet() {
        return null;
    }

    @Override
    public ResponseEntity<List<VerlagResponse>> verlaegeIdGet(Integer id) {
        return null;
    }
}
