package com.acme.weather.model.domain;

import java.time.*;
import java.util.*;

public class Slot {
  public String dtTxt;
  public LocalDateTime localDateTime; // computed with tz offset
  public double tempC; // normalized to Celsius for comparisons
  public double windSpeed; // raw value as provided
  public String weatherMain; // e.g., Rain, Thunderstorm
  public Integer weatherId; // OpenWeather id
  public Double pop; // probability of precip
  public Map<String, Double> rain;
}
