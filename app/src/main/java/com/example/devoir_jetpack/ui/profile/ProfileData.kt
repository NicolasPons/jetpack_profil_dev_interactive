package com.example.devoir_jetpack.ui.profile

// Données locales écrites directement dans le code : pas d'API, pas de stockage.

data class ProjectUi(
    val id: Int,
    val title: String,
    val description: String,
    val technologies: List<String>,
    val year: Int
)

data class DeveloperProfileUi(
    val name: String,
    val role: String,
    val description: String,
    val skills: List<String>,
    val projects: List<ProjectUi>,
    val email: String,
    val location: String,
    val availability: String,
    val isAvailable: Boolean
)

fun sampleJuniorProfile(): DeveloperProfileUi = DeveloperProfileUi(
    name = "Camille Durand",
    role = "Développeuse Android junior",
    description = "Étudiante en master informatique, je crée des applications mobiles " +
        "avec Kotlin et Jetpack Compose. Je cherche un stage pour progresser sur des projets concrets.",
    skills = listOf("Kotlin", "Jetpack Compose", "Material 3", "Git", "Android Studio", "Figma"),
    projects = listOf(
        ProjectUi(
            id = 1,
            title = "Product Explorer",
            description = "Catalogue de produits avec écran de détail, réalisé pendant les TP du cours.",
            technologies = listOf("Kotlin", "Compose", "Material 3"),
            year = 2026
        ),
        ProjectUi(
            id = 2,
            title = "Fiche profil développeur",
            description = "Première version de ce profil : composables réutilisables, modifiers et previews.",
            technologies = listOf("Kotlin", "Compose"),
            year = 2026
        ),
        ProjectUi(
            id = 3,
            title = "Site de l'association étudiante",
            description = "Site vitrine présentant les événements et les membres du bureau.",
            technologies = listOf("HTML", "CSS", "JavaScript"),
            year = 2025
        ),
        ProjectUi(
            id = 4,
            title = "Suivi d'entraînement",
            description = "Application mobile pour noter ses séances de sport et suivre sa progression.",
            technologies = listOf("Kotlin", "Android", "SQLite"),
            year = 2025
        ),
        ProjectUi(
            id = 5,
            title = "API de gestion de bibliothèque",
            description = "Service REST pour gérer les emprunts de livres d'une médiathèque.",
            technologies = listOf("Java", "Spring Boot", "PostgreSQL"),
            year = 2024
        )
    ),
    email = "camille.durand@example.com",
    location = "Lyon, France",
    availability = "Disponible pour un stage",
    isAvailable = true
)
