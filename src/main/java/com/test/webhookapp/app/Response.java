package com.test.webhookapp.app;

import lombok.Data;

@Data
public class Response {
    private String webhook;
    private String accessToken;
}
