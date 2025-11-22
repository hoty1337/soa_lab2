package my.hoty.cities.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
public class Human {
    @NotBlank
    @Column(name="governor_name")
    private String name;
}
