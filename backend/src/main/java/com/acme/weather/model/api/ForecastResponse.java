package com.acme.weather.model.api;

import java.util.*;

public class ForecastResponse {
  public String city;
  public int timezoneOffsetSec;
  public String units;
  public String generatedAt;
  public java.util.List<DayResponse> days = new ArrayList<>();
  public java.util.List<Link> links = new ArrayList<>();

  public void setDays(java.util.List<DayResponse> d) { this.days = d; }
}
