package com.task.automation.test;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListPractice {

    public static void main(String[] args) {
        List<String> cities = new ArrayList<>();
        cities.add("Delhi");
        cities.add("Kolkatta");
        cities.add("Pune");
        cities.remove("Pune");
        cities.set(0, "Mumbai");

        List<Integer> city = new LinkedList<>();
        city.add(12);
        city.add(23);
        city.add(34);

        System.out.println(cities);
        System.out.println("Value at second position is:" + cities.get(1));

        cities cty1 = new cities();
        cty1.setCityname("Delhi");
        cty1.setCityTemp(45);

        cities cty2 = new cities();
        cty2.setCityname("kolkatta");
        cty2.setCityTemp(40);

        cities cty3 = new cities();
        cty3.setCityname("Pune");
        cty3.setCityTemp(35);

        List<cities> cityTempName = new ArrayList<>();
        cityTempName.add(cty1);
        cityTempName.add(cty2);
        cityTempName.add(cty3);
        System.out.println(cityTempName.get(0).getCityTemp() + cityTempName.get(0).getCityname());

        for (int i = 0; i <= cityTempName.size() - 1; i++) {
            System.out.println(cityTempName.get(i).getCityTemp() + " " + cityTempName.get(i).getCityname());
        }

        for (int i = 0; i <= city.size() - 1; i++) {
            System.out.println(city.get(i));
        }


    }
}
