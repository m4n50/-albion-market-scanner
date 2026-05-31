package com.brunomanso.albion.service;

import com.brunomanso.albion.client.AlbionMarketClient;
import com.brunomanso.albion.dto.AlbionPriceResponseDTO;
import com.brunomanso.albion.dto.OpportunityDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MarketService {
    private final AlbionMarketClient albionMarketClient;

    public MarketService(AlbionMarketClient albionMarketClient){
        this.albionMarketClient = albionMarketClient;
    }

    public List<OpportunityDTO> getBestOpportunities(
           List<String> cities,
           List<String> itemIds,
           double minProfit,
           int maxInvestment,
           int limit,
           int quantity
    ){

      List<OpportunityDTO> allOpportunities = new ArrayList<>();

        for(String itemId : itemIds) {

            List<AlbionPriceResponseDTO> prices = albionMarketClient.getPrices(itemId, cities);

            for(AlbionPriceResponseDTO source : prices) {

                System.out.println(source.getItemId());

                for(AlbionPriceResponseDTO target : prices) {

                    if(source.getQuality() != 1){
                        continue;
                    }

                    if(target.getQuality() != 1){
                        continue;
                    }

                    if (source.getCity().equals(target.getCity())) {
                        continue;
                    }

                    if (source.getBuy_price_max() == 0) {
                        continue;
                    }

                    int totalInvestment =
                            source.getBuy_price_max()
                            * quantity;

                    if(
                            totalInvestment
                            > maxInvestment
                    ){
                        continue;
                    }

                    if (source.getBuy_price_max() < 100) {
                        continue;
                    }

                    if (target.getSell_price_min() == 0) {
                        continue;
                    }

                    double ratio = (double) target.getSell_price_min() / source.getBuy_price_max();

                    if(ratio > 5){
                        continue;
                    }

                    double profit = round(
                            calculateProfit(
                                source,
                                target
                            )
                    );

                    if (profit <= 0) {
                        continue;
                    }

                    double profitPercentage = round(
                            calculateProfitPercentage(
                                profit,
                                source.getBuy_price_max()
                            )
                    );

                    if(profitPercentage < minProfit){
                        continue;
                    }

                    OpportunityDTO opportunity = new OpportunityDTO();
                    opportunity.setItemId(itemId);
                    opportunity.setSourceCity(source.getCity());
                    opportunity.setTargetCity(target.getCity());
                    opportunity.setBuyPrice(source.getBuy_price_max());
                    opportunity.setSellPrice(target.getSell_price_min());
                    opportunity.setProfit(profit);

                    double totalProfit = round(profit * quantity);

                    opportunity.setTotalInvestment(totalInvestment);
                    opportunity.setQuantity(quantity);
                    opportunity.setTotalProfit(totalProfit);
                    opportunity.setProfitPercentage(profitPercentage);
                    allOpportunities.add(opportunity);
                }
            }
        }
        allOpportunities.sort(
                (a, b) ->
                        Double.compare(
                                b.getProfitPercentage(),
                                a.getProfitPercentage()
                        )
        );

        return allOpportunities
                .stream()
                .limit(limit)
                .toList();
    }

    // Change these methods to PRIVATE after run the tests
    public double calculateProfit(
            AlbionPriceResponseDTO source,
            AlbionPriceResponseDTO target
    ){
        return (
                target.getSell_price_min()
                * 0.935 // 4% sales tax(premium) + 2.5 setup fee = 6.5 total cost (100% - 6.5% = 93.5%)
        ) - source.getBuy_price_max();
    }

    public double calculateProfitPercentage(
            double profit,
            int buyPrice
    ){
        return (
            profit
            / buyPrice
        ) * 100;
    }

    public double round(
            double value
    ){
        return Math.round(
                value * 100.0
        ) / 100.0;
    }
}
