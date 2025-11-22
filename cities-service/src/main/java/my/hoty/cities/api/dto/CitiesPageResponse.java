package my.hoty.cities.api.dto;

import org.springframework.data.domain.Page;
import java.util.List;

public record CitiesPageResponse(List<CityDto> data, int page, int size, int totalPages, long totalElements, List<String> sort) {
    public static CitiesPageResponse of(Page<CityDto> pg, List<String> sort) {
        return new CitiesPageResponse(
                pg.getContent(),
                pg.getNumber() + 1,
                pg.getSize(),
                pg.getTotalPages(),
                pg.getTotalElements(),
                sort);
    }
}
