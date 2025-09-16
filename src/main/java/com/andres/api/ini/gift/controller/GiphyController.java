package com.andres.api.ini.gift.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.andres.api.ini.gift.dto.GifUrlResponse;
import com.andres.api.ini.gift.service.GiphyService;

@RestController
@RequestMapping("/api/gifs")
public class GiphyController {

  private final GiphyService service;

  public GiphyController(GiphyService service) {
    this.service = service;
  }

  // Example: GET /api/gifs/random?tag=phone
  @GetMapping("/random")
  public GifUrlResponse random(@RequestParam(required = false, defaultValue = "") String tag) {
    return service.randomGif(tag);
  }
}