package com.heapsage;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Data
public class LRUCache implements Cache {

  private static final int DEFAULT_CAPACITY = 10;

  private Node lruRef;
  private Node mruRef;
  private Map<String, Node> cache;
  private int capacity;

  public LRUCache() {
    this(DEFAULT_CAPACITY);
  }

  public LRUCache(int capacity) {
    this.capacity = capacity;

    this.cache = new ConcurrentHashMap<>(); // will not allow null keys and values --> Thread safe

    this.lruRef = new Node(null, null, Long.MAX_VALUE);
    this.mruRef = new Node(null, null, Long.MAX_VALUE);
    this.lruRef.next = mruRef;
    this.mruRef.prev = lruRef;
  }

  @Override
  public void put(String key, Object value) {
    put(key, value, Integer.MAX_VALUE);
  }

  @Override
  public void put(String key, Object value, int ttl) {
    if (cache.containsKey(key)) {
      // remove the key as value might have changed
      remove(cache.get(key));
    }

    Node newNode = new Node(key, value, NodeUtil.createTTL(ttl));
    cache.put(key, newNode);
    addAsMRU(newNode);

    if (cache.size() > capacity) {
      Node lruNode = lruRef.next;
      remove(lruNode);
      cache.remove(lruNode.key);
    }
  }

  @Override
  public Object get(String key) {
    if (cache.get(key) == null) {
      return null;
    }

    Node node = cache.get(key);
    if (NodeUtil.isNodeExpired(node.getTtl())) {
      remove(node);
      return null;
    }

    remove(node);
    addAsMRU(node);

    return node.value;
  }

  @Override
  public int size() {
    return cache.size();
  }

  private void addAsMRU(Node node) {
    Node MRU = mruRef.prev;
    MRU.next = node;
    node.prev = MRU;
    node.next = mruRef;
    mruRef.prev = node;
  }

  private void remove(Node node) {
    Node prev = node.prev;
    Node next = node.next;
    prev.next = next;
    next.prev = prev;
  }

  @Data
  private static class Node {
    private Node prev;
    private Node next;
    private String key;
    private Object value;
    private long ttl; // In millis

    Node(String key, Object value, long ttl) {
      this.key = key;
      this.value = value;
      this.prev = null;
      this.next = null;
      this.ttl = ttl;
    }
  }
}
