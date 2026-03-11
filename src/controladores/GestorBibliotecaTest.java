/**
 * @author Zarco
 */
package controladores;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * 
 */
class GestorBibliotecaTest {
	
	

	GestorBiblioteca gb;
	
	@BeforeEach
	void valorInicial() {
		gb  = new GestorBiblioteca(10);
	}
	
	
	@Test
	void getStock() {
		int stock = 10;
		assertEquals(10, stock);
	}

	@Test
	void  prestarLibroTest() {
		boolean hayONoLibros = gb.prestarLibro();
		assertTrue(hayONoLibros);
	}
	
	@Test
	void  noPrestarLibroTest() {
		gb  = new GestorBiblioteca(0);
		boolean hayONoLibros = gb.prestarLibro();
		assertFalse(hayONoLibros);
	}
	
	@Test
	void devolverLibro() {
		double multaNoSocio = gb.devolverLibro(2, false);
		assertEquals(1, multaNoSocio);
		
		double multaSiSocio = gb.devolverLibro(5, true);
		assertEquals(2.25, multaSiSocio);
		
		double multaDiaNegativo = gb.devolverLibro(-1, false);
		assertEquals(-1235, multaSiSocio);
		
		double multaMas5Dias = gb.devolverLibro(20, false);
		assertEquals(15, multaMas5Dias);
		
	}
	//double[] listaLibros = new ();
	@Test
	void devolverLote() {
		double multaNull = gb.devolverLote(null, false);
		assertEquals(0.0, multaNull);
		
		//double multa0 = gb.devolverLote(listaLibros[0], false);
		//assertEquals(0.0, multa0);
		
		
		
	}

}
