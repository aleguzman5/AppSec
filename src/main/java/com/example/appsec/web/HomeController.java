package com.example.appsec.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * Serves the EverythingMart landing page.
 */
@Controller
public class HomeController {
    /**
     * Renders the landing page with optional search filtering.
     *
     * @param query optional search query
     * @param model model used by the view
     * @return Thymeleaf view name for the home page
     */
    @GetMapping("/")
    public String homePage(@RequestParam(value = "q", required = false) String query, Model model) {
        List<Product> products = products();
        String normalizedQuery = normalize(query);
        List<Product> filtered = filterProducts(products, normalizedQuery);

        model.addAttribute("products", filtered);
        model.addAttribute("query", normalizedQuery);
        model.addAttribute("resultCount", filtered.size());
        model.addAttribute("totalCount", products.size());
        if (isPotentialDomXss(query)) {
            model.addAttribute("vulnerabilityName", "Perform a DOM XSS attack");
        }
        if (isExactDemoPayload(query)) {
            model.addAttribute("simulateXssAlert", true);
        }

        return "home";
    }

    /**
     * Provides the current set of products shown on the landing page.
     *
     * @return list of products
     */
    private List<Product> products() {
        return List.of(
                new Product("EverBright All-Purpose Cleaner", "Cleaning",
                        "Citrus fresh, streak-free shine for counters, glass, and tile.",
                        "$6.99", "24 oz", "/images/cleaner.svg"),
                new Product("Harbor Roast Coffee Beans", "Grocery",
                        "Medium roast with cocoa notes and a smooth finish.",
                        "$11.49", "12 oz", "/images/coffee.svg"),
                new Product("Skyline Wireless Headphones", "Electronics",
                        "Soft earcups, 24-hour battery, and a balanced soundstage.",
                        "$59.00", "Bluetooth", "/images/headphones.svg"),
                new Product("Fieldstone Hardcover Notebook", "Office",
                        "Dotted pages, durable binding, and lay-flat design.",
                        "$8.25", "160 pages", "/images/notebook.svg"),
                new Product("Aurora Botanics Shampoo", "Personal Care",
                        "Sulfate-free cleanse with rosemary and mint.",
                        "$9.75", "14 oz", "/images/shampoo.svg"),
                new Product("Stoneware Mug Set", "Home",
                        "Microwave-safe mugs with a warm matte glaze.",
                        "$18.00", "Set of 4", "/images/mug.svg"),
                new Product("Sunleaf Indoor Plant", "Garden",
                        "Easy-care pothos with a modern ceramic pot.",
                        "$14.50", "6 inch", "/images/plant.svg"),
                new Product("Trailview Everyday Sneakers", "Apparel",
                        "Lightweight knit with cushioned support.",
                        "$42.00", "Sizes 6-12", "/images/sneakers.svg"),
                new Product("Harvest Trail Mix", "Grocery",
                        "Almonds, cranberries, and dark chocolate chips.",
                        "$4.65", "10 oz", "/images/snack.svg")
        );
    }

    /**
     * Filters products by a case-insensitive query across name, category, and description.
     *
     * @param products list of products
     * @param query normalized query (lowercase, trimmed)
     * @return filtered list of products
     */
    private List<Product> filterProducts(List<Product> products, String query) {
        if (query.isBlank()) {
            return products;
        }

        return products.stream()
                .filter(product -> product.matches(query))
                .collect(Collectors.toList());
    }

    /**
     * Normalizes a query string for matching.
     *
     * @param query raw query input
     * @return trimmed lowercase query, or empty string if null
     */
    private String normalize(String query) {
        if (query == null) {
            return "";
        }
        return query.trim().toLowerCase(Locale.US);
    }

    /**
     * Detects common DOM XSS payload patterns without executing them.
     *
     * @param query raw query input
     * @return true when the query looks like an XSS payload
     */
    private boolean isPotentialDomXss(String query) {
        if (query == null) {
            return false;
        }
        String lower = query.toLowerCase(Locale.US);
        return lower.contains("<script")
                || lower.contains("<iframe")
                || lower.contains("javascript:")
                || lower.contains("onerror=")
                || lower.contains("onload=");
    }

    /**
     * Checks for the exact demo payload to trigger a simulated alert.
     *
     * @param query raw query input
     * @return true when the input matches the demo payload
     */
    private boolean isExactDemoPayload(String query) {
        if (query == null) {
            return false;
        }
        return "<iframe src=\"javascript:alert(`xss`)\">".equals(query.trim());
    }

    /**
     * Represents a product card shown on the landing page.
     *
     * @param name product name
     * @param category product category
     * @param description short description
     * @param price display price
     * @param size display size or variant
     * @param image image path served from static assets
     */
    private record Product(String name, String category, String description, String price, String size, String image) {
        /**
         * Checks whether the product matches the query.
         *
         * @param query normalized query
         * @return true when any searchable field contains the query
         */
        private boolean matches(String query) {
            return name.toLowerCase(Locale.US).contains(query)
                    || category.toLowerCase(Locale.US).contains(query)
                    || description.toLowerCase(Locale.US).contains(query);
        }
    }
}
