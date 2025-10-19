package dev.annopud.stream_response_demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.util.Date;

@Controller
public class StreamingResponseBodyController {

    @GetMapping("/srb")
    public ResponseEntity<StreamingResponseBody> handleRbe() {
        StreamingResponseBody stream = out -> {
            String msg = "/srb" + " @ " + new Date();
            out.write(msg.getBytes());
        };
        return new ResponseEntity<>(stream, HttpStatus.OK);
    }

    @GetMapping("/srb2")
    public ResponseEntity<StreamingResponseBody> handleRbe2() {
        StreamingResponseBody stream = out -> {
            try {
                for (int i = 1; i <= 2; i++) {
                    String msg = "/srb" + " @ " + new Date();
                    out.write(msg.getBytes());
                    Thread.sleep(1000);
                }

            } catch (Exception ex) {
            }
        };
        return new ResponseEntity<>(stream, HttpStatus.OK);
    }
}
