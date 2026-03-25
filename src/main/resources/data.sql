INSERT INTO tipos_usuario (id, nome) VALUES (1, 'CLIENTE');
INSERT INTO tipos_usuario (id, nome) VALUES (2, 'DONO_RESTAURANTE');

INSERT INTO usuarios (
    id, nome, email, login, senha_hash, status_cadastro, tipo_usuario_id, criado_em, atualizado_em
) VALUES (
    '22222222-2222-2222-2222-222222222222',
    'João da Silva',
    'joao@email.com',
    'joao',
    '$2b$10$yGVJQFo1IyZxiT0MnvmIGOx8F0jazXpzssFgxDyqu..a2as0K2jei',
    'PENDENTE',
    1,
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);

INSERT INTO usuarios (
    id, nome, email, login, senha_hash, status_cadastro, tipo_usuario_id, criado_em, atualizado_em
) VALUES (
    '11111111-1111-1111-1111-111111111111',
    'Dono Restaurante',
    'dono@email.com',
    'dono',
    '$2b$10$yGVJQFo1IyZxiT0MnvmIGOx8F0jazXpzssFgxDyqu..a2as0K2jei',
    'PENDENTE',
    2,
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);

INSERT INTO enderecos (
    usuario_id, rua, numero, complemento, cidade, bairro, estado, cep
) VALUES (
    '22222222-2222-2222-2222-222222222222',
    'Rua A',
    '100',
    'Apto 12',
    'São Paulo',
    'Sé',
    'SP',
    '01010-000'
);

INSERT INTO restaurantes (
    id, nome, tipo_cozinha, horario_funcionamento, dono_usuario_id, criado_em, atualizado_em
) VALUES (
    1,
    'Cantina do Bairro',
    'ITALIANA',
    'SEG-SEX 11:00-22:00',
    '11111111-1111-1111-1111-111111111111',
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);

INSERT INTO enderecos_restaurante (
    restaurante_id, rua, numero, complemento, bairro, cidade, estado, cep
) VALUES (
    1,
    'Rua das Flores',
    '50',
    'Loja 2',
    'Centro',
    'São Paulo',
    'SP',
    '01000-000'
);

INSERT INTO itens_cardapio (
    id, restaurante_id, nome, descricao, preco, apenas_consumo_no_local, caminho_foto, criado_em, atualizado_em
) VALUES (
    1,
    1,
    'Lasanha da Casa',
    'Lasanha bolonhesa gratinada',
    39.90,
    FALSE,
    '/fotos/lasanha-da-casa.png',
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);
