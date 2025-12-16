package my.hoty.cities.api.mapper;

import my.hoty.cities.api.dto.*;
import my.hoty.cities.domain.City;
import my.hoty.cities.domain.Coordinates;
import my.hoty.cities.domain.Human;

import java.util.Date;

public class CityMapper {
    public static CityDto toDto(City c) {
        return new CityDto(
                c.getId(), c.getName(),
                toDto(c.getCoordinates()),
                c.getCreationDate(),
                c.getArea(), c.getPopulation(), c.getMetersAboveSeaLevel(),
                c.getTelephoneCode(), c.getAgglomeration(), c.getGovernment(),
                toDto(c.getGovernor())
        );
    }

    public static City toEntity(CityCreateDto d) {
        City c = new City();
        c.setName(d.getName());
        c.setCoordinates(toEntity(d.getCoordinates()));
        c.setCreationDate(new Date());
        c.setArea(d.getArea());
        c.setPopulation(d.getPopulation());
        c.setMetersAboveSeaLevel(d.getMetersAboveSeaLevel());
        c.setTelephoneCode(d.getTelephoneCode());
        c.setAgglomeration(d.getAgglomeration());
        c.setGovernment(d.getGovernment());
        c.setGovernor(toEntity(d.getGovernor()));
        return c;
    }

    public static void applyUpdate(City c, CityUpdateDto d) {
        if (d.getName() != null) c.setName(d.getName());
        if (d.getCoordinates() != null) c.setCoordinates(toEntity(d.getCoordinates()));
        c.setArea(d.getArea());
        c.setPopulation(d.getPopulation());
        if (d.getMetersAboveSeaLevel() != null) c.setMetersAboveSeaLevel(d.getMetersAboveSeaLevel());
        c.setTelephoneCode(d.getTelephoneCode());
        if (d.getAgglomeration() != null) c.setAgglomeration(d.getAgglomeration());
        if (d.getGovernment() != null) c.setGovernment(d.getGovernment());
        if (d.getGovernor() != null) c.setGovernor(toEntity(d.getGovernor()));
    }

    private static CoordinatesDto toDto(Coordinates c) {
        if (c == null) return null;
        return new CoordinatesDto(c.getX(), c.getY());
    }

    private static HumanDto toDto(Human h) {
        if (h == null) return null;
        return new HumanDto(h.getName());
    }

    private static Coordinates toEntity(CoordinatesDto dto) {
        if (dto == null) return null;
        Coordinates c = new Coordinates();
        c.setX(dto.getX());
        c.setY(dto.getY());
        return c;
    }

    private static Human toEntity(HumanDto dto) {
        if (dto == null) return null;
        Human c = new Human();
        c.setName(dto.getName());
        return c;
    }
}
