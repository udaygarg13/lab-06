package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that defines a list of Cities.
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This method adds a city to the list if the city does not exist
     * @param city
     * This is a candidate city to add
     * @throws IllegalArgumentException if the city already exists
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This method deletes a city from the list if the city exists in the list
     * @param city
     * This is a candidate city to delete
     * @throws IllegalArgumentException if the city doesn't exist in the list
     */
    public void delete(City city) {
        if (this.hasCity(city)) {
            cities.remove(city);
        }
        else throw new IllegalArgumentException();
    }

    /**
     * This method returns a sorted list of cities
     * @return
     * Returns the sorted list
     */
    public List<City> getCities() {
        List<City> list = new ArrayList<>(cities);
        Collections.sort(list);
        return list;
    }

    /**
     * This method checks if a city is contained in the list
     * @param city
     * The city to be checked
     * @return
     * Returns the boolean value of the check
     */
    public boolean hasCity(City city) {
        for (int i = 0; i < cities.size(); i++){
            if(cities.get(i).equals(city)){
                return true;
            }
        }
        return false;
    }

    /**
     * This method returns the number of cities in the list
     * @return
     * Returns the number of cities in the list
     */
    public int countCities(){
        return cities.size();
    }
}
