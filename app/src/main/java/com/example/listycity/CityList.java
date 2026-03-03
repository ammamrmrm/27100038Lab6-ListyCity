package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */

public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     *      This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Checks if a city exists in the list
     * @param city
     * @return true if city is present
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     *      Return the sorted list
     */

    /**
     * Deletes a city from the list
     * @param city
     * @throws IllegalArgumentException if city not found
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("City not found in the list");
        }
        cities.remove(city);
    }

    /**
     * count # cities in list
     * @return how many cities there are in the list
     */
    public int countCities() {
        return cities.size();
    }
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }
}
