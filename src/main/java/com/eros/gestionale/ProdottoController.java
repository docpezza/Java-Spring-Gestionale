package com.eros.gestionale;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class ProdottoController {
    private final ProdottoRepository repository;

    public ProdottoController(ProdottoRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/prodotti")
    public List<Prodotto> getProdotti() {
        return repository.findAll();
    }

    @GetMapping("/prodotti/disponibili")
    public List<Prodotto> getProdottiDisponibili() {
        return repository.findAll().stream()
                .filter(Prodotto::isDisponibile)
                .toList();
    }
}