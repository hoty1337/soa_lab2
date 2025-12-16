package my.hoty.cities.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import my.hoty.cities.domain.Government;

import java.io.Serializable;

@Setter
@Getter
@AllArgsConstructor
public class CityCreateDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private String name;

    @Valid
    @NotNull
    private CoordinatesDto coordinates;

    @Min(1)
    private float area;

    @Min(0)
    private long population;

    private Double metersAboveSeaLevel;

    @Min(1)
    @Max(100000)
    private long telephoneCode;

    private Float agglomeration;

    @NotNull
    private Government government;

    @Valid
    @NotNull
    private HumanDto governor;

    public CityCreateDto() {}

}
