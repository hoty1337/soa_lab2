package my.hoty.genocide.service;

import my.hoty.genocide.api.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.*;

@Component
public class CityApiClient {
    private final RestTemplate rt;
    private final String base;

    public CityApiClient(RestTemplate rt, @Value("${city.baseUrl:https://localhost:1333/cities-service}") String base) {
        this.rt = rt; this.base = base;
    }

    public CityDto get(Long id) {
        try {
            return rt.getForObject(base + "/cities/{id}", CityDto.class, id);
        } catch (HttpClientErrorException.NotFound e) { throw new NotFound(); }
        catch (HttpClientErrorException.BadRequest e) { throw new BadReq(e.getResponseBodyAsString()); }
    }

    public CityDto update(Long id, CityUpdateDto dto) {
        try {
            ResponseEntity<CityDto> resp =
                    rt.exchange(base + "/cities/{id}", HttpMethod.PUT, new HttpEntity<>(dto), CityDto.class, id);
            return resp.getBody();
        } catch (HttpClientErrorException.NotFound e) { throw new NotFound(); }
        catch (HttpClientErrorException.BadRequest e) { throw new BadReq(e.getResponseBodyAsString()); }
    }

    public static class NotFound extends RuntimeException {}
    public static class BadReq extends RuntimeException {
        public BadReq(String m) { super(m); }
    }
}
