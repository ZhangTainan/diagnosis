<template>
  <div class="chat-container">
    <div class="chat-header">
      <h2>AI 问诊助手</h2>
    </div>
    <div class="chat-messages" ref="messagesContainer">
      <div
        v-for="(message, index) in messages"
        :key="index"
        :class="['message', message.role]"
      >
        <div class="message-avatar">
          <img
            :src="message.role === 'user' ? userAvatar : aiAvatar"
            :alt="message.role"
          />
        </div>
        <div class="message-content">
          <div v-if="message.loading" class="typing-indicator">
            <span></span>
            <span></span>
            <span></span>
          </div>
          <div v-else class="message-text">
            {{ message.content }}
          </div>
        </div>
      </div>
    </div>
    <div class="chat-input">
      <textarea
        v-model="inputMessage"
        placeholder="输入病症..."
        @keydown.enter.exact.prevent="sendMessage"
      ></textarea>
      <button @click="sendMessage">发送</button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from "vue";
import aiAvatar from "@/assets/deepseek.ico";
import userAvatar from "/public/favicon.ico";

import { chat } from "@/api/deepseek";

const messages = ref([
  {
    role: "assistant",
    content: "你好！我是AI问诊助手，有什么可以帮你的吗？",
    loading: false,
  },
]);
const inputMessage = ref("");
const messagesContainer = ref(null);

// 模拟流式API响应
const mockStreamResponse = async (prompt) => {
  // 这是一个模拟的响应，实际项目中应该替换为真实的API调用
  const responses = [
    "让我思考一下...",
    "这是一个有趣的问题。",
    "根据我的知识库，",
    "我可以这样回答你的问题：",
    "最终答案是：42。",
  ];

  // 添加一个加载中的消息
  messages.value.push({
    role: "assistant",
    content: "",
    loading: true,
  });

  scrollToBottom();

  // 模拟流式响应
  for (const part of responses) {
    await new Promise((resolve) => setTimeout(resolve, 500)); // 模拟延迟

    // 更新最后一条消息
    const lastMessage = messages.value[messages.value.length - 1];
    lastMessage.content += part + " ";
    lastMessage.loading = false;

    // 如果是最后一部分，移除加载状态
    if (part === responses[responses.length - 1]) {
      lastMessage.loading = false;
    }

    scrollToBottom();
  }
};

const sendMessage = async () => {
  if (!inputMessage.value.trim()) return;

  // 添加用户消息
  messages.value.push({
    role: "user",
    content: inputMessage.value,
    loading: false,
  });

  const userMessage = inputMessage.value;
  inputMessage.value = "";

  scrollToBottom();

  // 调用模拟API
  await mockStreamResponse(userMessage);
};

const scrollToBottom = () => {
  nextTick(() => {
    if (messagesContainer.value) {
      messagesContainer.value.scrollTop = messagesContainer.value.scrollHeight;
    }
  });
};

onMounted(() => {
  scrollToBottom();
});
</script>

<style scoped>
.chat-container {
  display: flex;
  flex-direction: column;
  height: 100vh;
  max-width: 800px;
  margin: 0 auto;
  border: 1px solid #e5e5e5;
  border-radius: 8px;
  overflow: hidden;
}

.chat-header {
  padding: 15px;
  background-color: #f7f7f7;
  border-bottom: 1px solid #e5e5e5;
  text-align: center;
}

.chat-messages {
  flex: 1;
  padding: 15px;
  overflow-y: auto;
  background-color: #fafafa;
}

.message {
  display: flex;
  margin-bottom: 15px;
}

.message-avatar {
  width: 40px;
  height: 40px;
  margin-right: 10px;
}

.message-avatar img {
  width: 100%;
  height: 100%;
  border-radius: 50%;
  object-fit: cover;
}

.message-content {
  flex: 1;
  max-width: calc(100% - 50px);
}

.message-text {
  padding: 10px 15px;
  border-radius: 18px;
  line-height: 1.5;
}

.user {
  justify-content: flex-end;
}

.user .message-content {
  order: -1;
  margin-right: 10px;
}

.user .message-text {
  background-color: #007bff;
  color: white;
}

.assistant .message-text {
  background-color: #e9e9eb;
  color: #000;
}

.chat-input {
  display: flex;
  padding: 15px;
  border-top: 1px solid #e5e5e5;
  background-color: #fff;
}

.chat-input textarea {
  flex: 1;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  resize: none;
  height: 60px;
  margin-right: 10px;
}

.chat-input button {
  padding: 0 20px;
  height: 60px;
  background-color: #007bff;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.chat-input button:hover {
  background-color: #0056b3;
}

.typing-indicator {
  display: flex;
  padding: 10px 15px;
}

.typing-indicator span {
  width: 8px;
  height: 8px;
  margin: 0 2px;
  background-color: #999;
  border-radius: 50%;
  display: inline-block;
  animation: typing 1s infinite ease-in-out;
}

.typing-indicator span:nth-child(2) {
  animation-delay: 0.2s;
}

.typing-indicator span:nth-child(3) {
  animation-delay: 0.4s;
}

@keyframes typing {
  0%,
  100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-5px);
  }
}
</style>
