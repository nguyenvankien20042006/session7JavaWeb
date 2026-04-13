package com.restaurant.model;

import java.util.List;

public class Combo {

    private String name;
    private List<Integer> dishIds;
    private String bannerPath;

    public Combo() {
    }

    public Combo(String name, List<Integer> dishIds, String bannerPath) {
        this.name = name;
        this.dishIds = dishIds;
        this.bannerPath = bannerPath;
    }

    public String getName() {
        return name;
    }

    public List<Integer> getDishIds() {
        return dishIds;
    }

    public String getBannerPath() {
        return bannerPath;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDishIds(List<Integer> dishIds) {
        this.dishIds = dishIds;
    }

    public void setBannerPath(String bannerPath) {
        this.bannerPath = bannerPath;
    }
}