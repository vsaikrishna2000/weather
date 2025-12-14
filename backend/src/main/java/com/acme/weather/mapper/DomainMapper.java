package com.acme.weather.mapper;

import com.acme.weather.dto.OpenWeatherDto;
import com.acme.weather.model.domain.*;
import com.acme.weather.core.TimeUtil;
import java.util.*;

public class DomainMapper {
  public static DomainForecast map(OpenWeatherDto dto, String requestedUnits) {
    String city = dto.city!=null?dto.city.name:"Unknown";
    int tz = dto.city!=null?dto.city.timezone:0;
    String units = requestedUnits==null?"metric":requestedUnits;
    List<Slot> slots = new ArrayList<>();
    if (dto.list!=null) {
      for (var it : dto.list) {
        Slot s = new Slot();
        s.dtTxt = it.dt_txt;
        s.localDateTime = TimeUtil.toLocal(it.dt_txt, tz);
        // Normalize temperature to Celsius for comparisons
        double t = it.main!=null?it.main.temp:0.0;
        s.tempC = "imperial".equalsIgnoreCase(units) ? (t - 32.0)*5.0/9.0 : t;
        s.windSpeed = it.wind!=null?it.wind.speed:0.0;
        if (it.weather!=null && !it.weather.isEmpty()) {
          s.weatherMain = it.weather.get(0).main; s.weatherId = it.weather.get(0).id;
        }
        s.pop = it.pop; s.rain = it.rain;
        slots.add(s);
      }
    }
    return new DomainForecast(city, tz, units, slots);
  }
}
