# 📱 Carnet de Dépenses (Android - Jetpack Compose)

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Room](https://img.shields.io/badge/Room-4285F4?style=for-the-badge&logo=sqlite&logoColor=white)
![Hilt](https://img.shields.io/badge/Hilt-000000?style=for-the-badge&logo=dagger&logoColor=white)

Une application Android moderne et intuitive de gestion de budget personnel développée en **Kotlin** avec **Jetpack Compose**, **Room Database** et **Hilt**. 

Elle permet de suivre en temps réel le solde actuel, les entrées (revenus) et les sorties d'argent (dépenses) avec une interface élégante style **Fintech**.

---

## ✨ Fonctionnalités principales

- 📊 **Tableau de Bord Intelligents & Synthétique** :
  - **Carte de Solde Fintech** : Affichage dynamique du solde avec dégradé premium et indicateurs visuels (Positif / Déficit).
  - **Cartes de Résumé** : Suivi séparé du total des **Entrées** et des **Dépenses**.
- ➕ **Ajout Rapide de Transactions** :
  - Formulaire modal pour enregistrer rapidement un montant, un libellé et le type (Entrée / Dépense).
- 📜 **Historique des Transactions** :
  - Liste réactive mise à jour en temps réel grâce aux `Flow` Kotlin.
- 💾 **Persistance Hors-Ligne (Offline-First)** :
  - Sauvegarde locale sécurisée via la base de données **Room**.
- 🎨 **Interface Moderne Material 3** :
  - Design réactif, gestion du mode sombre/clair et animations fluides.

---

## 🛠️ Stack Technique & Architecture

L'application respecte les principes de la **Clean Architecture** et du patron de conception **MVVM (Model-View-ViewModel)**.

| Composant | Technologie utilisée |
| :--- | :--- |
| **Langage** | [Kotlin 2.2](https://kotlinlang.org/) |
| **Interface Utilisateur** | [Jetpack Compose (Material 3)](https://developer.android.com/jetpack/compose) |
| **Base de Données** | [Room Database](https://developer.android.com/training/data-storage/room) |
| **Injection de Dépendances** | [Hilt (Dagger)](https://developer.android.com/training/dependency-injection/hilt-android) |
| **Asynchronisme & Flux** | Coroutines & `StateFlow` / `Flow` |
| **Architecture** | Clean Architecture + MVVM (Unidirectional Data Flow) |

---

## 📂 Structure du Projet

```text
com.example.carnet
├── data/
│   ├── local/
│   │   ├── dao/          # Interface DAO de Room (TransactionDao)
│   │   ├── database/     # Configuration de la base de données (AppDatabase)
│   │   └── entity/       # Entités de la base de données (TransactionEntity)
│   └── repository/       # Implémentation du dépôt de données (TransactionRepository)
├── di/                   # Modules d'Injection de Dépendances Hilt (DatabaseModule)
├── domain/
│   └── model/            # Modèles métier (Transaction, TransactionType)
├── presentation/
│   └── home/             # Vue principale (HomeViewModel, HomeUiState)
│       └── components/   # Composants UI Compose (BalanceCard, AddTransactionDialog, etc.)
└── ui/theme/             # Thème Material 3, Couleurs et Typographie
```

---

## 🚀 Installation & Configuration

### Prérequis

* **Android Studio** Ladybug (ou version ultérieure recommandée)
* **JDK 11** ou plus récent
* **Android SDK** API 24+ (Android 7.0 Nouveau)

### Étapes d'installation

1. **Cloner le dépôt Git** :
   ```bash
   git clone https://github.com/votre-utilisateur/carnet-depenses.git
   cd carnet-depenses
   ```

2. **Ouvrir le projet dans Android Studio** :
   - Lancer Android Studio et sélectionner `Open`.
   - Naviguer jusqu'au dossier du projet cloné.

3. **Synchroniser Gradle** :
   - L'IDE téléchargera automatiquement les dépendances indiquées dans `build.gradle.kts` et `libs.versions.toml`.

4. **Exécuter l'application** :
   - Connecter un appareil Android en mode Débogage USB ou lancer un Émulateur.
   - Cliquer sur le bouton **Run ▶️** (Shift + F10).

---

## 📸 Aperçu de l'application

| Carte de Solde & Synthèse | Formulaire d'ajout |
| :---: | :---: |
| *(Insérer une capture d'écran ici)* | *(Insérer une capture d'écran ici)* |

---

## 📄 Licence

Ce projet est sous licence libres d'études et de démonstration.
