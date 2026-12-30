<script setup lang="ts">
import { ref } from 'vue'

const menu = [
  { texto: 'Inicio', icono: 'fa-house', destino: '#inicio' },
  { texto: 'Servicios', icono: 'fa-tooth', destino: '#servicios' },
  { texto: 'Especialistas', icono: 'fa-user-doctor', destino: '#equipo' },
  { texto: 'Contacto', icono: 'fa-envelope', destino: '#contacto' },
]

// Las imágenes van en frontend/public/img/
const servicios = [
  { titulo: 'Limpieza dental', texto: 'Retiro de placa y cálculo para cuidar tus encías.', imagen: '/img/limpieza.jpg' },
  { titulo: 'Ortodoncia', texto: 'Alineación de dientes y corrección de la mordida.', imagen: '/img/ortodoncia.jpg' },
  { titulo: 'Blanqueamiento', texto: 'Aclara el tono de tus dientes con supervisión profesional.', imagen: '/img/blanqueamiento.jpg' },
]

// Especialistas: cambia nombres, especialidades e imágenes
const especialistas = [
  { nombre: 'Luis Felipe Muelas', especialidad: 'Ortodoncia', imagen: '/img/especialista1.jpg' },
  { nombre: 'Ana Lucia Perez', especialidad: 'Endodoncia', imagen: '/img/especialista2.jpg' },
]
const actual = ref(0)
function mover(paso: number) {
  actual.value = (actual.value + paso + especialistas.length) % especialistas.length
}

// Contacto: cambia estos datos por los reales
const telefono = '300 000 0000'
const correo = 'contacto@ejemplo.com'
const direccion = 'Carrera 7 # 32-16, Bogotá, Colombia'
const mapa = `https://www.google.com/maps?q=${encodeURIComponent(direccion)}&output=embed`

const abierto = ref(false)
const activo = ref('#inicio')

function elegir(destino: string) {
  activo.value = destino
  abierto.value = false
  window.scrollTo(0, 0) // cada sección empieza arriba
}
</script>

<template>
  <div class="layout">
    <aside class="sidebar" :class="{ abierto }">
      <div class="marca"><i class="fa-solid fa-tooth"></i> Tu Clínica</div>
      <nav>
        <a v-for="item in menu" :key="item.destino" :href="item.destino"
           :class="{ activo: activo === item.destino }" @click.prevent="elegir(item.destino)">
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
        <!-- Fondo de todas las secciones -->
        <div class="fixed inset-0 -z-10 bg-[#0b2e4f] md:left-[240px]">
          <img src="/img/fondo.jpg" alt="" class="h-full w-full object-cover">
          <div class="absolute inset-0 bg-[#0b2e4f]/60"></div>
        </div>
        <!-- PARTE 1: Inicio -->
        <section v-if="activo === '#inicio'" class="flex flex-1 flex-col justify-between text-center text-white">
          <h1 class="flotar relative mt-16 text-4xl font-bold drop-shadow-lg md:text-6xl">
            Tu sonrisa en buenas manos
          </h1>
          <p class="relative text-lg md:text-xl">
            Atención odontológica cercana, clara y sin afanes.
          </p>
        </section>

        <!-- PARTE 2: Servicios -->
        <section v-else-if="activo === '#servicios'" class="mx-auto w-full max-w-4xl">
          <h2 class="text-center text-3xl font-bold text-white">Servicios</h2>
          <div class="grid gap-6 sm:grid-cols-2 lg:grid-cols-3">
            <article v-for="s in servicios" :key="s.titulo"
                     class="overflow-hidden rounded-2xl border border-[#dceefb] bg-white shadow-sm transition hover:-translate-y-1 hover:shadow-lg">
              <img :src="s.imagen" :alt="s.titulo" class="h-44 w-full bg-[#dceefb] object-cover">
              <div class="p-5">
                <h3 class="mb-2 text-lg font-semibold text-[#14568c]">{{ s.titulo }}</h3>
                <p>{{ s.texto }}</p>
              </div>
            </article>
          </div>
        </section>

        <!-- PARTE 3: Especialistas -->
        <section v-else-if="activo === '#equipo'" class="m-auto w-full max-w-sm text-center">
          <h2 class="text-3xl font-bold text-white">Especialistas</h2>
          <div class="overflow-hidden rounded-3xl bg-white shadow-lg">
            <div class="flex transition-transform duration-500" :style="{ transform: `translateX(-${actual * 100}%)` }">
              <figure v-for="e in especialistas" :key="e.imagen" class="w-full shrink-0">
                <img :src="e.imagen" :alt="e.nombre" class="h-80 w-full bg-[#dceefb] object-cover">
                <figcaption class="p-5">
                  <h3 class="text-xl font-semibold text-[#14568c]">{{ e.nombre }}</h3>
                  <p>{{ e.especialidad }}</p>
                </figcaption>
              </figure>
            </div>
          </div>
          <div class="mt-4 flex justify-center gap-4">
            <button type="button" aria-label="Anterior" class="h-11 w-11 cursor-pointer rounded-full bg-white text-[#14568c]" @click="mover(-1)">
              <i class="fa-solid fa-chevron-left"></i>
            </button>
            <button type="button" aria-label="Siguiente" class="h-11 w-11 cursor-pointer rounded-full bg-white text-[#14568c]" @click="mover(1)">
              <i class="fa-solid fa-chevron-right"></i>
            </button>
          </div>
        </section>

        <!-- PARTE 4: Contacto -->
        <section v-else class="m-auto w-full max-w-3xl rounded-3xl bg-white/95 p-6 shadow-lg md:p-8">
          <h2 class="text-center text-3xl font-bold">Contacto</h2>
          <div class="grid gap-6 md:grid-cols-2">
            <ul class="space-y-4">
              <li><strong class="block text-[#14568c]">Teléfono</strong>{{ telefono }}</li>
              <li><strong class="block text-[#14568c]">Correo</strong>{{ correo }}</li>
              <li><strong class="block text-[#14568c]">Dirección</strong>{{ direccion }}</li>
            </ul>
            <iframe :src="mapa" title="Ubicación en Google Maps" loading="lazy"
                    class="h-64 w-full rounded-2xl border-0"></iframe>
          </div>
        </section>
      </main>
    </div>
  </div>
</template>

<style scoped>
.layout {
  --azul-900: #0b2e4f;
  --azul-700: #14568c;
  --azul-100: #dceefb;
  --azul-50: #f4faff;
  display: flex; min-height: 100vh; isolation: isolate;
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
.contenido { flex: 1; min-width: 0; display: flex; flex-direction: column; }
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
main { flex: 1; display: flex; flex-direction: column; padding: 32px; }
h2 { margin-bottom: 16px; }

/* Título flotante */
.flotar { animation: flotar 4s ease-in-out infinite; }
@keyframes flotar { 50% { transform: translateY(-12px); } }
@media (prefers-reduced-motion: reduce) { .flotar { animation: none; } }

@media (max-width: 768px) {
  .sidebar { position: fixed; z-index: 3; left: 0; transform: translateX(-100%); visibility: hidden; transition: .3s; }
  .sidebar.abierto { transform: translateX(0); visibility: visible; }
  .fondo { position: fixed; inset: 0; z-index: 2; background: #0b2e4f80; }
  .hamburguesa { display: block; }
  header { padding: 12px 16px; }
  main { padding: 16px; }
}
</style>