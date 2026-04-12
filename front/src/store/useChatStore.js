import { defineStore } from "pinia";
import { ref } from "vue";
export const useChatStore = defineStore(
  "chat",
  () => {
    const messages = ref([
      {
        role: "assistant",
        content: "你好,我是一个基于DeepSeek的智能医生,有问题可以向我提问。",
      },
    ]);
    function setMessages(msgs) {
      messages.value = msgs;
    }
    function addMessage(message) {
      messages.value.push(message);
    }
    function clear() {
      messages.value = [
        {
          role: "assistant",
          content: "你好,我是一个基于DeepSeek的智能医生,有问题可以向我提问。",
        },
      ];
    }
    return { messages, setMessages, addMessage, clear };
  },
  {
    persist: true,
  }
);
