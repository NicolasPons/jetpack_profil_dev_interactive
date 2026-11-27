package com.example.devoir_jetpack.ui.profile

import android.content.res.Configuration
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.devoir_jetpack.ui.theme.DevoirjetpackTheme

// Les previews utilisent directement l'écran stateless ProfileScreen, sans ViewModel :
// il suffit de lui donner un ProfileUiState et des callbacks vides.
// La hauteur est augmentée pour voir toute la LazyColumn dans la preview.

// Preview 1 : recherche vide, tous les projets affichés, aucun favori.
@Preview(name = "Tous les projets – clair", showBackground = true, heightDp = 1700)
@Composable
fun ProfileScreenAllProjectsPreview() {
    DevoirjetpackTheme {
        ProfileScreen(
            uiState = ProfileUiState(profile = sampleJuniorProfile()),
            onSearchQueryChange = { },
            onToggleFavoriteFilter = { },
            onFavoriteClick = { },
            onContactClick = { }
        )
    }
}

// Preview 2 : recherche active, filtre favoris activé, plusieurs favoris.
@Preview(
    name = "Recherche + favoris – sombre",
    showBackground = true,
    heightDp = 1300,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun ProfileScreenFavoritesSearchPreview() {
    val profile = sampleJuniorProfile()
    val searchQuery = "kotlin"
    val favoriteProjectIds = setOf(1, 3, 4)
    DevoirjetpackTheme {
        ProfileScreen(
            uiState = ProfileUiState(
                profile = profile,
                searchQuery = searchQuery,
                showOnlyFavorites = true,
                favoriteProjectIds = favoriteProjectIds,
                visibleProjects = filterProjects(
                    projects = profile.projects,
                    searchQuery = searchQuery,
                    showOnlyFavorites = true,
                    favoriteProjectIds = favoriteProjectIds
                )
            ),
            onSearchQueryChange = { },
            onToggleFavoriteFilter = { },
            onFavoriteClick = { },
            onContactClick = { }
        )
    }
}

// Composants isolés : utiles pour vérifier un élément seul.

@Preview(name = "ProjectCard favori", showBackground = true)
@Composable
fun ProjectCardFavoritePreview() {
    DevoirjetpackTheme {
        ProjectCard(
            title = "Product Explorer",
            description = "Catalogue de produits avec écran de détail.",
            technologies = listOf("Kotlin", "Compose", "Material 3"),
            year = 2026,
            isFavorite = true,
            onFavoriteClick = { },
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(name = "ContactCard ouverte", showBackground = true)
@Composable
fun ContactCardExpandedPreview() {
    DevoirjetpackTheme {
        ContactCard(
            email = "camille.durand@example.com",
            location = "Lyon, France",
            availability = "Disponible pour un stage",
            onContactClick = { },
            initiallyExpanded = true,
            modifier = Modifier.padding(16.dp)
        )
    }
}
