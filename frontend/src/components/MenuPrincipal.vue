<script setup>
import { ref } from 'vue'

const menu = [
  { texto: 'Inicio', icono: 'fa-house', destino: '#inicio' },
  { texto: 'Servicios', icono: 'fa-tooth', destino: '#servicios' },
  { texto: 'Equipo', icono: 'fa-user-doctor', destino: '#equipo' },
  { texto: 'Contacto', icono: 'fa-envelope', destino: '#contacto' },
]

const servicios = [
  { titulo: 'Limpieza dental', texto: 'Retiro de placa y cálculo para cuidar tus encías.' },
  { titulo: 'Ortodoncia', texto: 'Alineación de dientes y corrección de la mordida.' },
  { titulo: 'Blanqueamiento', texto: 'Aclara el tono de tus dientes con supervisión profesional.' },
]

const abierto = ref(false)     // menú en celulares
const activo = ref('#inicio')  // sección seleccionada

function elegir(destino) {
  activo.value = destino
  abierto.value = false
}
</script>

<template>
  <div class="layout">
    <aside class="sidebar" :class="{ abierto }">
      <div class="marca"><i class="fa-solid fa-tooth"></i> Tu Clínica</div>
      <nav>
        <a v-for="item in menu" :key="item.destino" :href="item.destino"
           :class="{ activo: activo === item.destino }" @click="elegir(item.destino)">
          <i class="fa-solid" :class="item.icono"></i> {{ item.texto }}
        </a>
      </nav>
    </aside>

    <div v-if="abierto" class="fondo" @click="abierto = false"></div>

    <div class="contenido">
      <header>
        <button class="hamburguesa" aria-label="Abrir menú" @click="abierto = true">
          <i class="fa-solid fa-bars"></i>
        </button>
        <span>Odontología</span>
        <RouterLink class="boton" to="/acceso">Agendar cita</RouterLink>
      </header>

      <main>
        <section id="inicio" class="portada">
          <h1>Tu sonrisa en buenas manos</h1>
          <p>Atención odontológica cercana, clara y sin afanes.</p>
        </section>

        <section id="servicios">
          <h2>Servicios</h2>
          <div class="tarjetas">
            <article v-for="s in servicios" :key="s.titulo">
              <h3>{{ s.titulo }}</h3>
              <p>{{ s.texto }}</p>
            </article>
          </div>
        </section>

        <section id="equipo">
          <h2>Equipo</h2>
          <p>Presenta aquí a tus odontólogos y sus especialidades.</p>
        </section>

        <section id="contacto">
          <h2>Contacto</h2>
          <p>Escribe aquí tu teléfono, dirección y horarios.</p>
        </section>
      </main>
    </div>
  </div>
</template>

<style scoped>
* { box-sizing: border-box; margin: 0; padding: 0; }

/* Paleta monocromática: un mismo azul de oscuro a claro */
.layout {
  --azul-900: #0b2e4f;
  --azul-700: #14568c;
  --azul-500: #2b82c9;
  --azul-100: #dceefb;
  --azul-50: #f4faff;
  display: flex; min-height: 100vh;
  background: var(--azul-50); color: var(--azul-900);
  font-family: system-ui, sans-serif; line-height: 1.6;
}

.sidebar {
  width: 240px; height: 100vh; position: sticky; top: 0; flex-shrink: 0;
  padding: 24px 16px; background: var(--azul-900); color: #fff;
}
.marca { font-size: 1.3rem; font-weight: 700; margin-bottom: 32px; }
nav { display: grid; gap: 6px; }
nav a {
  display: flex; gap: 12px; align-items: center; padding: 10px 14px;
  border-radius: 10px; color: var(--azul-100); text-decoration: none;
}
nav a:hover { background: var(--azul-700); }
nav a.activo { background: #fff; color: var(--azul-900); }

.contenido { flex: 1; min-width: 0; }
header {
  position: sticky; top: 0; z-index: 1;
  display: flex; align-items: center; gap: 16px; padding: 14px 32px;
  background: #fff; border-bottom: 1px solid var(--azul-100);
}
.boton {
  margin-left: auto; padding: 8px 20px; border-radius: 99px;
  background: var(--azul-700); color: #fff; text-decoration: none;
}
.hamburguesa {
  display: none; border: 0; background: none;
  font-size: 1.3rem; color: var(--azul-900); cursor: pointer;
}

main { max-width: 960px; margin: auto; padding: 32px; }
section { margin-bottom: 48px; scroll-margin-top: 90px; }
.portada { padding: 56px 40px; border-radius: 20px; background: var(--azul-100); }
h1 { font-size: clamp(1.8rem, 4vw, 2.8rem); line-height: 1.2; }
h2 { margin-bottom: 16px; }
h3 { color: var(--azul-700); }
.tarjetas { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 16px; }
article { padding: 20px; background: #fff; border: 1px solid var(--azul-100); border-radius: 14px; }

/* Celulares: el sidebar se esconde a la izquierda */
@media (max-width: 768px) {
  .sidebar { position: fixed; z-index: 3; left: 0; transform: translateX(-100%); visibility: hidden; transition: .3s; }
  .sidebar.abierto { transform: translateX(0); visibility: visible; }
  .fondo { position: fixed; inset: 0; z-index: 2; background: #0b2e4f80; }
  .hamburguesa { display: block; }
  header { padding: 12px 16px; }
  main { padding: 16px; }
}
</style>