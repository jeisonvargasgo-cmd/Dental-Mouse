<script setup lang="ts">

import { useRouter } from 'vue-router'
const router = useRouter()
import { ref, reactive } from 'vue'

const emit = defineEmits(['enviar']) // avisa al componente padre
const registro = ref(false)          // false = iniciar sesión
const verClave = ref(false)
const datos = reactive({ nombre: '', correo: '', clave: '' })

function cambiarModo() {
  registro.value = !registro.value
  datos.clave = ''
  verClave.value = false
}

function enviar() {
  emit('enviar', { modo: registro.value ? 'registro' : 'login', ...datos })
  router.push('/')
}
</script>

<template>
  <div class="pagina">
    <div class="tarjeta">
      <section class="bienvenida">
        <i class="fa-solid fa-tooth diente"></i>
        <h2>{{ registro ? '¿Primera cita con nosotros?' : '¡Qué bueno volver a verte!' }}</h2>
        <p>{{ registro
          ? 'Prometemos que esta sí te va a sacar una sonrisa.'
          : 'Tu sonrisa nos tenía pensando en ti.' }}</p>
      </section>

      <form @submit.prevent="enviar">
        <h1>{{ registro ? 'Crear cuenta' : 'Iniciar sesión' }}</h1>

        <label v-if="registro">
          Nombre
          <input v-model.trim="datos.nombre" type="text" autocomplete="name" required>
        </label>

        <label>
          Correo
          <input v-model.trim="datos.correo" type="email" autocomplete="email" required>
        </label>

        <label>
          Contraseña
          <span class="clave">
            <input v-model="datos.clave" :type="verClave ? 'text' : 'password'"
                   :autocomplete="registro ? 'new-password' : 'current-password'"
                   :minlength="registro ? 8 : null" required>
            <button type="button" :aria-label="verClave ? 'Ocultar contraseña' : 'Mostrar contraseña'"
                    @click="verClave = !verClave">
              <i class="fa-solid" :class="verClave ? 'fa-eye-slash' : 'fa-eye'"></i>
            </button>
          </span>
        </label>

        <button class="principal" type="submit">
          {{ registro ? 'Empezar a sonreír' : 'Entrar con una sonrisa' }}
        </button>

        <p class="cambio">
          {{ registro ? '¿Ya nos conocemos?' : '¿Aún no tienes cuenta?' }}
          <button type="button" @click="cambiarModo">
            {{ registro ? 'Inicia sesión' : 'Regístrate' }}
          </button>
        </p>
      </form>
    </div>
  </div>
</template>

<style scoped>
* { box-sizing: border-box; margin: 0; padding: 0; }
.pagina {
  --azul-900: #0b2e4f; --azul-700: #14568c; --azul-500: #2b82c9;
  --azul-100: #dceefb; --azul-50: #f4faff;
  min-height: 100vh; display: grid; place-items: center; padding: 20px;
  background: var(--azul-50); color: var(--azul-900); font-family: system-ui, sans-serif;
}
.tarjeta {
  display: grid; grid-template-columns: 1fr 1fr; width: 100%; max-width: 820px;
  background: #fff; border-radius: 24px; overflow: hidden;
  box-shadow: 0 20px 50px #0b2e4f1f;
}
.bienvenida {
  display: flex; flex-direction: column; justify-content: center; gap: 16px;
  padding: 40px; text-align: center; color: #fff;
  background: linear-gradient(160deg, var(--azul-700), var(--azul-900));
}
.diente { font-size: 72px; color: var(--azul-100); }
form { display: grid; gap: 16px; padding: 40px; align-content: center; }
label { display: grid; gap: 6px; font-weight: 600; font-size: .9rem; }
input {
  width: 100%; padding: 11px 14px; font: inherit; color: inherit;
  border: 1px solid #b9d9f2; border-radius: 10px; background: var(--azul-50);
}
input:focus-visible { outline: 3px solid var(--azul-500); }
.clave { display: flex; gap: 8px; }
button { font: inherit; cursor: pointer; border: 0; background: none; color: var(--azul-700); }
.principal {
  padding: 12px; border-radius: 99px; font-weight: 700;
  background: var(--azul-700); color: #fff;
}
.principal:hover { background: var(--azul-900); }
.cambio { text-align: center; font-size: .9rem; }
.cambio button { font-weight: 700; text-decoration: underline; }

@media (max-width: 680px) {
  .tarjeta { grid-template-columns: 1fr; }
  .bienvenida { padding: 28px; }
  .diente { font-size: 48px; }
  form { padding: 28px; }
}
</style>