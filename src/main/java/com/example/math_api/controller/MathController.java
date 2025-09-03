package com.example.mathapi.controller;

import com.example.mathapi.dto.OperationRequest;
import com.example.mathapi.service.MathService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

import static org.springframework.web.bind.annotation.RequestMethod.GET;
import static org.springframework.web.bind.annotation.RequestMethod.POST;

@RestController
@RequestMapping("/api/v1/math")
public class MathController {
    private final MathService service;
    public MathController(MathService service) { this.service = service; }

    private BigDecimal[] resolve(BigDecimal a, BigDecimal b, OperationRequest body) {
        BigDecimal x = a != null ? a : (body != null ? body.getA() : null);
        BigDecimal y = b != null ? b : (body != null ? body.getB() : null);
        if (x == null || y == null) throw new IllegalArgumentException("Parâmetros 'a' e 'b' são obrigatórios");
        return new BigDecimal[]{x, y};
    }

    @RequestMapping(value="/add", method={GET,POST})
    public Map<String,Object> add(@RequestParam(required=false) BigDecimal a,
                                  @RequestParam(required=false) BigDecimal b,
                                  @RequestBody(required=false) OperationRequest body) {
        var ops = resolve(a,b,body);
        return Map.of("operation","add","result", service.add(ops[0], ops[1]));
    }

    @RequestMapping(value="/sub", method={GET,POST})
    public Map<String,Object> sub(@RequestParam(required=false) BigDecimal a,
                                  @RequestParam(required=false) BigDecimal b,
                                  @RequestBody(required=false) OperationRequest body) {
        var ops = resolve(a,b,body);
        return Map.of("operation","sub","result", service.sub(ops[0], ops[1]));
    }

    @RequestMapping(value="/mul", method={GET,POST})
    public Map<String,Object> mul(@RequestParam(required=false) BigDecimal a,
                                  @RequestParam(required=false) BigDecimal b,
                                  @RequestBody(required=false) OperationRequest body) {
        var ops = resolve(a,b,body);
        return Map.of("operation","mul","result", service.mul(ops[0], ops[1]));
    }

    @RequestMapping(value="/div", method={GET,POST})
    public Map<String,Object> div(@RequestParam(required=false) BigDecimal a,
                                  @RequestParam(required=false) BigDecimal b,
                                  @RequestBody(required=false) OperationRequest body) {
        var ops = resolve(a,b,body);
        return Map.of("operation","div","result", service.div(ops[0], ops[1]));
    }

    @RequestMapping(value="/pow", method={GET,POST})
    public Map<String,Object> pow(@RequestParam(required=false) BigDecimal a,
                                  @RequestParam(required=false) BigDecimal b,
                                  @RequestBody(required=false) OperationRequest body) {
        var ops = resolve(a,b,body);
        return Map.of("operation","pow","result", service.pow(ops[0], ops[1]));
    }
}
