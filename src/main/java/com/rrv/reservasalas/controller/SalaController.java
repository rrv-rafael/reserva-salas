package com.rrv.reservasalas.controller;

import com.rrv.reservasalas.dto.SalaRequest;
import com.rrv.reservasalas.dto.SalaResponse;
import com.rrv.reservasalas.service.SalaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/salas")
@RequiredArgsConstructor
public class SalaController {
    private final SalaService salaService;

    @PostMapping
    public ResponseEntity<SalaResponse> criar(@RequestBody @Valid SalaRequest salaRequest) {
        SalaResponse salaResponse = salaService.criar(salaRequest);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(salaResponse.id())
                .toUri();

        return ResponseEntity.created(uri).body(salaResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalaResponse> obter(@PathVariable Long id) {
        return ResponseEntity.ok(salaService.obter(id));
    }

    @GetMapping
    public ResponseEntity<List<SalaResponse>> listar() {
        return ResponseEntity.ok(salaService.listar());
    }
}
