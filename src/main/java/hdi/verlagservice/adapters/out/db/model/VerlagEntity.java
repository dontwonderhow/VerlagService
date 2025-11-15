package hdi.verlagservice.adapters.out.db.model;

import com.opencsv.bean.CsvBindByPosition;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class VerlagEntity {
    @CsvBindByPosition( position = 0)
    int verlagID;
    @CsvBindByPosition( position = 1)
    String verlagName;
}
