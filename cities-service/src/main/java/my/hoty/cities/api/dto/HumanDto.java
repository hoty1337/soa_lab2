package my.hoty.cities.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
@AllArgsConstructor
public class HumanDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private String name;

    public HumanDto() {}

}
