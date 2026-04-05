package com.heapsage;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

  private static ExecutorService executorService = Executors.newFixedThreadPool(10);

  public static void main(String[] args) {
    Cache cache = new LRUCache(4);

    cache.put("key1", List.of(1));
    cache.put("key2", 2);

    System.out.println(cache.get("key1") + " last size: " + cache.size());

    // LRU key2 - key1 MRU

    // Thread-1
    //    executorService.execute(
    //        () -> {
    //          System.out.println("Thread-1 started at: " + System.currentTimeMillis());
    //          cache.put("key3", List.of(6));
    //          cache.put("key4", List.of(7));
    //          System.out.println(cache.get("key4") + " thread-1 size: " + cache.size());
    //        });
    //
    //    // Thread-2
    //    executorService.execute(
    //        () -> System.out.println(cache.get("key4") + " thread-2 size: " + cache.size()));
    //
    //    // Thread-3
    //    executorService.execute(
    //        () -> {
    //          System.out.println("Thread-3 started at: " + System.currentTimeMillis());
    //          cache.put("key3", "value3");
    //          cache.put("key4", "value4");
    //          System.out.println(cache.get("key4") + " thread-3 size: " + cache.size());
    //        });

    cache.put("key99", List.of(99), 10);
    System.out.println("After just adding the key99: " + cache.get("key99"));

    try {
      Thread.sleep(2000);
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }
    System.out.println("After 2 secs: " + cache.get("key99"));

    try {
      Thread.sleep(3000);
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }
    System.out.println("After 5 secs: " + cache.get("key99"));

    try {
      Thread.sleep(4000);
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }
    System.out.println("After 9 secs: " + cache.get("key99"));

    try {
      Thread.sleep(2000);
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }
    System.out.println("After 11 secs: " + cache.get("key99"));

    System.out.println("Threads have ended at: " + System.currentTimeMillis());

    executorService.shutdown();
  }
}
