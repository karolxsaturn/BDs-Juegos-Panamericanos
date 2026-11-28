-- KAROL ELISA PASTRANA GUTIÉRREZ
create database hospital;
use hospital;

create table persona(
	idpersona		int primary key not null unique,
    nombre			varchar(50) not null,
    fechaNacimiento	varchar(10)
);

create table paciente(
	idpersona		int primary key not null unique,
    constraint fk_pacientepersona foreign key (idpersona) references persona(idpersona)
);

create table medico (
	idpersona		int primary key not null,
    idsupervisor	int,
    constraint fk_medicopersona foreign key (idpersona)references persona(idpersona),
    constraint fk_medicomedico foreign key(idsupervisor)references medico (idpersona)
);

create table expediente(
	idexpediente	int primary key not null unique,
    fechaapertura	varchar(10),
    idpaciente 		int,
    constraint fk_exppaciente foreign key (idpaciente) references paciente(idpersona)
);

create table consulta(
	idconsulta		int primary key not null,
    fechaconsulta	varchar(10),
    idpaciente		int,
    constraint fk_consultapaciente foreign key (idpaciente) references paciente (idpersona)
);

create table medico_paciente(
	idmedico		int not null,
    idpaciente		int not null,
    constraint pk_medpac primary key (idmedico,idpaciente),
    constraint fk_medpacmedico foreign key (idmedico) references medico(idpersona),
	constraint fk_medpacpaciente foreign key (idpaciente) references paciente(idpersona)
);

create table diangstico(
	idconsulta		int not null,
    numdiagnostico	int not null,
    constraint pk_diagnostico primary key(idconsulta, numdiagnostico),
    constraint fk_diagconsult foreign key (idconsulta) references consulta(idconsulta),
    descripcion		varchar(60)
);

create table telefono(
	idpaciente		int not null, 
    numtelefono		varchar(10),
    constraint pk_telefono primary key(idpaciente, numtelefono),
    constraint fk_telpac foreign key (idpaciente) references paciente (idpersona)
);

select * 
from persona;


