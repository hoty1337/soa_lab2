const DEFAULT_HEADERS = {
    'Content-Type': 'application/json',
};

async function parseError(response) {
    let message = `HTTP ${response.status}`;
    let details = [];

    try {
        const data = await response.json();
        if (data.message) message = data.message;
        if (Array.isArray(data.details)) details = data.details;
    } catch { }

    const error = new Error(message);
    error.status = response.status;
    error.details = details;
    return error;
}

export async function apiGet(url) {
    const resp = await fetch(url, {
        method: 'GET',
        headers: DEFAULT_HEADERS,
    });

    if (!resp.ok) {
        throw await parseError(resp);
    }
    return resp.json();
}

export async function apiPost(url, body) {
    const resp = await fetch(url, {
        method: 'POST',
        headers: DEFAULT_HEADERS,
        body: JSON.stringify(body),
    });

    if (!resp.ok) {
        throw await parseError(resp);
    }
    return resp.json();
}

export async function apiPut(url, body) {
    const resp = await fetch(url, {
        method: 'PUT',
        headers: DEFAULT_HEADERS,
        body: JSON.stringify(body),
    });

    if (!resp.ok) {
        throw await parseError(resp);
    }
    return resp.json();
}

export async function apiDelete(url) {
    const resp = await fetch(url, {
        method: 'DELETE',
        headers: DEFAULT_HEADERS,
    });

    if (!resp.ok && resp.status !== 204) {
        throw await parseError(resp);
    }
}
