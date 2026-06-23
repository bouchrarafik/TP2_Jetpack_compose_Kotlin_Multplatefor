# TP4 – Application Météo (API REST + ListView)

**Module :** Développement Mobile Natif Android  
**Langage :** Java | **UI :** XML  
**Bibliothèques :** Volley, OpenWeatherMap API  
**Compilateur :** API 34 (Android 14)

---

## Objectif

Développer une application météo qui :
- Interroge l'API **OpenWeatherMap** (`/forecast`) via **Volley**
- Analyse la réponse JSON et construit une liste de prévisions
- Affiche les résultats dans une `ListView` avec un adaptateur personnalisé

## Structure du projet

| Classe | Rôle |
|---|---|
| `MainActivity` | Saisie de la ville, requête Volley, parsing JSON, mise à jour de la liste |
| `MeteoItem` | Modèle de données (date, temp. min/max, pression, humidité, icône) |
| `MeteoListModel` | Adaptateur `ArrayAdapter` personnalisé pour la `ListView` |

## Captures d'écran

### Interface au démarrage – champ de recherche vide

![Interface vide](images/1.png)

L'application s'ouvre avec un champ de texte *Nom de la ville...* et un bouton **RECHERCHER**. La liste est vide en attente d'une recherche.

---

### Résultats de la recherche – prévisions pour Tanger

![Résultats Tanger](images/2.png)

Après la saisie de *Tanger* et l'appui sur **RECHERCHER**, Volley envoie la requête HTTP à l'API OpenWeatherMap. La réponse JSON est parsée et **40 entrées** de prévisions s'affichent dans la `ListView`, chacune indiquant :
- La date et l'heure de la prévision
- Les températures min/max en °C
- La pression atmosphérique (hPa)
- L'humidité (%)
- L'icône météo correspondante

---

## Concepts clés

- Requête HTTP GET asynchrone avec **Volley** (`StringRequest`, `RequestQueue`)
- Parsing manuel de la réponse **JSON** (`JSONObject`, `JSONArray`)
- `ListView` avec adaptateur personnalisé (`ArrayAdapter` étendu)
- Gestion de la visibilité du `ProgressBar` pendant le chargement
- Gestion des erreurs réseau (`VolleyError`) et ville introuvable (`cod != 200`)
- Permission Internet dans le `AndroidManifest.xml`
