package com.acme.weather.model.api;

import java.util.*;

public class DayResponse {
  public String date;
  public double highC;
  public double lowC;
  public Times times = new Times();
  public static class Times { public String highAt; public String lowAt; }
  public java.util.List<AdvisoryResponse> advisories = new ArrayList<>();
  public java.util.List<Link> links = new ArrayList<>();
}
