package my.hoty.cities.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import my.hoty.cities.domain.Government;

public record CityCreateDto(
        @NotBlank String name,
        @Valid @NotNull CoordinatesDto coordinates,
        @Min(1) float area,
        @Min(0) long population,
        Double metersAboveSeaLevel,
        @Min(1) @Max(100000) long telephoneCode,
        Float agglomeration,
        @NotNull Government government,
        @Valid @NotNull HumanDto governor
) {}