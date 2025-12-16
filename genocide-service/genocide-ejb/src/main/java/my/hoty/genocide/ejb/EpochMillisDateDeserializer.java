package my.hoty.genocide.ejb;

import jakarta.json.bind.serializer.DeserializationContext;
import jakarta.json.bind.serializer.JsonbDeserializer;
import jakarta.json.stream.JsonParser;

import java.lang.reflect.Type;
import java.util.Date;

public class EpochMillisDateDeserializer implements JsonbDeserializer<Date> {

    @Override
    public Date deserialize(JsonParser parser,
                            DeserializationContext ctx,
                            Type rtType) {
        long millis = parser.getLong(); // 1764979475060
        return new Date(millis);
    }
}