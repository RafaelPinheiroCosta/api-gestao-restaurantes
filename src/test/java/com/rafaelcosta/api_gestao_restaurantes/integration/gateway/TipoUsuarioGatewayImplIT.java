package com.rafaelcosta.api_gestao_restaurantes.integration.gateway;

import com.rafaelcosta.api_gestao_restaurantes.integration.support.AbstractIntegrationTest;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.entity.TipoUsuario;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

class TipoUsuarioGatewayImplIT extends AbstractIntegrationTest {

    @Autowired
    private ITipoUsuarioGateway tipoUsuarioGateway;

    @Test
    @DisplayName("Deve salvar buscar atualizar listar e excluir tipo de usuario pelo gateway")
    void deveSalvarBuscarAtualizarListarEExcluirTipoDeUsuarioPeloGateway() {
        TipoUsuario salvo = tipoUsuarioGateway.salvar(TipoUsuario.createNovo("TIPO_GATEWAY_IT"));

        assertNotNull(salvo.getId());
        assertEquals("TIPO_GATEWAY_IT", salvo.getNome());

        var porId = tipoUsuarioGateway.buscarPorId(salvo.getId());
        assertTrue(porId.isPresent());
        assertEquals("TIPO_GATEWAY_IT", porId.get().getNome());

        var porNome = tipoUsuarioGateway.buscarPorNome("tipo_gateway_it");
        assertTrue(porNome.isPresent());
        assertEquals(salvo.getId(), porNome.get().getId());

        salvo.alterarNome("TIPO_GATEWAY_IT_ALT");
        TipoUsuario atualizado = tipoUsuarioGateway.atualizar(salvo);
        assertEquals("TIPO_GATEWAY_IT_ALT", atualizado.getNome());

        assertTrue(tipoUsuarioGateway.listarTodos().stream().anyMatch(t -> t.getId().equals(salvo.getId())));
        assertTrue(tipoUsuarioGateway.existeUsuarioAssociado(1L));
        assertFalse(tipoUsuarioGateway.existeUsuarioAssociado(salvo.getId()));

        tipoUsuarioGateway.excluir(salvo.getId());
        assertTrue(tipoUsuarioGateway.buscarPorId(salvo.getId()).isEmpty());
    }
}
