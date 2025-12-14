package com.acme.weather.core;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class TimeUtil {
  public static final DateTimeFormatter YMD = DateTimeFormatter.ofPattern("yyyy-MM-dd");
  public static final DateTimeFormatter HM = DateTimeFormatter.ofPattern("HH:mm");

  public static LocalDateTime toLocal(String utcDtTxt, int tzOffsetSec) {
    // dt_txt is in UTC like "2025-10-18 03:00:00"
    var utc = LocalDateTime.parse(utcDtTxt.replace(' ', 'T'));
    return utc.plusSeconds(tzOffsetSec);
  }
}
