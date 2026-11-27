# Profil développeur interactif

Troisième version de l'application « Profil développeur », réalisée pour le devoir *Rendre l'application Profil développeur interactive* (Bloc 3 – gestion de l'état).
La version précédente reste disponible dans son propre dépôt : [jetpack_profil_developpeur](https://github.com/NicolasPons/jetpack_profil_developpeur).

## Description

L'application affiche le profil d'une développeuse Android junior sous forme de petit portfolio interactif. L'utilisateur peut maintenant :

- **rechercher un projet** par son titre, sa description, une technologie ou son année ; la liste se met à jour à chaque caractère tapé ;
- **ajouter ou retirer un projet des favoris** avec l'étoile de chaque carte ;
- **afficher uniquement les projets favoris** avec le filtre « Favoris uniquement » ;
- voir **le nombre de projets affichés** (« 5 projets affichés », « 1 projet affiché »…), qui suit la recherche et le filtre ;
- **afficher ou masquer les informations de contact**.

Les données restent locales, écrites dans `ProfileData.kt`. Chaque projet a un identifiant (`id`).

## États gérés par l'application

| État | Où | Type |
|---|---|---|
| Texte de recherche | `ProfileUiState.searchQuery` | `String` |
| Filtre « favoris uniquement » | `ProfileUiState.showOnlyFavorites` | `Boolean` |
| Projets favoris | `ProfileUiState.favoriteProjectIds` | `Set<Int>` |
| Liste affichée | `ProfileUiState.visibleProjects` | `List<ProjectUi>` |
| Données du profil | `ProfileUiState.profile` | `DeveloperProfileUi` |
| Informations de contact affichées ou non | `ContactCard` (état local) | `Boolean` |

Le nombre de projets affichés n'est pas un état séparé : il est déduit de `visibleProjects.size`, ce qui évite d'avoir deux valeurs à garder synchronisées.

## État local

> Quel état avez-vous conservé directement dans un composable et pourquoi ?

J'ai gardé dans `ContactCard` l'état `showDetails`, qui indique si les informations de contact sont affichées ou masquées. Il est créé avec `rememberSaveable { mutableStateOf(false) }`.

Cet état ne concerne que l'apparence de cette carte : aucun autre élément de l'écran n'en a besoin, et il ne fait pas partie des données de l'application. Le mettre dans le ViewModel n'apporterait rien. J'ai choisi `rememberSaveable` plutôt que `remember` pour que la carte reste ouverte après une rotation de l'écran.

## State Hoisting

> Pourquoi votre composable d'écran principal peut-il être considéré comme stateless ?

`ProfileScreen` ne crée et ne stocke aucun état principal. Il reçoit tout en paramètres : l'état (`uiState: ProfileUiState`) et les actions sous forme de callbacks (`onSearchQueryChange`, `onToggleFavoriteFilter`, `onFavoriteClick`, `onContactClick`).

Quand l'utilisateur tape une recherche ou clique sur une étoile, l'écran ne modifie rien lui-même : il appelle le callback, et c'est l'appelant qui décide quoi faire. L'état est donc « remonté » (hoisted) vers le container et le ViewModel. C'est aussi ce qui permet aux previews d'afficher l'écran avec n'importe quel état, sans ViewModel.

Les composants de la liste suivent le même principe : `ProjectSearchField`, `ProjectListToolbar` et `ProjectCard` reçoivent leurs valeurs et remontent leurs événements.

## ViewModel

> Quel est le rôle de votre ViewModel dans cette application ?

`ProfileViewModel` détient l'état principal de l'écran et le fait évoluer :

- il garde l'état dans un `MutableStateFlow<ProfileUiState>` **privé** ;
- il expose les actions de l'utilisateur : `onSearchQueryChange`, `onToggleFavoriteFilter` et `onFavoriteClick` ;
- après chaque action, il recalcule la liste des projets affichés avec `filterProjects` (recherche + filtre favoris).

Il ne dépend d'aucun composant Compose : il ne manipule que des données. Comme il survit aux changements de configuration, la recherche et les favoris sont conservés après une rotation.

## StateFlow

> Comment l'interface est-elle informée lorsqu'un état change ?

Le ViewModel publie une version publique en lecture seule de son état : `val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()`.

Dans `ProfileContainer`, `viewModel.uiState.collectAsState()` transforme ce flux en un `State` Compose. Quand le ViewModel publie un nouvel état (avec `_uiState.update { ... }`), le `State` change de valeur, Compose le remarque et recompose les composables qui lisent cette valeur. L'écran est donc redessiné automatiquement avec la nouvelle liste, le nouveau compteur et les nouvelles étoiles.

Le cycle complet est :

```
ProfileScreen ──(événement : onFavoriteClick(id))──▶ ProfileViewModel
ProfileViewModel ──(met à jour _uiState)──▶ StateFlow uiState
ProfileContainer ──(collectAsState)──▶ ProfileScreen recomposé
```

## Organisation du code

| Élément | Fichier | Rôle |
|---|---|---|
| `MainActivity` | `MainActivity.kt` | `Scaffold` et appel de `ProfileContainer` |
| `ProfileViewModel` | `ui/profile/ProfileViewModel.kt` | Détient l'état principal et traite les actions |
| `ProfileUiState` | `ui/profile/ProfileUiState.kt` | Classe d'état de l'écran, et fonction `filterProjects` qui calcule la liste affichée |
| `ProfileContainer` | `ui/profile/ProfileContainer.kt` | Récupère le ViewModel, collecte le `StateFlow`, transmet valeurs et callbacks à l'écran |
| `ProfileScreen` | `ui/profile/ProfileScreen.kt` | Écran stateless construit avec une `LazyColumn` |
| `ProjectCard` | `ui/profile/ProfileComponents.kt` | Carte d'un projet avec son étoile favori |
| `ProjectSearchField` | `ui/profile/ProfileComponents.kt` | Champ de recherche (avec bouton pour l'effacer) |
| `ProjectListToolbar` | `ui/profile/ProfileComponents.kt` | Nombre de projets affichés et filtre « Favoris uniquement » |
| `ContactCard` | `ui/profile/ProfileComponents.kt` | Zone de contact avec l'état local afficher / masquer |
| Données | `ui/profile/ProfileData.kt` | `ProjectUi`, `DeveloperProfileUi` et le profil d'exemple |
| Previews | `ui/profile/ProfilePreviews.kt` | Previews de l'écran et de composants isolés |
| Thème | `ui/theme/` | Couleurs, typographie, formes et thème Material 3 |

## Previews

Les previews appellent directement `ProfileScreen` avec un `ProfileUiState` construit à la main et des callbacks vides. Elles ne dépendent pas du ViewModel.

- **Preview 1 – thème clair** : recherche vide, tous les projets affichés, aucun favori.
- **Preview 2 – thème sombre** : recherche « kotlin », filtre favoris activé, trois projets favoris (seuls ceux qui correspondent aux deux critères sont affichés).
- Deux previews de composants isolés : `ProjectCard` en favori et `ContactCard` ouverte.

## Capture d'écran

![Écran principal de l'application](docs/capture-accueil.png)
