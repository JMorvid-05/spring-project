package jv.spia.spring_project;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jv.spia.spring_project.entity.ResAnswer;
import jv.spia.spring_project.responses.AnswerGeneric;

//qué es
@RestController
// qué es
@RequestMapping("/chats")
public class ChatController {
    // qué es
    // se puede utilizar inyecciónn de dependencias para cada tipo modelo, cada uno
    // con su builder
    // a gran escala sería problemático manejar varios modelos o el cambio de ellos,
    // especificar cual se queda.
    // La clase Configuration muestra acerca del manejo de varios modelos. No será
    // utilizado los demás, solo 1
    private final ChatClient chatClientController;

    public ChatController(
            @Qualifier("AiDefinedChatClient") ChatClient chatClientAi,
            @Qualifier("AnthropicChatClient") ChatClient chatClientAnthropic,
            @Qualifier("OpenAiChatClient") ChatClient chatClientOpenAi) {
        this.chatClientController = chatClientAi;

    }

    // 1825
    @GetMapping
    public List<ResAnswer> chatAi() {
        //Cómo especificar una salida de un prompt?
        //Obtener un formato que sea igual a Bean
        BeanOutputConverter<List<ResAnswer>> formatOutput = new BeanOutputConverter<>(
                new ParameterizedTypeReference<>() {
                });

        String format = formatOutput.getFormat();
                //prompt como tal
        String template = """
                Dime 3 curiosidades de ti {format}
                """;
                //adicionar al prompt el formato que debe retornar
        Prompt prompt = PromptTemplate.builder().template(template).variables(Map.of("format", format)).build()
                .create();
                //la salida del prompt retorna un objeto de tipo Generation donde solo queremos tener su contenido
        Generation generation = chatClientController.prompt(prompt).call().chatResponse().getResult();
        List<ResAnswer> answers = formatOutput.convert(generation.getOutput().getText());
        return answers;
    }
}
