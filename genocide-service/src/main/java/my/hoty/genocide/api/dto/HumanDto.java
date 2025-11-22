package my.hoty.genocide.api.dto;

import jakarta.validation.constraints.NotBlank;

public record HumanDto(
        @NotBlank String name
) {}
