package com.Trabalho.MyBar.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Trabalho.MyBar.repository.ContaRepository;
import com.Trabalho.MyBar.repository.ItensDaContaRepository;
import com.Trabalho.MyBar.repository.PagamentosRepository;

@Service
public class RelatorioService {

    @Autowired
    private ContaRepository contaRepository;

    @Autowired
    private ItensDaContaRepository itensDaContaRepository;

    @Autowired
    private PagamentosRepository pagamentosRepository;

    public Map<String, Object> gerarRelatorio(LocalDate inicio, LocalDate fim) {
        if (inicio.isAfter(fim)) {
            throw new IllegalArgumentException("A data inicial não pode ser depois da data final");
        }

        long totalContas = contaRepository.contarContasFechadas(inicio, fim);

        BigDecimal faturamento = pagamentosRepository.somarPagamentos(inicio, fim);
        if (faturamento == null) {
            faturamento = BigDecimal.ZERO;
        }

        BigDecimal ticketMedio = BigDecimal.ZERO;
        if (totalContas > 0) {
            ticketMedio = faturamento.divide(BigDecimal.valueOf(totalContas), 2, RoundingMode.HALF_UP);
        }

        BigDecimal gorjetas = itensDaContaRepository.somarGorjetas(inicio, fim);
        if (gorjetas == null) {
            gorjetas = BigDecimal.ZERO;
        }

        List<Map<String, Object>> tipos = itensDaContaRepository.somarPorTipo(inicio, fim);
        BigDecimal consumo = BigDecimal.ZERO;
        for (Map<String, Object> t : tipos) {
            consumo = consumo.add(new BigDecimal(t.get("total").toString()));
        }

        BigDecimal entrada = faturamento.subtract(consumo).subtract(gorjetas);

        List<Map<String, Object>> detalhamento = new ArrayList<>();
        detalhamento.add(Map.of("tipo", "Entrada (ingressos)", "total", entrada));
        detalhamento.addAll(tipos);
        detalhamento.add(Map.of("tipo", "Gorjetas", "total", gorjetas));

        Map<String, Object> relatorio = new LinkedHashMap<>();
        relatorio.put("totalContas", totalContas);
        relatorio.put("ticketMedio", ticketMedio);
        relatorio.put("faturamentoTotal", faturamento);
        relatorio.put("detalhamentoPorTipo", detalhamento);
        relatorio.put("formasDePagamento", pagamentosRepository.somarPorForma(inicio, fim));
        return relatorio;
    }
}
