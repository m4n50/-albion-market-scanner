package com.brunomanso.albion.client;

import com.brunomanso.albion.dto.AlbionPriceResponseDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Component
public class AlbionMarketClient {
        private final RestTemplate restTemplate = new RestTemplate();
        private final String BASE_URL = "https://west.albion-online-data.com/api/v2/stats/prices/";

        public List<AlbionPriceResponseDTO> getPrices(String itemId, List<String> cities){
                String locations = String.join(",", cities);

                String url = BASE_URL
                             + itemId
                             + ".json?locations="
                             + locations;

                System.out.println(url);

                AlbionPriceResponseDTO[] response =

                        restTemplate.getForObject(
                                url,
                                AlbionPriceResponseDTO[].class
                        );
                return Arrays.asList(response);
        }
}
