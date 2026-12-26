package com.zetpot.json;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonTest {
    public static void main(String[] args) throws Exception{
        ObjectMapper mapper = new ObjectMapper();

        String json = """
        {
            "id": 1,
            "name": "Laptop",
            "price": 200.0
        }
        """;

        Product product = mapper.readValue(json, Product.class);
        System.out.println(product.getName());
    }
}
