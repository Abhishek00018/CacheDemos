package com.heapsage;

public class NodeUtil {
  public static boolean isNodeExpired(long ttl) {
    boolean expired = (ttl - System.currentTimeMillis() <= 0);
    System.out.println("Node expired: " + expired);
    return expired;
  }

  public static long createTTL(long ttl) {
    return System.currentTimeMillis() + (ttl * 1000L);
  }
}
