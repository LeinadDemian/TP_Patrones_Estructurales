package org.example.Decorador;

/**
 * Decorador que agrega funcionalidad UltraHD al plan
 * Añade $1000 al costo base
 */
public class PlanUltraHD extends PlanDecorator {
    
    public PlanUltraHD(PlanStreaming plan) {
        super(plan);
    }
    
    @Override
    public String getDescripcion() {
        return plan.getDescripcion() + " + UltraHD";
    }
    
    @Override
    public double getCosto() {
        return plan.getCosto() + 1000.0;
    }
}
