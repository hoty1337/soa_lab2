package my.hoty.cities.api.mapper;

import my.hoty.cities.api.dto.*;
import my.hoty.cities.domain.*;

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
        c.setName(d.name());
        c.setCoordinates(toEntity(d.coordinates()));
        c.setCreationDate(new Date());
        c.setArea(d.area());
        c.setPopulation(d.population());
        c.setMetersAboveSeaLevel(d.metersAboveSeaLevel());
        c.setTelephoneCode(d.telephoneCode());
        c.setAgglomeration(d.agglomeration());
        c.setGovernment(d.government());
        c.setGovernor(toEntity(d.governor()));
        return c;
    }

    public static void applyUpdate(City c, CityUpdateDto d) {
        if (d.name() != null) c.setName(d.name());
        if (d.coordinates() != null) c.setCoordinates(toEntity(d.coordinates()));
        c.setArea(d.area());
        c.setPopulation(d.population());
        if (d.metersAboveSeaLevel() != null) c.setMetersAboveSeaLevel(d.metersAboveSeaLevel());
        c.setTelephoneCode(d.telephoneCode());
        if (d.agglomeration() != null) c.setAgglomeration(d.agglomeration());
        if (d.government() != null) c.setGovernment(d.government());
        if (d.governor() != null) c.setGovernor(toEntity(d.governor()));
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
        c.setX(dto.x());
        c.setY(dto.y());
        return c;
    }

    private static Human toEntity(HumanDto dto) {
        if (dto == null) return null;
        Human c = new Human();
        c.setName(dto.name());
        return c;
    }
}
