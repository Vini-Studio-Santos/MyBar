package com.Trabalho.MyBar.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.Trabalho.MyBar.dto.PedidoOperacionalDTO;
import com.Trabalho.MyBar.dto.RegistrarEntregaRequestDTO;
import com.Trabalho.MyBar.model.ItensDaConta;
import com.Trabalho.MyBar.model.Usuario;
import com.Trabalho.MyBar.repository.ItensDaContaRepository;

@Service
public class EntregasService {

    @Autowired
    private ItensDaContaRepository itensDaContaRepository;

    @Autowired
    private ConfiguracaoService configuracaoService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ContaService contaService;

    public List<PedidoOperacionalDTO> pesquisarPedidos(Integer numeroConta, String nomeCliente) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        String clienteFiltro = (nomeCliente != null && !nomeCliente.isBlank()) ? nomeCliente.trim() : null;

        return itensDaContaRepository.listarPedidosEntregas(numeroConta, clienteFiltro).stream()
                .map(this::toDto)
                .sorted(Comparator.comparingInt((PedidoOperacionalDTO d) -> prioridadeStatus(d.getStatus()))
                        .thenComparing(PedidoOperacionalDTO::getId))
                .toList();
    }

    public Usuario buscarGarcomPorCodigo(Integer codigoGarcom) {
        Usuario garcom = usuarioService.buscarUsuario(codigoGarcom);
        if (!"Garçom".equalsIgnoreCase(garcom.getTipo())) {
            throw new IllegalArgumentException("O código informado não pertence a um Garçom.");
        }
        return garcom;
    }

    @Transactional
    public PedidoOperacionalDTO receberPedidoBar(Integer itemContaId) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        ItensDaConta item = buscarItemAtivo(itemContaId);
        if (item.getItem_cardapio_codigo().getTipo_item_codigo().getCozinha()) {
            throw new IllegalStateException("Itens da cozinha devem ser recebidos pela tela da cozinha.");
        }
        if (item.getData_recebimento_bar() != null) {
            throw new IllegalStateException("Este pedido já foi recebido no balcão.");
        }

        item.setData_recebimento_bar(LocalDate.now());
        item.setHora_recebimento_bar(LocalTime.now().withSecond(0).withNano(0));

        return toDto(itensDaContaRepository.save(item));
    }

    @Transactional
    public PedidoOperacionalDTO registrarEntrega(Integer itemContaId, RegistrarEntregaRequestDTO dto) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        if (dto.getCodigoGarcom() == null) {
            throw new IllegalArgumentException("Informe o código do garçom que receberá o pedido.");
        }

        buscarGarcomPorCodigo(dto.getCodigoGarcom());
        contaService.autenticarPorCodigo(dto.getCodigoAtendente(), dto.getSenhaAtendente(), "Atendente Balcão");

        ItensDaConta item = buscarItemAtivo(itemContaId);
        if (item.getData_entrega_bar() != null) {
            throw new IllegalStateException("Este pedido já foi entregue.");
        }

        boolean itemCozinha = item.getItem_cardapio_codigo().getTipo_item_codigo().getCozinha();
        boolean prontoParaEntrega = itemCozinha
                ? item.getData_entrega_cozinha() != null
                : item.getData_recebimento_bar() != null;

        if (!prontoParaEntrega) {
            throw new IllegalStateException("O pedido ainda não está pronto para entrega.");
        }

        item.setData_entrega_bar(LocalDate.now());
        item.setHora_entrega_bar(LocalTime.now().withSecond(0).withNano(0));

        return toDto(itensDaContaRepository.save(item));
    }

    private ItensDaConta buscarItemAtivo(Integer itemContaId) {
        ItensDaConta item = itensDaContaRepository.findById(itemContaId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado."));

        if (!item.isAtivo() || !item.getConta_id().isAtivo()) {
            throw new IllegalStateException("O pedido ou a conta não está mais ativa.");
        }
        return item;
    }

    private PedidoOperacionalDTO toDto(ItensDaConta ic) {
        boolean itemCozinha = ic.getItem_cardapio_codigo().getTipo_item_codigo().getCozinha();
        String status;
        boolean podeReceber = false;
        boolean podeEntregar = false;

        if (ic.getData_entrega_bar() != null) {
            status = "Entregue";
        } else if (itemCozinha) {
            if (ic.getData_entrega_cozinha() != null) {
                status = "Recebido";
                podeEntregar = true;
            } else {
                status = "Solicitado";
            }
        } else {
            if (ic.getData_recebimento_bar() != null) {
                status = "Recebido";
                podeEntregar = true;
            } else {
                status = "Solicitado";
                podeReceber = true;
            }
        }

        PedidoOperacionalDTO dto = new PedidoOperacionalDTO();
        dto.setId(ic.getId());
        dto.setNumeroConta(ic.getConta_id().getNumero());
        dto.setNomeCliente(ic.getConta_id().getCliente_cpf().getNome());
        dto.setTipoItem(ic.getItem_cardapio_codigo().getTipo_item_codigo().getDescricao());
        dto.setDescricaoItem(ic.getItem_cardapio_codigo().getDescricao());
        dto.setQuantidade(ic.getQuantidade());
        dto.setCozinha(itemCozinha);
        dto.setDataSolicitacao(ic.getData_solicitacao());
        dto.setHoraSolicitacao(ic.getHora_solicitacao());
        dto.setStatus(status);
        dto.setPodeReceber(podeReceber);
        dto.setPodeEntregar(podeEntregar);
        return dto;
    }

    private int prioridadeStatus(String status) {
        return switch (status) {
            case "Solicitado" -> 1;
            case "Recebido" -> 2;
            default -> 3;
        };
    }
}