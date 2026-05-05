package com.springai.gemini_integrate.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class PromptService {

    private final ChatClient chatClient;

    public PromptService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    //Calling gemini model without any prompt modification and response modification
    public String sendMessage(String message) {
        return chatClient.prompt(message).call().content();
    }


    public String getLaptopDetails(String laptopCompanyName){
        String message = """
                Provide the list of top 5 {laptopCompanyName} laptops with their
                configuration details and pricing in India. Show the details in the readable format. 
                """;

        PromptTemplate template = new PromptTemplate(message);

        Prompt prompt = template.create(
                Map.of("laptopCompanyName", laptopCompanyName)
        );

        String outputFromModel =chatClient.prompt(prompt).call().content();
        return outputFromModel;
    }
}
