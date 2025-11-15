package hdi.verlagservice.domain;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class Buch {
    int buchID;
    String titel;
    BigDecimal preis;
    long isbn;
    Verlag verlag;
}
