package com.rafaelcosta.api_gestao_restaurantes.unit.app;

import com.rafaelcosta.api_gestao_restaurantes.ApiGestaoRestaurantesApplication;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class ApiGestaoRestaurantesApplicationTest {

    @Test
    @DisplayName("Deve carregar classe principal")
    void deveCarregarClassePrincipal() {
        assertDoesNotThrow(() -> Class.forName(ApiGestaoRestaurantesApplication.class.getName()));
    }
}
