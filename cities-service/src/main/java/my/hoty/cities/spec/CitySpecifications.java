package my.hoty.cities.spec;

import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import my.hoty.cities.domain.City;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CitySpecifications {
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static Specification<City> byFilters(Map<String, Map<String, Object>> filters) {
        return (root, q, cb) -> {
            List<Predicate> preds = new ArrayList<>();
            if (filters == null) return cb.conjunction();
            for (var entry : filters.entrySet()) {
                String field = entry.getKey();
                Path<?> p = switch (field) {
                    case "name" -> root.get("name");
                    case "population" -> root.get("population");
                    case "government" -> root.get("government");
                    case "metersAboveSeaLevel" -> root.get("metersAboveSeaLevel");
                    case "telephoneCode" -> root.get("telephoneCode");
                    case "area" -> root.get("area");
                    case "agglomeration" -> root.get("agglomeration");
                    default -> null;
                };
                if (p == null) continue;
                Map<String,Object> ops = entry.getValue();
                for (var op : ops.entrySet()) {
                    String k = op.getKey();
                    Object v = op.getValue();
                    switch (k) {
                        case "eq"  -> preds.add(cb.equal(p, convert(p, v)));
                        case "ne"  -> preds.add(cb.notEqual(p, convert(p, v)));
                        case "gt"  -> preds.add(cb.greaterThan((Path<Comparable>)p, (Comparable)convert(p, v)));
                        case "gte" -> preds.add(cb.greaterThanOrEqualTo((Path<Comparable>)p, (Comparable)convert(p, v)));
                        case "lt"  -> preds.add(cb.lessThan((Path<Comparable>)p, (Comparable)convert(p, v)));
                        case "lte" -> preds.add(cb.lessThanOrEqualTo((Path<Comparable>)p, (Comparable)convert(p, v)));
                        case "contains" -> preds.add(cb.like(cb.lower((Path<String>)p), "%" + v.toString().toLowerCase() + "%"));
                        case "startsWith" -> preds.add(cb.like(cb.lower((Path<String>)p), v.toString().toLowerCase() + "%"));
                    }
                }
            }
            return cb.and(preds.toArray(new Predicate[0]));
        };
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static Object convert(Path<?> p, Object v) {
        Class<?> t = p.getJavaType();
        if (t.isEnum()) return Enum.valueOf((Class<Enum>)t, v.toString());
        if (t==Long.class) return Long.valueOf(v.toString());
        if (t==Integer.class) return Integer.valueOf(v.toString());
        if (t==Float.class) return Float.valueOf(v.toString());
        if (t==Double.class) return Double.valueOf(v.toString());
        return v;
    }
}
