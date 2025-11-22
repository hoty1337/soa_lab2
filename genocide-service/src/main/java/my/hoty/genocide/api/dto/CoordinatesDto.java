package my.hoty.genocide.api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;

public record CoordinatesDto(
        @NotNull @Max(735) Long x,
        @NotNull Double y
) {}