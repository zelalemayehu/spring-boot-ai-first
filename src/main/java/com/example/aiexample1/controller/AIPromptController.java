package com.example.aiexample1.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.aiexample1.entity.TopLanguage;

@RestController
@RequestMapping("/prompt")
public class AIPromptController {

    private final ChatClient chatClient;

    public AIPromptController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/learn/{topic}")
    public String getTopic(@PathVariable String topic) {

        PromptTemplate template = new PromptTemplate("""
            I just started learning Spring. Can you provide me
            fundamentals of {topic} to get started?
            Please provide short and simple explanation.
        """);

        template.add("topic", topic);

        return chatClient.prompt()
                .user(template.create().getContents())
                .call()
                .content();
    }

    @GetMapping("/getLanguage/{year}")
    public TopLanguage getTopLanguage(@PathVariable int year) {

        BeanOutputConverter<TopLanguage> parser =
                new BeanOutputConverter<>(TopLanguage.class);

        PromptTemplate template = new PromptTemplate("""
            Which is the top programming language in the year {year}?
            {format}
        """);

        template.add("year", year);
        template.add("format", parser.getFormat());
        
        System.out.println("Format String: "+parser.getFormat());

        String result = chatClient.prompt()
                .user(template.create().getContents())
                .call()
                .content();

        return parser.convert(result);
    }
}
