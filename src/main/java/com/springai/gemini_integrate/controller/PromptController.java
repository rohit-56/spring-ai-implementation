package com.springai.gemini_integrate.controller;

import com.springai.gemini_integrate.model.Company;
import com.springai.gemini_integrate.service.PromptService;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api")
public class PromptController {

    private final PromptService promptService;

    public PromptController(PromptService promptService) {
        this.promptService = promptService;
    }

    //Basic AI Model Call where we get response calling gemini model - gemini-2.5-flash
    @GetMapping("/v1/names")
    public ResponseEntity<String> getNames(@RequestParam String message) {
        String result=promptService.sendMessage(message);
        return ResponseEntity.ok().body(result);
    }

    // Get Top 5 Any Company laptops list with their configuration and pricing
    // We only accept laptop company name , the template we provided in the Service layer
    @GetMapping("/v1/getLaptopDetails")
    public ResponseEntity<String> getLaptopDetails(@RequestParam String laptopCompanyName) {
      String result=promptService.getLaptopDetails(laptopCompanyName);
      return ResponseEntity.ok().body(result);
    }

    // Get Top 5 Any Company laptops list with their configuration and pricing using String Template
    @GetMapping("/v1/getLaptopDetailsUsingStringTemplate")
    public ResponseEntity<String> getLaptopDetailsUsingStringTemplate(@RequestParam String laptopCompanyName) {
        String result=promptService.getLaptopDetails(laptopCompanyName);
        return ResponseEntity.ok().body(result);
    }


    @GetMapping("/v1/getCompaniesList")
    public ResponseEntity<List<Company>> getCompanyListWithProgrammingLanguage(){
        List<Company> result=promptService.getCompanyListWithProgrammingLanguage();
        return ResponseEntity.ok().body(result);
    }

    @GetMapping("/v1/getCompaniesListUsingEntityMethod")
    public ResponseEntity<List<Company>> getCompaniesListUsingEntityMethod(){
        List<Company> result=promptService.getCompaniesListUsingEntityMethod();
        return ResponseEntity.ok().body(result);
    }

}
