package com.trex.display_service.dao;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class headers {
    private String connection;
    @JsonProperty("content-type")
    private String contentType;
    private String date;
    @JsonProperty("transfer-encoding")
    private String transferEncoding;

}
