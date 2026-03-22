# TP Hello Toast — Application Android

## Description

Application Android simple démontrant l'utilisation des composants de base :
un `TextView` pour afficher un compteur, un `Button` pour afficher un message Toast,
et un second `Button` pour incrémenter le score.

---

## Fonctionnalités

- Affichage d'un score numérique mis à jour dynamiquement
- Affichage d'un message Toast personnalisé ("Bonjour Houda !")
- Incrémentation du score à chaque clic

---
<img width="309" height="697" alt="image" src="https://github.com/user-attachments/assets/c5e3f721-1249-4905-bd3f-2383013d1c45" />


## Fichiers principaux

### `activity_main.xml`

Layout vertical centré contenant :

| Composant | ID | Rôle |
|---|---|---|
| `TextView` | `text_score` | Affiche la valeur du score |
| `Button` (rose) | `button_notify` | Affiche un Toast |
| `Button` (mauve) | `button_increment` | Incrémente le score |

### `MainActivity.java`

Logique principale de l'application :

- `findViewById` pour lier les vues Java au XML
- `setOnClickListener` sur chaque bouton
- `Toast.makeText()` pour afficher le message
- `String.valueOf()` pour convertir l'entier en texte

---

## Concepts utilisés

| Concept | Description |
|---|---|
| `Activity` | Composant Android représentant un écran |
| `setContentView` | Relie le layout XML à l'Activity |
| `findViewById` | Récupère une vue depuis son ID XML |
| `setOnClickListener` | Écoute les clics sur un bouton |
| `Toast` | Message temporaire affiché à l'écran |
| `LinearLayout` | Disposition verticale des éléments |
| `String.valueOf()` | Convertit un entier en String pour l'affichage |

---

## Environnement

- **IDE** : Android Studio
- **Langage** : Java
- **API cible** : 36.1
- **Émulateur** : Medium Phone API 36.1
