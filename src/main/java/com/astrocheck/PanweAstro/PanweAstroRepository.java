package com.astrocheck.PanweAstro;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PanweAstroRepository extends JpaRepository<PanweAstro, Long> {
    java.util.List<PanweAstro> findByElement(String element);
    // find by element e.g. "Fire", "Water"
}
