package com.Trabalho.MyBar.service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.Trabalho.MyBar.model.Usuario;
import com.Trabalho.MyBar.repository.UsuarioRepository;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired 
	private ConfiguracaoService configuracaoService;
	
	public boolean verificarCredenciais(Usuario usuario, String tipoAutorizado) {
		Optional<Usuario> resultado = usuarioRepository.findById(usuario.getCodigo());

		if (resultado.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado");
		}

		Usuario usuarioCorrespondente = resultado.get();
		if (!usuarioCorrespondente.isAtivo()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado");
		}

		boolean senhaConfere = usuarioCorrespondente.getSenha().equals(usuario.getSenha());
		boolean tipoConfere = usuarioCorrespondente.getTipo().equals(tipoAutorizado);

		return senhaConfere && tipoConfere;
	}

	public List<Usuario> pesquisaUsuarios(String nome){
		return usuarioRepository.filtrarUsuarios(nome);
	}

	public Usuario buscarUsuario(Integer codigo) {
        Optional<Usuario> resultado = usuarioRepository.findById(codigo);
        if (resultado.isEmpty()) {
            throw new NoSuchElementException("Usuário não encontrado");
        }

        Usuario usuario = resultado.get();
        if (!usuario.isAtivo()) {
            throw new NoSuchElementException("Usuário não encontrado");
        }

        return usuario;
    }

	public Usuario criarUsuario(Usuario usuario){
		configuracaoService.exigirModo("Gestão");

		if (usuario.getCodigo() == null || usuario.getCodigo() < 1 || usuario.getCodigo() > 9999) {
            throw new IllegalArgumentException("O código deve ter até 4 dígitos");
        }

		validarCampos(usuario);
		if(usuarioRepository.existsById(usuario.getCodigo())){
			throw new IllegalStateException("Já existe um usuário com esse código");
		}

		usuario.setAtivo(true);

        return usuarioRepository.save(usuario);
	}

	public Usuario editarUsuario(Integer codigo, Usuario dados){
		configuracaoService.exigirModo("Gestão");

		validarCampos(dados);
		Usuario usuario = buscarUsuario(codigo);

		usuario.setAtivo(true);
		usuario.setNome(dados.getNome());
		usuario.setEmail(dados.getEmail());
		usuario.setSenha(dados.getSenha());
		usuario.setTipo(dados.getTipo());

		return usuarioRepository.save(usuario);
	}

	public void excluirUsuario(Integer codigo) {
        configuracaoService.exigirModo("Gestão");
        
        Usuario usuario = buscarUsuario(codigo);

        if (usuarioRepository.existeRegistroVinculado(codigo)) {
            usuario.setAtivo(false);
            usuarioRepository.save(usuario);
        } else {
            usuarioRepository.delete(usuario);
        }
    }

	
	private void validarCampos(Usuario usuario) {
		if (usuario.getNome() == null || usuario.getNome().isBlank()) {
			throw new IllegalArgumentException("O nome é obrigatório");
		}

		if (usuario.getNome().length() > 255) {
			throw new IllegalArgumentException("O nome deve ter até 255 caracteres");
		}

		if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
			throw new IllegalArgumentException("O e-mail é obrigatório");
		}

		if (usuario.getEmail().length() > 125) {
			throw new IllegalArgumentException("O e-mail deve ter até 125 caracteres");
		}

		if (!usuario.getEmail().trim().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
			throw new IllegalArgumentException("O e-mail é inválido");
		}

		if (usuario.getTipo() == null
				|| !(usuario.getTipo().equals("Administrador")
					|| usuario.getTipo().equals("Cozinha")
					|| usuario.getTipo().equals("Garçom")
					|| usuario.getTipo().equals("Atendente Balcão"))) {
			throw new IllegalArgumentException("O tipo do usuário é inválido");
		}

		if (usuario.getSenha() == null || !usuario.getSenha().matches("\\d{4}")) {
			throw new IllegalArgumentException("A senha deve ter exatamente 4 dígitos");
		}

		if (senhaFacil(usuario.getSenha())) {
			throw new IllegalArgumentException("Senha muito fácil, escolha outra");
		}
	}

	private boolean senhaFacil(String senha) {
		boolean todosIguais = senha.chars().distinct().count() == 1;

		boolean crescente = true;
		boolean decrescente = true;
		for (int i = 1; i < senha.length(); i++) {
			if (senha.charAt(i) != senha.charAt(i - 1) + 1) crescente = false;
			if (senha.charAt(i) != senha.charAt(i - 1) - 1) decrescente = false;
		}

		return todosIguais || crescente || decrescente;
	}
}
