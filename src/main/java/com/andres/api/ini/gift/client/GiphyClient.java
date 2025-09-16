package com.andres.api.ini.gift.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.andres.api.ini.gift.dto.GiphyGifResponse;

@Component
public class GiphyClient {
     private final RestClient client;

    @Value("${external.giphy.api-key}")
    String apiKey;

    public GiphyClient(RestClient giphyRestClient) {
        this.client = giphyRestClient;
    }
   public GiphyGifResponse getRandomGif() {
        return client.get()
                .uri(uri -> uri.path("/random")
                        .queryParam("api_key", apiKey)
                        .build())
                .retrieve()
                .body(GiphyGifResponse.class);
    }

}
