package my.hoty.cities.api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
@AllArgsConstructor
public class CoordinatesDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull
    @Max(735)
    private Long x;

    @NotNull
    private Double y;

    public CoordinatesDto() {
    }

}
