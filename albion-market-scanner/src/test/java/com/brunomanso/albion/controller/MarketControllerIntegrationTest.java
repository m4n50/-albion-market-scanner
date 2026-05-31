package com.brunomanso.albion.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
class MarketControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnMarketOpportunities(){}

    @Test
    void shouldReturnBadRequestWhenCitiesAreMissing(){}

    @Test
    void shouldReturnBadRequestWhenItemIdsAreMissing(){}

    @Test
    void shouldContainExpectedFields(){}

    @Test
    void shouldUseDefaultQuantityWhenNotProvided(){}

    @Test
    void shouldRejectNegativeQuantity() throws Exception {

        mockMvc.perform(
                get("/market/prices")
                    .param("cities", "Bridgewatch")
                    .param("cities", "Martlock")
                    .param("itemIds", "T4_BAG")
                    .param("quantity", "-100")
       )
        .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnValidationErrorBody() throws Exception {

        mockMvc.perform(
                        get("/market/prices")
                                .param("cities", "Bridgewatch")
                                .param("itemIds", "T4_BAG")
                                .param("quantity", "-100")
                )
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error")
                        .value("Validation Error"))
                .andExpect(jsonPath("$.message")
                        .exists());
    }
}
