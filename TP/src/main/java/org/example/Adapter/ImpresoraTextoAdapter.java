package org.example.Adapter;

/**
 * Adapter que permite usar ImpresoraTexto con la interfaz Impresora
 * Implementa el patrón Adapter para hacer compatible la clase incompatible
 */
class ImpresoraAdapter implements Impresora {
    private ImpresoraPDF impresoraPDF = new ImpresoraPDF();
    private ImpresoraTexto impresoraTexto = new ImpresoraTexto();

    @Override
    public void imprimir(String tipo, String contenido) {
        if (tipo.equalsIgnoreCase("pdf")) {
            impresoraPDF.imprimirPDF(contenido);
        } else if (tipo.equalsIgnoreCase("texto")) {
            impresoraTexto.imprimirTextoPlano(contenido);
        } else {
            System.out.println("Formato no soportado: " + tipo);
        }
    }
}
