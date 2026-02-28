package com.clasebdll.json.repository;

import com.clasebdll.json.model.json.ProductJsonB;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductJsonBRepository extends JpaRepository<ProductJsonB, Long> {
    @Query(value = "SELECT * FROM productos_jsonb WHERE atributos->>'marca' = :marca", nativeQuery = true)
    List<ProductJsonB> findByMarca(@Param("marca") String marca);
}
