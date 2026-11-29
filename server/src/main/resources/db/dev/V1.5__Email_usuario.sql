alter table tb_user add column email varchar(255);

update tb_user set email = 'admin@ecommerce.com' where username = 'admin';
update tb_user set email = 'teste@ecommerce.com' where username = 'teste';
update tb_user set email = 'other@ecommerce.com' where username = 'other';
update tb_user set email = 'novo@ecommerce.com' where username = 'novo';
