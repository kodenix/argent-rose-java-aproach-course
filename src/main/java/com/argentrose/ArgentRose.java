package com.argentrose;

import java.util.List;
import java.util.Objects;

public class ArgentRose {

    private List<Product> inventory;

    public ArgentRose(List<Product> inventory) {
        this.inventory = inventory;
    }

    public void update() {
        if (!this.inventory.isEmpty()) {
            Product firstProduct = this.inventory.get(0);
            this.inventory = List.of(firstProduct.update());
        }

    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ArgentRose that = (ArgentRose) o;
        return Objects.equals(inventory, that.inventory);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(inventory);
    }

    @Override
    public String toString() {
        return "ArgentRose{" +
                "inventory=" + inventory +
                '}';
    }
}
