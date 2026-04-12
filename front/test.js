import { ref } from "vue";

const arr = ref([])

let data = { a: 1, b: 2 }

arr.value.push(data)

console.log(data === arr.value[0]);
