INSERT INTO tutorial (id, code, title, description, created_at)
VALUES (
    'a0000000-0000-0000-0000-000000000001',
    'whatsapp_send_message',
    'Enviar mensagem no WhatsApp',
    'Tutorial guiado por voz para ensinar a enviar uma mensagem de texto pelo WhatsApp.',
    now()
);

INSERT INTO tutorial_step (id, tutorial_id, step_order, instruction, created_at)
VALUES
    ('a0000000-0000-0000-0000-000000000011', 'a0000000-0000-0000-0000-000000000001', 1,
     'Abra o aplicativo do WhatsApp tocando no icone verde na tela inicial.', now()),
    ('a0000000-0000-0000-0000-000000000012', 'a0000000-0000-0000-0000-000000000001', 2,
     'Toque no contato para o qual deseja enviar uma mensagem.', now()),
    ('a0000000-0000-0000-0000-000000000013', 'a0000000-0000-0000-0000-000000000001', 3,
     'Toque no campo de texto na parte inferior da tela e digite sua mensagem.', now()),
    ('a0000000-0000-0000-0000-000000000014', 'a0000000-0000-0000-0000-000000000001', 4,
     'Toque no botao verde com a seta para enviar a mensagem.', now());
