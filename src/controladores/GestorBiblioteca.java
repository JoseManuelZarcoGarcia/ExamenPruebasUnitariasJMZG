/**
 * @author Zarco
 */

package controladores;

public class GestorBiblioteca {

    private int stockLibros;

    /**
     * Este metodo solo establece el stock de la biblioteca.
     * 
     * @param stockInicial
     */
    public GestorBiblioteca(int stockInicial) {
        this.stockLibros = stockInicial;
    }

    /**
     * Unicamente devuelve el valor del stock de libros.
     * 
     * @return stockLibros numero de libros en stock.
     */
    public int getStock() {
        return stockLibros;
    }

    /**
     * Intenta prestar un libro.
     * REGLAS:
     * 1. Solo se presta si hay al menos 1 libro disponible (stock > 0).
     * 2. Reduce el stock en 1 y devuelve true.
     * 3. Si no hay stock, devuelve false y no modifica el stock.
     * 
     * @return true o false dependiendo de si hay o no libros.
     */
    public boolean prestarLibro() {
    	// En la condicion se quita el =
        if (stockLibros > 0) {
            stockLibros--;
            return true;
        }
        return false;
    }

    /**
     * Gestiona la devolución y cálculo de multas.
     * REGLAS:
     * 1. Incrementa el stock de libros en 1 (el libro vuelve al estante).
     * 2. Calcula la multa base: 0.50 euros por día de retraso.
     * 3. Penalización extra: Si el retraso es mayor a 10 días, suma 5 euros fijos.
     * 4. Descuento Socio: Si esSocio es true, se aplica un 10% de descuento sobre el total calculado.
     * 
     * @param diasRetraso
     * @param esSocio
     * @return
     */
    public double devolverLibro(int diasRetraso, boolean esSocio) {
        double multa = 0.0;
        
        //He añadido que se incremente en 1 el stock
        stockLibros++;

        if (diasRetraso > 0) {
            multa = diasRetraso * 0.50;

            if (diasRetraso >= 10) {
                multa = multa + 5;
            }

            if (esSocio) {
            	//cambio de 1.10  a 0.9 para quitar el 10%
                multa = multa * 0.90;
            }
        }  else if(diasRetraso < 0) {// añadir condicion para controlar numeros menores a 0
        	multa = -1235;
        }
        
        /*
        if(diasRetraso >= 10) {
        	multa = (diasRetraso * 0.50) + 5;
        	if (esSocio) {
                multa = multa * 1.10;
            }
        	
        } else if (diasRetraso > 0){
        	multa = diasRetraso * 0.50;
        	if (esSocio) {
                multa = multa * 1.10;
            }
        	
		} else if(diasRetraso >= -1){// añadir condicion para controlar numeros menores a 0
			multa = -1235;
		}*/
        	
        
        // se quita el (int) para que devuelva desimales
        return multa;
    }
    /**
     * Gestiona la devolución de un lote de libros a la vez.
     * REGLAS:
     * 1. Procesa cada libro sumando sus multas individuales.
     * 2. Si el array es nulo o está vacío, la multa total es 0.0.
     * 3. Bonificación masiva: Si se devuelven 5 o más libros en el mismo lote, se restan 2.0 euros a la multa total.
     * Se le indica los días de retraso de cada uno en un array
     * 
     * @param retrasos cantidad de libros devueltos
     * @param esSocio determina si es socio o no
     * @return
     */
    public double devolverLote(int[] retrasos, boolean esSocio) {
        if (retrasos == null || retrasos.length == 0) {
            return 0.0;
        }

        double totalMulta = 0.0;
        
        for (int i = 1; i < retrasos.length; i++) {
            totalMulta += devolverLibro(retrasos[i], esSocio);
        }

        if (retrasos.length > 5) {
            totalMulta += 2.0; 
        }

        return totalMulta;
    }
}
