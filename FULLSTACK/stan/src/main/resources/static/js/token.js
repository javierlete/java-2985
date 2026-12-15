const TOKEN = 'token';

export function setToken(token) {
	sessionStorage.setItem(TOKEN, token);
}

export function getToken() {
	return sessionStorage.getItem(TOKEN);
}

export function getEmail() {
	const partes = getToken().split('.');
	const cabeceraCodificada = partes[1];
	const cabeceraJson = atob(cabeceraCodificada);
	const carga = JSON.parse(cabeceraJson);
	
	return carga.sub;		
}
