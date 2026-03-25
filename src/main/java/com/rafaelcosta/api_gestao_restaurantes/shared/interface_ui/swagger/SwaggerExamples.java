package com.rafaelcosta.api_gestao_restaurantes.shared.interface_ui.swagger;

public final class SwaggerExamples {

    private SwaggerExamples() {
    }

    public static final String PROBLEM_400_VALIDACAO = """
            {
              "type": "about:blank",
              "title": "Erro de validação",
              "status": 400,
              "detail": "Um ou mais campos são inválidos",
              "instance": "/api/v1/recurso",
              "path": "/api/v1/recurso",
              "application": "api-gestao-restaurantes",
              "timestamp": "2026-03-24T10:00:00",
              "errors": {
                "nome": "must not be blank"
              }
            }
            """;

    public static final String PROBLEM_401 = """
            {
              "type": "about:blank",
              "title": "Não autenticado",
              "status": 401,
              "detail": "Usuário não autenticado",
              "instance": "/api/v1/recurso",
              "path": "/api/v1/recurso"
            }
            """;

    public static final String PROBLEM_403 = """
            {
              "type": "about:blank",
              "title": "Acesso negado",
              "status": 403,
              "detail": "Você não possui permissão para executar esta operação",
              "instance": "/api/v1/recurso",
              "path": "/api/v1/recurso"
            }
            """;

    public static final String PROBLEM_404 = """
            {
              "type": "about:blank",
              "title": "Recurso não encontrado",
              "status": 404,
              "detail": "Recurso não encontrado",
              "instance": "/api/v1/recurso/1",
              "path": "/api/v1/recurso/1"
            }
            """;

    public static final String PROBLEM_409 = """
            {
              "type": "about:blank",
              "title": "Conflito de negócio",
              "status": 409,
              "detail": "Já existe um recurso com os dados informados",
              "instance": "/api/v1/recurso",
              "path": "/api/v1/recurso"
            }
            """;
}
