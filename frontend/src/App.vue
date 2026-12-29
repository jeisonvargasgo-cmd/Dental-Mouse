<script setup>

import MenuPrincipal from './components/MenuPrincipal.vue'
import Sesion_Registro from './components/Sesion_Registro.vue'
function recibir(datos) {
  console.log('Formulario enviado:', datos.modo)
}

</script>

<template>
    
    <RouterView />
</template>
<style>
</style>