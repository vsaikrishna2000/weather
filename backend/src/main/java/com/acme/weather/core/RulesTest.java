package com.acme.weather.core;

import com.acme.weather.model.domain.*;
import org.junit.jupiter.api.Test;
import java.time.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class RulesTest {
  @Test
  void detectsUmbrellaWindSunscreenThunder() {
    var day = new DayAggregate(); day.date = "2025-10-18";
    day.slots = new ArrayList<>();
    day.highC = 41; day.highAt = "12:00"; day.lowC = 22; day.lowAt = "06:00";

    Slot s1 = new Slot(); s1.localDateTime = LocalDateTime.parse("2025-10-18T03:00:00"); s1.tempC=39; s1.weatherMain="Rain"; s1.pop=0.8; s1.windSpeed=5; day.slots.add(s1);
    Slot s2 = new Slot(); s2.localDateTime = LocalDateTime.parse("2025-10-18T06:00:00"); s2.tempC=33; s2.weatherMain="Thunderstorm"; s2.weatherId=200; s2.windSpeed=12; day.slots.add(s2);

    var days = List.of(day);
    Rules.evaluate(days, 0, "metric");

    var types = day.advisories.stream().map(a->a.type).toList();
    assertTrue(types.containsAll(List.of("umbrella","sunscreen","wind","thunderstorm")));
  }
}
