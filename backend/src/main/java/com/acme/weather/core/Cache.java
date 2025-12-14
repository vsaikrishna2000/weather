package com.acme.weather.core;

import java.util.*;

public class Cache<K,V> {
  static class Entry<V> { V v; long ts; Entry(V v,long ts){this.v=v;this.ts=ts;} }
  private final long ttlMs;
  private final Map<K, Entry<V>> map = new java.util.concurrent.ConcurrentHashMap<>();
  public Cache(long ttlMs) { this.ttlMs = ttlMs; }
  public void put(K k, V v){ map.put(k, new Entry<>(v, System.currentTimeMillis())); }
  public V get(K k){ var e = map.get(k); if (e==null) return null; if (System.currentTimeMillis()-e.ts>ttlMs){ map.remove(k); return null;} return e.v; }
}
