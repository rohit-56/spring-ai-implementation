package com.springai.gemini_integrate.service;

import com.springai.gemini_integrate.model.Company;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

@Service
public class PromptService {

    private final ChatClient chatClient;

    @Value("classpath:/prompts/laptop_prompt.st")
    private Resource laptopPromptResource;

    //define converter to convert prompt response into structured list
    BeanOutputConverter<List<Company>> converter = new BeanOutputConverter<>(new ParameterizedTypeReference<List<Company>>() {});



    public PromptService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    //Call gemini model without any prompt modification and response modification
    public String sendMessage(String message) {
        return chatClient.prompt(message).call().content();
    }

    //Call gemini model using Prompt Template to get top 5 laptops list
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

    //Call gemini model using Prompt Template and String Template to get top 5 laptops list
    public String getLaptopDetailsUsingStringTemplate(String laptopCompanyName){

        PromptTemplate template = new PromptTemplate(laptopPromptResource);

        Prompt prompt = template.create(
                Map.of("laptopCompanyName", laptopCompanyName)
        );

        String outputFromModel =chatClient.prompt(prompt).call().content();
        return outputFromModel;
    }

   //Call gemini model to get result of top companies and convert the response using
   // BeanOutputConverter to List
    public List<Company> getCompanyListWithProgrammingLanguage(){
        String message= """
                Generate a list of top 10 global companies and the programming languages they're using.
                Include the company name as Key and their programming languages list as value for it.
                {format}
                """;

        PromptTemplate template = new PromptTemplate(message);

        Prompt prompt = template.create(Map.of("format", converter.getFormat()));

        ChatResponse chatResponse =chatClient.prompt(prompt).call().chatResponse();

        Generation result = chatResponse.getResult();

        return converter.convert(result.getOutput().getText());

    }

    //Call gemini model to get result of top companies and convert the response using
    //direct entity() method to List
    public List<Company> getCompaniesListUsingEntityMethod() {
        String message= """
                Generate a list of top 10 global companies and the programming languages they're using.
                Include the company name as Key and their programming languages list as value for it.
                {format}
                """;

        PromptTemplate template = new PromptTemplate(message);

        Prompt prompt = template.create(Map.of("format", converter.getFormat()));

        List<Company> companyList =chatClient.prompt(prompt).call().entity(new ParameterizedTypeReference<List<Company>>() {});

        return companyList;
    }
}
