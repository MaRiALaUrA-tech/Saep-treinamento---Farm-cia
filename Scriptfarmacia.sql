create database farmacia;

create table medicamento(
	medicamento_id serial primary key,
	nome varchar (50) not null unique,
    dosagem varchar (60) not null,
    forma_administração varchar (20) not null,
    condicao_armazenamento varchar (20) not null,
    validade date not null,
    lote varchar (100) not null
);

create table movimentacao(
	movimentacao_id serial primary key,
	medicamento_id int,
	data_movimentacao timestamp not null,
	entrou_medicamento boolean not null,
	responsavel varchar (100) not null
);

create table estoque(
	estoque_id serial primary key,
	medicamento_id int,
	qtd_estoque_medicamento int not null
);

alter table movimentacao add constraint fk_medicamento foreign key (medicamento_id) references medicamento (medicamento_id);
alter table estoque add constraint fk_medicamento foreign key (medicamento_id) references medicamento (medicamento_id);