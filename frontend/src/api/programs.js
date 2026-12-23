const API_URL = 'http://localhost:8080'

export async function fetchPrograms() {
    const response = await fetch(`${API_URL}/programs`)
    if (!response.ok) {
        throw new Error(`Server answered with status ${response.status}`)
    }
    return response.json()
}

export async function createProgram(program) {
    const response = await fetch(`${API_URL}/programs`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json'},
        body: JSON.stringify(program),
    })
    const data = await response.json()
    if (!response.ok) {
        const error = new Error(data.message ?? `Server answer with status ${response.status}`)
        error.errors = data.errors
        throw error
    }
    return data
}

export async function deleteProgram(id) {
    const response = await fetch(`${API_URL}/programs/${id}`, { method: 'DELETE'})
    if (!response.ok) {
        throw new Error(`Server answered with status ${response.status}`)
    }
}