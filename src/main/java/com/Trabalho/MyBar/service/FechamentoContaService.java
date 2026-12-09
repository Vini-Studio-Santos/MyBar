package com.Trabalho.MyBar.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.Trabalho.MyBar.dto.ExclusaoAutorizadaDTO;
import com.Trabalho.MyBar.dto.PagamentoRequestDTO;
import com.Trabalho.MyBar.dto.ResumoFechamentoDTO;
import com.Trabalho.MyBar.dto.ResumoFechamentoDTO.LinhaItemFechamento;
import com.Trabalho.MyBar.dto.ResumoFechamentoDTO.LinhaPagamento;
import com.Trabalho.MyBar.model.Configuracao;
import com.Trabalho.MyBar.model.Conta;
import com.Trabalho.MyBar.model.ItemDeCardapio;
import com.Trabalho.MyBar.model.ItensDaConta;
import com.Trabalho.MyBar.model.Pagamentos;
import com.Trabalho.MyBar.model.Usuario;
import com.Trabalho.MyBar.repository.ContaRepository;
import com.Trabalho.MyBar.repository.ItensDaContaRepository;
import com.Trabalho.MyBar.repository.PagamentosRepository;

@Service
public class FechamentoContaService {

    @Autowired
    private ContaRepository contaRepository;

    @Autowired
    private ItensDaContaRepository itensDaContaRepository;

    @Autowired
    private PagamentosRepository pagamentosRepository;

    @Autowired
    private ContaService contaService;

    @Autowired
    private ConfiguracaoService configuracaoService;

    public ResumoFechamentoDTO obterResumoFechamento(Integer contaId) {
        Conta conta = contaRepository.findById(contaId)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada."));

        Configuracao config = configuracaoService.buscarConfiguracao();
        List<ItensDaConta> itensAtivos = itensDaContaRepository.listarAtivosPorConta(contaId);
        List<Pagamentos> pagamentosAtivos = pagamentosRepository.listarAtivosPorConta(contaId);

        List<LinhaItemFechamento> linhasItens = new ArrayList<>();

        String sexo = conta.getCliente_cpf().getSexo() != null ? conta.getCliente_cpf().getSexo().trim() : "";
        BigDecimal valorIngresso = sexo.equalsIgnoreCase("Feminino")
                ? config.getValor_ingresso_femin()
                : config.getValor_ingresso_masc();
        valorIngresso = valorIngresso != null
                ? valorIngresso.setScale(2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

        if (valorIngresso.compareTo(BigDecimal.ZERO) > 0) {
            linhasItens.add(new LinhaItemFechamento("0010", "Entrada", 1, valorIngresso));
        }

        BigDecimal subtotalConsumo = BigDecimal.ZERO;
        BigDecimal totalGorjeta = BigDecimal.ZERO;

        for (ItensDaConta ic : itensAtivos) {
            ItemDeCardapio cardapio = ic.getItem_cardapio_codigo();
            BigDecimal subtotalItem = cardapio.getValor()
                    .multiply(BigDecimal.valueOf(ic.getQuantidade()))
                    .setScale(2, RoundingMode.HALF_UP);

            subtotalConsumo = subtotalConsumo.add(subtotalItem);

            BigDecimal percentualGorjeta = (cardapio.getTipo_item_codigo() != null && cardapio.getTipo_item_codigo().getGorjeta() != null)
                    ? cardapio.getTipo_item_codigo().getGorjeta()
                    : BigDecimal.ZERO;

            BigDecimal gorjetaItem = subtotalItem
                    .multiply(percentualGorjeta)
                    .setScale(2, RoundingMode.HALF_UP);

            totalGorjeta = totalGorjeta.add(gorjetaItem);

            linhasItens.add(new LinhaItemFechamento(
                    String.format("%04d", cardapio.getCodigo()),
                    cardapio.getDescricao(),
                    ic.getQuantidade(),
                    subtotalItem
            ));
        }

        totalGorjeta = totalGorjeta.setScale(2, RoundingMode.HALF_UP);
        if (totalGorjeta.compareTo(BigDecimal.ZERO) > 0) {
            linhasItens.add(new LinhaItemFechamento("9000", "Gorjeta", 1, totalGorjeta));
        }

        BigDecimal valorTotal = valorIngresso
                .add(subtotalConsumo)
                .add(totalGorjeta)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal totalPagamentos = BigDecimal.ZERO;
        List<LinhaPagamento> linhasPagamentos = new ArrayList<>();

        for (Pagamentos pg : pagamentosAtivos) {
            BigDecimal valPg = pg.getValor().setScale(2, RoundingMode.HALF_UP);
            totalPagamentos = totalPagamentos.add(valPg);
            linhasPagamentos.add(new LinhaPagamento(pg.getId(), pg.getForma_pagamento(), valPg));
        }

        totalPagamentos = totalPagamentos.setScale(2, RoundingMode.HALF_UP);
        BigDecimal saldoRestante = valorTotal.subtract(totalPagamentos).setScale(2, RoundingMode.HALF_UP);

        ResumoFechamentoDTO resumo = new ResumoFechamentoDTO();
        resumo.setContaId(conta.getId());
        resumo.setNumeroConta(conta.getNumero());
        resumo.setCpf(conta.getCliente_cpf().getCpf());
        resumo.setNomeCliente(conta.getCliente_cpf().getNome());
        resumo.setAberta(conta.isAtivo());
        resumo.setValorIngresso(valorIngresso);
        resumo.setTotalGorjeta(totalGorjeta);
        resumo.setValorTotal(valorTotal);
        resumo.setTotalPagamentos(totalPagamentos);
        resumo.setSaldoRestante(saldoRestante);
        resumo.setItens(linhasItens);
        resumo.setPagamentos(linhasPagamentos);

        return resumo;
    }

    @Transactional
    public ResumoFechamentoDTO registrarPagamento(Integer contaId, PagamentoRequestDTO dto) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        Conta conta = contaRepository.findById(contaId)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada."));

        if (!conta.isAtivo()) {
            throw new IllegalStateException("Esta conta já está fechada.");
        }
        if (dto.getFormaPagamento() == null || dto.getFormaPagamento().isBlank()) {
            throw new IllegalArgumentException("Informe a forma de pagamento.");
        }
        if (dto.getValor() == null || dto.getValor().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor do pagamento deve ser maior que zero.");
        }

        Usuario garcom = contaService.autenticarPorCodigo(dto.getCodigoGarcom(), dto.getSenhaGarcom(), "Garçom");

        Pagamentos pagamento = new Pagamentos();
        pagamento.setConta_id(conta);
        pagamento.setForma_pagamento(dto.getFormaPagamento().trim());
        pagamento.setValor(dto.getValor().setScale(2, RoundingMode.HALF_UP));
        pagamento.setAtivo(true);
        pagamento.setGarcom_lancamento(garcom);

        pagamentosRepository.save(pagamento);
        return obterResumoFechamento(contaId);
    }

    @Transactional
    public ResumoFechamentoDTO excluirPagamento(Integer contaId, Integer pagamentoId, ExclusaoAutorizadaDTO authAdmin) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        Pagamentos pagamento = pagamentosRepository.findById(pagamentoId)
                .orElseThrow(() -> new IllegalArgumentException("Pagamento não encontrado."));

        if (!pagamento.getConta_id().getId().equals(contaId)) {
            throw new IllegalArgumentException("O pagamento não pertence a esta conta.");
        }
        if (!pagamento.getConta_id().isAtivo()) {
            throw new IllegalStateException("Não é possível excluir pagamentos de uma conta fechada.");
        }
        if (!pagamento.isAtivo()) {
            throw new IllegalStateException("Este pagamento já foi excluído.");
        }

        Usuario admin = contaService.autenticarAdministrador(authAdmin.getUsuario(), authAdmin.getSenha());

        pagamento.setAtivo(false);
        pagamento.setGarcom_exclusao(admin);
        pagamentosRepository.save(pagamento);

        return obterResumoFechamento(contaId);
    }

    @Transactional
    public ResumoFechamentoDTO concluirFechamento(Integer contaId) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        Conta conta = contaRepository.findById(contaId)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada."));

        if (!conta.isAtivo()) {
            throw new IllegalStateException("Esta conta já foi fechada.");
        }

        ResumoFechamentoDTO resumo = obterResumoFechamento(contaId);

        if (resumo.getTotalPagamentos().compareTo(resumo.getValorTotal()) != 0) {
            throw new IllegalStateException(
                    String.format("A soma dos pagamentos (R$ %.2f) não confere com o valor total da conta (R$ %.2f).",
                            resumo.getTotalPagamentos(), resumo.getValorTotal())
            );
        }

        conta.setAtivo(false);
        contaRepository.save(conta);

        resumo.setAberta(false);
        return resumo;
    }
}