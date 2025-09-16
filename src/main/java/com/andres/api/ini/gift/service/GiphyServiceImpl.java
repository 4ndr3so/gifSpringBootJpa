package com.andres.api.ini.gift.service;

import org.springframework.stereotype.Service;

import com.andres.api.ini.gift.client.GiphyClient;
import com.andres.api.ini.gift.dto.GifUrlResponse;
import com.andres.api.ini.gift.dto.GiphyGifResponse;

@Service
public class GiphyServiceImpl implements GiphyService {

    private final GiphyClient client;

    public GiphyServiceImpl(GiphyClient client) {
        this.client = client;
    }

    @Override
    public GifUrlResponse randomGif(String tag) {
        GiphyGifResponse res = client.getRandomGif();
        String url = (res != null
                && res.data() != null
                && res.data().images() != null
                && res.data().images().original() != null)
                        ? res.data().images().original().url()
                        : null;

        if (url == null || url.isBlank()) {
            // Return empty URL or throw a custom NotFoundException—your choice
            return new GifUrlResponse("");
        }
        return new GifUrlResponse(url);
    }

}