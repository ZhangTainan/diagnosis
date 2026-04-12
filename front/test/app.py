from flask import Flask, Response, request
import time
import json

app = Flask(__name__)

def generate_stream_response(prompt):
    # 模拟的响应数据，分多次返回
    responses = [
        "你好！",
        "这是一个模拟的流式响应。",
        "我正在逐步返回数据。",
        "这样你可以看到类似ChatGPT的效果。",
        "每次返回一小部分内容。",
        "最后会发送一个[DONE]标记表示结束。"
    ]
    
    for response in responses:
        # 模拟处理延迟
        time.sleep(0.5)
        
        # 构建返回的数据格式
        data = {
            "id": "chatcmpl-123",
            "object": "chat.completion.chunk",
            "created": int(time.time()),
            "model": "gpt-3.5-turbo",
            "choices": [{
                "delta": {
                    "content": response
                },
                "index": 0,
                "finish_reason": None
            }]
        }
        
        # 以SSE格式返回
        yield f"data: {json.dumps(data)}\n\n"
    
    # 发送结束标记
    yield "data: [DONE]\n\n"

@app.route('/api/chat', methods=['POST'])
def chat_stream():
    data = request.get_json()
    prompt = data.get('prompt', '')
    print(f"Received prompt: {prompt}")
    
    return Response(
        generate_stream_response(prompt),
        mimetype='text/event-stream'
    )

if __name__ == '__main__':
    app.run(port=5000, debug=True)