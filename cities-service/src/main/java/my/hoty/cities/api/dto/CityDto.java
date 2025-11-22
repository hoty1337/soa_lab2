package my.hoty.cities.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import my.hoty.cities.domain.Government;

import java.util.Date;

public record CityDto(
        @NotNull @Min(1) Long id,
        @NotBlank String name,
        @Valid @NotNull CoordinatesDto coordinates,
        @NotNull Date creationDate,
        @Min(1) float area,
        @Min(0) long population,
        Double metersAboveSeaLevel,
        @Min(1) @Max(100000) long telephoneCode,
        Float agglomeration,
        @NotNull Government government,
        @Valid @NotNull HumanDto governor
) {}