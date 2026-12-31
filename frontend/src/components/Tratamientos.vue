<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { isAxiosError } from 'axios'
import api from '../services/api'

interface Tratamiento {
  id: number
  nombre: string
  duracionMin: number
  descripcion: string | null
}

const lista = ref<Tratamiento[]>([])
const editando = ref<number | null>(null) // null = creando
const form = reactive({ nombre: '', duracionMin: 30, descripcion: '' })
const mensaje = ref('')
const errores = ref<Record<string, string>>({})
const ocupado = ref(false)

// El backend responde { status, mensaje, errores }
function mostrarError(error: unknown) {
  const datos = isAxiosError(error) ? error.response?.data : null
  mensaje.value = datos?.mensaje ?? 'No se pudo conectar con el servidor'
  errores.value = datos?.errores ?? {}
}

function limpiar() {
  editando.value = null
  Object.assign(form, { nombre: '', duracionMin: 30, descripcion: '' })
  mensaje.value = ''
  errores.value = {}
}

async function cargar() {
  try {
    lista.value = (await api.get<Tratamiento[]>('/tratamientos')).data
  } catch (e) {
    mostrarError(e)
  }
}

async function guardar() {
  ocupado.value = true
  mensaje.value = ''
  errores.value = {}
  try {
    if (editando.value === null) await api.post('/tratamientos', form)
    else await api.put(`/tratamientos/${editando.value}`, form)
    limpiar()
    await cargar()
  } catch (e) {
    mostrarError(e)
  } finally {
    ocupado.value = false
  }
}

function editar(t: Tratamiento) {
  limpiar()
  editando.value = t.id
  Object.assign(form, { nombre: t.nombre, duracionMin: t.duracionMin, descripcion: t.descripcion ?? '' })
  window.scrollTo(0, 0)
}

async function eliminar(t: Tratamiento) {
  if (!window.confirm(`¿Eliminar "${t.nombre}"?`)) return
  mensaje.value = ''
  try {
    await api.delete(`/tratamientos/${t.id}`)
    if (editando.value === t.id) limpiar()
    await cargar()
  } catch (e) {
    mostrarError(e)
  }
}

onMounted(cargar)
</script>

<template>
  <main class="min-h-screen bg-[#f4faff] p-4 font-sans text-[#0b2e4f] md:p-10">
    <div class="mx-auto max-w-4xl space-y-6">
      <h1 class="text-3xl font-bold">Tratamientos</h1>

      <p v-if="mensaje" role="alert" class="rounded-xl border border-red-300 bg-red-50 p-4 text-red-800">
        {{ mensaje }}
      </p>

      <form class="grid gap-4 rounded-2xl bg-white p-6 shadow sm:grid-cols-2" @submit.prevent="guardar">
        <label class="font-semibold">
          Nombre
          <input v-model="form.nombre" class="mt-1 w-full rounded-lg border border-sky-200 p-2 font-normal">
          <span v-if="errores.nombre" class="text-sm font-normal text-red-700">{{ errores.nombre }}</span>
        </label>
        <label class="font-semibold">
          Duración (minutos)
          <input v-model.number="form.duracionMin" type="number" class="mt-1 w-full rounded-lg border border-sky-200 p-2 font-normal">
          <span v-if="errores.duracionMin" class="text-sm font-normal text-red-700">{{ errores.duracionMin }}</span>
        </label>
        <label class="font-semibold sm:col-span-2">
          Descripción
          <textarea v-model="form.descripcion" rows="3" class="mt-1 w-full rounded-lg border border-sky-200 p-2 font-normal"></textarea>
          <span v-if="errores.descripcion" class="text-sm font-normal text-red-700">{{ errores.descripcion }}</span>
        </label>
        <div class="flex gap-3 sm:col-span-2">
          <button :disabled="ocupado" class="cursor-pointer rounded-full bg-[#14568c] px-6 py-2 text-white disabled:opacity-50">
            {{ editando === null ? 'Crear' : 'Guardar cambios' }}
          </button>
          <button v-if="editando !== null" type="button" class="cursor-pointer px-4 underline" @click="limpiar">Cancelar</button>
        </div>
      </form>

      <div class="overflow-x-auto rounded-2xl bg-white shadow">
        <table class="w-full text-left">
          <thead class="bg-[#dceefb]">
            <tr><th class="p-3">Nombre</th><th class="p-3">Duración</th><th class="p-3">Descripción</th><th class="p-3">Acciones</th></tr>
          </thead>
          <tbody>
            <tr v-for="t in lista" :key="t.id" class="border-t border-sky-100">
              <td class="p-3">{{ t.nombre }}</td>
              <td class="p-3">{{ t.duracionMin }} min</td>
              <td class="p-3">{{ t.descripcion }}</td>
              <td class="p-3 whitespace-nowrap">
                <button class="cursor-pointer text-[#14568c] underline" @click="editar(t)">Editar</button>
                <button class="ml-4 cursor-pointer text-red-700 underline" @click="eliminar(t)">Eliminar</button>
              </td>
            </tr>
            <tr v-if="!lista.length"><td colspan="4" class="p-4 text-center">No hay tratamientos para mostrar.</td></tr>
          </tbody>
        </table>
      </div>
    </div>
  </main>
</template>