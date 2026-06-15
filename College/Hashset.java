// Leetcode problem number 705 , Title :- Design Hashset

package College;

import java.util.LinkedList;

class MyHashSet {

    private final int SIZE = 1000;
    private LinkedList<Integer>[] buckets;

    public MyHashSet() {
        buckets = new LinkedList[SIZE];

        for (int i = 0; i < SIZE; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    private int hash(int key) {
        return key % SIZE;
    }

    public void add(int key) {
        int index = hash(key);

        if (!buckets[index].contains(key)) {
            buckets[index].add(key);
        }
    }

    public void remove(int key) {
        int index = hash(key);
        buckets[index].remove(Integer.valueOf(key));
    }

    public boolean contains(int key) {
        int index = hash(key);
        return buckets[index].contains(key);
    }
}

public class Hashset {
    public static void main(String[] args) {

        MyHashSet myHashSet = new MyHashSet();

        myHashSet.add(1);
        myHashSet.add(2);

        System.out.println(myHashSet.contains(1)); // true
        System.out.println(myHashSet.contains(3)); // false

        myHashSet.add(2);
        System.out.println(myHashSet.contains(2)); // true

        myHashSet.remove(2);
        System.out.println(myHashSet.contains(2)); // false
    }
}