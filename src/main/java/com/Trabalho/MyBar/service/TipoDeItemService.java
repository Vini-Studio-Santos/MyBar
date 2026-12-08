package com.Trabalho.MyBar.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Trabalho.MyBar.model.TipoDeItem;
import com.Trabalho.MyBar.repository.ItemDeCardapioRepository;
import com.Trabalho.MyBar.repository.TipoDeItemRepository;

@Service
public class TipoDeItemService {

    @Autowired
    private TipoDeItemRepository tipoDeItemRepository;

    @Autowired
    private ItemDeCardapioRepository itemDeCardapioRepository;

    @Autowired 
    private ConfiguracaoService configuracaoService;

    public List<TipoDeItem> pesquisarTipoDeItem(String descricao) {
        return tipoDeItemRepository.filtrarTipos(descricao);
    }

    public TipoDeItem buscarTipoDeItem(Integer codigo) {
        Optional<TipoDeItem> resultado = tipoDeItemRepository.findById(codigo);
        if (resultado.isEmpty()) {
            throw new NoSuchElementException("Tipo de item não encontrado");
        }

        TipoDeItem tipo = resultado.get();
        if (!tipo.isAtivo()) {
            throw new NoSuchElementException("Tipo de item não encontrado");
        }

        return tipo;
    }

    public TipoDeItem criarTipoDeItem(TipoDeItem tipo) {
        configuracaoService.exigirModo("Gestão");

        if (tipo.getCodigo() == null || tipo.getCodigo() < 1 || tipo.getCodigo() > 9999) {
            throw new IllegalArgumentException("O código deve ter até 4 dígitos");
        }

        validarCampos(tipo);

        if (tipoDeItemRepository.existsById(tipo.getCodigo())) {
            throw new IllegalStateException("Já existe um tipo com esse código");
        }

        tipo.setAtivo(true);

        return tipoDeItemRepository.save(tipo);
    }

    public TipoDeItem editarTipoDeItem(Integer codigo, TipoDeItem dados) {
        configuracaoService.exigirModo("Gestão");

        validarCampos(dados);
        TipoDeItem tipo = buscarTipoDeItem(codigo);

        tipo.setDescricao(dados.getDescricao());
        tipo.setGorjeta(dados.getGorjeta());
        tipo.setCozinha(dados.getCozinha());

        return tipoDeItemRepository.save(tipo);
    }

    public void excluirTipoDeItem(Integer codigo) {
        configuracaoService.exigirModo("Gestão");

        TipoDeItem tipo = buscarTipoDeItem(codigo);
        if (itemDeCardapioRepository.existeItemDoTipo(codigo)) {
            tipo.setAtivo(false);
            tipoDeItemRepository.save(tipo);
        } else {
            tipoDeItemRepository.delete(tipo);
        }
    }

    // Confere o formato dos campos
    private void validarCampos(TipoDeItem tipo) {
        if (tipo.getDescricao() == null || tipo.getDescricao().isBlank()) {
            throw new IllegalArgumentException("A descrição é obrigatória");
        }

        if (tipo.getDescricao().length() > 255) {
            throw new IllegalArgumentException("A descrição deve ter até 255 caracteres");
        }

        if (tipo.getGorjeta() == null) {
            throw new IllegalArgumentException("A gorjeta é obrigatória");
        }

        if (tipo.getGorjeta().compareTo(BigDecimal.ZERO) < 0
                || tipo.getGorjeta().compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("A gorjeta deve ficar entre 0% e 100%");
        }
    }
}
