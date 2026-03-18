package com.example.calc;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoryRepository extends JpaRepository<CalculationHistory, Long>{
    List<CalculationHistory> findAllByOrderByIdDesc();
}