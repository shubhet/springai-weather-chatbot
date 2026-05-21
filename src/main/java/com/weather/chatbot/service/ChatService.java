package com.weather.chatbot.service;


import com.weather.chatbot.ToolConfig.SimpleDateTimeTool;
import com.weather.chatbot.ToolConfig.WeatherTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private ChatClient chatClient;
    private WeatherTool weatherTool;

    public ChatService(ChatClient chatClient, WeatherTool weatherTool) {
        this.chatClient = chatClient;
        this.weatherTool = weatherTool;
    }


    public String chat(String q) {
        return chatClient
                .prompt()
                .tools(new SimpleDateTimeTool(), weatherTool)
                .user(q)
                .call()
                .content();
    }

}
