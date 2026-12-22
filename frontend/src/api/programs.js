const API_URL = 'http://localhost:8080'

export async function fetchPrograms() {
    const response = await fetch(`${API_URL}/programs`)
    if (!response.ok) {
        throw new Error(`Server answered with status ${response.status}`)
    }
    return response.json()
}