package com.acme.weather.model.domain;

import java.util.*;

public record DomainForecast(String city, int tzOffsetSec, String units, List<Slot> slots) {}
