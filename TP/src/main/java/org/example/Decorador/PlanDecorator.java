package org.example.Decorador;

/**
 * Clase base abstracta para los decoradores
 * Implementa el patrón Decorator para agregar funcionalidades dinámicamente
 */
public abstract class PlanDecorator implements PlanStreaming {
    
    protected PlanStreaming plan;
    
    public PlanDecorator(PlanStreaming plan) {
        this.plan = plan;
    }
    
    @Override
    public String getDescripcion() {
        return plan.getDescripcion();
    }
    
    @Override
    public double getCosto() {
        return plan.getCosto();
    }
}
