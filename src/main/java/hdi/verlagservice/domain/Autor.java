package hdi.verlagservice.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class Autor {
    int autorID;
    String vorname;
    String name;
    Buch buch;
}

