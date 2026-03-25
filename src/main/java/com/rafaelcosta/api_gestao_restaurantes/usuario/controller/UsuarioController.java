package com.rafaelcosta.api_gestao_restaurantes.usuario.controller;

import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway.IPasswordHashGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.presenter.UsuarioPresenter;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.request.AlterarSenhaRequest;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.request.AtualizarUsuarioRequest;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.request.CadastrarUsuarioRequest;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.request.EnderecoRequest;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.request.SalvarEnderecoUsuarioRequest;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.response.UsuarioResponse;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.AdicionarOuAtualizarEnderecoUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.AlterarSenhaUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.AtualizarUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.BuscarUsuarioPorIdUseCase;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.BuscarUsuariosPorNomeUseCase;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.CadastrarUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.ExcluirUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.ListarUsuariosUseCase;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.AlterarSenhaUsuarioInput;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.AtualizarUsuarioInput;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.CadastrarUsuarioInput;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.SalvarEnderecoUsuarioInput;

import java.util.List;
import java.util.UUID;

public class UsuarioController {

    private final IUsuarioGateway usuarioGateway;
    private final IPasswordHashGateway passwordHashGateway;
    private final IAuthenticatedUserGateway authenticatedUserGateway;

    private UsuarioController(
            IUsuarioGateway usuarioGateway,
            IPasswordHashGateway passwordHashGateway,
            IAuthenticatedUserGateway authenticatedUserGateway
    ) {
        this.usuarioGateway = usuarioGateway;
        this.passwordHashGateway = passwordHashGateway;
        this.authenticatedUserGateway = authenticatedUserGateway;
    }

    public static UsuarioController create(
            IUsuarioGateway usuarioGateway,
            IPasswordHashGateway passwordHashGateway,
            IAuthenticatedUserGateway authenticatedUserGateway
    ) {
        return new UsuarioController(usuarioGateway, passwordHashGateway, authenticatedUserGateway);
    }

    public UsuarioResponse cadastrar(CadastrarUsuarioRequest request) {
        var useCase = CadastrarUsuarioUseCase.create(usuarioGateway, passwordHashGateway);

        var output = useCase.run(new CadastrarUsuarioInput(
                request.nome(),
                request.email(),
                request.login(),
                request.senha(),
                request.tipoUsuarioId(),
                toEnderecoOrNull(request.endereco())
        ));

        return UsuarioPresenter.toResponse(output);
    }

    public UsuarioResponse buscarPorId(UUID id) {
        var useCase = BuscarUsuarioPorIdUseCase.create(usuarioGateway);
        return UsuarioPresenter.toResponse(useCase.run(id));
    }

    public List<UsuarioResponse> listarTodos() {
        var useCase = ListarUsuariosUseCase.create(usuarioGateway);
        return UsuarioPresenter.toResponseList(useCase.run());
    }

    public List<UsuarioResponse> buscarPorNome(String nome) {
        var useCase = BuscarUsuariosPorNomeUseCase.create(usuarioGateway);
        return UsuarioPresenter.toResponseList(useCase.run(nome));
    }

    public UsuarioResponse atualizar(UUID id, AtualizarUsuarioRequest request) {
        var useCase = AtualizarUsuarioUseCase.create(usuarioGateway, authenticatedUserGateway);

        var output = useCase.run(id, new AtualizarUsuarioInput(
                request.nome(),
                request.email(),
                request.login(),
                request.tipoUsuarioId(),
                toEnderecoOrNull(request.endereco())
        ));

        return UsuarioPresenter.toResponse(output);
    }

    public UsuarioResponse alterarSenha(UUID id, AlterarSenhaRequest request) {
        var useCase = AlterarSenhaUsuarioUseCase.create(
                usuarioGateway,
                passwordHashGateway,
                authenticatedUserGateway
        );

        var output = useCase.run(id, new AlterarSenhaUsuarioInput(
                request.senhaAtual(),
                request.novaSenha()
        ));

        return UsuarioPresenter.toResponse(output);
    }

    public void excluir(UUID id) {
        var useCase = ExcluirUsuarioUseCase.create(usuarioGateway, authenticatedUserGateway);
        useCase.run(id);
    }

    public UsuarioResponse salvarEndereco(UUID id, SalvarEnderecoUsuarioRequest request) {
        var useCase = AdicionarOuAtualizarEnderecoUsuarioUseCase.create(
                usuarioGateway,
                authenticatedUserGateway
        );

        var endereco = Endereco.create(
                request.rua(),
                request.numero(),
                request.complemento(),
                request.bairro(),
                request.cidade(),
                request.estado(),
                request.cep()
        );

        var output = useCase.run(id, new SalvarEnderecoUsuarioInput(endereco));

        return UsuarioPresenter.toResponse(output);
    }

    private Endereco toEnderecoOrNull(EnderecoRequest request) {
        if (request == null) {
            return null;
        }

        return Endereco.create(
                request.rua(),
                request.numero(),
                request.complemento(),
                request.bairro(),
                request.cidade(),
                request.estado(),
                request.cep()
        );
    }
}