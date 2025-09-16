package com.andres.api.ini.gift.service;

import com.andres.api.ini.gift.dto.GifUrlResponse;

public interface GiphyService {
  GifUrlResponse randomGif(String tag);
}