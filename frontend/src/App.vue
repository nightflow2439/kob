<script>
import NavBar from './components/NavBar.vue'
import background from './assets/images/background.mp4'

export default {
  components: {
    NavBar
  },
  data() {
    return {
      background
    }
  }
}
</script>

<template>
  <NavBar />
  <div class="page">
    <video class="page-video" autoplay muted loop playsinline :src="background"></video>
    <router-view></router-view>
  </div>
</template>
