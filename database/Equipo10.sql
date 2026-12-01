-- ANDRÉ BALAREZO RODRIGUEZ 25130779
-- KAROL ELISA PASTRANA GUTIÉRREZ 25130832

create database juegosPanamericanos;
use juegosPanamericanos;

create table pais(
	idPais		int auto_increment primary key not null unique,
    nombre		varchar(60) not null unique,
    abrev		char(3) not null unique,
    subRegion	varchar(20) not null,
    constraint chk_pais_subRegion check (subRegion in ('Norteamérica', 'Centroamérica', 'Caribe', 'Sudamérica'))
);

create table deporte(
	idDeporte	int auto_increment primary key not null unique,
    nombre 		varchar(50) not null unique,
    tipo		varchar(15) not null,
    constraint chk_deporte_tipo check (tipo in ('Individual', 'Equipo')),
    descripcion varchar(255) not null
);

create table sede (
    idSede 		int auto_increment primary key not null unique,
    nombSede 	varchar(80) not null unique,
    presupuesto double not null,
    constraint chk_sede_psto check(presupuesto >= 0),
    primNom 	varchar(30) not null,
    segNom 		varchar(30) null,
    primApe 	varchar(30) not null,
    segApe 		varchar(30) null
);

create table persona (
    idPersona	int auto_increment primary key not null unique,
    primNom 	varchar(30) not null,
    segNom 		varchar(30) null,
    primApe 	varchar(30) not null,
    segApe 		varchar(30) null,
    fechaNac	date not null,
    sexo 		char(1) not null,
    constraint chk_persona_sexo check (sexo in ('M', 'F')),
    nacionalidad varchar(50) not null,
    idPais 		int not null,
    foreign key (idPais) references pais(idPais)
);

create table atleta (
    idPersona 	int not null unique,
    idAtleta 	int not null unique auto_increment,
    primary key (idPersona, idAtleta),
    foreign key (idPersona) references persona(idPersona) on delete cascade on update cascade,
    estatura 	decimal(3,2) not null,
    constraint chk_atleta_est check (estatura> 0 and estatura < 3),
    peso 		decimal(5,2) not null,
    constraint chk_atleta_peso check (peso> 0 and peso < 200)
);

create table entrenador (
    idPersona	 int not null unique,
    idEntrenador int not null unique auto_increment,
    primary key (idPersona, idEntrenador),
    foreign key (idPersona) references persona(idPersona) on delete cascade on update cascade,
    nvlCertificacion varchar(15) not null,
    constraint chk_entrenador_cert check (nvlCertificacion in ('nacional', 'continental', 'internacional')),
    esEntrenadorJefe int null,
    foreign key (esEntrenadorJefe) references entrenador(idEntrenador) on delete set null
);

create table juez (
    idPersona 	int not null unique,
    idJuez 		int not null unique auto_increment,
    primary key (idPersona, idJuez),
    foreign key (idPersona) references persona(idPersona) on delete cascade on update cascade,
    aniosExperiencia int not null,
    constraint chk_juez_exp check (aniosExperiencia >= 0),
    certificacion varchar(60) not null,
    idDeporte 	int not null,
    foreign key (idDeporte) references deporte(idDeporte)
);

create table acreditacion (
    idAcreditacion 	int auto_increment primary key not null,
    idPersona 		int not null unique,
    foreign key (idPersona) references persona(idPersona) on delete cascade on update cascade,
    nivelAcceso 	varchar(20) not null,
    constraint chk_acred_nivel check (nivelAcceso in ('villa', 'sedes', 'todas las zonas')),
    fechaEmision 	date not null,
    fechaVencimiento date not null,
    constraint chk_acred_fechas check (fechaVencimiento > fechaEmision)
);

create table prueba (
    idDeporte 	int not null,
    numPrueba 	int not null unique auto_increment,
    primary key (idDeporte, numPrueba),
    foreign key (idDeporte) references deporte(idDeporte) on delete cascade on update cascade,
    nombre 		varchar(80) not null,
    categoria 	varchar(10) not null,
    constraint chk_prueba_cat check (categoria in ('varonil', 'femenil', 'mixto')),
    unidad 		varchar(10) not null
);

create table instalacion (
    idSede 			int not null,
    numInstalacion int not null unique auto_increment,
    primary key (idSede, numInstalacion),
    foreign key (idSede) references sede(idSede) on delete cascade on update cascade,
    nombre 			varchar(80) not null,
    tipo 			varchar(30) not null,
    capacidad 		int not null,
    constraint chk_inst_cap check (capacidad > 0),
    cd 				varchar(60) not null,
    calle 			varchar(80) not null,
    cp 				char(5) not null,
    constraint chk_inst_cp check (cp regexp '^[0-9]{5}$'),
    col 			varchar(60) not null,
    num 			varchar(10) not null
);

create table competencia (
    idCompetencia 	int auto_increment primary key not null,
    idDeporte 		int not null,
    numPrueba 		int not null,
    foreign key (idDeporte, numPrueba) references prueba(idDeporte, numPrueba) on delete cascade on update cascade,
    idSede 			int not null,
    numInstalacion 	int not null,
    foreign key (idSede, numInstalacion) references instalacion(idSede, numInstalacion) on delete cascade on update cascade,
    idJuez 			int not null,
    foreign key (idJuez) references juez(idJuez),
    fase 			varchar(15) not null,
    constraint chk_comp_fase check (fase in ('eliminatoria', 'semifinal', 'final')),
    fecha 			date not null
);

create table atleta_competencia (
    idAtleta 		int not null,
    idCompetencia 	int not null,
    primary key (idAtleta, idCompetencia),
    foreign key (idAtleta) references atleta(idAtleta) on delete cascade on update cascade,
    foreign key (idCompetencia) references competencia(idCompetencia) on delete cascade on update cascade,
    marca 			decimal(8,2) null,
    lugar 			int null,
    constraint chk_part_lugar check (lugar >= 1),
    medalla 		varchar(10) null,
    constraint chk_part_medalla check (medalla in ('oro', 'plata', 'bronce'))
);

create table persona_telefono (
    idPersona 		int not null,
    telefono 		varchar(15) not null,
    primary key (idPersona, telefono),
    foreign key (idPersona) references persona(idPersona) on delete cascade on update cascade
);

create table persona_idioma (
    idPersona 		int not null,
    idioma 			varchar(30) not null,
    primary key (idPersona, idioma),
    foreign key (idPersona) references persona(idPersona) on delete cascade on update cascade
);

create table instalacion_servicio (
    idSede 			int not null,
    numInstalacion 	int not null,
    servicio		 varchar(40) not null,
    primary key (idSede, numInstalacion, servicio),
    foreign key (idSede, numInstalacion) references instalacion(idSede, numInstalacion) on delete cascade on update cascade
);


-- select * from sede;
-- delete from sede where idSede =1;
-- alter table sede auto_increment = 1;

-- select * from persona;