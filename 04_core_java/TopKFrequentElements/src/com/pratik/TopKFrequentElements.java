package com.pratik;


import java.util.*;

public class TopKFrequentElements {
    public static void main(String[] args) {
        int[] arr = {1, 1, 1, 2, 2, 3};
        int k = 2;

        Map<Integer, Integer> frequency = new HashMap<>();

        for (int num : arr) {
            frequency.put(num,
                    frequency.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> heap = new PriorityQueue<>(
            (a, b) -> Integer.compare(
                frequency.get(a), frequency.get(b)
            )
        );

        for (int num : frequency.keySet()) {
            heap.offer(num);

            if (heap.size() > k) {
                heap.poll();
            }
        }

        System.out.println("Top K Frequent Elements: " + heap);
    }
}
