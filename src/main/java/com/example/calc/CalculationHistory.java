package com.example.calc;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CalculationHistory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String formula;

    private String result;


    public void setFormula(String formula){
        this.formula = formula;
    }

    public void setResult(String result){
        this.result = result;
    }

    public String getFormula(){
        return formula;
    }

    public String getResult(){
        return result;
    }

    public Long getId(){
        return this.id;
    }
}
