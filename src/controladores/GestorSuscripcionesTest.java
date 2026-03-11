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
class GestorSuscripcionesTest {
	
	GestorSuscripciones gs = new GestorSuscripciones();

	/**
	 * @throws java.lang.Exception
	 */
	@BeforeEach
	void setUp() throws Exception {
	}

	@Test
	void calcularCosto() {
		double costoTotalBasico = gs.calcularCosto("basico", 2, false);
		assertEquals(20, costoTotalBasico);
		
		double costoTotalPremium = gs.calcularCosto("premium", 2, false);
		assertEquals(30, costoTotalPremium);
		
		double costoTotal12OMasMeses = gs.calcularCosto("basico", 12, false);
		assertEquals(108, costoTotal12OMasMeses);
		
		double costoTotalConPromo = gs.calcularCosto("basico", 3, true);
		assertEquals(10, costoTotalConPromo);
		
		double costoTotalNegativo = gs.calcularCosto("basico", -1, false);
		assertEquals(0, costoTotalNegativo);
		
	}
	
	
	@Test
	void puedeVerEstreno() {
		
		boolean premium = gs.puedeVerEstreno("premium", 20);
		assertTrue(premium);
		
		boolean basicoMenos30Dias = gs.puedeVerEstreno("basico", 20);
		assertFalse(basicoMenos30Dias);
		
		boolean basicoMas30Dias = gs.puedeVerEstreno("basico", 30);
		assertTrue(basicoMas30Dias);
		
		boolean diasNegativos = gs.puedeVerEstreno("basico", -30);
		assertFalse(diasNegativos);
		
	}
	
	@Test
	void cambiarPlan() {
		boolean pasarUpgrade = gs.cambiarPlan("basico" , "premium", 0);
		assertTrue(pasarUpgrade);
		
		boolean pasarDowngrade = gs.cambiarPlan("premium" , "basico", 0);
		assertFalse(pasarDowngrade);
		
		boolean pasarPremiumAPremuium = gs.cambiarPlan("premium" , "premium", 0);
		assertFalse(pasarPremiumAPremuium);
		
		boolean pasarBasicoABasico = gs.cambiarPlan("basico" , "basico", 0);
		assertFalse(pasarBasicoABasico);
		
		
		boolean conDeudas = gs.cambiarPlan("basico" , "premium", 10);
		assertFalse(conDeudas);
		
		
		boolean nulo = gs.cambiarPlan(null , null, 0);
		assertFalse(nulo);
		
		
	}

}
