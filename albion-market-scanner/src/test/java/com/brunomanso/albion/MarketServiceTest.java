package com.brunomanso.albion;

import com.brunomanso.albion.dto.AlbionPriceResponseDTO;
import com.brunomanso.albion.service.MarketService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MarketServiceTest {

    private MarketService service;

    @BeforeEach
    void setUp(){
        service = new MarketService(null);
    }

    @Test
    void shouldRoundToTwoDecimals(){

        double result =
                service.round(
                        1714.574999
                );

        assertEquals(
                1714.57,
                result,
                0.01
        );

    }

    @Test
    void shouldRoundDown(){

        double result =
                service.round(
                        10.444
                );

        assertEquals(
                10.44,
                result,
                0.01
        );

    }

    @Test
    void shouldRoundUp(){

        double result =
                service.round(
                        10.446
                );

        assertEquals(
                10.45,
                result,
                0.01
        );

    }

    @Test
    void shouldCalculateProfit(){

        AlbionPriceResponseDTO source = new AlbionPriceResponseDTO();

        source.setBuy_price_max(1000);

        AlbionPriceResponseDTO target = new AlbionPriceResponseDTO();

        target.setSell_price_min(2000);

        double result = service.calculateProfit(source, target);

        assertEquals(870, result, 0.01);
    }

    @Test
    void shouldCalculateProfitPercentage(){

        double result = service.calculateProfitPercentage(870, 1000);

        assertEquals(87.0, result, 0.01);
    }
}
