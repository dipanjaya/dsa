package org.example;

public class CustomHashMap<K,V> {

    class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;

        Node(K key, V value){
            this.key = key;
            this.value = value;
        }
    }

    private int capacity = 16;
    private Node<K, V>[] buckets;

    CustomHashMap(){
//        buckets = new ArrayList<>(capacity);
    }

    private int getIndex(K key){
        return key.hashCode() % capacity;
    }

    void put(K key, V value){
        int index = getIndex(key);
        Node<K, V> head = buckets[index];

        if (head==null){
            buckets[index] = new Node<K, V>(key,value);
            return;
        }

        Node<K, V> current = head;
        while (true){
            if (current.key.equals(key)){
                current.value = value;
                return;
            }

            if (current.next == null){
                break;
            }
            current = current.next;
        }

        current.next = new Node<K, V>(key, value);

    }

    V get(K key){
        int index = getIndex(key);
        Node<K,V> current = buckets[index];

        while (current!=null){
            if (current.key.equals(key)){
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public void remove(K key) {
        int index = getIndex(key);
        Node<K, V> current = buckets[index];
        Node<K, V> prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                return;
            }
            prev = current;
            current = current.next;
        }
    }
}
