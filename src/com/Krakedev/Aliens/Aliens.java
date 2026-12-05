package com.Krakedev.Aliens;

public class Aliens {

		private int tamanio;
		private String color;
		private int numeroOjos;
		private int numeroBrazos;
		private int numeroPies;
		private double precioExtremidad;
		private double precioOjo;
		private double precioCuerpo;
		private double precioTotal;

		public Aliens(int tamanio, String color) {
			if (tamanio < 5) {
				this.tamanio = 5;
			} else if (tamanio > 30) {
				this.tamanio = 30;
			} else {
				this.tamanio = tamanio;
			}
			this.color = color;
			this.numeroOjos = 0;
			this.numeroBrazos = 0;
			this.numeroPies = 0;
			this.precioTotal = 0;

			this.precioCuerpo = this.tamanio * 0.20;
			this.precioExtremidad = this.tamanio * 0.10;
			this.precioOjo = this.tamanio * 0.05;
		}

		
		public boolean agregarBrazos(int cantidad) {
			if (cantidad <= 0) {
				return false;
			}
			if (numeroBrazos + numeroPies + cantidad > 10) {
				return false;
			}
			numeroBrazos = numeroBrazos + cantidad;
			calcularPrecioTotal();
			return true;
		}

		public boolean agregarPiernas(int cantidad) {
			if (cantidad <= 0) {
				return false;
			}
			if (numeroBrazos + numeroPies + cantidad > 10) {
				return false;
			}
			numeroPies = numeroPies + cantidad;
			calcularPrecioTotal();
			return true;
		}

	
		public int getMaximoOjos() {
			if (tamanio <= 10) {
				return 3;
			} else if (tamanio <= 20) {
				return 5;
			} else {
				return 7;
			}
		}

		public boolean agregarOjos(int cantidad) {
			if (cantidad <= 0) {
				return false;
			}
			if (numeroOjos + cantidad > getMaximoOjos()) {
				return false;
			}
			numeroOjos = numeroOjos + cantidad;
			calcularPrecioTotal();
			return true;
		}

		
		public void calcularPrecioTotal() {
			precioTotal = precioCuerpo
					+ (numeroBrazos + numeroPies) * precioExtremidad
					+ numeroOjos * precioOjo;
		}

		public int getTamanio() {
			return tamanio;
		}

		public String getColor() {
			return color;
		}

		public int getNumeroOjos() {
			return numeroOjos;
		}

		public int getNumeroBrazos() {
			return numeroBrazos;
		}

		public int getNumeroPies() {
			return numeroPies;
		}

		public double getPrecioExtremidad() {
			return precioExtremidad;
		}

		public double getPrecioOjo() {
			return precioOjo;
		}

		public double getPrecioCuerpo() {
			return precioCuerpo;
		}

		public double getPrecioTotal() {
			return precioTotal;
		}

		public void imprimir() {
			System.out.println("Tamanio: " + tamanio);
			System.out.println("Color: " + color);
			System.out.println("Ojos: " + numeroOjos);
			System.out.println("Brazos: " + numeroBrazos);
			System.out.println("Pies: " + numeroPies);
			System.out.println("Precio cuerpo: " + precioCuerpo);
			System.out.println("Precio extremidad: " + precioExtremidad);
			System.out.println("Precio ojo: " + precioOjo);
			System.out.println("Precio total: " + precioTotal);
		}
	}


