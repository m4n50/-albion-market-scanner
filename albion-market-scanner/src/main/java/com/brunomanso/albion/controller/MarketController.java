package com.brunomanso.albion.controller;

import com.brunomanso.albion.dto.OpportunityDTO;
import com.brunomanso.albion.model.City;
import com.brunomanso.albion.service.MarketService;

import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
    name = "Albion Online Scanner",
    description = "Search trade opportunities between Albion cities"
)
@RestController
@RequestMapping("/market")
@Validated
public class MarketController {

    public final MarketService marketService;

    public MarketController(MarketService marketService){
        this.marketService = marketService;
    }

    @GetMapping("/prices")
    @Operation(
            summary = "Find profitable trade opportunities",
            description = """
                Compares prices between Albion Online cities
                and calculates profitable trading routes.
                """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Trading opportunities found"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request parameters"
            )
    })
    public List<OpportunityDTO> getBestOpportunities(
            @Parameter(
                    description = """
                    Cities to compare.
                    You may provide multiple values.
                    """
            )
            @RequestParam
            List<City> cities,

            @Parameter(
                    description = """
                    Albion item IDs.
            
                    Examples:
            
                    T4_BAG,
                    T4_CAPE,
                    T5_PLANKS,
                    T6_PLANKS,
                    T4_HIDE,
                    T5_HIDE,
                    """
            )
            @RequestParam
            List<String> itemIds,

            @Parameter(
                    description = "Minimum ROI percentage",
                    example = "10"
            )
            @RequestParam(defaultValue = "0")
            @Min(0)
            double minProfit,

            @Parameter(
                    description = "Maximum silver investment",
                    example = "300000"
            )
            @RequestParam(defaultValue = "300000")
            @Min(1)
            int maxInvestment,

            @Parameter(
                    description = "Number of results",
                    example = "5"
            )
            @RequestParam(defaultValue = "5")
            @Min(1)
            int limit,

            @Parameter(
                    description = "Quantity of item to simulate",
                    example = "100"
            )
            @RequestParam(defaultValue = "100")
            @Min(1)
            int quantity
    ){
        return marketService.getBestOpportunities(
                cities,
                itemIds,
                minProfit,
                maxInvestment,
                limit,
                quantity
        );
    }
}
