package com.example.devoir_jetpack.ui.profile

// État principal de l'écran : tout ce que ProfileScreen doit afficher.
data class ProfileUiState(
    val profile: DeveloperProfileUi,
    val searchQuery: String = "",
    val showOnlyFavorites: Boolean = false,
    val favoriteProjectIds: Set<Int> = emptySet(),
    val visibleProjects: List<ProjectUi> = profile.projects
)

// Calcule la liste affichée à partir de la recherche et du filtre favoris.
// La recherche porte sur le titre, la description, les technologies et l'année.
fun filterProjects(
    projects: List<ProjectUi>,
    searchQuery: String,
    showOnlyFavorites: Boolean,
    favoriteProjectIds: Set<Int>
): List<ProjectUi> {
    val query = searchQuery.trim()
    return projects.filter { project ->
        val matchesFavorite = !showOnlyFavorites || project.id in favoriteProjectIds
        val matchesQuery = query.isEmpty() ||
            project.title.contains(query, ignoreCase = true) ||
            project.description.contains(query, ignoreCase = true) ||
            project.technologies.any { it.contains(query, ignoreCase = true) } ||
            project.year.toString().contains(query)
        matchesFavorite && matchesQuery
    }
}
