const TOKEN = 'token';

export function guardarToken(token) {
    sessionStorage.setItem(TOKEN, token);
}
export function tokenPayload() {
    return JSON.parse(atob(sessionStorage.getItem(TOKEN).split('.')[1]));
}