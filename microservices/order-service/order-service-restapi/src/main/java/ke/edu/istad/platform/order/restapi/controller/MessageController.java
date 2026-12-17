package ke.edu.istad.platform.order.restapi.controller;

import kh.edu.istad.platform.order.domain.usecase.MessagePublishUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/test/messages")
public class MessageController {

    private final MessagePublishUseCase messagePublishUseCase;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Map<String, Object>> publishMessage(@RequestParam String message){
        messagePublishUseCase.execute(message);
        return Mono.just(Map.of("message", "Message has been send"));
    }


}
