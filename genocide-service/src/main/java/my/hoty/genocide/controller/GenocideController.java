package my.hoty.genocide.controller;

import my.hoty.genocide.service.CityApiClient;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/genocide")
public class GenocideController {
    private final CityApiClient api;

    public GenocideController(CityApiClient api) { this.api = api; }

    @PostMapping("/kill/{id}")
    public ResponseEntity<?> kill(@PathVariable("id") Long id) {
        CityDto c = api.get(id);

        CityUpdateDto upd = new CityUpdateDto(
                c.name(), c.coordinates(), c.area(), 0L,
                c.metersAboveSeaLevel(), c.telephoneCode(), c.agglomeration(),
                c.government(), c.governor()
        );
        CityDto updated = api.update(id, upd);
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/deport/{fromId}/{toId}")
    public ResponseEntity<?> deport(@PathVariable("fromId") Long fromId,
                                    @PathVariable("toId")   Long toId) {
        if (fromId.compareTo(toId) == 0) {
            throw new IllegalArgumentException("fromId and toId cannot be the same");
        }
        CityDto from = api.get(fromId);
        CityDto to   = api.get(toId);

        long delta = from.population();

        CityUpdateDto updFrom = new CityUpdateDto(
                from.name(), from.coordinates(), from.area(), 0L,
                from.metersAboveSeaLevel(), from.telephoneCode(), from.agglomeration(),
                from.government(), from.governor()
        );
        CityDto newFrom = api.update(fromId, updFrom);

        CityUpdateDto updTo = new CityUpdateDto(
                to.name(), to.coordinates(), to.area(), to.population() + delta,
                to.metersAboveSeaLevel(), to.telephoneCode(), to.agglomeration(),
                to.government(), to.governor()
        );
        CityDto newTo = api.update(toId, updTo);

        Map<String,Object> resp = new LinkedHashMap<>();
        resp.put("from", newFrom);
        resp.put("to", newTo);
        return ResponseEntity.ok(resp);
    }
}
