package kh.edu.istad.platform.order;//package kh.edu.istad.platform.order;
//
//import kh.edu.istad.platform.order.config.ServicePropConfig;
//import kh.edu.istad.platform.order.domain.dto.QueryCustomerResult;
//import kh.edu.istad.platform.order.domain.port.out.client.CustomerServiceClient;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.cloud.context.config.annotation.RefreshScope;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//import org.springframework.security.oauth2.jwt.Jwt;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//import reactor.core.publisher.Flux;
//import reactor.core.publisher.Mono;
//
//import java.time.Duration;
//import java.util.Map;
//
//@RefreshScope
//@RestController
//@RequiredArgsConstructor
//public class WebFluxController {
//
//    private final CustomerServiceClient customerServiceClient;
//
//    @GetMapping("customers")
//    public Flux<QueryCustomerResult> getCustomers(){
//        return customerServiceClient.getCustomerNames();
//    }
//
//
//    @GetMapping("/flux")
//    public Flux<String> getFluxData() {
//        return Flux.just("A", "B", "C", "D", "E", "F")
//                .log()
//                .delayElements(Duration.ofSeconds(1));
//    }
//
//    @GetMapping("/jwt")
//    public Mono<Map<String, Object>> getJwt(@AuthenticationPrincipal Jwt jwt){
//        return Mono.just(Map.of(
//                "jwt", jwt.getSubject(),
//                "accessToken", jwt.getTokenValue()
//        ));
//    }
//
////    @Value("${global.version}")
////    private String globalVersion;
////
////    private final ServicePropConfig servicePropConfig;
////
////    @GetMapping("/consul/config")
////    public Mono<Map<String, Object>> getConsulConfig() {
////        return Mono.just(
////                Map.of(
////                        "globalVersion", globalVersion,
////                        "message", servicePropConfig.getMessage(),
////                        "version", servicePropConfig.getVersion(),
////                        "env", servicePropConfig.getEnv(),
////                        "baseUrl", servicePropConfig.getBaseUrl())
////        );
////    }
//
//}



import kh.edu.istad.platform.order.domain.usecase.MessagePublishUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/test/messages")
public class WebFluxController {

    private final MessagePublishUseCase messagePublishUseCase;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Map<String, Object>> publishMessage(@RequestParam String message){
        messagePublishUseCase.execute(message);
        return Mono.just(Map.of("message", "Message has been send"));
    }


}
