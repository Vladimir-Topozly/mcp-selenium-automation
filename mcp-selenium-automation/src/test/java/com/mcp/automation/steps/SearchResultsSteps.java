package com.mcp.automation.steps;

import com.mcp.automation.config.ConfigurationManager;
import com.mcp.automation.pages.SearchResultsPage;
import com.google.inject.Inject;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;


import java.util.logging.Logger;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for Google search results page.
 */
public class SearchResultsSteps {
    private static final Logger log = (Logger)
            LogManager.getLogger(SearchResultsSteps.class);
    private final SearchResultsPage searchResultsPage;
    private final ConfigurationManager configManager;

    /**
     * Constructor with dependencies injected by Guice.
     *
     * @param searchResultsPage SearchResultsPage instance
     * @param configManager     ConfigurationManager instance
     */
    @Inject
    public SearchResultsSteps(SearchResultsPage searchResultsPage,
                              ConfigurationManager configManager) {
        this.searchResultsPage = searchResultsPage;
        this.configManager = configManager;
    }

    /**
     * Verify redirection to the expected page.
     */
    @Then("I should be redirected to the {string} official page")
    public void iShouldBeRedirectedToTheFerrariSF90OfficialPage() {
        log.info("Verifying redirection to Ferrari SF90 page");

        // Verify that page is loaded
        assertThat(searchResultsPage.isLoaded())
                .as("Ferrari SF90 page should be loaded")
                .isTrue();

        // Verify URL contains expected pattern
        String expectedUrl = configManager.getTestURL();
        boolean isOnCorrectPage = searchResultsPage.isOnCorrectPage(expectedUrl);

        // If exact URL match fails, check for URL containing SF90
        if (!isOnCorrectPage) {
            log.info("Exact URL match failed, checking if URL contains 'sf90'");
            assertThat(searchResultsPage.urlContains("sf90"))
                    .as("URL should contain 'sf90'")
                    .isTrue();
        } else {
            log.info("URL matches expected URL: {}".concat(expectedUrl));
            assertThat(isOnCorrectPage)
                    .as("Should be on Ferrari SF90 page")
                    .isTrue();
        }

        // Additional assertions can be added here
        log.info("Successfully verified navigation to".concat(expectedUrl).concat("  page"));
    }
}
