package com.tenet.ob.core.insight.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
@RestController
@CrossOrigin
@RequestMapping("/v1.0")
public class FinancialInsightController {

	@GetMapping("/insights/{insightId}")
    public Page<InsightResponse> getInsights(
            @AuthenticationPrincipal Jwt jwt,
            @PageableDefault(size = 20) Pageable pageable) {

        UUID userId = getUserId(jwt);

        return insightService.getInsights(userId, pageable);
    }

    // 2. Get an individual insight
    @GetMapping("/insights/{insightId}")
    public InsightResponse getInsight(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID insightId) {

        UUID userId = getUserId(jwt);

        return insightService.getInsight(userId, insightId);
    }

    // 3. Get an overview of important financial insights
    @GetMapping("/insights/summary")
    public InsightSummaryResponse getSummary(
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = getUserId(jwt);

        return insightService.getSummary(userId);
    }

    // 4. Retrieve spending trends
    @GetMapping("/insights/trends/spending")
    public SpendingTrendResponse getSpendingTrends(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam(required = false) String period,
            @RequestParam(required = false) UUID accountId,
            @RequestParam(required = false) UUID categoryId) {

        UUID userId = getUserId(jwt);

        return insightService.getSpendingTrends(
                userId, period, accountId, categoryId);
    }

    // 5. Retrieve spending forecasts
    @GetMapping("/insights/forecasts/spending")
    public SpendingForecastResponse getSpendingForecast(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam(defaultValue = "3") int forecastMonths,
            @RequestParam(required = false) UUID accountId,
            @RequestParam(required = false) UUID categoryId) {

        UUID userId = getUserId(jwt);

        return insightService.getSpendingForecast(
                userId, forecastMonths, accountId, categoryId);
    }

    // 6. Analyze spending for a category
    @GetMapping("/insights/categories/{categoryId}")
    public CategoryInsightResponse getCategoryInsights(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID categoryId,
            @RequestParam(required = false) String period) {

        UUID userId = getUserId(jwt);

        return insightService.getCategoryInsights(
                userId, categoryId, period);
    }

    // 7. Submit feedback on an insight
    @PostMapping("/insights/{insightId}/feedback")
    public InsightFeedbackResponse submitFeedback(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID insightId,
            @Valid @RequestBody InsightFeedbackRequest request) {

        UUID userId = getUserId(jwt);

        return insightService.submitFeedback(
                userId, insightId, request);
    }

    private UUID getUserId(Jwt jwt) {
        return UUID.fromString(jwt.getSubject());
    }
}
