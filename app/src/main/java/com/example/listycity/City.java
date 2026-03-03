package com.example.listycity;

/**
* This is a class that defines a City.
*/
public class City implements Comparable<Object> {
    private String city;
    private String province;
    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    String getCityName(){
        return this.city;
    }
    String getProvinceName(){
        return this.province;
    }



    @Override
    public int compareTo(Object o)
    {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); //wtvr this is
    }

    //to compare values instead of obj refs
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City city = (City) o;
        return this.city.equals(city.city) && this.province.equals(city.province);
    }

    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }
}