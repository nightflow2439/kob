<script>
import NavBar from './components/NavBar.vue'

export default {
  components: {
    NavBar
  }
}
</script>

<template>
  <NavBar />
  <div class="page">
    <video class="page-video" autoplay muted loop playsinline src="/background.mp4"></video>
    <router-view></router-view>
  </div>
</template>
