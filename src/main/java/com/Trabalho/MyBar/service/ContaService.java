package com.Trabalho.MyBar.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.Trabalho.MyBar.dto.ContaRequestDTO;
import com.Trabalho.MyBar.dto.ContaResponseDTO;
import com.Trabalho.MyBar.model.Cliente;
import com.Trabalho.MyBar.model.Conta;
import com.Trabalho.MyBar.model.Usuario;
import com.Trabalho.MyBar.repository.ClienteRepository;
import com.Trabalho.MyBar.repository.ContaRepository;
import com.Trabalho.MyBar.repository.ItensDaContaRepository;
import com.Trabalho.MyBar.repository.PagamentosRepository;
import com.Trabalho.MyBar.repository.UsuarioRepository;

@Service
public class ContaService {

    @Autowired
    private ContaRepository contaRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ItensDaContaRepository itensDaContaRepository;

    @Autowired
    private PagamentosRepository pagamentosRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ConfiguracaoService configuracaoService;

    public List<ContaResponseDTO> pesquisar(Integer numero, String cpf, String nome, Boolean aberta) {
        String cpfLimpo = (cpf != null && !cpf.isBlank()) ? normalizarCpf(cpf) : null;
        String nomeFiltro = (nome != null && !nome.isBlank()) ? nome.trim() : null;

        return contaRepository.pesquisarContas(numero, cpfLimpo, nomeFiltro, aberta)
                .stream()
                .map(ContaResponseDTO::fromEntity)
                .toList();
    }

    public ContaResponseDTO buscarPorId(Integer id) {
        Conta conta = contaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada."));
        return ContaResponseDTO.fromEntity(conta);
    }

    @Transactional
    public ContaResponseDTO abrirConta(ContaRequestDTO dto) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        if (dto.getCpf() == null || dto.getCpf().isBlank()) {
            throw new IllegalArgumentException("O CPF do cliente é obrigatório.");
        }
        String cpfLimpo = normalizarCpf(dto.getCpf());
        if (!cpfValido(cpfLimpo)) {
            throw new IllegalArgumentException("CPF inválido.");
        }
        if (dto.getNumero() == null) {
            throw new IllegalArgumentException("O número da conta é obrigatório.");
        }
        if (dto.getNome() == null || dto.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome do cliente é obrigatório.");
        }
        if (dto.getCelular() == null || dto.getCelular().isBlank()) {
            throw new IllegalArgumentException("O celular do cliente é obrigatório.");
        }
        if (dto.getSexo() == null || dto.getSexo().isBlank()) {
            throw new IllegalArgumentException("O sexo do cliente é obrigatório.");
        }

        Usuario garcom = autenticarPorCodigo(dto.getCodigoGarcom(), dto.getSenhaGarcom(), "Garçom");

        if (contaRepository.existeContaAbertaPorCpf(cpfLimpo)) {
            throw new IllegalStateException("Já existe uma conta aberta vinculada a este CPF.");
        }
        if (contaRepository.existeContaAbertaPorNumero(dto.getNumero())) {
            throw new IllegalStateException("Este número de cartão já está vinculado a uma conta aberta.");
        }

        Cliente cliente = clienteRepository.findById(cpfLimpo).orElse(new Cliente());
        cliente.setCpf(cpfLimpo);
        cliente.setNome(dto.getNome().trim());
        cliente.setTelefone(dto.getCelular().trim());
        cliente.setSexo(dto.getSexo().trim());
        clienteRepository.save(cliente);

        Conta conta = new Conta();
        conta.setNumero(dto.getNumero());
        conta.setAtivo(true);
        conta.setData_abertura(dto.getDataAbertura() != null ? dto.getDataAbertura() : LocalDate.now());
        conta.setHora_abertura(dto.getHoraAbertura() != null ? dto.getHoraAbertura() : LocalTime.now().withSecond(0).withNano(0));
        conta.setCliente_cpf(cliente);
        conta.setCodigo_garcom_abertura(garcom);

        return ContaResponseDTO.fromEntity(contaRepository.save(conta));
    }

    @Transactional
    public ContaResponseDTO alterarConta(Integer id, ContaRequestDTO dto) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        Conta conta = contaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada."));

        if (!conta.isAtivo()) {
            throw new IllegalStateException("Não é possível alterar uma conta fechada.");
        }
        if (itensDaContaRepository.existeItemAtivoNaConta(id)) {
            throw new IllegalStateException("Não é possível alterar a conta pois já existem itens lançados nela.");
        }

        if (dto.getNumero() != null && !dto.getNumero().equals(conta.getNumero())) {
            if (contaRepository.existeOutraContaAbertaPorNumero(dto.getNumero(), id)) {
                throw new IllegalStateException("O novo número já está vinculado a outra conta aberta.");
            }
            conta.setNumero(dto.getNumero());
        }

        Cliente cliente = conta.getCliente_cpf();
        if (dto.getNome() != null && !dto.getNome().isBlank()) {
            cliente.setNome(dto.getNome().trim());
        }
        if (dto.getCelular() != null && !dto.getCelular().isBlank()) {
            cliente.setTelefone(dto.getCelular().trim());
        }
        if (dto.getSexo() != null && !dto.getSexo().isBlank()) {
            cliente.setSexo(dto.getSexo().trim());
        }
        clienteRepository.save(cliente);

        return ContaResponseDTO.fromEntity(contaRepository.save(conta));
    }

    @Transactional
    public void excluirConta(Integer id) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        Conta conta = contaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada."));

        if (!conta.isAtivo()) {
            throw new IllegalStateException("Não é possível excluir uma conta fechada.");
        }
        if (itensDaContaRepository.existeAlgumItemNaConta(id) || pagamentosRepository.existeAlgumPagamentoNaConta(id)) {
            throw new IllegalStateException("Não é possível excluir a conta pois existem pedidos ou pagamentos registrados.");
        }

        contaRepository.delete(conta);
    }

    public Usuario autenticarPorCodigo(Integer codigo, String senha, String tipoAutorizado) {
        if (codigo == null || senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Informe o código e a senha.");
        }
        Usuario probe = new Usuario();
        probe.setCodigo(codigo);
        probe.setSenha(senha);
        try {
            if (!usuarioService.verificarCredenciais(probe, tipoAutorizado)) {
                throw new IllegalArgumentException("Credenciais inválidas ou usuário sem permissão de " + tipoAutorizado + ".");
            }
        } catch (ResponseStatusException e) {
            throw new IllegalArgumentException("Usuário não encontrado ou inativo.");
        }
        return usuarioService.buscarUsuario(codigo);
    }

    public Usuario autenticarAdministrador(String usuarioInput, String senha) {
        if (usuarioInput == null || usuarioInput.isBlank() || senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Informe o usuário e a senha do administrador.");
        }
        String login = usuarioInput.trim();
        Integer codigoAdmin;
        if (login.matches("\\d+")) {
            codigoAdmin = Integer.parseInt(login);
        } else {
            codigoAdmin = usuarioRepository.findAll().stream()
                    .filter(Usuario::isAtivo)
                    .filter(u -> login.equalsIgnoreCase(u.getNome()) || login.equalsIgnoreCase(u.getEmail()))
                    .map(Usuario::getCodigo)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Administrador não encontrado."));
        }
        return autenticarPorCodigo(codigoAdmin, senha, "Administrador");
    }

    public String normalizarCpf(String cpf) {
        return cpf.replaceAll("\\D", "");
    }

    private boolean cpfValido(String cpf) {
        if (cpf.length() != 11 || cpf.chars().distinct().count() == 1) {
            return false;
        }
        for (int t = 9; t < 11; t++) {
            int soma = 0;
            for (int i = 0; i < t; i++) {
                soma += (cpf.charAt(i) - '0') * (t + 1 - i);
            }
            int digito = (soma * 10) % 11;
            if (digito == 10) {
                digito = 0;
            }
            if (digito != cpf.charAt(t) - '0') {
                return false;
            }
        }
        return true;
    }
}