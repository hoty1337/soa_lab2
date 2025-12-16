package my.hoty.genocide.service;

import my.hoty.genocide.ejb.GenocideServiceRemote;
import my.hoty.cities.api.dto.CityDto;

import org.springframework.stereotype.Service;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.util.Map;

@Service
public class GenocideService {

    private final GenocideServiceRemote ejb;

    public GenocideService() {
        try {
            InitialContext ctx = new InitialContext();
            this.ejb = (GenocideServiceRemote) ctx.lookup(
                    "java:global/genocide-ejb-1.0.0/GenocideServiceBean!my.hoty.genocide.ejb.GenocideServiceRemote"
            );
        } catch (NamingException e) {
            throw new IllegalStateException("Cannot lookup GenocideServiceRemote EJB", e);
        }
    }

    public CityDto kill(Long id) {
        return ejb.kill(id);
    }

    public Map<String, CityDto> deport(Long fromId, Long toId) {
        return ejb.deport(fromId, toId);
    }
}
