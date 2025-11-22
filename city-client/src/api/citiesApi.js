const CITIES_BASE = 'https://localhost:1333/cities-service'; // при необходимости поменяй URL

async function request(method, url, body) {
    const options = {
        method,
        headers: {
            'Content-Type': 'application/json',
        },
    };
    if (body !== undefined) {
        options.body = JSON.stringify(body);
    }

    const resp = await fetch(url, options);

    if (!resp.ok) {
        let text;
        try {
            text = await resp.text();
        } catch {
            text = resp.statusText;
        }
        throw new Error(
            `HTTP ${resp.status} ${resp.statusText}: ${text || 'ошибка запроса'}`
        );
    }

    if (resp.status === 204) return null;
    return resp.json();
}

export async function fetchCitiesPage({ page, size, sort, filters }) {
    const body = { page, size, sort };
    if (filters) body.filters = filters;

    return request('POST', `${CITIES_BASE}/cities/query`, body);
}

export async function createCity(dto) {
    return request('POST', `${CITIES_BASE}/cities`, dto);
}

export async function updateCity(id, dto) {
    return request('PUT', `${CITIES_BASE}/cities/${id}`, dto);
}

export async function deleteCity(id) {
    return request('DELETE', `${CITIES_BASE}/cities/${id}`);
}
