const TOKEN = 'token';

export function borrarToken() {
    sessionStorage.removeItem(TOKEN);
}

export function recuperarToken() {
    return sessionStorage.getItem(TOKEN);
}

export function guardarToken(token) {
    sessionStorage.setItem(TOKEN, token);
}

export function tokenPayload() {
    const token = sessionStorage.getItem(TOKEN);
    if (!token) {
        return null;
    }

    const encodedPayload = token.split('.')[1];
    const base64 = encodedPayload.replace(/-/g, '+').replace(/_/g, '/');
    const paddedBase64 = base64.padEnd(Math.ceil(base64.length / 4) * 4, '=');
    const decodedPayload = Array.from(atob(paddedBase64), character =>
        `%${character.charCodeAt(0).toString(16).padStart(2, '0')}`
    ).join('');

    return JSON.parse(decodeURIComponent(decodedPayload));
}