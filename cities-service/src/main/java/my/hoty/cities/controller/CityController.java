package my.hoty.cities.controller;

import my.hoty.cities.api.dto.*;
import my.hoty.cities.api.mapper.CityMapper;
import my.hoty.cities.domain.City;
import my.hoty.cities.repo.CityRepository;
import my.hoty.cities.spec.CitySpecifications;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.*;

@RestController
@RequestMapping("/cities")
public class CityController {
    private final CityRepository repo;

    public CityController(CityRepository repo) { this.repo = repo; }

    @GetMapping
    public ResponseEntity<CitiesPageResponse> list(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "size", defaultValue = "20") int size) {
        Page<City> p = repo.findAll(PageRequest.of(page - 1, size));
        Page<CityDto> mapped = p.map(CityMapper::toDto);
        return ResponseEntity.ok(CitiesPageResponse.of(mapped, List.of()));
    }

    @PostMapping
    public ResponseEntity<CityDto> create(@Valid @RequestBody CityCreateDto dto) {
        City saved = repo.save(CityMapper.toEntity(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(CityMapper.toDto(saved));
    }

    @PostMapping("/query")
    public ResponseEntity<CitiesPageResponse> query(@RequestBody Map<String, Object> body) {
        int page = ((Number) body.getOrDefault("page", 1)).intValue();
        int size = ((Number) body.getOrDefault("size", 20)).intValue();
        @SuppressWarnings("unchecked")
        List<String> sort = (List<String>) body.getOrDefault("sort", List.of());

        Sort srt = Sort.unsorted();
        for (String s : sort) {
            srt = srt.and(s.startsWith("-")
                    ? Sort.by(Sort.Direction.DESC, s.substring(1))
                    : Sort.by(Sort.Direction.ASC, s));
        }
        Pageable pageable = PageRequest.of(page - 1, size, srt);

        @SuppressWarnings("unchecked")
        Map<String, Map<String, Object>> filters =
                (Map<String, Map<String, Object>>) body.get("filters");

        Specification<City> spec = CitySpecifications.byFilters(filters);
        Page<CityDto> mapped = repo.findAll(spec, pageable).map(CityMapper::toDto);
        return ResponseEntity.ok(CitiesPageResponse.of(mapped, sort));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CityDto> get(@PathVariable("id") Long id) {
        return repo.findById(id)
                .map(c -> ResponseEntity.ok(CityMapper.toDto(c)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id, @Valid @RequestBody CityUpdateDto dto) {
        return repo.findById(id).<ResponseEntity<?>>map(c -> {
            CityMapper.applyUpdate(c, dto);
            return ResponseEntity.ok(CityMapper.toDto(repo.save(c)));
        }).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if (!repo.existsById(id)) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/by-name")
    public ResponseEntity<CitiesPageResponse> byName(
            @RequestParam(value = "q") String q,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "size", defaultValue = "20") int size) {
        Page<CityDto> mapped = repo.findByNameContains(q, PageRequest.of(page - 1, size)).map(CityMapper::toDto);
        return ResponseEntity.ok(CitiesPageResponse.of(mapped, List.of()));
    }

    @GetMapping("/by-name-prefix")
    public ResponseEntity<CitiesPageResponse> byNamePrefix(
            @RequestParam(value = "q") String q,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "size", defaultValue = "20") int size) {
        Page<CityDto> mapped = repo.findByNamePrefix(q, PageRequest.of(page - 1, size)).map(CityMapper::toDto);
        return ResponseEntity.ok(CitiesPageResponse.of(mapped, List.of()));
    }

    @GetMapping("/statistics/meters-above-sea-level")
    public List<Map<String, Object>> statsMasl() {
        return repo.groupByMasl().stream().map(a -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("metersAboveSeaLevel", a[0]);
            m.put("count", ((Number) a[1]).intValue());
            return m;
        }).toList();
    }
}
