package my.hoty.cities.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
@Table(name="city")
public class City {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name="city_name")
    private String name;

    @Embedded
    @NotNull
    private Coordinates coordinates;

    @Column(name="creation_date", nullable=false)
    private Date creationDate;

    @Positive
    @NotNull
    @Column(nullable=false)
    private Float area;

    @NotNull
    @Column(nullable=false)
    private Long population;

    @Column(name="meters_above_sea_level")
    private Double metersAboveSeaLevel;

    @Min(1)
    @Max(100000)
    @NotNull
    @Column(name="telephone_code", nullable=false)
    private Long telephoneCode;

    @Column
    private Float agglomeration;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private Government government;

    @Embedded
    private Human governor;
}
