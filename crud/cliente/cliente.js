const BASE_URL = "http://localhost:8080/servicio";

// OBTENER PERSONA 
async function obtenerPersona() {
    const documento = document.getElementById("documento").value.trim();
    if (!documento) return alert("Ingrese un documento");

    const url = `${BASE_URL}/personas?id=${documento}`;
    console.log("URL solicitada:", url);

    try {
        const respuesta = await fetch(url);
        if (!respuesta.ok) {
            const errorText = await respuesta.text();
            throw new Error(`Error ${respuesta.status}: ${errorText}`);
        }
        const persona = await respuesta.json();

        document.getElementById("nombre").value = persona.nombre || "";
        document.getElementById("telefono").value = persona.telefono || "";
        document.getElementById("edad").value = persona.edad || "";
        document.getElementById("profesion").value = persona.profesion || "";
        document.getElementById("password").value = persona.password || "";
        document.getElementById("tipo").value = persona.tipo || "";

        console.log("Persona encontrada:", persona);
    } catch (error) {
        console.error(error);
        alert("Error al buscar persona: " + error.message);
    }
}

// REGISTRAR PERSONA
async function registrarPersona() {
    const persona = obtenerDatosFormulario();
    if (!persona) return;

    try {
        const respuesta = await fetch(`${BASE_URL}/guardar`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(persona)
        });

        if (!respuesta.ok) throw new Error(await respuesta.text());

        const resultado = await respuesta.json();
        alert("✅ Persona registrada con éxito");
        console.log("Registrada:", resultado);
        limpiarFormulario();
    } catch (error) {
        alert("Error al registrar: " + error.message);
    }
}

//  ACTUALIZAR PERSONA
async function actualizarPersona() {
    const persona = obtenerDatosFormulario();
    if (!persona) return;

    try {
        const respuesta = await fetch(`${BASE_URL}/actualizar`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(persona)
        });

        if (!respuesta.ok) throw new Error(await respuesta.text());

        alert("✅ Persona actualizada con éxito");
        limpiarFormulario();
    } catch (error) {
        alert("Error al actualizar: " + error.message);
    }
}

// ELIMINAR PERSONA
async function eliminarPersona() {
    const documento = document.getElementById("documento").value.trim();
    if (!documento) return alert("Ingrese un documento para eliminar");

    if (!confirm("¿Está seguro de eliminar esta persona?")) return;

    try {
        const respuesta = await fetch(`${BASE_URL}/eliminar/${documento}`, {
            method: "DELETE"
        });

        if (!respuesta.ok) throw new Error(await respuesta.text());

        alert("✅ Persona eliminada con éxito");
        limpiarFormulario();
    } catch (error) {
        alert("Error al eliminar: " + error.message);
    }
}

//LISTA DE PERSONAs
async function obtenerListaPersonas() {
    try {
        const respuesta = await fetch(`${BASE_URL}/personas-list`);
        if (!respuesta.ok) throw new Error(await respuesta.text());

        const personas = await respuesta.json();
        console.clear();
        console.log("=== LISTA DE PERSONAS ===");
        personas.forEach((p, i) => {
            console.log(`Persona ${i+1}:`, p);
        });
        alert(`Se encontraron ${personas.length} personas. Revisa la consola.`);
    } catch (error) {
        alert("Error al obtener lista: " + error.message);
    }
}

//  UTILIDADES
function obtenerDatosFormulario() {
    const documento = document.getElementById("documento").value.trim();
    const nombre = document.getElementById("nombre").value.trim();
    const telefono = document.getElementById("telefono").value.trim();
    const edad = document.getElementById("edad").value;
    const profesion = document.getElementById("profesion").value.trim();
    const password = document.getElementById("password").value.trim();
    const tipo = document.getElementById("tipo").value;

    if (!documento || !nombre || !telefono || !edad || !profesion || !tipo) {
        alert("Por favor complete todos los campos obligatorios");
        return null;
    }

    return {
        documento,
        nombre,
        telefono,
        edad: parseInt(edad),
        profesion,
        password: password || documento,
        tipo: parseInt(tipo)
    };
}

function limpiarFormulario() {
    document.getElementById("documento").value = "";
    document.getElementById("nombre").value = "";
    document.getElementById("telefono").value = "";
    document.getElementById("edad").value = "";
    document.getElementById("profesion").value = "";
    document.getElementById("password").value = "";
    document.getElementById("tipo").value = "";
}