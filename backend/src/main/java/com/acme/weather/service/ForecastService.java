package com.acme.weather.service;

import com.acme.weather.config.WeatherProperties;
import com.acme.weather.core.*;
import com.acme.weather.dto.OpenWeatherDto;
import com.acme.weather.mapper.*;
import com.acme.weather.model.api.*;
import com.acme.weather.model.domain.*;
import com.acme.weather.provider.OpenWeatherClient;
import org.springframework.stereotype.Service;

@Service
public class ForecastService {
  private final OpenWeatherClient client; private final WeatherProperties props;
  private final Cache<String, DomainForecast> cache; private final CircuitBreaker cb;

  public ForecastService(OpenWeatherClient c, WeatherProperties p){
    this.client = c; this.props = p; this.cache = new Cache<>(p.cacheTtlMs); this.cb = new CircuitBreaker(p.cb.maxFailures, p.cb.cooldownMs);
  }

  public ForecastResponse getForecast(String city, String units, Boolean offline) {
    boolean off = (offline!=null) ? offline : props.offlineDefault;
    String u = (units==null||units.isBlank())? props.api.defaultUnits : units;
    String key = (city+"|"+u).toLowerCase();
    DomainForecast domain;
    try {
      if (off) {
        OpenWeatherDto stub = client.loadStub();
        domain = DomainMapper.map(stub, u);
      } else {
        OpenWeatherDto dto = cb.exec(key, () -> client.fetch(city, u, props.api.cnt));
        domain = DomainMapper.map(dto, u);
        cache.put(key, domain);
      }
    } catch (Exception e) {
      domain = cache.get(key);
      if (domain == null) domain = DomainMapper.map(client.loadStub(), u);
    }
    var days = Aggregator.compute(domain);
    Rules.evaluate(days, domain.tzOffsetSec(), domain.units());
    var resp = ApiMapper.toResponse(domain, days);
    // add HATEOAS links
    resp.links.add(new Link("self", "/api/v1/forecast?city="+java.net.URLEncoder.encode(city, java.nio.charset.StandardCharsets.UTF_8)));
    resp.links.add(new Link("health", "/api/v1/health"));
    resp.links.add(new Link("docs", "/swagger-ui.html"));
    for (var d : resp.days) {
      d.links.add(new Link("slots", "/api/v1/forecast?city="+java.net.URLEncoder.encode(city, java.nio.charset.StandardCharsets.UTF_8)+"&day="+d.date));
    }
    return resp;
  }
}
