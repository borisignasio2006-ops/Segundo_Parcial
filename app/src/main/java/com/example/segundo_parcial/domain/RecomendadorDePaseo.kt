package com.example.segundo_parcial.domain

import com.example.segundo_parcial.domain.model.Clima
import com.example.segundo_parcial.domain.model.RazaPerro
import com.example.segundo_parcial.domain.model.ResumenPaseo
import kotlin.math.abs

/**
 * Clase de dominio encargada de calcular sugerencias de paseo según las condiciones climáticas.
 *
 * Cumple con los principios SOLID:
 * - S (Single Responsibility): Su única responsabilidad es aplicar las reglas de negocio para recomendación de paseo.
 * - O (Open/Closed): Permite modificar o extender las reglas de recomendación sin alterar los repositorios ni la UI.
 */
class RecomendadorDePaseo {

    /**
     * Evalúa las condiciones del clima y selecciona una raza de perro sugerida para generar un [ResumenPaseo].
     *
     * @param clima Datos climáticos actuales (temperatura, humedad y viento).
     * @param razas Listado de razas de perro disponibles.
     * @return [ResumenPaseo] con la recomendación textual y la raza elegida.
     */
    fun evaluarPaseo(clima: Clima, razas: List<RazaPerro>): ResumenPaseo {
        val baseRecomendacion = when {
            clima.temperatura < 8.0 -> "Hace frío, abrígate y pasea poco tiempo"
            clima.temperatura <= 22.0 -> "Buen clima para pasear"
            else -> "Hace calor, pasea temprano y lleva agua"
        }

        val advertenciaViento = if (clima.velocidadViento > 25.0) {
            " (Advertencia: viento fuerte de ${clima.velocidadViento} km/h)"
        } else {
            ""
        }

        val recomendacionFinal = baseRecomendacion + advertenciaViento

        val razaSugerida = if (razas.isNotEmpty()) {
            val indiceEstable = abs(clima.temperatura.toInt()) % razas.size
            razas[indiceEstable].raza
        } else {
            "Perro mestizo"
        }

        return ResumenPaseo(
            clima = clima,
            recomendacion = recomendacionFinal,
            razaSugerida = razaSugerida
        )
    }
}
