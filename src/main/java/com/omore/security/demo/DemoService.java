package com.omore.security.demo;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.concurrent.atomic.AtomicBoolean;

@Service
@SessionScope
@RequiredArgsConstructor
public class DemoService {

    private final AtomicBoolean running = new AtomicBoolean(false);
    private final HttpSession session;

    public String sayHello() {
        if (running.compareAndSet(false, true)) {
            try {
                System.out.println(Thread.currentThread().getName() + " : " + session.getId());
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } finally {
                running.set(false);
            }
        } else {
            throw new IllegalStateException();
        }

        return "Hello from secured endpoint";
    }
}
