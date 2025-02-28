package com.task.automation.test;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapLoop {

    public static void main(String[] args) {
        Map<String, Integer> studentScores = new TreeMap<>();
        studentScores.put("glice", 85);
        studentScores.put("Bob", 92);
        studentScores.put("Charlie", 78);
        System.out.println(studentScores);

        for (Map.Entry<String, Integer> entry : studentScores.entrySet()) {
//               String keys = entry.getKey();
//               Integer values = entry.getValue();
//               System.out.println(keys);
//               System.out.println(values);
            if (entry.getKey().contains("Bob") || entry.getKey().contains("Alice")) {
                System.out.println(entry.getValue());
            }

            if (entry.getValue() < 90) {
                entry.setValue(90);
            }
            System.out.println(studentScores);

        }

        for (String key : studentScores.keySet()){
            System.out.println(key);
        }

        for (Integer values : studentScores.values()){
            System.out.println(values);
        }


    }
}
