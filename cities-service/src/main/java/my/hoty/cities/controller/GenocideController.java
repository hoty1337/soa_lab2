package my.hoty.cities.controller;

import lombok.RequiredArgsConstructor;
import my.hoty.cities.services.GenocideClientService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/genocide")
@RequiredArgsConstructor
public class GenocideController {
    private final GenocideClientService service;

    @PostMapping("/test")
    public String test() {
        return service.test();
    }
}
