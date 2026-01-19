package com.notary.repository;

import com.notary.domain.ActeNotarie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActeNotarieRepository extends JpaRepository<ActeNotarie, Long> {
}
