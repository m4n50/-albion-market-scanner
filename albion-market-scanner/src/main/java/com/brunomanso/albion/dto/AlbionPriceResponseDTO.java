package com.brunomanso.albion.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AlbionPriceResponseDTO {
    private String city;
    private int sell_price_min;
    private int buy_price_max;
    private int quality;

    @JsonProperty("item_id")
    private String itemId;
    private double profitPercentage;

    public void setCity(){
        this.city = city;
    }

    public void setBuy_price_max(int buy_price_max) {
        this.buy_price_max = buy_price_max;
    }

    public void setSell_price_min(int sell_price_min) {
        this.sell_price_min = sell_price_min;
    }

    public void setQuality(int quality){
        this.quality = quality;
    }

    public void setItemId(String itemId) { this.itemId = itemId; }

    public void setProfitPercentage(Double profitPercentage) { this.profitPercentage = profitPercentage; }

    public String getCity(){
        return city;
    }

    public int getBuy_price_max() {
        return buy_price_max;
    }

    public int getSell_price_min() {
        return sell_price_min;
    }

    public int getQuality(){
        return quality;
    }

    public String getItemId() { return  itemId; }

    public Double getProfitPercentage() { return profitPercentage; }
}
