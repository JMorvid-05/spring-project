package jv.spia.spring_project;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
public class AiConfiguration {


    @Value("classpath:prompts/SystemPrompt-v1.st")
    private final Resource systemprompt;

    AiConfiguration(
            @Value("classpath:prompts/SystemPrompt-v1.st") Resource resource) {

        if (!resource.exists() || resource == null) {
            throw new IllegalStateException(
                    "El recurso del comportamiento del modelo de IA es obligatoria");
        }
        this.systemprompt = resource;

    }


    //el qualifier es el mismo para evitar usar estas otras dependencias, no son necesarias

    @Bean("AiDefinedChatClient")
    public ChatClient chatAiDefined(@Qualifier("openAiChatModel")ChatModel modelAiDefined ) {
        return ChatClient
                .builder(modelAiDefined)
                .build();
    }

    // Bean? Qué es
    @Bean("AnthropicChatClient")
    public ChatClient anthropicChatClient(@Qualifier("openAiChatModel") ChatModel chatModelAnthropic) {
        return ChatClient
                .builder(chatModelAnthropic)
                // .defaultOptions(AnthropicChatOptions.builder()
                // .model(Model.Claude_OPUS_X_X))
                .build();
    }

    @Bean("OpenAiChatClient")
    public ChatClient openAiClient(@Qualifier("openAiChatModel") ChatModel chatModelOpenAi) {
        return ChatClient
                .builder(chatModelOpenAi)
                // .defaultOptions(AnthropicChatOptions.builder()
                // .model(Model.Claude_OPUS_X_X))
                .build();
    }


}
