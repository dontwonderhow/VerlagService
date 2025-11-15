package hdi.verlagservice.adapters.in.web.mapper;
import hdi.verlagservice.adapters.in.model.AutorResponse;
import hdi.verlagservice.domain.Autor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AutorMapper {
    @Mapping(target = "buchID", source = "buch.buchID")
    AutorResponse toResponse(Autor autor);
}
