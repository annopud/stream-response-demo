package dev.annopud.stream_response_demo.controller;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Controller
public class SseEmitterController {
    private ExecutorService nonBlockingService = Executors
        .newCachedThreadPool();
    SseEmitter emitter = new SseEmitter();

    @GetMapping("/sse")
    public SseEmitter handleSse() {
        SseEmitter emitter = new SseEmitter();
        nonBlockingService.execute(() -> {
//            try {
//                emitter.send("/sse" + " @ " + new Date());
//                // we could send more events
//                emitter.complete();
//            } catch (Exception ex) {
//                emitter.completeWithError(ex);
//            }

            try {
                for (int i = 1; i <= 65; i++) {
                    emitter.send("Stream " + i + " @ " + new Date() + "\n", MediaType.TEXT_PLAIN);
                    Thread.sleep(1000);
                }

                emitter.complete();
            } catch (Exception ex) {
                emitter.completeWithError(ex);
            }
        });
        return emitter;
    }
}
