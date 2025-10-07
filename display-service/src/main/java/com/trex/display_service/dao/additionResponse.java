package com.trex.display_service.dao;

import lombok.Data;

@Data
public class additionResponse {
    private headers headers;
    private String body;
    private int statusCodeValue;
    private String statusCode;
}
