package planets.data.repository

import planets.data.service.PlanetsService
import planets.domain.domain.Planet
import planets.domain.repository.PlanetsRepository

class PlanetsRepositoryImpl(
    private val service: PlanetsService,
) : PlanetsRepository {

    override fun getPlanets(): Result<List<Planet>> {

        // SELECT either option to see behaviour in two modes

        val planets = service.getPlanets()
        // planets = emptyList<Planet>()

        return planets.takeIf { it.isNotEmpty() }
            ?.let { Result.success(it) }
            ?: Result.failure(
                NoSuchElementException("List of planets is empty"))
    }

    override fun getPlanetById(planetId: Int): Planet? {
        return service.getPlanetById(planetId)
    }

}