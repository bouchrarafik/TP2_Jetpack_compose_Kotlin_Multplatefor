# TP3 – Gestion des événements Android

**Module :** Développement Mobile Natif Android  
**Langage :** Java | **UI :** XML  
**Compilateur :** API 34 (Android 14)

---

## Objectif

Implémenter et démontrer **7 types d'événements** Android dans une seule activité, avec un journal en temps réel affichant chaque événement déclenché.

## Événements couverts

| N° | Événement | Composant |
|---|---|---|
| 1 | `onClick` | `Button` |
| 2 | `onLongClick` | `Button` |
| 3 | `TextChange` | `EditText` + `TextWatcher` |
| 4 | `OnItemSelected` | `Spinner` |
| 5 | Swipe gauche/droite + `OnTouch` | `LinearLayout` + `GestureDetector` |
| 6 | Context Menu (appui long) | `TextView` enregistré |
| 7 | `DatePickerDialog` (`OnDateSet`) | `Button` |

## Captures d'écran

### Vue générale de l'interface – état initial

![Vue générale](images/1.png)

L'écran affiche l'ensemble des 7 sections. Le Spinner est initialisé sur *Pomme*. Le journal des événements indique déjà `Spinner : Pomme` (événement déclenché au chargement).

---

### Événement TextChange – saisie de texte

![TextChange](images/2.png)

L'utilisateur tape *Bonjour ENSET* dans l'`EditText`. Chaque caractère ajouté déclenche `onTextChanged` et ajoute une entrée dans le journal (`TextChange : B`, `TextChange : Bo`, etc.).

---

### Événement OnItemSelected – sélection du Spinner

![Spinner Banane](images/3.png)

L'utilisateur sélectionne *Banane* dans le Spinner. L'entrée `Spinner : Banane` apparaît dans le journal, après `Spinner : Pomme` et `onClick`.

---

### Événement DatePickerDialog – date sélectionnée

![Date sélectionnée](images/4.png)

Après la validation du `DatePickerDialog`, la date choisie (**24/6/2026**) s'affiche sous le bouton. Le journal enregistre `DatePicker : 24/6/2026` et `OnTouch ACTION_DOWN` (glissement de la zone geste).

---

### Événement DatePickerDialog – boîte de dialogue ouverte

![DatePickerDialog ouvert](images/5.png)

Le `DatePickerDialog` s'ouvre sur le mois de **Juin 2026**. Le 22 est sélectionné. L'utilisateur peut naviguer entre mois et confirmer avec **OK**.

---

## Concepts clés

- `View.OnClickListener` et `View.OnLongClickListener`
- `TextWatcher` pour les changements dans un `EditText`
- `AdapterView.OnItemSelectedListener` pour un `Spinner`
- `GestureDetector.SimpleOnGestureListener` avec `onFling` pour les swipes
- `View.OnTouchListener` pour les événements tactiles bruts
- `registerForContextMenu` et `onCreateContextMenu` pour le menu contextuel
- `DatePickerDialog` avec `DatePickerDialog.OnDateSetListener`
