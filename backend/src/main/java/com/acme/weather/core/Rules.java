package com.acme.weather.core;

import com.acme.weather.model.domain.*;
import java.util.*;

public class Rules {
  static boolean isRainy(Slot s) {
    return (s.weatherMain != null && s.weatherMain.toLowerCase().contains("rain"))
        || (s.rain != null && !s.rain.isEmpty())
        || (s.pop != null && s.pop > 0.2);
  }
  static boolean isThunder(Slot s) { return s.weatherId != null && (s.weatherId/100)==2; }
  static boolean isWindyMph(Slot s, String units) {
    if ("imperial".equalsIgnoreCase(units)) return s.windSpeed > 10.0; // mph
    // metric m/s -> mph
    return s.windSpeed * 2.23694 > 10.0;
  }

  static List<String> windows(List<Slot> sorted, java.util.function.Predicate<Slot> pred) {
    List<String> out = new ArrayList<>();
    Slot start = null; Slot prev = null;
    for (var s : sorted) {
      if (pred.test(s)) { if (start==null) start = s; prev = s; }
      else if (start != null) { out.add(start.localDateTime.format(TimeUtil.HM)+"-"+prev.localDateTime.plusHours(3).format(TimeUtil.HM)); start = prev = null; }
    }
    if (start != null) out.add(start.localDateTime.format(TimeUtil.HM)+"-"+prev.localDateTime.plusHours(3).format(TimeUtil.HM));
    return out;
  }

  public static void evaluate(List<DayAggregate> days, int tzOffsetSec, String units) {
    for (var d : days) {
      d.slots.sort(Comparator.comparing(s -> s.localDateTime));
      // umbrella
      var w1 = windows(d.slots, Rules::isRainy);
      if (!w1.isEmpty()) { var a = new Advisory(); a.type="umbrella"; a.message="Carry umbrella"; a.windows.addAll(w1); d.advisories.add(a);}    
      // sunscreen
      if (d.highC > 40) { var a = new Advisory(); a.type="sunscreen"; a.message="Use sunscreen lotion"; a.windows.add(d.highAt+"-"+d.highAt); d.advisories.add(a);} 
      // wind
      var w2 = windows(d.slots, s -> isWindyMph(s, units));
      if (!w2.isEmpty()) { var a = new Advisory(); a.type="wind"; a.message="It’s too windy, watch out!"; a.windows.addAll(w2); d.advisories.add(a);}     
      // thunderstorm
      var w3 = windows(d.slots, Rules::isThunder);
      if (!w3.isEmpty()) { var a = new Advisory(); a.type="thunderstorm"; a.message="Don’t step out! A Storm is brewing!"; a.windows.addAll(w3); d.advisories.add(a);} 
    }
  }
}
