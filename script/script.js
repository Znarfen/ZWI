function wait(amount) {
    setTimeout(function (){}, amount);
};

async function getFiles(path) {
    try {
        const response = await fetch("http://localhost:8080/files" , {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                path: path
            })
        });

        if (!response.ok) {
            throw new Error(`HTTP error: ${response.status}`);
        }

        const data = await response.json();
        console.log(data);
        return data;
    } catch (error) {
        console.error("Error:", error);
    }
}