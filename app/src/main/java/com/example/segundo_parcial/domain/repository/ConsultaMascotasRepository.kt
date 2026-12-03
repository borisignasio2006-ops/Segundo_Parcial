package com.example.segundo_parcial.domain.repository

import com.example.segundo_parcial.domain.model.DatoGato
import com.example.segundo_parcial.domain.model.RazaPerro
import com.example.segundo_parcial.util.Resultado

/**
 * Interfaz segregada (ISP) para la consulta remota de mascotas (API 2 Perros y API 3 Gatos).
 *
 * Cumple con los principios SOLID:
 * - I (Interface Segregation): Define únicamente operaciones de consulta de fuentes remotas de perros y gatos.
 * - D (Dependency Inversion): Desacopla a los ViewModels de consulta de la fuente de datos concreta.
 */
interface ConsultaMascotasRepository {
    /**
     * Obtiene el listado completo de razas de perros con sus subrazas desde la API remota.
     *
     * @return [Resultado] con la lista de [RazaPerro] u orden alfabético o un error.
     */
    suspend fun obtenerRazasDePerros(): Resultado<List<RazaPerro>>

    /**
     * Obtiene una lista de datos curiosos sobre gatos desde la API remota.
     *
     * @return [Resultado] con la lista de [DatoGato] o un error en caso de fallo.
     */
    suspend fun obtenerDatosDeGatos(): Resultado<List<DatoGato>>
}
