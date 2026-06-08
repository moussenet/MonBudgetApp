# 📱 Application de Gestion de Budget Personnel

Une application Android moderne et épurée développée en **Kotlin** avec **Jetpack Compose**. Elle permet aux utilisateurs de suivre, d'ajouter et de supprimer leurs dépenses quotidiennes avec un calcul du solde en temps réel.

## 🚀 Fonctionnalités

- **Calcul en temps réel :** Le montant total des dépenses est mis à jour instantanément lors de l'ajout ou de la suppression d'un élément.
- **Formulaire sécurisé :** Validation stricte des données (le bouton "Ajouter" reste désactivé si le titre est vide ou si le prix n'est pas un nombre).
- **Historique dynamique :** Liste complète des dépenses affichée sous forme de cartes Material Design 3.
- **Interface responsive :** Support complet du défilement vertical pour s'adapter à tous les types d'écrans.

## 🛠️ Architecture et Technologies

- **Langage :** Kotlin 
- **UI Framework :** Jetpack Compose (Paradgime Déclaratif)
- **Design System :** Material Design 3 (Composants `Scaffold`, `TopAppBar`, `Card`, `OutlinedTextField`)
- **Gestion d'État :** `remember { mutableStateOf(...) }` pour garantir la recomposition fluide de l'interface graphique.

## 📋 Structure du Code Source

Le projet est entièrement centralisé de manière optimisée pour garantir sa stabilité :

- `MonElementBudget` : Modèle de données (Data Class) représentant une dépense avec un identifiant unique basé sur le timestamp (`System.currentTimeMillis()`), un nom et un prix.
- `BudgetApp()` : Le composant de base (Composable) qui gère à la fois l'état de l'application, les calculs, le formulaire de saisie et le rendu visuel de l'historique.
- `BudgetAppPreview()` : Configuration permettant aux développeurs de tester et de manipuler l'application en mode interactif directement depuis l'aperçu d'Android Studio.

## ⚙️ Configuration requise

- **Android Studio** Ladybug (ou version supérieure)
- **SDK Android :** `compileSdk` version 34 ou supérieure
- **Plugin Compose Compiler** activé dans les scripts Gradle

## 🧑‍💻 Installation et Lancement

1. Clonez ce dépôt sur votre machine locale :
   ```bash
   git clone [https://github.com/VOTRE_NOM_UTILISATEUR/VOTRE_DEPOT.git](https://github.com/VOTRE_NOM_UTILISATEUR/VOTRE_DEPOT.git)
