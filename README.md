# Compilateur JavaScript - branche `main`

Vous vous trouvez sur la branche **`main`** du projet : le **compilateur
complet**. Il prend un programme écrit dans le sous-ensemble de JavaScript
défini par le projet, le **parse**, en construit l'**AST** ,
puis en **génère du code assembleur** pour la *mini-JS-machine*.

Ce README s'adresse à une personne sous **Linux**.

> Pour ne faire que reconnaître la syntaxe (sans génération de code),
> basculez sur la branche `parser` : `git switch parser`.

---

## 1. Pré-requis

Il vous faut deux outils en ligne de commande :

| Outil    | Pour quoi faire                                       | Vérifier la présence |
|----------|-------------------------------------------------------|----------------------|
| `javac`  | compiler le Java (JDK ≥ 8)                            | `javac -version`     |
| `javacc` | générer le parser à partir de `Compilateur.jj`        | `javacc`             |

installation :


 `sudo apt install default-jdk javacc`


Pour vérifier que tout est en place :

```bash
javac -version    # doit afficher "javac <version>"
javacc            # doit afficher l'aide de JavaCC
```

---

## 2. Récupérer le code et se placer sur la branche `main`

Si vous partez d'un clone neuf :

```bash
git clone <url-du-dépot> compilateur-javascript
cd compilateur-javascript
git switch main
```

Si vous avez déjà le dépôt :

```bash
cd compilateur-javascript
git switch main
```

Vous devriez voir, à la racine, les fichiers suivants :

- `Compilateur.jj`  la grammaire JavaCC (parser + construction de l'AST + génération d'assembleur)
- `AST/`            toutes les classes de l'AST, chacune avec un `toAssembly()`
- `Makefile`        automatise la génération et la compilation


---

## 3. Construire le compilateur

La construction se fait en deux étapes, automatisées par `make` :

1. **`javacc Compilateur.jj`** lit la grammaire et produit plusieurs fichiers
   Java (`Compilateur.java`, `CompilateurTokenManager.java`,
   `ParseException.java`, etc.).
2. **`javac AST/*.java Compilateur.java`** compile l'AST et le parser
   en `.class` exécutables.

Une seule commande suffit :

```bash
make
```

Pour tout repartir à zéro (supprime les fichiers générés, les `.class` et
les `.jsm` produits) :

```bash
make clean
```


---

## 4. Lancer le compilateur

Le compilateur a **deux modes** selon qu'on lui passe ou non un nom de fichier
en argument.

### 4.1 Mode "fichier"  produit un `.jsm`

```bash
java Compilateur test.js
```

- Lit `test.js`
- Génère `test.jsm` contenant le code assembleur
- Affiche `Generated: test.jsm`

C'est le mode habituel pour compiler un programme.

### 4.2 Mode "stdin"  affiche l'assembleur sur la sortie standard

```bash
java Compilateur < test.js
```

ou, équivalent :

```bash
cat test.js | java Compilateur
```

L'assembleur est imprimé directement, sans création de fichier.

### 4.3 Mode interactif

```bash
make run
```

Tapez votre programme, puis terminez l'entrée avec **Ctrl+D** (envoie EOF) :

```
$ make run
java Compilateur
x = 1 + 2;
y = x * 10;
^D
CsteNb 1.0
CsteNb 2.0
AddiNb
SetVar x
GetVar x
CsteNb 10.0
MultNb
SetVar y
Halt
```

### 4.4 En cas d'erreur

- `This is not an arithmetic expression` : erreur de lexing ou de parsing
  (programme hors du fragment supporté).
- `Error: <message>` : erreur d'I/O (fichier introuvable, etc.) ou exception inattendue.


---

## 5. Versions taguées par fragment

Chaque petit fragment `i.j` du sujet correspond à un tag `c.i.j` sur cette
branche. Pour revenir à une version précise du compilateur :

```bash
git checkout c5.1     # compilateur au stade du fragment 5.1
make clean && make
```

Pour revenir à la dernière version :

```bash
git switch main
```

Liste des tags disponibles : `c1.0`, `c1.1`, `c2.0`, `c2.1`, `c2.2`, `c3.0`,
`c3.1`, `c4.0`, `c4.1`, `c4.2`, `c4.3`, `c5.0`, `c5.1`, `c5.2`, `c6.0`, `c6.1`,
`c6.2`, `c7.0`, `c7.1`, `c8.0`, `c8.1`, `c8.2`, `c9.0`, `c9.1`, `c10`.


