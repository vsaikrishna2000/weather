package com.acme.weather.dto;

import java.util.*;

public class OpenWeatherDto {
  public City city;
  public List<Item> list;
  public static class City { public String name; public int timezone; }
  public static class Item {
    public String dt_txt; // e.g., "2025-10-18 03:00:00"
    public Main main;
    public List<Weather> weather;
    public Wind wind;
    public Double pop;
    public Map<String, Double> rain;
  }
  public static class Main { public double temp; }
  public static class Weather { public int id; public String main; }
  public static class Wind { public double speed; }
}
