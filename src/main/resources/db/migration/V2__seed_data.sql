INSERT INTO users (nome, email, senha_hash, perfil, ativo, created_at, updated_at) VALUES
('Administrador', 'admin@fastorderhub.com', '$2y$10$Q3NKEN8.DpMFSi8P6ZQ3sOCs6moUIadQWx8I5eJOY90KETXZ39Kku', 'ADMIN', true, NOW(), NOW()),
('Gerente Centro', 'gerente@fastorderhub.com', '$2y$10$Q3NKEN8.DpMFSi8P6ZQ3sOCs6moUIadQWx8I5eJOY90KETXZ39Kku', 'GERENTE', true, NOW(), NOW()),
('Atendente Centro', 'atendente@fastorderhub.com', '$2y$10$Q3NKEN8.DpMFSi8P6ZQ3sOCs6moUIadQWx8I5eJOY90KETXZ39Kku', 'ATENDENTE', true, NOW(), NOW()),
('Cozinha Centro', 'cozinha@fastorderhub.com', '$2y$10$Q3NKEN8.DpMFSi8P6ZQ3sOCs6moUIadQWx8I5eJOY90KETXZ39Kku', 'COZINHA', true, NOW(), NOW()),
('Cliente Demo', 'cliente@fastorderhub.com', '$2y$10$Q3NKEN8.DpMFSi8P6ZQ3sOCs6moUIadQWx8I5eJOY90KETXZ39Kku', 'CLIENTE', true, NOW(), NOW());

INSERT INTO units (nome, endereco, codigo, ativa, created_at, updated_at) VALUES
('FastOrder Centro', 'Av. Central, 100 - Centro', 'CTR01', true, NOW(), NOW()),
('FastOrder Shopping', 'Shopping Local, Piso 2', 'SHP02', true, NOW(), NOW());

INSERT INTO products (nome, descricao, preco_base, ativo, created_at, updated_at) VALUES
('Combo Burger Clássico', 'Hambúrguer, batata e refrigerante', 29.90, true, NOW(), NOW()),
('Wrap de Frango', 'Wrap com frango grelhado e molho da casa', 23.40, true, NOW(), NOW()),
('Milkshake Chocolate', 'Milkshake 400ml', 14.70, true, NOW(), NOW()),
('Batata Grande', 'Porção grande de batata frita', 12.00, true, NOW(), NOW());

INSERT INTO unit_menu_items (unit_id, product_id, disponivel, preco_override, created_at, updated_at) VALUES
(1, 1, true, NULL, NOW(), NOW()),
(1, 2, true, NULL, NOW(), NOW()),
(1, 3, true, NULL, NOW(), NOW()),
(1, 4, true, NULL, NOW(), NOW()),
(2, 1, true, 31.90, NOW(), NOW()),
(2, 3, true, NULL, NOW(), NOW()),
(2, 4, true, NULL, NOW(), NOW());

INSERT INTO inventories (unit_id, product_id, quantidade_disponivel, created_at, updated_at) VALUES
(1, 1, 20, NOW(), NOW()),
(1, 2, 15, NOW(), NOW()),
(1, 3, 30, NOW(), NOW()),
(1, 4, 50, NOW(), NOW()),
(2, 1, 10, NOW(), NOW()),
(2, 3, 8, NOW(), NOW()),
(2, 4, 25, NOW(), NOW());

INSERT INTO customer_loyalty (user_id, consentimento, saldo_pontos, created_at, updated_at) VALUES
(5, 'ACEITO', 50, NOW(), NOW());
