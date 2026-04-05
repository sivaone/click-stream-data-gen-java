package com.github.sivaone.az;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.Random;

@Setter
@Getter
public class ClickStreamEvent {
    private static final String[] BROWSERS = {"Edge", "Chrome", "Safari", "Firefox"};

    @JsonProperty("ip")
    private String ip;

    @JsonProperty("userId")
    private Integer userId;

    @JsonProperty("eventTime")
    private String eventTime;

    @JsonProperty("request")
    private Request request;

    @JsonProperty("response")
    private Response response;

    @JsonProperty("browser")
    private String browser;

    public ClickStreamEvent() {
        Random random = new Random();
        this.ip = String.format("%d.%d.%d.%d", random.nextInt(256), random.nextInt(256),
                random.nextInt(256), random.nextInt(256));
        this.userId = random.nextInt(1000);
        this.eventTime = Instant.now().toString();
        this.request = new Request();
        this.response = new Response();
        this.browser = BROWSERS[random.nextInt(BROWSERS.length)];
    }
}


@Setter
@Getter
class Request {
    private static final String[] METHODS = {"GET", "POST", "PUT", "DELETE"};
    private static final String[] URIS = {"/index.html", "/site/user_status.html", "/site/news.html",
            "/site/shop.html", "/site/about_me.html"};

    private String method;
    private String uri;
    private String protocol = "HTTP/1.1";

    public Request() {
        Random random = new Random();
        this.method = METHODS[random.nextInt(METHODS.length)];
        this.uri = URIS[random.nextInt(URIS.length)];
    }
}


@Setter
@Getter
class Response {
    private static final int[] CODES = {200, 403, 404, 500};

    private int code;
    private int bytes;

    public Response() {
        Random random = new Random();
        this.code = CODES[random.nextInt(CODES.length)];
        this.bytes = random.nextInt(10000, 50000);
    }
}


