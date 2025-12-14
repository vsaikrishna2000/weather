package com.acme.weather.model.domain;

import java.util.*;

public class DayAggregate {
  public String date; // YYYY-MM-DD
  public double highC;
  public double lowC;
  public String highAt; // HH:mm
  public String lowAt;  // HH:mm
  public List<Slot> slots = new ArrayList<>();
  public List<Advisory> advisories = new ArrayList<>();
}
