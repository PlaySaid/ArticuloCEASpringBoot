package com.udec.Articulo.adapter.databases.sql.repository;

import com.udec.Articulo.adapter.databases.sql.entity.ArticuloEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArticuloJpaRepository extends JpaRepository<ArticuloEntity, Long> {
}
