package com.example.calc;


import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalcController {

    @Autowired
    private HistoryRepository historyRepository;


    @GetMapping("/")
    public String index(Model model){
        System.out.println("Index method called!");
        model.addAttribute("histories", historyRepository.findAllByOrderByIdDesc());
        return "index";
    }

    @PostMapping("/calculate")
    public ResponseEntity<?> calculate(
            @RequestParam(value = "num1", required = false) Double num1,
            @RequestParam(value = "num2", required = false) Double num2,
            @RequestParam(value = "op", required = false) String op){

        if(num1 == null || num2 == null || op == null){
            return ResponseEntity.badRequest().body("数値入力しろや！");
        }

        try{
            double result = switch(op){
                case "add" -> num1 + num2;
                case "sub" -> num1 - num2;
                case "mul" -> num1 * num2;
                case "div" -> {
                    if(num2==0) throw new ArithmeticException("0除算エラー");
                    yield num1 / num2;
                }
                default -> throw new IllegalArgumentException("不正な演算子:" + op);
            };

            CalculationHistory history = new CalculationHistory();
            String symbol = switch(op){
                case "add" -> "+"; case "sub" -> "-"; case "mul" -> "×"; case "div" -> "÷";
                default -> "?";
            };

            history.setFormula(num1 + " " + symbol + " " + num2);
            history.setResult(String.valueOf(result));

            CalculationHistory saved = historyRepository.save(history);

            Map<String, Object> response = new HashMap<>();
            response.put("result", result);
            response.put("id", saved.getId());

            return ResponseEntity.ok(response);

        } catch(ArithmeticException e){
            return ResponseEntity.badRequest().body("0で割れるわけねぇだろうが!");
        } catch(Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PostMapping("/clear-history")
    public String clearHistory(){
        historyRepository.deleteAll();
        
        return "redirect:/";
    }

    @PostMapping("/delete-history-item")
    public String deleteHistoryItem(@RequestParam("id") Long id){
        historyRepository.deleteById(id);

        return "redirect:/";
    }
}
