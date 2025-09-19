package org.example.Decorador;

/**
 * Decorador que agrega funcionalidad HD al plan
 * Añade $500 al costo base
 */
public class PlanHD extends PlanDecorator {
    
    public PlanHD(PlanStreaming plan) {
        super(plan);
    }
    
    @Override
    public String getDescripcion() {
        return plan.getDescripcion() + " + HD";
    }
    
    @Override
    public double getCosto() {
        return plan.getCosto() + 500.0;
    }
}
