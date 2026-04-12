<template>
  <div class="chat-container">
    <div class="chat-header">
      <h2>智能问诊</h2>

      <div class="model-info">
        DeepSeek
        <el-button circle type="plain" @click="handleRefresh"
          ><el-icon><Refresh /></el-icon
        ></el-button>
      </div>
    </div>

    <div class="chat-messages" ref="messagesContainer">
      <div
        v-for="(message, index) in messages"
        :key="index"
        :class="['message', message.role]"
      >
        <div class="avatar">
          <img :src="userIcon" alt="用户" v-if="message.role === 'user'" />
          <img :src="assistantIcon" alt="用户" v-else />
        </div>
        <div class="content">
          <div class="text" v-html="message.content"></div>
        </div>
      </div>

      <div v-if="isTyping" class="message assistant">
        <div class="avatar"><img :src="assistantIcon" /></div>

        <div class="content">
          <div class="typing-indicator">
            <span></span>
            <span></span>
            <span></span>
          </div>
        </div>
      </div>
    </div>

    <div class="chat-input">
      <el-input
        type="textarea"
        v-model="userInput"
        placeholder="请输入"
        @keydown.enter.exact.prevent="sendMessage"
        @keydown.shift.enter.exact.prevent="userInput += '\n'"
      ></el-input>
      <el-button
        @click="sendMessage"
        type="primary"
        :icon="Position"
        :disabled="!userInput.trim() || isTyping"
      ></el-button>
    </div>
  </div>
</template>

<script setup>
import { ref, watch, nextTick, computed } from "vue";
import { Position, ChatLineRound, Refresh } from "@element-plus/icons-vue";

import userIcon from "@/assets/favicon.ico"; // 用户头像
import assistantIcon from "@/assets/deepseek.ico"; // AI助手头像

import { chat } from "@/api/deepseek";
import { useChatStore } from "@/store/useChatStore";

const chatStore = useChatStore();

const messages = ref(chatStore.messages);

function handleRefresh() {
  chatStore.clear();
  messages.value = chatStore.messages;
}

const userInput = ref("");
const isTyping = ref(false);
const messagesContainer = ref(null);

const sendMessage = async () => {
  if (!userInput.value.trim() || isTyping.value) return;

  const userMessage = {
    role: "user",
    content: userInput.value,
  };

  messages.value.push(userMessage);
  userInput.value = "";

  await nextTick();
  scrollToBottom();

  await nextTick();
  scrollToBottom();

  const resp = await chat(messages.value);
  const aiMessage = {
    role: "assistant",
    content: "",
  };
  messages.value.push(aiMessage);

  if (resp.ok) {
    const reader = resp.body.getReader();
    const decoder = new TextDecoder();
    while (true) {
      const { done, value } = await reader.read();
      if (done) break;

      // 1. 将二进制流转换为字符串
      const chunk = decoder.decode(value);

      // 2. 按行分割（SSE 可能一次返回多行）
      const lines = chunk.split("\n").filter((line) => line.trim() !== "");

      for (const line of lines) {
        // 3. 检查是否是有效的 SSE 数据行（以 "data: " 开头）
        if (line.startsWith("data: ")) {
          // 4. 去掉 "data: " 前缀并解析 JSON
          const jsonStr = line.slice(6).trim();

          // 5. 跳过结束标记 [DONE]
          if (jsonStr === "[DONE]") {
            console.log("Stream finished");
            continue;
          }

          // 6. 解析 JSON 数据
          try {
            const data = JSON.parse(jsonStr);
            const content = data.choices[0].delta.content;
            messages.value[messages.value.length - 1].content += content;
          } catch (err) {
            console.error("JSON parse error:", err);
          }
        }
      }
    }
  }

  await nextTick();
  scrollToBottom();
  chatStore.setMessages(messages.value);
};

const scrollToBottom = () => {
  if (messagesContainer.value) {
    messagesContainer.value.scrollTop = messagesContainer.value.scrollHeight;
  }
};

// 初始滚动到底部
watch(messagesContainer, () => {
  scrollToBottom();
});
</script>

<style scoped>
.chat-container {
  display: flex;
  flex-direction: column;
  height: 90vh;
  max-width: 800px;
  margin: 0 auto;
  background-color: #f7f7f8;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.chat-header {
  padding: 16px;
  background-color: #ffffff;
  border-bottom: 1px solid #e5e5e6;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.chat-header h2 {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
}

.model-info {
  font-size: 14px;
  color: #666;
}

.chat-messages {
  flex: 1;
  padding: 16px;
  overflow-y: auto;
  background-color: #f7f7f8;
}

.message {
  display: flex;
  margin-bottom: 20px;
  gap: 12px;
}

.message.user {
  flex-direction: row-reverse;
}

.avatar {
  width: 40px;
  height: 40px;
  img {
    width: 100%;
    height: 100%;
  }
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  flex-shrink: 0;
}

.message.user .avatar {
  /* background-color: #10a37f; */
  color: white;
}

.content {
  max-width: 80%;
}

.message.user .content {
  margin-left: auto;
}

.text {
  padding: 12px 16px;
  border-radius: 8px;
  background-color: white;
  line-height: 1.5;
  word-break: break-word;
}

.message.user .text {
  background-color: #10a37f;
  color: white;
}

.typing-indicator {
  display: flex;
  gap: 4px;
  padding: 12px 16px;
}

.typing-indicator span {
  width: 8px;
  height: 8px;
  background-color: #999;
  border-radius: 50%;
  display: inline-block;
  animation: typing 1.4s infinite ease-in-out;
}

.typing-indicator span:nth-child(2) {
  animation-delay: 0.2s;
}

.typing-indicator span:nth-child(3) {
  animation-delay: 0.4s;
}

@keyframes typing {
  0%,
  60%,
  100% {
    transform: translateY(0);
  }
  30% {
    transform: translateY(-5px);
  }
}

.chat-input {
  padding: 16px;
  background-color: #ffffff;
  border-top: 1px solid #e5e5e6;
  display: flex;
  gap: 12px;
}

.chat-input textarea {
  flex: 1;
  padding: 12px;
  border: 1px solid #e5e5e6;
  border-radius: 8px;
  resize: none;
  font-family: inherit;
  font-size: 14px;
  min-height: 50px;
  max-height: 200px;
  outline: none;
}

.chat-input textarea:focus {
  border-color: #10a37f;
}

.chat-input button {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  background-color: #10a37f;
  color: white;
  border: none;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
}

.chat-input button:disabled {
  background-color: #e5e5e6;
  cursor: not-allowed;
}

.chat-input button svg {
  width: 20px;
  height: 20px;
}

code {
  font-family: monospace;
  background-color: rgba(175, 184, 193, 0.2);
  padding: 2px 4px;
  border-radius: 4px;
  font-size: 0.9em;
}
</style>
