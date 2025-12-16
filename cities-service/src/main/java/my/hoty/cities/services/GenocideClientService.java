package my.hoty.cities.services;

import lombok.RequiredArgsConstructor;
import my.hoty.genocide.ejb.GenocideServiceRemote;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GenocideClientService {
    private final GenocideServiceRemote ejb;

    public String test() {
        return ejb.test();
    }
}
