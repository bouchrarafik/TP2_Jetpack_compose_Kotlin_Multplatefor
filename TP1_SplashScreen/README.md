# TP1 – Navigation entre activités avec Splash Screen

**Module :** Développement Mobile Natif Android  
**Langage :** Java | **UI :** XML  
**Compilateur :** API 34 (Android 14)

---

## Objectif

Mettre en place une architecture multi-activités avec :
- Un **Splash Screen** affiché 3 secondes au démarrage
- Une **MainActivity** servant de hub de navigation
- Une **FirstActivity** et une **SecondActivity** reliées par des boutons

## Structure du projet

| Classe | Rôle |
|---|---|
| `SplashActivity` | Écran de démarrage avec redirection automatique via `Handler` (3 s) |
| `MainActivity` | Écran principal avec deux boutons de navigation |
| `FirstActivity` | Première destination avec lien vers SecondActivity et retour |
| `SecondActivity` | Deuxième destination avec bouton retour |

## Captures d'écran

### Splash Screen – démarrage de l'application

![Splash Screen](images/1.png)

L'application s'ouvre sur un écran bleu affichant le titre **TP1 Navigation** et un indicateur de chargement. Après 3 secondes, `SplashActivity` lance automatiquement `MainActivity` et se termine.

---

### Main Activity – hub de navigation

![Main Activity](images/2.png)

La `MainActivity` propose deux boutons :
- **GO TO FIRST ACTIVITY** → démarre `FirstActivity`
- **GO TO SECOND ACTIVITY** → démarre `SecondActivity` directement

---

### First Activity

![First Activity](images/3.png)

`FirstActivity` affiche le message *Welcome to the First Activity!* et propose :
- **GO TO SECOND ACTIVITY** → navigation vers `SecondActivity`
- **BACK** → retour à `MainActivity`

---

### Second Activity

![Second Activity](images/4.png)

`SecondActivity` affiche le message *Welcome to the Second Activity!* et propose un bouton **BACK** pour revenir à l'activité précédente.

---

## Concepts clés

- `Intent` explicite pour la navigation entre activités
- `Handler.postDelayed()` pour le délai du Splash Screen
- `finish()` pour détruire l'activité après redirection
- Cycle de vie des activités Android (`onCreate`, `finish`)
