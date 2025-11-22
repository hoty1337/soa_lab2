const GENOCIDE_BASE = 'https://localhost:2333/genocide-service';

async function request(method, url, body) {
    const options = {
        method,
        headers: { 'Content-Type': 'application/json' },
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

export async function killCity(id) {
    return request('POST', `${GENOCIDE_BASE}/genocide/kill/${id}`);
}

export async function deportPopulation(fromId, toId) {
    return request(
        'POST',
        `${GENOCIDE_BASE}/genocide/deport/${fromId}/${toId}`
    );
}
