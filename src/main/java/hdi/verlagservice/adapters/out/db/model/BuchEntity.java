package hdi.verlagservice.adapters.out.db.model;

import com.opencsv.bean.CsvBindByPosition;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
public class BuchEntity {
    @CsvBindByPosition( position = 0)
    int buchID;
    @CsvBindByPosition( position = 1)
    String titel;
    @CsvBindByPosition( position = 2)
    double preis;
    @CsvBindByPosition( position = 3)
    long isbn;
    @CsvBindByPosition( position = 4)
    int verlagId;
}
