package lab12.Task2;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import lombok.Getter;

public abstract class Task<T> {
    @Getter
    private String id;
    private Map<String, String> headers;

    public abstract void apply(T arg);

    public void freeze() {
        if (id == null) {
            id = UUID.randomUUID().toString();
        }
    }

    protected void setHeader(String header, String headerValue) {
        if (headers == null) {
            headers = new HashMap<>();
        }
        headers.put(header, headerValue);
    }

    public String getHeader(String header) {
        if (headers == null) {
            return null;
        }
        return headers.get(header);
    }

    public Map<String, String> getHeaders() {
        return headers == null ? Map.of() : Map.copyOf(headers);
    }
}
