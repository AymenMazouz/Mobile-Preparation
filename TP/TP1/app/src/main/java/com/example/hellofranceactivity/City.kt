package com.example.hellofranceactivity

import android.content.Context
import java.util.Locale
import kotlin.math.roundToInt

data class City(
    val name: String,
    val latitude: Float,
    val longitude: Float,
    val population: Int
) {
    companion object {
        /**
         * Charge une liste de villes depuis une ressource raw.
         * Format: "Nom;lat;lon;population" (séparateurs ; ou , ou \t tolérés)
         * @param minPopulation filtre (par défaut 25 000 habitants)
         */
        fun loadCities(
            context: Context,
            resource: Int,
            minPopulation: Int = 25_000
        ): List<City> {
            val sepRegex = "[;,\\t]".toRegex()

            return context.resources.openRawResource(resource)
                .bufferedReader(Charsets.UTF_8)
                .useLines { seq ->
                    seq.asSequence()
                        .map { it.trim() }
                        .filter { it.isNotEmpty() && !it.startsWith("#") }
                        .mapNotNull { line ->
                            val parts = line.split(sepRegex)
                            if (parts.size < 4) return@mapNotNull null
                            try {
                                val name = parts[0].trim()
                                val lat = parts[1].trim().replace(',', '.')
                                    .toDouble().toFloat()
                                val lon = parts[2].trim().replace(',', '.')
                                    .toDouble().toFloat()
                                val pop = parts[3].trim()
                                    .replace(" ", "")
                                    .toDouble().roundToInt()
                                City(name, lat, lon, pop)
                            } catch (_: Exception) {
                                null
                            }
                        }
                        .filter { it.population >= minPopulation }
                        .toList()
                }
        }
    }
}
