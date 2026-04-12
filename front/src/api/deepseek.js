import axios from "./axios-instance";
/* 
curl https://api.deepseek.com/chat/completions \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <DeepSeek API Key>" \
  -d '{
        "model": "deepseek-chat",
        "messages": [
          {"role": "system", "content": "You are a helpful assistant."},
          {"role": "user", "content": "Hello!"}
        ],
        "stream": false
      }'
*/

// export function chat(data) {
//     return axios.post("/chat/completions", data, {
//         headers: {
//             "Content-Type": "application/json",
//             Authorization: `Bearer ${import.meta.env.VITE_DEEPSEEK_API_KEY}`,
//         },
//     });
// }

export function chat(prompt) {
  return fetch('http://localhost:5000/api/chat', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify({ prompt })
  });
}


// export function chat(messages) {
//   return fetch("https://api.deepseek.com/chat/completions",
//     {
//       method: 'POST',
//       headers: {
//         "Content-Type": "application/json",
//         "Authorization": `Bearer ${import.meta.env.VITE_DEEPSEEK_API_KEY}`
//       },
//       body: JSON.stringify({
//         "model": "deepseek-chat",
//         "messages": [
//           { "role": "system", "content": "你是一个专业的医生。" },
//           ...messages
//         ],
//         "stream": true
//       })
//     }
//   )
// }