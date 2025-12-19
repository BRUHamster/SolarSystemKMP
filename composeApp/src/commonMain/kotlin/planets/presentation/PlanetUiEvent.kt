package planets.presentation

sealed class PlanetUiEvent {
    data object NavigateToErrorScreen : PlanetUiEvent()

}