const TOKEN = 'token';

export function setToken(token) {
	sessionStorage.setItem(TOKEN, token);
}

export function getToken() {
	return sessionStorage.getItem(TOKEN);
}

export function getUsuario() {
	return {
		id: getId(),
		nombre: getNombre(),
		email: getEmail(),
	};
}

export function getId() {
	return carga().id;
}

export function getEmail() {
	return carga().sub;		
}

export function getNombre() {
	return carga().nombre;
}

function carga() {
    const partes = getToken().split('.');
    const cargaCodificada= partes[1];
    const cargaJson = atob(cargaCodificada);

	return JSON.parse(cargaJson);
}

export function removeToken() {
	sessionStorage.removeItem(TOKEN);
}