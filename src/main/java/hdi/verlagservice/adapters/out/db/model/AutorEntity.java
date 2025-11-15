package hdi.verlagservice.adapters.out.db.model;

import com.opencsv.bean.CsvBindByPosition;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class AutorEntity {
    @CsvBindByPosition( position = 0)
    int autorID;
    @CsvBindByPosition( position = 1)
    String vorname;
    @CsvBindByPosition( position = 2)
    String name;
    @CsvBindByPosition( position = 3)
    int buchID;
}
