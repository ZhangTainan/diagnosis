import { defineStore } from "pinia"
import { computed, ref } from "vue"
export const useInfoStore = defineStore('info', () => {
    const user = ref({})
    const patient = ref({})
    const doctor = ref({})
    const name = computed(() => patient.value.name || doctor.value.name || user.value.username)
    const role = computed(() => user.value.role)
    function setUser(data) {
        user.value = data
    }
    function setPatient(data) {
        patient.value = data
    }
    function setDoctor(data) {
        doctor.value = data
    }
    function clear() {
        user.value = {}
        patient.value = {}
        doctor.value = {}
    }
    return {
        user,
        patient,
        doctor,
        role,
        name,
        setUser,
        setPatient,
        setDoctor,
        clear
    }
}, {
    persist: true
    // persist: {
    //     storage: sessionStorage, // 改用 sessionStorage
    //     paths: ['user', 'patient', 'doctor'] // 显式列出要持久化的字段（可选）
    // }
})