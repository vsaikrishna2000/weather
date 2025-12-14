package com.acme.weather.provider;

import com.acme.weather.dto.OpenWeatherDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.*;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

@Component
public class OpenWeatherClient {
  private final HttpClient http = HttpClient.newHttpClient();
  private final ObjectMapper om = new ObjectMapper();

  @Value("${weather.api.baseUrl}") String baseUrl;
  @Value("${weather.api.key}") String apiKey;

  public OpenWeatherDto fetch(String city, String units, int cnt) throws Exception {
    if (apiKey == null || apiKey.isBlank()) throw new IllegalStateException("Missing WEATHER_API_KEY");
    var q = URLEncoder.encode(city, StandardCharsets.UTF_8);
    var uri = URI.create(String.format("%s?q=%s&appid=%s&cnt=%d&units=%s", baseUrl, q, apiKey, cnt, units));
    var req = HttpRequest.newBuilder(uri).GET().build();
    var res = http.send(req, HttpResponse.BodyHandlers.ofString());
    if (res.statusCode() >= 400) throw new IOException("Upstream "+res.statusCode()+": "+res.body());
    return om.readValue(res.body(), OpenWeatherDto.class);
  }

  public OpenWeatherDto loadStub() {
    try (var is = getClass().getResourceAsStream("/stub-forecast.json")) {
      return new ObjectMapper().readValue(is, OpenWeatherDto.class);
    } catch (IOException e) { throw new UncheckedIOException(e); }
  }
}
