package com.rafaelcosta.api_gestao_restaurantes.usuario.usecase;

import com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway.IPasswordHashGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.entity.Usuario;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.EmailJaCadastradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.LoginJaCadastradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.CadastrarUsuarioInput;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.UsuarioOutput;

public class CadastrarUsuarioUseCase {
    private final IUsuarioGateway usuarioGateway;
    private final IPasswordHashGateway passwordHashGateway;
    private CadastrarUsuarioUseCase(IUsuarioGateway usuarioGateway, IPasswordHashGateway passwordHashGateway) {
        this.usuarioGateway = usuarioGateway;
        this.passwordHashGateway = passwordHashGateway;
    }
    public static CadastrarUsuarioUseCase create(IUsuarioGateway usuarioGateway, IPasswordHashGateway passwordHashGateway) {
        return new CadastrarUsuarioUseCase(usuarioGateway, passwordHashGateway);
    }
    public UsuarioOutput run(CadastrarUsuarioInput input) {
        if (usuarioGateway.buscarPorEmail(input.email()).isPresent()) throw new EmailJaCadastradoException();
        if (usuarioGateway.buscarPorLogin(input.login()).isPresent()) throw new LoginJaCadastradoException();
        String senhaHash = passwordHashGateway.gerarHash(input.senha());
        Usuario salvo = usuarioGateway.salvar(Usuario.createNovo(input.nome(), input.email(), input.login(), senhaHash, input.tipoUsuarioId(), null, input.endereco()));
        return new UsuarioOutput(salvo.getId(), salvo.getNome(), salvo.getEmail(), salvo.getLogin(), salvo.getTipoUsuarioId(), salvo.getPerfilTipo(), salvo.getEndereco());
    }
}
