package com.example.listycity;

/**
 * This is a class that defines a City. [
 */
public class City implements Comparable<City> { // We implement Comparable for sorting later
    private String city;
    private String province;

    /**
     * Constructor for City
     * @param city Name of the city
     * @param province Name of the province
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * @return The name of the city
     */
    String getCityName() {
        return this.city;
    }

    /**
     * @return The name of the province
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares two city objects lexicographically by city name
     * @param o The other city object
     * @return 0 if equal, negative if this city is smaller, positive if larger
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        return this.city.equals(city1.getCityName()) &&
                this.province.equals(city1.getProvinceName());
    }

    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }


}