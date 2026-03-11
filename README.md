# Les Collections en Kotlin : List, Set et Map

Un programme Kotlin qui filtre et affiche des commentaires en utilisant les trois types de collections fondamentaux.

---

## Description

Ce lab simule un systeme de commentaires avec trois collections :

- Une `List<Comment>` contenant tous les commentaires
- Un `Set<Int>` d'identifiants d'utilisateurs bloques
- Une `Map<Int, String>` qui associe un userId a une relation (ami, collegue...)

Le programme parcourt les commentaires, ignore les utilisateurs bloques, et affiche la relation de chaque auteur.

---

## Objectifs du Lab

Comprendre et mettre en pratique :
- Creer une `List<Comment>` d'objets
- Creer un `Set<Int>` d'identifiants bloques
- Creer une `Map<Int, String>` de relations
- Parcourir une liste avec `for`
- Tester l'appartenance avec `in` / `!in`
- Recuperer une valeur dans une map via `map[key]` (valeur nullable)
- Utiliser l'operateur Elvis `?:` pour fournir une valeur par defaut

---

## Pre-requis

- **IntelliJ IDEA** ou Kotlin Playground
- Savoir ecrire `fun main()` et declarer des classes

---

## Etape 1 — Classe `Comment`

```kotlin
class Comment(
    val userId: Int,
    val message: String
)
```

---

## Etape 2 — Liste des Commentaires (`List`)

```kotlin
val comments: List<Comment> = listOf(
    Comment(5241, "Nice code"),
    Comment(6624, "Like it"),
    Comment(5224, "What's going on?"),
    Comment(9001, "Check out my website"),
    Comment(8818, "Hello everyone :)")
)
```

| userId | message |
|---|---|
| 5241 | Nice code |
| 6624 | Like it |
| 5224 | What's going on? |
| 9001 | Check out my website |
| 8818 | Hello everyone :) |

> `List` : collection ordonnee, peut contenir des doublons.

---

## Etape 3 — Utilisateurs Bloques (`Set`)

```kotlin
val blockedUserIds: Set<Int> = setOf(5224, 9001)
```

> `Set` : collection sans doublons, test d'appartenance rapide avec `in` / `!in`.

---

## Etape 4 — Relations (`Map`)

```kotlin
val userIdToRelation: Map<Int, String> = mapOf(
    5241 to "Friend",
    6624 to "Work Colleague"
)
```

> `Map` : collection cle/valeur. `map[key]` retourne `String?` (nullable) car la cle peut etre absente.

---

## Etape 5, 6, 7 — Filtrage et Affichage

```kotlin
for (comment in comments) {

    if (comment.userId !in blockedUserIds) {

        val relation: String = userIdToRelation[comment.userId] ?: "unknown"

        println("Comment ${comment.message} from $relation")
    }
}
```

---

## Code Complet

```kotlin
class Comment(
    val userId: Int,
    val message: String
)

fun main() {

    val comments: List<Comment> = listOf(
        Comment(5241, "Nice code"),
        Comment(6624, "Like it"),
        Comment(5224, "What's going on?"),
        Comment(9001, "Check out my website"),
        Comment(8818, "Hello everyone :)")
    )

    val blockedUserIds: Set<Int> = setOf(5224, 9001)

    val userIdToRelation: Map<Int, String> = mapOf(
        5241 to "Friend",
        6624 to "Work Colleague"
    )

    for (comment in comments) {

        if (comment.userId !in blockedUserIds) {

            val relation: String = userIdToRelation[comment.userId] ?: "unknown"

            println("Comment ${comment.message} from $relation")
        }
    }
}
```

---

## Traitement de Chaque Commentaire

| userId | Bloque ? | Relation | Affiche ? |
|---|---|---|---|
| 5241 | Non | Friend | Oui |
| 6624 | Non | Work Colleague | Oui |
| 5224 | **Oui** | — | Non |
| 9001 | **Oui** | — | Non |
| 8818 | Non | unknown (`?:`) | Oui |

---

## Resultats Attendus

```
Comment Nice code from Friend
Comment Like it from Work Colleague
Comment Hello everyone :) from unknown
```

---

## Concepts Cles

- **`List`** — collection ordonnee, creee avec `listOf(...)`, parcourue avec `for`
- **`Set`** — collection d'elements uniques, creee avec `setOf(...)`, test avec `in` / `!in`
- **`Map`** — collection cle/valeur, creee avec `mapOf(... to ...)`, acces avec `map[key]`
- **`!in`** — verifie qu'un element n'appartient pas a une collection
- **`map[key]`** — retourne `String?`, peut etre `null` si la cle est absente
- **`?:`** — operateur Elvis : retourne `"unknown"` si `map[key]` est `null`

---

## Lancer le Projet

**Avec IntelliJ IDEA :**
1. Cloner le depot :
   ```bash
   git clone https://github.com/votre-utilisateur/kotlin-collections.git
   ```
2. Ouvrir le projet dans **IntelliJ IDEA**
3. Executer `main.kt` avec le bouton Run

**Avec Kotlin Playground :**
1. Aller sur [https://play.kotlinlang.org](https://play.kotlinlang.org)
2. Coller le code et cliquer sur **Run**

---

## Technologies

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=flat&logo=kotlin&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000?style=flat&logo=intellijidea&logoColor=white)

---

## Licence

Ce projet est realise dans le cadre d'un laboratoire pedagogique.

---

## Screenshot

![App Screenshot](screenshot.png)
