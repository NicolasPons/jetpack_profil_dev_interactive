package com.example.devoir_jetpack.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Écran stateless : il reçoit l'état en paramètre et remonte les actions par callbacks.
// Il ne sait pas où ni comment l'état est stocké.
@Composable
fun ProfileScreen(
    uiState: ProfileUiState,
    onSearchQueryChange: (String) -> Unit,
    onToggleFavoriteFilter: () -> Unit,
    onFavoriteClick: (Int) -> Unit,
    onContactClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val profile = uiState.profile

    // Surface racine : le fond de l'écran suit le thème clair ou sombre.
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        // LazyColumn : l'écran défile et ne compose que les éléments visibles.
        // Padding externe : contentPadding place les sections à 16 dp des bords.
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                ProfileHeader(
                    name = profile.name,
                    role = profile.role,
                    isAvailable = profile.isAvailable,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                SectionTitle(
                    title = "À propos",
                    icon = Icons.Filled.Person,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
            item {
                AboutCard(
                    description = profile.description,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                SectionTitle(
                    title = "Compétences",
                    icon = Icons.Filled.Build,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
            item {
                SkillRow(skills = profile.skills)
            }
            item {
                SectionTitle(
                    title = "Projets",
                    icon = Icons.Filled.Work,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
            item {
                ProjectSearchField(
                    query = uiState.searchQuery,
                    onQueryChange = onSearchQueryChange,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                ProjectListToolbar(
                    visibleCount = uiState.visibleProjects.size,
                    showOnlyFavorites = uiState.showOnlyFavorites,
                    onToggleFavoriteFilter = onToggleFavoriteFilter,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            if (uiState.visibleProjects.isEmpty()) {
                item {
                    EmptyProjectsMessage(
                        showOnlyFavorites = uiState.showOnlyFavorites,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            // La clé (id) permet à la liste de suivre chaque projet quand le filtre change.
            items(uiState.visibleProjects, key = { project -> project.id }) { project ->
                ProjectCard(
                    title = project.title,
                    description = project.description,
                    technologies = project.technologies,
                    year = project.year,
                    isFavorite = project.id in uiState.favoriteProjectIds,
                    onFavoriteClick = { onFavoriteClick(project.id) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                SectionTitle(
                    title = "Contact",
                    icon = Icons.Filled.Email,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
            item {
                ContactCard(
                    email = profile.email,
                    location = profile.location,
                    availability = profile.availability,
                    onContactClick = onContactClick,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
