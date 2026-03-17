package com.portfolio.repository;

import com.portfolio.model.Hisse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HisseRepository extends JpaRepository<Hisse, Long> {}
