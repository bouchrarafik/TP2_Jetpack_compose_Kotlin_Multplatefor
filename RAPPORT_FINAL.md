# Rapport Final – Travaux Pratiques Développement Mobile Natif Android

**Étudiante :** Bouchra Rafik  
**Email :** bouchrarafik022@gmail.com  
**Module :** Développement Mobile Natif – Partie 2  
**Date :** Juin 2026  
**Environnement :** Android Studio | Java | XML | API 34 (Android 14) | Émulateur Pixel 8

---

## Table des matières

1. [TP1 – Navigation avec Splash Screen](#tp1--navigation-avec-splash-screen)
2. [TP2 – Calculatrice (Portrait / Paysage)](#tp2--calculatrice-portrait--paysage)
3. [TP3 – Gestion des Événements Android](#tp3--gestion-des-événements-android)
4. [TP4 – Application Météo (API REST)](#tp4--application-météo-api-rest)

---

## TP1 – Navigation avec Splash Screen

### Objectif

Mettre en place une architecture multi-activités avec un écran de démarrage (Splash Screen) et une navigation fluide entre trois activités.

### Architecture

| Classe | Rôle |
|---|---|
| `SplashActivity` | Écran de démarrage avec redirection automatique via `Handler` (3 s) |
| `MainActivity` | Hub de navigation avec deux boutons |
| `FirstActivity` | Première destination avec lien vers SecondActivity et retour |
| `SecondActivity` | Deuxième destination avec bouton retour |

### Réalisation

#### Splash Screen – démarrage de l'application

![Splash Screen](TP1_SplashScreen/images/1.png)

L'application s'ouvre sur un écran bleu affichant le titre **TP1 Navigation** et un indicateur de chargement. Un `Handler.postDelayed()` déclenche la redirection vers `MainActivity` après 3 secondes, puis `SplashActivity` se termine avec `finish()`.

---

#### Main Activity – hub de navigation

![Main Activity](TP1_SplashScreen/images/2.png)

La `MainActivity` propose deux boutons permettant d'accéder directement à `FirstActivity` ou à `SecondActivity` via des `Intent` explicites.

---

#### First Activity

![First Activity](TP1_SplashScreen/images/3.png)

`FirstActivity` affiche le message *Welcome to the First Activity!* avec un bouton de navigation vers `SecondActivity` et un bouton retour vers `MainActivity`.

---

#### Second Activity

![Second Activity](TP1_SplashScreen/images/4.png)

`SecondActivity` affiche *Welcome to the Second Activity!* et permet de revenir à l'activité précédente via le bouton **BACK**.

### Concepts mis en œuvre

- `Intent` explicite pour la navigation entre activités
- `Handler.postDelayed()` pour le délai du Splash Screen
- `finish()` pour la destruction de l'activité après redirection
- Cycle de vie des activités Android (`onCreate`, `finish`)

---

## TP2 – Calculatrice (Portrait / Paysage)

### Objectif

Créer une calculatrice qui gère les quatre opérations arithmétiques, adapte son interface à l'orientation de l'écran et conserve l'état lors de la rotation.

### Architecture

| Classe | Rôle |
|---|---|
| `PortraitActivity` | Interface calculatrice en mode portrait |
| `LandscapeActivity` | Interface calculatrice en mode paysage |

L'état (`currentInput`, `firstOperand`, `operator`, `newInput`) est transmis via les **extras d'Intent** lors de chaque changement d'orientation dans `onConfigurationChanged`.

### Réalisation

#### État initial – écran vide (0)

![État initial](TP2_Calculatrice/images/5.png)

Au lancement, l'afficheur indique `0`. Toutes les touches sont disponibles : chiffres (0–9), opérateurs (`+`, `-`, `×`, `÷`), fonctions spéciales (`C`, `+/-`, `%`), virgule et égal.

---

#### Saisie d'un nombre – affichage de 7

![Saisie du chiffre 7](TP2_Calculatrice/images/4.png)

Après pression sur la touche **7**, le chiffre apparaît dans la zone de résultat.

---

#### Résultat d'une opération – affichage de 8

![Résultat 8](TP2_Calculatrice/images/3.png)

Le résultat **8** s'affiche après un calcul (exemple : `16 ÷ 2`). Le formatage supprime les décimales inutiles (`(long)` cast si résultat entier).

---

#### Résultat d'une multiplication – affichage de 16

![Résultat 16](TP2_Calculatrice/images/2.png)

Le résultat **16** est affiché après un calcul (exemple : `8 × 2`).

---

#### Gestion de l'erreur : division par zéro

![Erreur division par zéro](TP2_Calculatrice/images/1.png)

Lorsque l'utilisateur tente une division par `0`, l'afficheur indique **Erreur: ÷0** au lieu de lever une exception. L'application reste stable.

### Concepts mis en œuvre

- `onConfigurationChanged` pour intercepter la rotation de l'écran
- Transfert d'état entre activités via `Intent.putExtra` / `getIntent().getExtra`
- Gestion des opérateurs chaînés sans appui sur `=`
- Formatage conditionnel du résultat (entier vs décimal)
- Cas d'erreur : division par zéro

---

## TP3 – Gestion des Événements Android

### Objectif

Implémenter et démontrer 7 types d'événements Android dans une seule activité, avec un journal en temps réel listant chaque événement déclenché.

### Événements couverts

| N° | Événement | Composant Android |
|---|---|---|
| 1 | `onClick` | `Button` + `View.OnClickListener` |
| 2 | `onLongClick` | `Button` + `View.OnLongClickListener` |
| 3 | `TextChange` | `EditText` + `TextWatcher` |
| 4 | `OnItemSelected` | `Spinner` + `AdapterView.OnItemSelectedListener` |
| 5 | Swipe gauche/droite + `OnTouch` | `LinearLayout` + `GestureDetector` |
| 6 | Context Menu (appui long) | `TextView` + `registerForContextMenu` |
| 7 | `DatePickerDialog` (`OnDateSet`) | `Button` + `DatePickerDialog` |

### Réalisation

#### Vue générale de l'interface – état initial

![Vue générale](TP3_Evenements/images/1.png)

L'écran présente les 7 sections numérotées. Le Spinner est initialisé sur *Pomme* et le journal indique immédiatement `Spinner : Pomme` (événement `OnItemSelected` déclenché au chargement de l'adaptateur).

---

#### Événement TextChange – saisie de texte

![TextChange](TP3_Evenements/images/2.png)

L'utilisateur tape *Bonjour ENSET* dans l'`EditText`. Le `TextWatcher.onTextChanged` se déclenche à chaque caractère et ajoute une entrée dans le journal : `TextChange : B`, `TextChange : Bo`, etc.

---

#### Événement OnItemSelected – sélection dans le Spinner

![Spinner Banane](TP3_Evenements/images/3.png)

L'utilisateur sélectionne *Banane* dans le Spinner. `onItemSelected` est appelé et l'entrée `Spinner : Banane` est ajoutée au journal. Les événements précédents (`onClick`, `Spinner : Pomme`) sont visibles.

---

#### Événement DatePickerDialog – date sélectionnée

![Date sélectionnée](TP3_Evenements/images/4.png)

Après validation du `DatePickerDialog`, la date **24/6/2026** s'affiche sous le bouton. Le journal enregistre `DatePicker : 24/6/2026` et `OnTouch ACTION_DOWN` (déclenché lors du glissement sur la zone geste).

---

#### Événement DatePickerDialog – boîte de dialogue ouverte

![DatePickerDialog ouvert](TP3_Evenements/images/5.png)

Le `DatePickerDialog` s'ouvre sur **Juin 2026**, avec le 22 sélectionné. L'utilisateur peut naviguer entre mois et valider la date avec **OK**.

### Concepts mis en œuvre

- `View.OnClickListener` et `View.OnLongClickListener`
- `TextWatcher` (`beforeTextChanged`, `onTextChanged`, `afterTextChanged`)
- `ArrayAdapter` + `AdapterView.OnItemSelectedListener` pour le `Spinner`
- `GestureDetector.SimpleOnGestureListener.onFling` pour la détection des swipes
- `View.OnTouchListener` pour les événements tactiles bruts (`ACTION_DOWN`)
- `registerForContextMenu`, `onCreateContextMenu`, `onContextItemSelected`
- `DatePickerDialog` avec `OnDateSetListener`

---

## TP4 – Application Météo (API REST)

### Objectif

Développer une application météo connectée qui interroge l'API OpenWeatherMap, parse la réponse JSON et affiche les prévisions dans une `ListView` avec adaptateur personnalisé.

### Architecture

| Classe | Rôle |
|---|---|
| `MainActivity` | Saisie de la ville, requête Volley, parsing JSON, affichage |
| `MeteoItem` | Modèle de données : date, temp. min/max, pression, humidité, icône |
| `MeteoListModel` | Adaptateur `ArrayAdapter` personnalisé pour la `ListView` |

### Flux de données

```
Utilisateur saisit une ville
       ↓
MainActivity → StringRequest (Volley) → API OpenWeatherMap /forecast
       ↓
Réponse JSON → parserJSON() → Liste<MeteoItem>
       ↓
MeteoListModel.notifyDataSetChanged() → ListView mise à jour
```

### Réalisation

#### Interface au démarrage – champ de recherche vide

![Interface vide](TP4_Meteo/images/1.png)

L'application s'ouvre avec un champ de saisie *Nom de la ville...* et un bouton **RECHERCHER**. La liste est vide. Si le champ est vide lors de l'appui sur le bouton, un `Toast` invite l'utilisateur à entrer une ville.

---

#### Résultats de la recherche – prévisions pour Tanger

![Résultats Tanger](TP4_Meteo/images/2.png)

Après la saisie de *Tanger* et l'appui sur **RECHERCHER**, Volley effectue la requête HTTP GET. La réponse JSON est parsée et **40 entrées** de prévisions (par tranches de 3 heures sur 5 jours) s'affichent dans la `ListView`. Chaque entrée contient :
- La date et l'heure de la prévision
- Les températures min/max en °C
- La pression atmosphérique en hPa
- Le taux d'humidité en %
- L'icône météo correspondante

### Concepts mis en œuvre

- Requête HTTP GET asynchrone avec **Volley** (`StringRequest`, `RequestQueue`)
- Parsing manuel de la réponse **JSON** (`JSONObject`, `JSONArray`)
- `ListView` avec adaptateur personnalisé (`ArrayAdapter` étendu)
- `ProgressBar` pour l'indicateur de chargement réseau
- Gestion des erreurs réseau (`VolleyError`) et ville introuvable (`cod ≠ 200`)
- Permission Internet déclarée dans `AndroidManifest.xml`

---

## Bilan général

| TP | Thème | Statut |
|---|---|---|
| TP1 | Navigation multi-activités + Splash Screen | Réalisé |
| TP2 | Calculatrice avec gestion de la rotation | Réalisé |
| TP3 | 7 types d'événements Android | Réalisé |
| TP4 | Application météo connectée (API REST + ListView) | Réalisé |

Les quatre travaux pratiques couvrent progressivement les fondamentaux du développement Android natif : cycle de vie des activités, gestion des événements IHM, persistance d'état lors de la rotation, et consommation d'API REST avec traitement asynchrone.
