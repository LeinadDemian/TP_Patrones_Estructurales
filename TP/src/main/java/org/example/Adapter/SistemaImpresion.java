package org.example.Adapter;

//Es el sistema que usa el cliente, donde tenemos como atributo el adaptador 
public class SistemaImpresion implements Impresora {
    private ImpresoraAdapter adapter = new ImpresoraAdapter();

    @Override
    public void imprimir(String tipo, String contenido) {
        adapter.imprimir(tipo, contenido);
    }
}
