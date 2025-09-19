package org.example.Decorador;

/**
 * Plan básico de streaming
 * Implementación concreta del plan base
 */
public class PlanBasico implements PlanStreaming {
    
    @Override
    public String getDescripcion() {
        return "Plan Básico";
    }
    
    @Override
    public double getCosto() {
        return 1000.0;
    }
}
