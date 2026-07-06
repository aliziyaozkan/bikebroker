package com.bikebroker.motobroker.trace;

import java.util.UUID;
import lombok.Getter;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

@Getter
@Component
@Scope(value = WebApplicationContext.SCOPE_REQUEST, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class ExecutionTrace {

    private final String requestId = UUID.randomUUID().toString();
    private final long startTime = System.currentTimeMillis();

    public ExecutionTrace() {
        System.out.println("🌐 [REQUEST SCOPE] ExecutionTrace born for Request ID: " + requestId);
    }

    public long getElapsedMillis() {
        return System.currentTimeMillis() - startTime;
    }
}
