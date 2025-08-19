package dsa.interview;

import java.util.*;

public class Leetcode49 {
    public static void main(String[] args) {
        String strs[] = {"eat","tea","tan","ate","nat","bat"};
       groupAnagrams(strs);
    }

    private static  List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(str);
            //map.computeIfAbsent(key , val -> new ArrayList<>()).add(str);
        }
        // Using computeIfAbsent to initialize and add values
        map.computeIfAbsent("key1", k -> new ArrayList<>()).add("value1");
        map.computeIfAbsent("key1", k -> new ArrayList<>()).add("value2");
        map.computeIfAbsent("key2", k -> new ArrayList<>()).add("value3");
        System.out.println(map);
        return new ArrayList<>(map.values());

    }
}
