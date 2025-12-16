package my.hoty.cities.config;

import my.hoty.genocide.ejb.GenocideServiceRemote;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.util.Hashtable;

@Configuration
public class EjbClientConfig {

    @Bean
    public Context wildFlyContext() throws NamingException {
        Hashtable<String, Object> props = new Hashtable<>();

        props.put(Context.INITIAL_CONTEXT_FACTORY,
                "org.wildfly.naming.client.WildFlyInitialContextFactory");

        props.put(Context.PROVIDER_URL, "http-remoting://localhost:8080");

        return new InitialContext(props);
    }

    @Bean
    public GenocideServiceRemote genocideServiceRemote(Context wildFlyContext) throws NamingException {
        String jndiName =
                "ejb:/genocide-ejb-1.0.0/GenocideServiceBean!my.hoty.genocide.ejb.GenocideServiceRemote";

        return (GenocideServiceRemote) wildFlyContext.lookup(jndiName);
    }
}
