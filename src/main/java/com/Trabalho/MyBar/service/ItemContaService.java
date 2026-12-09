package com.Trabalho.MyBar.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.Trabalho.MyBar.dto.ExclusaoAutorizadaDTO;
import com.Trabalho.MyBar.dto.ItemContaResponseDTO;
import com.Trabalho.MyBar.dto.LancarItemRequestDTO;
import com.Trabalho.MyBar.model.Conta;
import com.Trabalho.MyBar.model.ItemDeCardapio;
import com.Trabalho.MyBar.model.ItensDaConta;
import com.Trabalho.MyBar.model.Usuario;
import com.Trabalho.MyBar.repository.ContaRepository;
import com.Trabalho.MyBar.repository.ItemDeCardapioRepository;
import com.Trabalho.MyBar.repository.ItensDaContaRepository;

@Service
public class ItemContaService {

    @Autowired
    private ItensDaContaRepository itensDaContaRepository;

    @Autowired
    private ContaRepository contaRepository;

    @Autowired
    private ItemDeCardapioRepository itemDeCardapioRepository;

    @Autowired
    private ContaService contaService;

    @Autowired
    private ConfiguracaoService configuracaoService;

    public List<ItemContaResponseDTO> listarItensAtivosDaConta(Integer contaId) {
        if (!contaRepository.existsById(contaId)) {
            throw new IllegalArgumentException("Conta não encontrada.");
        }
        return itensDaContaRepository.listarAtivosPorConta(contaId)
                .stream()
                .map(ItemContaResponseDTO::fromEntity)
                .toList();
    }

    @Transactional
    public ItemContaResponseDTO lancarItem(Integer contaId, LancarItemRequestDTO dto) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        Conta conta = contaRepository.findById(contaId)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada."));

        if (!conta.isAtivo()) {
            throw new IllegalStateException("Não é possível lançar itens em uma conta fechada.");
        }
        if (dto.getCodigoItem() == null) {
            throw new IllegalArgumentException("Informe o código do item.");
        }
        if (dto.getQuantidade() == null || dto.getQuantidade() <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        ItemDeCardapio itemCardapio = itemDeCardapioRepository.findById(dto.getCodigoItem())
                .orElseThrow(() -> new IllegalArgumentException("Item do cardápio não encontrado."));

        if (!itemCardapio.isAtivo()) {
            throw new IllegalStateException("Este item do cardápio está desativado.");
        }

        Usuario garcom = contaService.autenticarPorCodigo(dto.getCodigoGarcom(), dto.getSenhaGarcom(), "Garçom");

        ItensDaConta novoItem = new ItensDaConta();
        novoItem.setConta_id(conta);
        novoItem.setItem_cardapio_codigo(itemCardapio);
        novoItem.setQuantidade(dto.getQuantidade());
        novoItem.setAtivo(true);
        novoItem.setGarcom_lancamento(garcom);
        novoItem.setData_solicitacao(LocalDate.now());
        novoItem.setHora_solicitacao(LocalTime.now().withSecond(0).withNano(0));

        return ItemContaResponseDTO.fromEntity(itensDaContaRepository.save(novoItem));
    }

    @Transactional
    public List<ItemContaResponseDTO> lancarItensEmLote(Integer contaId, List<LancarItemRequestDTO> itens) {
        List<ItemContaResponseDTO> salvos = new ArrayList<>();
        for (LancarItemRequestDTO dto : itens) {
            salvos.add(lancarItem(contaId, dto));
        }
        return salvos;
    }

    @Transactional
    public void excluirItem(Integer contaId, Integer itemContaId, ExclusaoAutorizadaDTO authAdmin) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        ItensDaConta itemConta = itensDaContaRepository.findById(itemContaId)
                .orElseThrow(() -> new IllegalArgumentException("Lançamento não encontrado."));

        if (!itemConta.getConta_id().getId().equals(contaId)) {
            throw new IllegalArgumentException("O item não pertence a esta conta.");
        }
        if (!itemConta.getConta_id().isAtivo()) {
            throw new IllegalStateException("Não é possível remover itens de uma conta fechada.");
        }
        if (!itemConta.isAtivo()) {
            throw new IllegalStateException("Este item já foi removido.");
        }

        Usuario admin = contaService.autenticarAdministrador(authAdmin.getUsuario(), authAdmin.getSenha());

        itemConta.setAtivo(false);
        itemConta.setGarcom_remocao(admin);
        itensDaContaRepository.save(itemConta);
    }
}