package com.clasebdll.json.repository;

import com.clasebdll.json.model.json.ProductJson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProductJsonRepository extends JpaRepository<ProductJson, Long> {
}
