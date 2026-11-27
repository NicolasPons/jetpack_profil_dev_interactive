package com.example.devoir_jetpack.ui.profile

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Gère l'état principal de l'écran et les actions de l'utilisateur.
// Aucune dépendance vers Compose : il ne manipule que des données.
class ProfileViewModel : ViewModel() {

    // État modifiable : privé, seul le ViewModel peut le changer.
    private val _uiState = MutableStateFlow(ProfileUiState(profile = sampleJuniorProfile()))

    // Version publique en lecture seule, observée par l'interface.
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _uiState.update { state -> state.copy(searchQuery = query).withVisibleProjects() }
    }

    fun onToggleFavoriteFilter() {
        _uiState.update { state ->
            state.copy(showOnlyFavorites = !state.showOnlyFavorites).withVisibleProjects()
        }
    }

    fun onFavoriteClick(projectId: Int) {
        _uiState.update { state ->
            val favorites = if (projectId in state.favoriteProjectIds) {
                state.favoriteProjectIds - projectId
            } else {
                state.favoriteProjectIds + projectId
            }
            state.copy(favoriteProjectIds = favorites).withVisibleProjects()
        }
    }

    // La liste affichée est recalculée après chaque changement de recherche, de filtre ou de favori.
    private fun ProfileUiState.withVisibleProjects(): ProfileUiState = copy(
        visibleProjects = filterProjects(
            projects = profile.projects,
            searchQuery = searchQuery,
            showOnlyFavorites = showOnlyFavorites,
            favoriteProjectIds = favoriteProjectIds
        )
    )
}
