package com.acme.weather.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "weather")
public class WeatherProperties {
  public Api api = new Api();
  public boolean offlineDefault = false;
  public long cacheTtlMs = 600_000;
  public Cb cb = new Cb();

  public static class Api { public String baseUrl; public String key; public String defaultUnits = "metric"; public int cnt = 24; }
  public static class Cb { public int maxFailures = 3; public long cooldownMs = 60_000; }
}
