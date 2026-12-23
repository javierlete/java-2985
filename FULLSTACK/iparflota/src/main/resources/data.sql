INSERT INTO vehiculos (matricula, marca, modelo, tipo, estado) VALUES 
	('1234ABC', 'Citroën', 'Xsara', 'Monovolumen', 0),
	('4321ABC', 'Volvo', 'Subanestrujenbajen', 'Coche', 1),
    ('5678ABC', 'Renault', 'Laguna', 'Coche', 0);

INSERT INTO iparflota.roles (nombre,descripcion) VALUES
	 ('ADMINISTRADOR',NULL),
	 ('USUARIO',NULL),
	 ('EMPLEADO',NULL);

INSERT INTO iparflota.usuarios (activo,rol_id,nombre,password,email) VALUES
	 (1,1,'Javier','{noop}javier','javier@email.net'),
	 (1,2,'Pepe','{noop}pepe','pepe@email.net'),
	 (1,2,'María','{noop}maria','maria@email.net'),
	 (1,3,'Paco','{noop}paco','paco@email.net');
