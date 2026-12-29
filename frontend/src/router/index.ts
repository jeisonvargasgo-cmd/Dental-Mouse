import { createRouter, createWebHistory } from 'vue-router'
import SesionRegistro from '../components/Sesion_Registro.vue'
import MenuPrincipal from '../components/MenuPrincipal.vue'

export default createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', component: MenuPrincipal },
    { path: '/acceso', component: SesionRegistro },
  ],
})