package com.Krakedev.Aliens.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.Krakedev.Aliens.Aliens;

public class TestExtremidadesJUnit {

	@Test
	public void testAgregarBrazosValido() {
		Aliens a = new Aliens(20, "azul");
		assertTrue(a.agregarBrazos(4));
		assertEquals(4, a.getNumeroBrazos());
	}

	@Test
	public void testAgregarBrazosExcedeLimite() {
		Aliens a = new Aliens(20, "azul");
		assertFalse(a.agregarBrazos(11));
		assertEquals(0, a.getNumeroBrazos());
	}

	@Test
	public void testCombinadoBrazosYPiernas() {
		Aliens a = new Aliens(20, "azul");
		assertTrue(a.agregarBrazos(6));
		assertTrue(a.agregarPiernas(4));
		assertEquals(10, a.getNumeroBrazos() + a.getNumeroPies());
		assertFalse(a.agregarPiernas(1));
	}

	@Test
	public void testOjosTamanioPequenio() {
		Aliens a = new Aliens(8, "verde");
		assertTrue(a.agregarOjos(3));
		assertFalse(a.agregarOjos(1));
		assertEquals(3, a.getNumeroOjos());
	}

	@Test
	public void testOjosTamanioMedio() {
		Aliens a = new Aliens(20, "verde");
		assertTrue(a.agregarOjos(5));
		assertFalse(a.agregarOjos(1));
	}

	@Test
	public void testOjosTamanioGrande() {
		Aliens a = new Aliens(30, "verde");
		assertTrue(a.agregarOjos(7));
		assertFalse(a.agregarOjos(1));
	}

	@Test
	public void testPrecioTotalSeActualiza() {
		Aliens a = new Aliens(20, "azul");
		a.agregarBrazos(2);
		a.agregarPiernas(2);
		a.agregarOjos(2);
		// 4.0 cuerpo + 4 extremidades x 2.0 + 2 ojos x 1.0 = 14.0
		assertEquals(14.0, a.getPrecioTotal(), 0.0001);
	}
}
