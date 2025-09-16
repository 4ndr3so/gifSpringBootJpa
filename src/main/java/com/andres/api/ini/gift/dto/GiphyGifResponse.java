package com.andres.api.ini.gift.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// Top-level response for a single GIF by ID or random endpoint
@JsonIgnoreProperties(ignoreUnknown = true)
public record GiphyGifResponse(
        Data data
) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Data(
            Images images
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Images(
            Original original
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Original(
            String url                       // e.g. animated GIF
    ) {}

}