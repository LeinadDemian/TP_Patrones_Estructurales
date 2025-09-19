package org.example.Decorador;

/**
 * Decorador que agrega funcionalidad de descargas offline al plan
 * Añade $700 al costo base
 */
public class PlanDescargasOffline extends PlanDecorator {
    
    public PlanDescargasOffline(PlanStreaming plan) {
        super(plan);
    }
    
    @Override
    public String getDescripcion() {
        return plan.getDescripcion() + " + Descargas Offline";
    }
    
    @Override
    public double getCosto() {
        return plan.getCosto() + 700.0;
    }
}
