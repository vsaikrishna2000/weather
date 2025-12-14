package com.acme.weather.core;

import java.util.*;

public class CircuitBreaker {
  static class State { int failures=0; long openUntil=0; }
  private final int maxFailures; private final long cooldownMs; private final Map<String, State> map = new HashMap<>();
  public CircuitBreaker(int maxFailures, long cooldownMs){ this.maxFailures=maxFailures; this.cooldownMs=cooldownMs; }
  public <T> T exec(String key, java.util.concurrent.Callable<T> fn) throws Exception {
    var s = map.computeIfAbsent(key, k->new State());
    long now = System.currentTimeMillis();
    if (s.openUntil > now) throw new IllegalStateException("CIRCUIT_OPEN");
    try {
      T res = fn.call(); s.failures = 0; s.openUntil = 0; return res;
    } catch (Exception e) {
      s.failures++; if (s.failures >= maxFailures) s.openUntil = now + cooldownMs; throw e;
    }
  }
}
