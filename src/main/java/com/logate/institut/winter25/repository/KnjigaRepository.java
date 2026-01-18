package com.logate.institut.winter25.repository;

import com.logate.institut.winter25.enitity.Knjiga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KnjigaRepository extends JpaRepository<Knjiga, Integer> {
}
