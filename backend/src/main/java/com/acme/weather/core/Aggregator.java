package com.acme.weather.core;

import com.acme.weather.model.domain.*;
import java.util.*;

public class Aggregator {
  public static List<DayAggregate> compute(DomainForecast df) {
    Map<String, DayAggregate> map = new LinkedHashMap<>();
    for (var s : df.slots()) {
      String day = s.localDateTime.format(TimeUtil.YMD);
      map.computeIfAbsent(day, k -> new DayAggregate()).slots.add(s);
      var agg = map.get(day);
      agg.date = day;
      if (agg.highC == 0 && agg.lowC == 0 && agg.slots.size() == 1) {
        agg.highC = s.tempC; agg.lowC = s.tempC; agg.highAt = s.localDateTime.format(TimeUtil.HM); agg.lowAt = agg.highAt;
      } else {
        if (s.tempC > agg.highC) { agg.highC = s.tempC; agg.highAt = s.localDateTime.format(TimeUtil.HM); }
        if (s.tempC < agg.lowC)  { agg.lowC  = s.tempC; agg.lowAt  = s.localDateTime.format(TimeUtil.HM); }
      }
    }
    var days = new ArrayList<>(map.values());
    days.sort(Comparator.comparing(d -> d.date));
    return days.size() > 3 ? days.subList(0, 3) : days;
  }
}
