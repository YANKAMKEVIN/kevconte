# Conte en désordre (kevconte)

Casse-tête de logique en images. Les quatre à sept vignettes d'un petit conte sont mélangées : on les
fait glisser pour les remettre dans l'ordre, puis on demande à Djéli, le lièvre griot, de raconter.
Si l'ordre est juste, il dit le conte image après image et la chute tombe ; sinon, il s'arrête net sur
l'image qui cloche et dit pourquoi (« à l'image 4, le canari est encore entier, mais à l'image 2, il est
déjà cassé ! »). Les contes se passent dans l'Afrique de l'Ouest et centrale d'aujourd'hui : la cour,
le marché, le fleuve, les champs, la brousse, l'école.

« Conte en désordre » est un nom de travail : le nom public reste à choisir.

**Android** : [télécharger la dernière version](https://github.com/YANKAMKEVIN/kevconte/releases/latest/download/kevconte.apk)

## Le parti pris

Le genre est dominé par des jeux bien faits mais plombés par la publicité. Celui-ci est aussi soigné
et plus juste :

- aucune publicité imposée, pas de vies, pas d'attente, pas de compte, pas de connexion ;
- annuler est gratuit et sans limite ; l'indice ne déplace rien, il montre deux images dans le mauvais
  ordre et dit ce qui le prouve ;
- un récit raté s'explique en une phrase et se corrige aussitôt, sans vies ni attente ;
- chaque image porte des faits (le soleil, un canari, une mangue…) qui ne reviennent jamais en arrière :
  l'ordre juste est unique, et les tests le vérifient pour chaque conte ;
- la couleur n'est jamais seule : le soleil change aussi de place, les marques ont aussi une forme, et la
  palette est vérifiée pour les trois daltonismes.

Contenu : 60 contes écrits à la main en 6 veillées (les 4 premiers apprennent les règles par l'action,
une à la fois), des contes générés sans fin ensuite, un coffre toutes les 10 victoires, des nouveautés
annoncées à l'avance (contes à cinq, six puis sept images, fin des images clouées), et un conte du jour
qui fait grandir une série.

## Architecture

Kotlin Multiplatform et Compose Multiplatform : une seule base de code pour Android et iOS.

| Module | Rôle |
| --- | --- |
| `kit:core` | Socle réutilisable, Kotlin pur : hasard reproductible, sauvegarde versionnée, pile d'écrans |
| `kit:ui` | Socle réutilisable, Compose : vibrations, sons, stockage, retour, veille |
| `core` | Le jeu en Kotlin pur : vignettes à faits, règles, vérificateur, 60 contes, générateur, campagne, sauvegarde, scène animée, déroulé d'une partie |
| `composeApp` | Le jeu à l'écran : ViewModels, navigation, interface Compose partagée |
| `androidApp` | Coquille Android |
| `iosApp` | Coquille iOS (projet Xcode généré par XcodeGen) |

Les règles ne connaissent ni l'écran ni l'horloge. La scène (`core/scene`) est une frise chronologique
en Kotlin pur que l'écran lit à chaque image : le plateau ne redessine que pendant une animation.
Les vignettes sont décrites par des données (décor, personnages, objets et leurs états) que l'écran
dessine en code ; les tests vérifient que chaque conte n'admet qu'un ordre.

## Commandes

```bash
./gradlew ktlintCheck detekt                       # style et analyse
./gradlew :kit:core:jvmTest :core:jvmTest          # moteur (règles, vérificateur, contes, campagne, sauvegarde, scène)
./gradlew :core:koverVerify                        # couverture du moteur (90 % au moins)
./gradlew :composeApp:desktopTest                  # présentation, palette, parcours d'interface complet
./gradlew :composeApp:run                          # le jeu dans une fenêtre de bureau
./gradlew :androidApp:assembleDebug                # APK de développement
python3 outils/sons.py                             # régénère la banque de sons (synthèse, déterministe)
python3 outils/icone.py                            # régénère icônes et écrans de démarrage
```

Sans SDK Android, seuls `kit:core` et `core` sont inclus : ils se compilent et se testent partout.

## Qualité

La CI bloque sur : ktlint, detekt, tests du moteur avec couverture, tests de présentation, parcours
d'interface complet sur bureau, APK signé et contrôlé (paquet, version, aucune permission réseau),
parcours instrumenté sur émulateur Android avec captures, puis compilation et démarrage sur simulateur
iPhone. Les contrôles d'ergonomie sont automatisés : un seul écran avant de jouer, premier geste en
moins de dix secondes, bouton principal sous le pouce, cibles d'au moins 44 dp, contraste des textes,
simulation des daltonismes.

La version est dans le fichier `VERSION`. Pour signer l'APK avec la clé de Kevin, ajouter les secrets
`ANDROID_KEYSTORE_BASE64` et `ANDROID_KEYSTORE_PASSWORD` au dépôt ; sans eux, l'APK est signé avec une
clé de debug.

## Crédits

Polices Fredoka et Nunito (SIL Open Font License). Sons, musique, icône et illustrations créés pour
le jeu, par synthèse et dessin en code.
