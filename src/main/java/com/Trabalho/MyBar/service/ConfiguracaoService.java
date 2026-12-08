package com.Trabalho.MyBar.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Trabalho.MyBar.model.Configuracao;
import com.Trabalho.MyBar.repository.ConfiguracaoRepository;

@Service 
public class ConfiguracaoService {

    @Autowired 
    private ConfiguracaoRepository configuracaoRepository;

    public static final String MODO_ATENDIMENTO = "Atendimento";
    public static final String MODO_GESTAO = "Gestão";
    private static final Integer ID_CONFIGURACAO = 1;

    public Configuracao buscarConfiguracao() {
        Optional<Configuracao> resultado = configuracaoRepository.findById(ID_CONFIGURACAO);

        if (resultado.isPresent()) {
            return resultado.get();
        }

        // primeira vez: cria a configuração padrão
        Configuracao nova = new Configuracao();
        nova.setValor_ingresso_masc(BigDecimal.ZERO);
        nova.setValor_ingresso_femin(BigDecimal.ZERO);
        nova.setModo_operacao(MODO_GESTAO);
        nova.setData(LocalDate.now());
        nova.setHora(LocalTime.now().withSecond(0).withNano(0));

        return configuracaoRepository.save(nova);
    }

    public String buscarModoOperacao() {
        return buscarConfiguracao().getModo_operacao();
    }

    public Configuracao salvarIngressos(BigDecimal valorMasc, BigDecimal valorFemin) {
        if (valorMasc == null || valorFemin == null) {
            throw new IllegalArgumentException("Informe os dois valores de ingresso");
        }

        if (valorMasc.compareTo(BigDecimal.ZERO) < 0 || valorFemin.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O valor do ingresso não pode ser negativo");
        }

        Configuracao config = buscarConfiguracao();
        config.setValor_ingresso_masc(valorMasc);
        config.setValor_ingresso_femin(valorFemin);

        return configuracaoRepository.save(config);
    }

    public Configuracao liberarAtendimentos(LocalDate data, LocalTime hora) {
        return mudarModo(MODO_ATENDIMENTO, data, hora);
    }

    public Configuracao fecharAtendimentos(LocalDate data, LocalTime hora) {
        return mudarModo(MODO_GESTAO, data, hora);
    }

    // Trava usada pelos outros services
    public void exigirModo(String modoExigido) {
        String modoAtual = buscarModoOperacao();

        if (!modoAtual.equals(modoExigido)) {
            throw new IllegalStateException("Operação permitida apenas no modo " + modoExigido);
        }
    }

    private Configuracao mudarModo(String novoModo, LocalDate data, LocalTime hora) {
        if (data == null || hora == null) {
            throw new IllegalArgumentException("Informe a data e a hora");
        }

        Configuracao config = buscarConfiguracao();
        config.setModo_operacao(novoModo);
        config.setData(data);
        config.setHora(hora);

        return configuracaoRepository.save(config);
    }
}
