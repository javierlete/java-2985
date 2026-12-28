INSERT INTO vehiculos (matricula, marca, modelo, tipo, estado) VALUES 
	('1234ABC', 'Citroën', 'Xsara', 'Monovolumen', 0),
	('4321ABC', 'Volvo', 'Subanestrujenbajen', 'Coche', 1),
    ('5678ABC', 'Renault', 'Laguna', 'Coche', 0);

INSERT INTO roles (nombre,descripcion) VALUES
	 ('ADMINISTRADOR',NULL),
	 ('USUARIO',NULL),
	 ('EMPLEADO',NULL);

INSERT INTO usuarios (activo,rol_id,nombre,password,email) VALUES
	 (1,1,'Javier','{noop}javier','javier@email.net'),
	 (1,2,'Pepe','{noop}pepe','pepe@email.net'),
	 (1,2,'María','{noop}maria','maria@email.net'),
	 (1,3,'Paco','{noop}paco','paco@email.net');

 INSERT INTO iparflota.clientes (usuario_id,nombre,cuenta_bancaria,apellidos,nif) VALUES
	 (2,'Pepe','ES1234123412341234','Pérez','12345678Z'),
	 (3,'María','ES4321432143214321','Magdalena','87654321A');
