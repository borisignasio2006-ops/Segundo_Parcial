package com.example.segundo_parcial.domain.repository

import com.example.segundo_parcial.domain.model.ResumenPaseo
import com.example.segundo_parcial.util.Resultado

/**
 * Interfaz que define el contrato del Repositorio 1 (Clima y Paseo).
 *
 * Cumple con los principios SOLID:
 * - I (Interface Segregation): Interfaz específica e independiente dedicada al resumen de clima y sugerencia de paseo.
 * - D (Dependency Inversion): La capa de presentación depende de esta abstracción y no de implementaciones concretas de red.
 */
interface ClimaPaseoRepository {
    /**
     * Obtiene el resumen meteorológico de La Paz combinado con la sugerencia de paseo y raza recomendada.
     *
     * @return [Resultado] que contiene un [ResumenPaseo] en caso exitoso o un mensaje de error.
     */
    suspend fun obtenerResumenPaseo(): Resultado<ResumenPaseo>
}
