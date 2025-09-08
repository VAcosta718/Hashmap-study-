package com.cabral._12hr;
import java.util.HashMap;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

        HashMap<String, Double> map = new HashMap<>();


        map.put("apple", 0.50);
        map.put("orange", 0.75);
        map.put("banana", 0.25);
        map.put("coconut", 1.00);

        //map.remove("apple");
        //System.out.println(map.get("coconut"));
        //System.out.println(map.containsKey("banana"));
        //System.out.println(map.containsValue(0.50));
        //System.out.println(map.size());
        for(String key : map.keySet()){
            System.out.println(key + " : $" + map.get(key));
        }

    scanner.close();
    }
}
