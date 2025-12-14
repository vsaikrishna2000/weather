package com.acme.weather.model.domain;

import java.util.*;

public class Advisory {
  public String type;
  public String message;
  public List<String> windows = new ArrayList<>();
}
