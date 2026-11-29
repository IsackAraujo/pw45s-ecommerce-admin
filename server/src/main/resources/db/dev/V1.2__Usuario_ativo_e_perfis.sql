alter table tb_user add column ativo boolean not null default false;
update tb_user set ativo = true;

update tb_authority set authority = 'ROLE_VISUALIZADOR' where authority = 'ROLE_USER';
insert into tb_authority (authority) values ('ROLE_OPERADOR');

delete from tb_user_authorities
 where user_id = (select id from tb_user where username = 'other');
insert into tb_user_authorities (user_id, authority_id)
select u.id, a.id from tb_user u, tb_authority a
 where u.username = 'other' and a.authority = 'ROLE_OPERADOR';

insert into tb_user (provider, display_name, username, password, ativo)
values ('local', 'Usuario Novo', 'novo',
        '$2a$10$.PVIfB07x.SfMYTcToxL0.yxcLWU0GbS2NUO1W1QAvqMm/TsFhVem', false);
