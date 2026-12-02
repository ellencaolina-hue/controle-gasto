package com.exemplo.gastos.controller;

import com.exemplo.gastos.model.Gasto;
import com.exemplo.gastos.repository.GastoRepository;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/gastos")
public class GastoController {

    private final GastoRepository repository;

    public GastoController(GastoRepository repository) {
        this.repository = repository;
    }

    private void carregarDados(Model model) {
        var gastos = repository.findAll();

        BigDecimal total = gastos.stream()
                .map(Gasto::getValor)
                .filter(valor -> valor != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        model.addAttribute("gastos", gastos);
        model.addAttribute("total", total);
    }

    @GetMapping
    public String listar(Model model) {
        carregarDados(model);
        model.addAttribute("gasto", new Gasto());
        return "gastos/index";
    }

    @PostMapping
    public String criar(
            @Valid @ModelAttribute("gasto") Gasto gasto,
            BindingResult resultado,
            Model model) {

        if (resultado.hasErrors()) {
            carregarDados(model);
            return "gastos/index :: conteudo";
        }

        repository.save(gasto);

        carregarDados(model);
        model.addAttribute("gasto", new Gasto());

        return "gastos/index :: conteudo";
    }

    @DeleteMapping("/{id}")
    public String excluir(
            @PathVariable Long id,
            Model model) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
        }

        carregarDados(model);
        model.addAttribute("gasto", new Gasto());

        return "gastos/index :: conteudo";
    }
}