package com.jose.evaluation.api.repository;

import com.jose.evaluation.api.models.TASmsDetalle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TASDetalle extends JpaRepository<TASDetalle,Long> {

    List<TASmsDetalle> findAllByDate(LocalDate date);
}
