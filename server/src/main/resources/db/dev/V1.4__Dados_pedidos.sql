insert into tb_customer (name, email) values ('Maria Silva', 'maria.silva@email.com');
insert into tb_customer (name, email) values ('João Pereira', 'joao.pereira@email.com');
insert into tb_customer (name, email) values ('Ana Souza', 'ana.souza@email.com');
insert into tb_customer (name, email) values ('Carlos Oliveira', 'carlos.oliveira@email.com');
insert into tb_customer (name, email) values ('Fernanda Lima', 'fernanda.lima@email.com');
insert into tb_customer (name, email) values ('Lucas Almeida', 'lucas.almeida@email.com');

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '350 days' + interval '11 hours', 'ENTREGUE', 1990.00, 'BR339670711SL', 6);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1990.00, (select max(id) from tb_order), 1);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '335 days' + interval '8 hours', 'ENTREGUE', 18358.99, 'BR200604502SL', 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 7555.00, (select max(id) from tb_order), 6);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 799.99, (select max(id) from tb_order), 7);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '320 days' + interval '19 hours', 'ENTREGUE', 1990.00, 'BR797808098SL', 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1990.00, (select max(id) from tb_order), 1);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '305 days' + interval '19 hours', 'ENTREGUE', 3447.99, 'BR553778756SL', 6);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 799.99, (select max(id) from tb_order), 7);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 199.00, (select max(id) from tb_order), 4);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '290 days' + interval '9 hours', 'ENTREGUE', 3578.99, 'BR507943839SL', 3);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1129.99, (select max(id) from tb_order), 3);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '270 days' + interval '19 hours', 'ENTREGUE', 17554.00, 'BR593303705SL', 1);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 7555.00, (select max(id) from tb_order), 6);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 9999.00, (select max(id) from tb_order), 5);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '250 days' + interval '16 hours', 'ENTREGUE', 799.99, 'BR414797776SL', 5);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 799.99, (select max(id) from tb_order), 7);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '230 days' + interval '20 hours', 'ENTREGUE', 20003.00, 'BR410727955SL', 6);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 7555.00, (select max(id) from tb_order), 6);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 9999.00, (select max(id) from tb_order), 5);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '210 days' + interval '12 hours', 'ENTREGUE', 4898.00, 'BR586845604SL', 1);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 2449.00, (select max(id) from tb_order), 2);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '200 days' + interval '18 hours', 'CANCELADO', 2428.99, null, 6);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1129.99, (select max(id) from tb_order), 3);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1299.00, (select max(id) from tb_order), 8);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '190 days' + interval '15 hours', 'ENTREGUE', 20003.00, 'BR507437181SL', 3);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 9999.00, (select max(id) from tb_order), 5);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 7555.00, (select max(id) from tb_order), 6);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '175 days' + interval '20 hours', 'ENTREGUE', 8883.99, 'BR438715135SL', 3);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 199.00, (select max(id) from tb_order), 4);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 7555.00, (select max(id) from tb_order), 6);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1129.99, (select max(id) from tb_order), 3);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '160 days' + interval '18 hours', 'ENTREGUE', 3748.00, 'BR636045484SL', 4);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1299.00, (select max(id) from tb_order), 8);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '140 days' + interval '19 hours', 'ENTREGUE', 4877.99, 'BR727694430SL', 4);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1299.00, (select max(id) from tb_order), 8);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1129.99, (select max(id) from tb_order), 3);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '125 days' + interval '20 hours', 'ENTREGUE', 5508.97, 'BR150590821SL', 4);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 799.99, (select max(id) from tb_order), 7);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 1129.99, (select max(id) from tb_order), 3);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '110 days' + interval '17 hours', 'ENTREGUE', 2259.98, 'BR168212356SL', 1);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 1129.99, (select max(id) from tb_order), 3);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '95 days' + interval '18 hours', 'ENTREGUE', 11298.00, 'BR873869166SL', 4);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1299.00, (select max(id) from tb_order), 8);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 9999.00, (select max(id) from tb_order), 5);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '84 days' + interval '14 hours', 'ENTREGUE', 18353.99, 'BR269820594SL', 1);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 9999.00, (select max(id) from tb_order), 5);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 799.99, (select max(id) from tb_order), 7);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 7555.00, (select max(id) from tb_order), 6);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '70 days' + interval '16 hours', 'ENTREGUE', 9999.00, 'BR214257751SL', 4);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 9999.00, (select max(id) from tb_order), 5);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '63 days' + interval '16 hours', 'ENTREGUE', 2648.00, 'BR936043811SL', 6);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 199.00, (select max(id) from tb_order), 4);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '50 days' + interval '8 hours', 'ENTREGUE', 15110.00, 'BR220117054SL', 5);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 7555.00, (select max(id) from tb_order), 6);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '41 days' + interval '9 hours', 'ENTREGUE', 2189.00, 'BR885879795SL', 3);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 199.00, (select max(id) from tb_order), 4);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1990.00, (select max(id) from tb_order), 1);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '35 days' + interval '18 hours', 'ENTREGUE', 1129.99, 'BR610330567SL', 4);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1129.99, (select max(id) from tb_order), 3);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '28 days' + interval '11 hours', 'ENTREGUE', 19998.00, 'BR679064766SL', 5);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 9999.00, (select max(id) from tb_order), 5);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '20 days' + interval '16 hours', 'ENTREGUE', 10212.98, 'BR584779555SL', 6);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 199.00, (select max(id) from tb_order), 4);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 7555.00, (select max(id) from tb_order), 6);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 1129.99, (select max(id) from tb_order), 3);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '15 days' + interval '13 hours', 'CANCELADO', 199.00, null, 1);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 199.00, (select max(id) from tb_order), 4);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '12 days' + interval '11 hours', 'EM_TRANSPORTE', 12647.00, 'BR172370545SL', 1);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 199.00, (select max(id) from tb_order), 4);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 9999.00, (select max(id) from tb_order), 5);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '10 days' + interval '18 hours', 'EM_TRANSPORTE', 12448.00, 'BR621209849SL', 1);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 9999.00, (select max(id) from tb_order), 5);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '9 days' + interval '20 hours', 'CANCELADO', 29812.98, null, 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 1129.99, (select max(id) from tb_order), 3);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 7555.00, (select max(id) from tb_order), 6);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 9999.00, (select max(id) from tb_order), 5);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '8 days' + interval '18 hours', 'EM_SEPARACAO', 2449.00, null, 4);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '7 days' + interval '18 hours', 'EM_SEPARACAO', 1798.98, null, 4);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 799.99, (select max(id) from tb_order), 7);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 199.00, (select max(id) from tb_order), 4);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '6 days' + interval '11 hours', 'PAGO', 4638.00, null, 6);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1990.00, (select max(id) from tb_order), 1);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 199.00, (select max(id) from tb_order), 4);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '5 days' + interval '11 hours', 'PAGO', 4146.00, null, 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1299.00, (select max(id) from tb_order), 8);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 199.00, (select max(id) from tb_order), 4);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '4 days' + interval '20 hours', 'PAGO', 4439.00, null, 1);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 1990.00, (select max(id) from tb_order), 1);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '3 days' + interval '15 hours', 'AGUARDANDO_PAGAMENTO', 1599.98, null, 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 799.99, (select max(id) from tb_order), 7);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '2 days' + interval '14 hours', 'AGUARDANDO_PAGAMENTO', 6429.00, null, 2);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 1990.00, (select max(id) from tb_order), 1);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 2449.00, (select max(id) from tb_order), 2);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

insert into tb_order (order_date, status, total, tracking_code, customer_id) values (date_trunc('day', now()) - interval '1 days' + interval '11 hours', 'AGUARDANDO_PAGAMENTO', 20197.00, null, 3);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (2, 9999.00, (select max(id) from tb_order), 5);
insert into tb_order_item (quantity, unit_price, order_id, product_id) values (1, 199.00, (select max(id) from tb_order), 4);
insert into tb_status_history (previous_status, new_status, note, changed_at, order_id) values (null, 'AGUARDANDO_PAGAMENTO', 'Pedido realizado pelo cliente', (select order_date from tb_order where id = (select max(id) from tb_order)), (select max(id) from tb_order));

