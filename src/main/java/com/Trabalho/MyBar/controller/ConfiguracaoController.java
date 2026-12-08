package com.Trabalho.MyBar.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Trabalho.MyBar.model.Configuracao;
import com.Trabalho.MyBar.service.ConfiguracaoService;

@RestController
@CrossOrigin("*")
@RequestMapping("/configuracao")
public class ConfiguracaoController {

    @Autowired
    private ConfiguracaoService configuracaoService;

    @GetMapping
    public ResponseEntity<Configuracao> buscar() {
        return ResponseEntity.status(200).body(configuracaoService.buscarConfiguracao());
    }

    @GetMapping("/modo")
    public ResponseEntity<Map<String, String>> buscarModo() {
        return ResponseEntity.status(200).body(Map.of("modo", configuracaoService.buscarModoOperacao()));
    }

    @PutMapping("/ingressos")
    public ResponseEntity<Configuracao> salvarIngressos(@RequestBody Configuracao dados) {
        return ResponseEntity.status(200).body(
            configuracaoService.salvarIngressos(dados.getValor_ingresso_masc(), dados.getValor_ingresso_femin()));
    }

    @PostMapping("/liberar")
    public ResponseEntity<Configuracao> liberar(@RequestBody Configuracao dados) {
        return ResponseEntity.status(200).body(
            configuracaoService.liberarAtendimentos(dados.getData(), dados.getHora()));
    }

    @PostMapping("/fechar")
    public ResponseEntity<Configuracao> fechar(@RequestBody Configuracao dados) {
        return ResponseEntity.status(200).body(
            configuracaoService.fecharAtendimentos(dados.getData(), dados.getHora()));
    }
}
