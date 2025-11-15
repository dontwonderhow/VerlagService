package hdi.verlagservice.domain;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class Verlag {
    int verlagID;
    String verlagName;
}
