package my.hoty.cities.api.dto;

import jakarta.validation.constraints.NotBlank;

public record HumanDto(
        @NotBlank String name
) {}
