package com.aris.handson6.controller;

import com.aris.handson6.model.Product;
import com.aris.handson6.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/statistics")
public class StatisticsController {

    private final ProductService productService;

    public StatisticsController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public String statistics(Model model) {
        int totalProducts = productService.findAll().size();
        Map<String, Long> perCategory = productService.countByCategory();
        Optional<Product> mostExpensive = productService.getMostExpensive();
        Optional<Product> cheapest = productService.getCheapest();
        double averagePrice = productService.getAveragePrice();
        long lowStockCount = productService.countLowStock(20);

        model.addAttribute("title", "Statistik Produk");
        model.addAttribute("totalProducts", totalProducts);
        model.addAttribute("perCategory", perCategory);
        model.addAttribute("mostExpensive", mostExpensive.orElse(null));
        model.addAttribute("cheapest", cheapest.orElse(null));
        model.addAttribute("averagePrice", averagePrice);
        model.addAttribute("lowStockCount", lowStockCount);

        return "statistics";
    }
}
