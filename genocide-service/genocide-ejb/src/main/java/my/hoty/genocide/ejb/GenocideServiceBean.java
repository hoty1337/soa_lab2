package my.hoty.genocide.ejb;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.ApplicationException;
import jakarta.ejb.Remote;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import my.hoty.cities.api.dto.CityDto;
import my.hoty.cities.api.dto.CityUpdateDto;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.KeyStore;
import java.util.LinkedHashMap;
import java.util.Map;

@Stateless
@Remote(GenocideServiceRemote.class)
public class GenocideServiceBean implements GenocideServiceRemote {

    private Client client;
    private final String base = "https://localhost:1333/cities-service";

    @PostConstruct
    private void init() {
        try {
            char[] password = "changeit".toCharArray();

            KeyStore trustStore = KeyStore.getInstance("PKCS12");
            try (InputStream is = new FileInputStream(
                    "/root/soa_lab2/certs/genocide.truststore"
            )) {
                trustStore.load(is, password);
            }

            TrustManagerFactory tmf = TrustManagerFactory.getInstance(
                    TrustManagerFactory.getDefaultAlgorithm()
            );
            tmf.init(trustStore);

            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(null, tmf.getTrustManagers(), null);

            this.client = ClientBuilder.newBuilder()
                    .sslContext(sslContext)
                    .build();

        } catch (Exception e) {
            throw new IllegalStateException("Failed to init JAX-RS client for GenocideServiceBean", e);
        }
    }

    @Override
    public String test() {
        return "test genocide";
    }

    @Override
    public CityDto kill(Long id) {
        CityDto c = get(id);

        CityUpdateDto upd = new CityUpdateDto(
                c.getName(), c.getCoordinates(), c.getArea(), 0L,
                c.getMetersAboveSeaLevel(), c.getTelephoneCode(), c.getAgglomeration(),
                c.getGovernment(), c.getGovernor()
        );
        return update(id, upd);
    }

    @Override
    public Map<String, CityDto> deport(Long fromId, Long toId) {
        if (fromId.compareTo(toId) == 0) {
            throw new IllegalArgumentException("fromId and toId cannot be the same");
        }

        CityDto from = get(fromId);
        CityDto to   = get(toId);

        long delta = from.getPopulation();

        CityUpdateDto updFrom = new CityUpdateDto(
                from.getName(), from.getCoordinates(), from.getArea(), 0L,
                from.getMetersAboveSeaLevel(), from.getTelephoneCode(), from.getAgglomeration(),
                from.getGovernment(), from.getGovernor()
        );
        CityDto newFrom = update(fromId, updFrom);

        CityUpdateDto updTo = new CityUpdateDto(
                to.getName(), to.getCoordinates(), to.getArea(), to.getPopulation() + delta,
                to.getMetersAboveSeaLevel(), to.getTelephoneCode(), to.getAgglomeration(),
                to.getGovernment(), to.getGovernor()
        );
        CityDto newTo = update(toId, updTo);

        Map<String, CityDto> resp = new LinkedHashMap<>();
        resp.put("from", newFrom);
        resp.put("to", newTo);
        return resp;
    }

    private CityDto get(Long id) {
        Response resp = client
                .target(base)
                .path("cities")
                .path(String.valueOf(id))
                .request(MediaType.APPLICATION_JSON_TYPE)
                .get();

        int status = resp.getStatus();

        if (status == 404) {
            resp.close();
            throw new NotFound();
        } else if (status == 400) {
            String body = resp.readEntity(String.class);
            resp.close();
            throw new BadReq(body);
        } else if (status >= 200 && status < 300) {
            CityDto dto = resp.readEntity(CityDto.class);
            resp.close();
            return dto;
        } else {
            String body = resp.readEntity(String.class);
            resp.close();
            throw new RuntimeException("Unexpected HTTP status " + status + ": " + body);
        }
    }

    private CityDto update(Long id, CityUpdateDto dto) {
        Response resp = client
                .target(base)
                .path("cities")
                .path(String.valueOf(id))
                .request(MediaType.APPLICATION_JSON_TYPE)
                .put(Entity.entity(dto, MediaType.APPLICATION_JSON_TYPE));

        int status = resp.getStatus();

        if (status == 404) {
            resp.close();
            throw new NotFound();
        } else if (status == 400) {
            String body = resp.readEntity(String.class);
            resp.close();
            throw new BadReq(body);
        } else if (status >= 200 && status < 300) {
            CityDto result = resp.readEntity(CityDto.class);
            resp.close();
            return result;
        } else {
            String body = resp.readEntity(String.class);
            resp.close();
            throw new RuntimeException("Unexpected HTTP status " + status + ": " + body);
        }
    }

    @ApplicationException
    public static class NotFound extends RuntimeException {}
    @ApplicationException
    public static class BadReq extends RuntimeException {
        public BadReq(String m) { super(m); }
    }
}
