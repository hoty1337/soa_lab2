package my.hoty.cities.repo;

import my.hoty.cities.domain.City;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CityRepository extends JpaRepository<City, Long>, JpaSpecificationExecutor<City> {

    @Query("select c from City c where lower(c.name) like lower(concat('%', :q, '%'))")
    Page<City> findByNameContains(@Param("q") String q, Pageable pageable);

    @Query("select c from City c where lower(c.name) like lower(concat(:q, '%'))")
    Page<City> findByNamePrefix(@Param("q") String q, Pageable pageable);

    @Query("select c.metersAboveSeaLevel as m, count(c) as cnt from City c group by m")
    List<Object[]> groupByMasl();
}
