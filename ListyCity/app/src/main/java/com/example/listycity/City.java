package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * This method initializes the city
     * @param city
     * Name of the city
     * @param province
     * Name of the city's province
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * This method returns the name of the city
     * @return
     * Returns the name of the city
     */
    String getCityName() {
        return this.city;
    }

    /**
     * This method returns the name of the city's province
     * @return
     * Returns the name of the city's province
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * This method implements compareTo override function for
     * the city class to allow sorting
     * @param o
     * The city to be compared
     * @return
     * Returns the boolean value of the city comparison
     */
    @Override
    public int compareTo(City o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

    /**
     * This method implements equals override function for
     * the city class and defines the behavior to check if
     * two cities are the same.
     * @param o
     * The city to be compared
     * @return
     * Returns the boolean value of the city comparison
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City cityObj = (City) o;
        return city.equals(cityObj.city) && province.equals(cityObj.province);
    }

    /**
     * Returns the hash code for a city as it is required for
     * the equals method.
     * @return
     * Returns the hash code for a city
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}