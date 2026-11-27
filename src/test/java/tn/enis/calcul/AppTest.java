package tn.enis.calcul;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AppTest {

	/**
	 * Rigorous Test :-)
	 */
	@Test
	public void testAddition() {
		App app = new App();
		assertEquals(8, app.addition(3, 5));
	}

	@Test
	public void testMultiplication() {
		App app = new App();
		assertEquals(8, app.multiplication(4, 2));
	}
}
