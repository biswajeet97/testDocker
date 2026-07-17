
const API_URL = '/api/hello'

const getAllEmployee = async () => {
    
    try {
        const response = await fetch(API_URL);
        if (!response.ok) {
            throw new Error(`Request failed with status ${response.status}`)
        }
        return await response.json()
    } catch(error) {
        console.error(error)
    }
}

export default getAllEmployee
