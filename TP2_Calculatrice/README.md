# TP2 – Calculatrice Android (Portrait / Paysage)

**Module :** Développement Mobile Natif Android  
**Langage :** Java | **UI :** XML  
**Compilateur :** API 34 (Android 14)

---

## Objectif

Créer une calculatrice fonctionnelle qui :
- Gère les quatre opérations : `+`, `-`, `×`, `÷`
- Détecte la rotation de l'écran et bascule entre `PortraitActivity` et `LandscapeActivity` **sans perdre l'état** (opérande, opérateur, saisie en cours)
- Gère les cas d'erreur (division par zéro)

## Structure du projet

| Classe | Rôle |
|---|---|
| `PortraitActivity` | Interface calculatrice en mode portrait |
| `LandscapeActivity` | Interface calculatrice en mode paysage |

L'état (`currentInput`, `firstOperand`, `operator`, `newInput`) est transmis entre activités via les **extras d'Intent** lors de chaque changement d'orientation (`onConfigurationChanged`).

## Captures d'écran

### État initial – écran vide (0)

![État initial](images/5.png)

Au lancement, l'affichage indique `0`. Les touches numériques, opérateurs et fonctions spéciales sont toutes accessibles.

---

### Saisie d'un nombre – affichage de 7

![Saisie du chiffre 7](images/4.png)

L'utilisateur appuie sur **7** ; le chiffre s'affiche dans la zone de résultat.

---

### Résultat d'une opération – affichage de 8

![Résultat 8](images/3.png)

Exemple de calcul aboutissant au résultat **8** (ex. : `16 ÷ 2`).

---

### Résultat d'une multiplication – affichage de 16

![Résultat 16](images/2.png)

Le résultat **16** est affiché après un calcul (ex. : `8 × 2`).

---

### Gestion de l'erreur : division par zéro

![Erreur division par zéro](images/1.png)

Lorsque l'utilisateur tente une division par `0`, l'affichage indique **Erreur: ÷0** au lieu de crasher.

---

## Concepts clés

- `onConfigurationChanged` pour intercepter la rotation de l'écran
- Transfert d'état entre activités via `Intent.putExtra` / `getIntent().getExtra`
- Gestion de la saisie numérique, des opérateurs et du cas `÷0`
- Formatage du résultat : entier si sans décimale, sinon `double`
