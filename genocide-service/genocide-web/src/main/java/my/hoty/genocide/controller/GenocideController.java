package my.hoty.genocide.controller;

import my.hoty.cities.api.dto.CityDto;
import my.hoty.genocide.service.GenocideService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/genocide")
public class GenocideController {

    private final GenocideService genocideService;

    public GenocideController(GenocideService genocideService) {
        this.genocideService = genocideService;
    }

    @PostMapping("/kill/{id}")
    public ResponseEntity<?> kill(@PathVariable("id") Long id) {
        CityDto updated = genocideService.kill(id);
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/deport/{fromId}/{toId}")
    public ResponseEntity<?> deport(@PathVariable("fromId") Long fromId,
                                    @PathVariable("toId")   Long toId) {
        Map<String, CityDto> result = genocideService.deport(fromId, toId);
        return ResponseEntity.ok(result);
    }
}
