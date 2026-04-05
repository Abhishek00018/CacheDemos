package com.heapsage;

public interface Cache {
  void put(String key, Object value, int ttl);

  void put(String key, Object value);

  Object get(String key);

  int size();
}
