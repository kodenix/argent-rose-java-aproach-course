package com.argentrose;

import java.util.Objects;

public class Product {
    private final int sellIn;
    private final int quality;

    public Product(int sellIn, int quality) {
        this.sellIn = sellIn;
        this.quality = quality;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return sellIn == product.sellIn && quality == product.quality;
    }

    @Override
    public int hashCode() {
        return Objects.hash(sellIn, quality);
    }

    @Override
    public String toString() {
        return "Product{" +
                "sellIn=" + sellIn +
                ", quality=" + quality +
                '}';
    }

    public Product update() {
        return new Product(this.sellIn-1, this.quality);
    }
}
