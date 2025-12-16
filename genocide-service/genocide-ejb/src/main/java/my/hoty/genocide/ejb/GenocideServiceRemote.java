package my.hoty.genocide.ejb;

import jakarta.ejb.Remote;
import my.hoty.cities.api.dto.CityDto;

import java.util.Map;

@Remote
public interface GenocideServiceRemote {
    CityDto kill(Long id);
    Map<String, CityDto> deport(Long fromId, Long toId);
    String test();
}
