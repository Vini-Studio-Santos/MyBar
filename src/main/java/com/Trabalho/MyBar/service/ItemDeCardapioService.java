package com.Trabalho.MyBar.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Trabalho.MyBar.model.ItemDeCardapio;
import com.Trabalho.MyBar.model.TipoDeItem;
import com.Trabalho.MyBar.repository.ItemDeCardapioRepository;
import com.Trabalho.MyBar.repository.ItensDaContaRepository;
import com.Trabalho.MyBar.repository.TipoDeItemRepository;

@Service 
public class ItemDeCardapioService {

    @Autowired 
    private ItemDeCardapioRepository itemDeCardapioRepository;

    @Autowired
    private TipoDeItemRepository tipoDeItemRepository;

    @Autowired 
    private ItensDaContaRepository itensDaContaRepository;

    @Autowired
    private ConfiguracaoService configuracaoService;

    public List<ItemDeCardapio> pesquisarItemDeCardapio(Integer cod, String desc, Integer tipo_item_codigo) {
        List<ItemDeCardapio> lista = itemDeCardapioRepository.filtrarItensCardapio(cod, desc, tipo_item_codigo);
        return lista;
    }

    public ItemDeCardapio buscarItemDeCardapio(Integer codigo) {
        Optional<ItemDeCardapio> resultado = itemDeCardapioRepository.findById(codigo);
        if (resultado.isEmpty()) {
            throw new NoSuchElementException("Item não encontrado");
        }

        ItemDeCardapio item = resultado.get();
        if (!item.isAtivo()) {
            throw new NoSuchElementException("Item não encontrado");
        }

        return item;
    }

    public ItemDeCardapio criarItemDeCardapio(ItemDeCardapio item) {
        configuracaoService.exigirModo("Gestão");

        if (item.getCodigo() == null || item.getCodigo() < 1 || item.getCodigo() > 9999) {
            throw new IllegalArgumentException("O código deve ter até 4 dígitos");
        }

        validarCampos(item);

        if (itemDeCardapioRepository.existsById(item.getCodigo())) {
            throw new IllegalStateException("Já existe um item com esse código");
        }

        item.setTipo_item_codigo(buscarTipoAtivo(item));
        item.setAtivo(true);

        return itemDeCardapioRepository.save(item);
    }

    public ItemDeCardapio editarItemDeCardapio(Integer codigo, ItemDeCardapio dados) {
        configuracaoService.exigirModo("Gestão");

        validarCampos(dados);
        ItemDeCardapio item = buscarItemDeCardapio(codigo);

        item.setDescricao(dados.getDescricao());
        item.setValor(dados.getValor());
        item.setTipo_item_codigo(buscarTipoAtivo(dados));

        return itemDeCardapioRepository.save(item);
    }

    public void excluirItemDeCardapio(Integer codigo) {
        configuracaoService.exigirModo("Gestão");
        
        ItemDeCardapio item = buscarItemDeCardapio(codigo);

        if (itensDaContaRepository.existeLancamentoDoItem(codigo)) {
            item.setAtivo(false);
            itemDeCardapioRepository.save(item);
        } else {
            itemDeCardapioRepository.delete(item);
        }
    }

    // Confere o formato dos campos (o que não depende do banco)
    private void validarCampos(ItemDeCardapio item) {
        if (item.getDescricao() == null || item.getDescricao().isBlank()) {
            throw new IllegalArgumentException("A descrição é obrigatória");
        }

        if (item.getDescricao().length() > 255) {
            throw new IllegalArgumentException("A descrição deve ter até 255 caracteres");
        }

        if (item.getValor() == null) {
            throw new IllegalArgumentException("O valor é obrigatório");
        }

        if (item.getValor().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O valor não pode ser negativo");
        }

        if (item.getTipo_item_codigo() == null || item.getTipo_item_codigo().getCodigo() == null) {
            throw new IllegalArgumentException("O tipo do item é obrigatório");
        }
    }

    // Confere no banco que o tipo existe e está ativo
    private TipoDeItem buscarTipoAtivo(ItemDeCardapio item) {
        Optional<TipoDeItem> resultado = tipoDeItemRepository.findById(item.getTipo_item_codigo().getCodigo());

        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("Tipo de item não encontrado");
        }

        TipoDeItem tipo = resultado.get();
        if (!tipo.isAtivo()) {
            throw new IllegalArgumentException("O tipo de item está desativado");
        }

        return tipo;
    }

}