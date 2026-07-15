package com.springFacturas.facturacion_prod;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FacturacionProdApplication {

	public static void main(String[] args) {
		Producto p = new Producto();
		p.setNombre("Piña");

		SpringApplication.run(FacturacionProdApplication.class, args);
	}

}
