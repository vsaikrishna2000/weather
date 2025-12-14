package com.acme.weather.mapper;

import com.acme.weather.model.api.*;
import com.acme.weather.model.domain.*;
import java.time.*;
import java.util.*;

public class ApiMapper {
  public static ForecastResponse toResponse(DomainForecast df, java.util.List<DayAggregate> days) {
    var resp = new ForecastResponse();
    resp.city = df.city();
    resp.timezoneOffsetSec = df.tzOffsetSec();
    resp.units = df.units();
    resp.generatedAt = java.time.ZonedDateTime.now(java.time.ZoneOffset.UTC).toString();
    for (var d : days) {
      var dr = new DayResponse();
      dr.date = d.date; dr.highC = round1(d.highC); dr.lowC = round1(d.lowC); dr.times.highAt = d.highAt; dr.times.lowAt = d.lowAt;
      for (var a : d.advisories) {
        var ar = new AdvisoryResponse(); ar.type = a.type; ar.message = a.message; ar.windows.addAll(a.windows); dr.advisories.add(ar);
      }
      resp.days.add(dr);
    }
    return resp;
  }
  private static double round1(double v){ return Math.round(v*10.0)/10.0; }
}
