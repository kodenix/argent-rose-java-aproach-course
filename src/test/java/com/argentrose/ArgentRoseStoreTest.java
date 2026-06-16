package com.argentrose;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import java.util.List;


public class ArgentRoseStoreTest {

	@Test
	public void empty_inventory_remains_empty() {

		List<Product> inventory = List.of();
		ArgentRose argentRose = new ArgentRose(inventory);

		argentRose.update();

		ArgentRose expectedArgentRose = new ArgentRose(List.of());
		assertThat(argentRose).isEqualTo(expectedArgentRose);
	}

	@Test
	public void expired_product_does_not_increment_quality() {
		List<Product> inventory = List.of(new Product(0, 0));
		ArgentRose argentRose = new ArgentRose(inventory);

		argentRose.update();

		ArgentRose expectedArgentRose = new ArgentRose(List.of(new Product(-1, 0)));
		assertThat(argentRose).isEqualTo(expectedArgentRose);
	}
}