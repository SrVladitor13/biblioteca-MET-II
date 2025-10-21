/**
 * Aplicación Frontend para Sistema de Gestión de Biblioteca
 * Maneja la interacción con la API REST del backend
 */

// Configuración de la API
const API_BASE_URL = "http://localhost:8080/api"

// Referencias a elementos del DOM
let modalPrestamo
let toastNotificacion

// Importación de Bootstrap
const bootstrap = window.bootstrap

// Inicialización
document.addEventListener("DOMContentLoaded", () => {
  modalPrestamo = new bootstrap.Modal(document.getElementById("modalPrestamo"))
  toastNotificacion = new bootstrap.Toast(document.getElementById("toastNotificacion"))

  // Event listeners para formularios
  document.getElementById("formDevolucion").addEventListener("submit", procesarDevolucion)
  document.getElementById("formRegistroSocio").addEventListener("submit", procesarRegistroSocio)

  // Permitir búsqueda con Enter
  const criterioBusqueda = document.getElementById("criterioBusqueda")
  if (criterioBusqueda) {
    criterioBusqueda.addEventListener("keypress", (e) => {
      if (e.key === "Enter") {
        buscarLibros()
      }
    })
  }
})

/**
 * Muestra el menú principal y oculta otras secciones
 */
function mostrarMenu() {
  ocultarTodasLasSecciones()
  const menuPrincipal = document.getElementById("menuPrincipal")
  menuPrincipal.style.display = "flex"
  menuPrincipal.style.flexWrap = "wrap"
  limpiarFormularios()
}

/**
 * Muestra la sección de búsqueda de libros
 */
function mostrarBuscarLibros() {
  ocultarTodasLasSecciones()
  document.getElementById("seccionBuscarLibros").style.display = "block"
  document.getElementById("criterioBusqueda").focus()
}

/**
 * Muestra la sección de devolución
 */
function mostrarDevolucion() {
  ocultarTodasLasSecciones()
  document.getElementById("seccionDevolucion").style.display = "block"
  document.getElementById("isbnDevolucion").focus()
}

/**
 * Muestra la sección de registro de socio
 */
function mostrarRegistroSocio() {
  ocultarTodasLasSecciones()
  document.getElementById("seccionRegistroSocio").style.display = "block"
  document.getElementById("nombreSocio").focus()
}

/**
 * Oculta todas las secciones de contenido
 */
function ocultarTodasLasSecciones() {
  document.querySelectorAll(".section-content").forEach((section) => {
    section.style.display = "none"
  })
  document.getElementById("menuPrincipal").style.display = "none"
}

/**
 * Limpia todos los formularios
 */
function limpiarFormularios() {
  document.getElementById("formDevolucion").reset()
  document.getElementById("formRegistroSocio").reset()
  document.getElementById("criterioBusqueda").value = ""
  document.getElementById("resultadosBusqueda").innerHTML = ""
  document.getElementById("resultadoDevolucion").innerHTML = ""
  document.getElementById("resultadoRegistro").innerHTML = ""
}

/**
 * Busca libros según el criterio ingresado
 */
async function buscarLibros() {
  const criterio = document.getElementById("criterioBusqueda").value.trim()
  const resultadosDiv = document.getElementById("resultadosBusqueda")

  resultadosDiv.innerHTML =
    '<div class="text-center"><div class="spinner-border text-primary" role="status"></div></div>'

  try {
    const url = criterio
      ? `${API_BASE_URL}/libros/buscar?criterio=${encodeURIComponent(criterio)}`
      : `${API_BASE_URL}/libros`

    const response = await fetch(url)
    const data = await response.json()

    if (data.success && data.data.length > 0) {
      mostrarResultadosLibros(data.data)
    } else {
      resultadosDiv.innerHTML = `
                <div class="alert alert-info">
                    <i class="bi bi-info-circle"></i> No se encontraron libros con ese criterio.
                </div>
            `
    }
  } catch (error) {
    console.error("Error al buscar libros:", error)
    resultadosDiv.innerHTML = `
            <div class="alert alert-danger">
                <i class="bi bi-exclamation-triangle"></i> Error al buscar libros. Verifique la conexión con el servidor.
            </div>
        `
  }
}

/**
 * Muestra los resultados de búsqueda de libros
 */
function mostrarResultadosLibros(libros) {
  const resultadosDiv = document.getElementById("resultadosBusqueda")

  let html = `
        <div class="table-responsive">
            <table class="table table-hover">
                <thead class="table-light">
                    <tr>
                        <th>ISBN</th>
                        <th>Título</th>
                        <th>Autor</th>
                        <th>Estado</th>
                        <th>Acción</th>
                    </tr>
                </thead>
                <tbody>
    `

  libros.forEach((libro) => {
    const estadoClass = libro.estado === "DISPONIBLE" ? "estado-disponible" : "estado-prestado"
    const estadoTexto = libro.estado === "DISPONIBLE" ? "Disponible" : "Prestado"
    const botonPrestamo =
      libro.estado === "DISPONIBLE"
        ? `<button class="btn btn-sm btn-primary" onclick="abrirModalPrestamo('${libro.isbn}', '${libro.titulo}')">
                   <i class="bi bi-hand-thumbs-up"></i> Prestar
               </button>`
        : `<span class="badge bg-danger">No disponible</span>`

    html += `
            <tr>
                <td><strong>${libro.isbn}</strong></td>
                <td>${libro.titulo}</td>
                <td>${libro.autor}</td>
                <td><span class="${estadoClass}">${estadoTexto}</span></td>
                <td>${botonPrestamo}</td>
            </tr>
        `
  })

  html += `
                </tbody>
            </table>
        </div>
    `

  resultadosDiv.innerHTML = html
}

/**
 * Abre el modal para realizar un préstamo
 */
function abrirModalPrestamo(isbn, titulo) {
  document.getElementById("isbnPrestamo").value = isbn
  document.getElementById("infoLibroPrestamo").innerHTML = `
        <div class="alert alert-info">
            <strong>Libro:</strong> ${titulo}<br>
            <strong>ISBN:</strong> ${isbn}
        </div>
    `
  document.getElementById("nroSocioPrestamo").value = ""
  modalPrestamo.show()
}

/**
 * Confirma y procesa el préstamo
 */
async function confirmarPrestamo() {
  const isbn = document.getElementById("isbnPrestamo").value
  const nroSocio = document.getElementById("nroSocioPrestamo").value

  if (!nroSocio) {
    mostrarNotificacion("Por favor ingrese el número de socio", "warning")
    return
  }

  try {
    const response = await fetch(`${API_BASE_URL}/prestamos`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        isbnLibro: isbn,
        nroSocio: Number.parseInt(nroSocio),
      }),
    })

    const data = await response.json()

    if (data.success) {
      mostrarNotificacion("Préstamo realizado exitosamente", "success")
      modalPrestamo.hide()
      buscarLibros() // Actualizar resultados
    } else {
      mostrarNotificacion(data.message, "danger")
    }
  } catch (error) {
    console.error("Error al realizar préstamo:", error)
    mostrarNotificacion("Error al realizar el préstamo", "danger")
  }
}

/**
 * Procesa la devolución de un libro
 */
async function procesarDevolucion(event) {
  event.preventDefault()

  const isbn = document.getElementById("isbnDevolucion").value.trim()
  const estadoDevolucion = document.querySelector('input[name="estadoDevolucion"]:checked').value
  const resultadoDiv = document.getElementById("resultadoDevolucion")

  resultadoDiv.innerHTML =
    '<div class="text-center"><div class="spinner-border text-success" role="status"></div></div>'

  try {
    const response = await fetch(`${API_BASE_URL}/prestamos/devolucion`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        isbnLibro: isbn,
        estadoDevolucion: estadoDevolucion,
      }),
    })

    const data = await response.json()

    if (data.success) {
      const multa = data.data.multa || 0
      const alertClass = multa > 0 ? "alert-warning" : "alert-success"
      const iconClass = multa > 0 ? "bi-exclamation-triangle" : "bi-check-circle"

      resultadoDiv.innerHTML = `
                <div class="alert ${alertClass}">
                    <i class="bi ${iconClass}"></i>
                    <strong>${data.message}</strong><br>
                    <hr>
                    <strong>Libro:</strong> ${data.data.libro}<br>
                    <strong>Socio:</strong> ${data.data.socio}<br>
                    <strong>Fecha de devolución:</strong> ${data.data.fechaDevolucion}<br>
                    <strong>Estado:</strong> ${data.data.estadoDevolucion}<br>
                    ${multa > 0 ? `<strong class="text-danger">Multa aplicada: $${multa}</strong>` : ""}
                </div>
            `

      document.getElementById("formDevolucion").reset()
      mostrarNotificacion(data.message, multa > 0 ? "warning" : "success")
    } else {
      resultadoDiv.innerHTML = `
                <div class="alert alert-danger">
                    <i class="bi bi-x-circle"></i> ${data.message}
                </div>
            `
    }
  } catch (error) {
    console.error("Error al procesar devolución:", error)
    resultadoDiv.innerHTML = `
            <div class="alert alert-danger">
                <i class="bi bi-exclamation-triangle"></i> Error al procesar la devolución. Verifique la conexión con el servidor.
            </div>
        `
  }
}

/**
 * Procesa el registro de un nuevo socio
 */
async function procesarRegistroSocio(event) {
  event.preventDefault()

  const nombre = document.getElementById("nombreSocio").value.trim()
  const dni = document.getElementById("dniSocio").value.trim()
  const email = document.getElementById("emailSocio").value.trim()
  const telefono = document.getElementById("telefonoSocio").value.trim()
  const resultadoDiv = document.getElementById("resultadoRegistro")

  resultadoDiv.innerHTML = '<div class="text-center"><div class="spinner-border text-info" role="status"></div></div>'

  try {
    const response = await fetch(`${API_BASE_URL}/socios`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        nombre: nombre,
        dni: dni,
        email: email || null,
        telefono: telefono || null,
      }),
    })

    const data = await response.json()

    if (data.success) {
      resultadoDiv.innerHTML = `
                <div class="alert alert-success">
                    <i class="bi bi-check-circle"></i>
                    <strong>${data.message}</strong><br>
                    <hr>
                    <strong>Número de Socio:</strong> ${data.data.nroSocio}<br>
                    <strong>Nombre:</strong> ${data.data.nombre}<br>
                    <strong>DNI:</strong> ${data.data.dni}
                </div>
            `

      document.getElementById("formRegistroSocio").reset()
      mostrarNotificacion("Socio registrado exitosamente", "success")
    } else {
      resultadoDiv.innerHTML = `
                <div class="alert alert-danger">
                    <i class="bi bi-x-circle"></i> ${data.message}
                </div>
            `
    }
  } catch (error) {
    console.error("Error al registrar socio:", error)
    resultadoDiv.innerHTML = `
            <div class="alert alert-danger">
                <i class="bi bi-exclamation-triangle"></i> Error al registrar el socio. Verifique la conexión con el servidor.
            </div>
        `
  }
}

/**
 * Muestra una notificación toast
 */
function mostrarNotificacion(mensaje, tipo = "info") {
  const toastElement = document.getElementById("toastNotificacion")
  const toastMensaje = document.getElementById("toastMensaje")

  // Configurar colores según el tipo
  const colores = {
    success: "bg-success text-white",
    danger: "bg-danger text-white",
    warning: "bg-warning text-dark",
    info: "bg-info text-white",
  }

  toastElement.className = `toast ${colores[tipo] || colores.info}`
  toastMensaje.textContent = mensaje

  toastNotificacion.show()
}
