package my.hoty.cities.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
public class Coordinates {
    @Max(735)
    @NotNull
    @Column(name="x", nullable=false)
    private Long x;

    @NotNull
    @Column(name="y", nullable=false)
    private Double y;
}

