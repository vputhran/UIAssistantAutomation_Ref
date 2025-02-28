package com.task.automation.test;

import java.util.Map;


public class Maps {

    public static void main(String[] args) {
        Map<String, Integer> ageMap = new java.util.HashMap<>();
        ageMap.put("John", 56);
        ageMap.put("Alice", 30);
        ageMap.put("Bob", 22);
        System.out.println(ageMap);
        System.out.println(ageMap.get("John"));
        ageMap.remove("Bob");
        System.out.println(ageMap);
    }
}
