package com.acme.weather.core;

import com.acme.weather.model.domain.*;
import org.junit.jupiter.api.Test;
import java.time.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class AggregatorTest {
  @Test
  void aggregatesHighLowAndTimes() {
    var slots = new ArrayList<Slot>();
    Slot a=new Slot(); a.localDateTime=LocalDateTime.parse("2025-10-18T00:00:00"); a.tempC=10; slots.add(a);
    Slot b=new Slot(); b.localDateTime=LocalDateTime.parse("2025-10-18T03:00:00"); b.tempC=20; slots.add(b);
    Slot c=new Slot(); c.localDateTime=LocalDateTime.parse("2025-10-19T00:00:00"); c.tempC=5;  slots.add(c);
    var df = new DomainForecast("City",0,"metric",slots);
    var days = Aggregator.compute(df);
    assertEquals(2, days.size());
    assertEquals("2025-10-18", days.get(0).date);
    assertEquals(20.0, days.get(0).highC);
    assertEquals(10.0, days.get(0).lowC);
  }
}
