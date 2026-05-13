# Compilateur JavaScript - branche `parser`

Vous vous trouvez sur la branche **`parser`** du projet. Cette branche contient
uniquement le **parser** (reconnaisseur syntaxique) du sous-ensemble de JavaScript
défini dans `Enoncé/projet.pdf`. Aucune génération d'AST ni de code assembleur
n'est faite ici : on lit un programme JS sur l'entrée standard, et on imprime
si oui ou non il est syntaxiquement valide.

Ce README s'adresse à une personne sous **Linux** partant **de zéro**.

---

## 1. Pré-requis

Il vous faut deux outils en ligne de commande :

| Outil    | Pour quoi faire                                  | Vérifier la présence |
|----------|--------------------------------------------------|----------------------|
| `javac`  | compiler du Java (JDK ≥ 8)                       | `javac -version`     |
| `javacc` | générer le parser depuis `Compilateur.jj`        | `javacc` (sans args) |

installation:


 Debian / Ubuntu   `sudo apt install default-jdk javacc`            


Pour vérifier que tout est en place :

```bash
javac -version    # doit afficher "javac <version>"
javacc            # doit afficher l'aide de JavaCC
```

---

## 2. Récupérer le code et se placer sur la branche `parser`

Si vous partez d'un clone neuf :

```bash
git clone <url-du-dépot> compilateur-javascript
cd compilateur-javascript
git switch parser
```

Si vous avez déjà le dépôt :

```bash
cd compilateur-javascript
git switch parser
```

Vous devriez voir, à la racine, les fichiers suivants :

- `Compilateur.jj`  la grammaire JavaCC (le seul fichier source à éditer)
- `Makefile`        automatise la génération et la compilation


---

## 3. Construire le parser

La construction se fait en deux étapes, automatisées par `make` :

1. **`javacc Compilateur.jj`** lit la grammaire et produit plusieurs fichiers
   Java (`Compilateur.java`, `CompilateurTokenManager.java`,
   `ParseException.java`, etc.).
2. **`javac Compilateur.java`** compile ces fichiers en `.class` exécutables.

Une seule commande suffit :

```bash
make
```

Pour tout repartir à zéro (supprime les fichiers générés et les `.class`) :

```bash
make clean
```


---

## 4. Lancer le parser

Le parser lit son entrée sur **stdin** et affiche un verdict sur stdout :

- `This is an arithmetic expression`      programme **accepté**
- `This is not an arithmetic expression`  programme **rejeté** (erreur lexicale ou syntaxique)

### 4.1 Avec un fichier de test

```bash
java Compilateur < test.js
```

ou, équivalent :

```bash
cat test.js | java Compilateur
```

### 4.2 Avec une expression tapée à la main

```bash
echo "x = 1 + 2 * 3;" | java Compilateur
```

### 4.3 En mode interactif

```bash
make run
```

Tapez votre programme, puis terminez l'entrée avec **Ctrl+D** (envoie EOF) :

```
$ make run
java Compilateur
x = 42;
y = x + 1;
^D
This is an arithmetic expression
```


---

## 5. Versions taguées par fragment

Chaque petit fragment `i.j` du sujet correspond à un tag `p.i.j` sur cette
branche. Pour revenir à une version précise du parser :

```bash
git checkout p5.1     # parser au stade du fragment 5.1
make clean && make
```

Pour revenir à la dernière version :

```bash
git switch parser
```

Liste des tags disponibles : `p1.0`, `p1.1`, `p2.0`, `p2.1`, `p2.2`, `p3.0`,
`p3.1`, `p4.0`, `p4.1`, `p4.2`, `p4.3`, `p5.0`, `p5.1`, `p5.2`, `p6.0`, `p6.1`,
`p6.2`, `p7.0`, `p7.1`, `p8.0`, `p8.1`, `p8.2`, `p9.0`, `p9.1`, `p10`.

---


## 6. Aller plus loin

Pour la version qui **génère du code assembleur** (et plus seulement reconnaître
la syntaxe), basculez sur la branche `main` :

```bash
git switch main
```

et consultez son `README.md`.
