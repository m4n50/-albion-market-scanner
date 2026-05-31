package com.brunomanso.albion.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        description = "Trade opportunity result"
)
public class OpportunityDTO {
    @Schema(
            description = "Albion item identifier",
            example = "T4_BAG"
    )
    private String itemId;

    @Schema(description = "City to buy from")
    private String sourceCity;

    @Schema(description = "City to sell to")
    private String targetCity;

    private int buyPrice;
    private int sellPrice;

    @Schema(
            description = "Profit per item after taxes",
            example = "1954.50"
    )
    private double profit;
    private double profitPercentage;

    private int quantity;
    private double totalProfit;
    private int totalInvestment;

    // ----------- SETTERS-----------------------
    public void setItemId(String itemId){
        this.itemId = itemId;
    }

    public void setSourceCity(String sourceCity){
        this.sourceCity = sourceCity;
    }

    public void setTargetCity(String targetCity){
        this.targetCity = targetCity;
    }

    public void setBuyPrice(int buyPrice){
        this.buyPrice = buyPrice;
    }

    public void setSellPrice(int sellPrice){
        this.sellPrice = sellPrice;
    }

    public void setProfit(double profit){
        this.profit = profit;
    }

    public void setProfitPercentage(double profitPercentage){
        this.profitPercentage = profitPercentage;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    public void setTotalProfit(double totalProfit){
        this.totalProfit = totalProfit;
    }

    public void setTotalInvestment(int totalInvestment){
        this.totalInvestment = totalInvestment;
    }

    // --------------GETTERS-----------------
    public String getItemId(){
        return itemId;
    }

    public String getSourceCity(){
        return sourceCity;
    }

    public String getTargetCity(){
        return targetCity;
    }

    public int getBuyPrice(){
        return buyPrice;
    }

    public int getSellPrice(){
        return sellPrice;
    }

    public double getProfit(){
        return profit;
    }

    public double getProfitPercentage(){
         return profitPercentage;
    }

    public int getQuantity(){
        return quantity;
    }

    public double getTotalProfit(){
        return totalProfit;
    }

    public int getTotalInvestment(){
        return  totalInvestment;
    }
}
