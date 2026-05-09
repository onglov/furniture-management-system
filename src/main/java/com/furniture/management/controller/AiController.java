package com.furniture.management.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    @PostMapping("/generate-description")
    public String generateDescription(@RequestBody Map<String, Object> product) {
        String name = value(product, "productName", "这款家具");
        String category = value(product, "categoryName", "家具");
        String material = value(product, "material", "");
        String color = value(product, "color", "");
        String size = value(product, "size", "");
        String price = value(product, "price", "");

        StringBuilder description = new StringBuilder();
        description.append(name).append("是一款适合家用和商用场景的").append(category).append("。");

        if (!material.isBlank() || !color.isBlank() || !size.isBlank()) {
            description.append("产品");
            if (!material.isBlank()) {
                description.append("采用").append(material).append("材质");
            }
            if (!color.isBlank()) {
                description.append(material.isBlank() ? "配色为" : "，配色为").append(color);
            }
            if (!size.isBlank()) {
                description.append("，尺寸为").append(size);
            }
            description.append("。");
        }

        if (!price.isBlank()) {
            description.append("参考售价为").append(normalizePrice(price)).append("元，");
        }

        description.append("整体兼顾实用性、耐用性和空间搭配效果，适合门店展示、库存管理和销售介绍使用。");
        return description.toString();
    }

    @PostMapping("/chat")
    public String chat(@RequestBody String message) {
        return "已收到：" + message;
    }

    private String value(Map<String, Object> source, String key, String defaultValue) {
        Object value = source.get(key);
        if (value == null) {
            return defaultValue;
        }
        String text = String.valueOf(value).trim();
        return text.isEmpty() ? defaultValue : text;
    }

    private String normalizePrice(String price) {
        try {
            return new BigDecimal(price).stripTrailingZeros().toPlainString();
        } catch (NumberFormatException ignored) {
            return price;
        }
    }
}
