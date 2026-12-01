package dev.kevin.kevconte.domain.story

import dev.kevin.kevconte.domain.model.ActorKind.AWA
import dev.kevin.kevconte.domain.model.ActorKind.CHAT
import dev.kevin.kevconte.domain.model.ActorKind.CHEVRE
import dev.kevin.kevconte.domain.model.ActorKind.CHIEN
import dev.kevin.kevconte.domain.model.ActorKind.KOFI
import dev.kevin.kevconte.domain.model.ActorKind.MAMIE
import dev.kevin.kevconte.domain.model.ActorKind.MOUSSA
import dev.kevin.kevconte.domain.model.ActorKind.POULE
import dev.kevin.kevconte.domain.model.ActorKind.SINGE
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.Face
import dev.kevin.kevconte.domain.model.Pose
import dev.kevin.kevconte.domain.model.Story
import dev.kevin.kevconte.domain.model.ThingKind.BALLON
import dev.kevin.kevconte.domain.model.ThingKind.BOUGIE
import dev.kevin.kevconte.domain.model.ThingKind.CADEAU
import dev.kevin.kevconte.domain.model.ThingKind.CANARI
import dev.kevin.kevconte.domain.model.ThingKind.CERF_VOLANT
import dev.kevin.kevconte.domain.model.ThingKind.FEU
import dev.kevin.kevconte.domain.model.ThingKind.GLACE
import dev.kevin.kevconte.domain.model.ThingKind.MANGUE
import dev.kevin.kevconte.domain.model.ThingKind.MANGUIER
import dev.kevin.kevconte.domain.model.ThingKind.OEUF
import dev.kevin.kevconte.domain.model.ThingKind.PANIER
import dev.kevin.kevconte.domain.model.ThingKind.PLAT
import dev.kevin.kevconte.domain.model.ThingKind.TAMBOUR
import dev.kevin.kevconte.domain.model.ThingKind.TISSU

/** Quatrième veillée : la brousse. Six vignettes. */
val TALES_4: List<Story> =
    listOf(
        conte("La chèvre innocente", Backdrop.BROUSSE) {
            actor(AWA, 0.3f, Pose.MARCHE, Face.CONTENT)
            thing(PANIER, 0.15f)
            thing(MANGUIER, 0.75f)
            beat("À l'aube, Awa part cueillir des mangues en brousse.")
            beat("Une première mangue dans le panier.") {
                set(MANGUIER, 1)
                set(PANIER, 1)
                actor(AWA, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
            beat("À midi, il fait chaud : Awa fait une pause à l'ombre.") {
                sky(1)
                actor(AWA, 0.45f, Pose.ASSIS)
            }
            beat("La chèvre secoue l'arbre : une mangue tombe… dans sa bouche.") {
                set(MANGUIER, 2)
                actor(CHEVRE, 0.85f, Pose.SAUTE, Face.RIEUR, L)
                actor(AWA, face = Face.SURPRIS)
            }
            beat("Awa cueille la dernière : panier plein.") {
                set(MANGUIER, 3)
                set(PANIER, 2)
                actor(AWA, 0.6f, Pose.SAUTE, Face.RIEUR)
                actor(CHEVRE, 0.9f, Pose.DEBOUT)
            }
            beat("Le soir, la chèvre la suit jusqu'à la maison, l'air innocent.") {
                sky(2)
                actor(AWA, 0.35f, Pose.MARCHE, Face.CONTENT, R)
                actor(CHEVRE, 0.6f, Pose.MARCHE, Face.CONTENT, R)
            }
        },
        conte("Le ronfleur de la brousse", Backdrop.BROUSSE) {
            sky(2)
            actor(MOUSSA, 0.25f, Pose.DEBOUT, Face.CONTENT)
            thing(FEU, 0.5f)
            thing(BOUGIE, 0.8f, lift = 0.08f)
            beat("Le soir, Tonton Moussa installe le campement et une bougie neuve.")
            beat("Le feu crépite.") {
                set(FEU, 1)
                actor(MOUSSA, pose = Pose.ASSIS, face = Face.RIEUR)
            }
            beat("La nuit tombe sur la brousse.") {
                sky(3)
                actor(KOFI, 0.68f, Pose.ASSIS, Face.SURPRIS, L)
            }
            beat("La bougie fond doucement.") { set(BOUGIE, 1) }
            beat("Le feu n'est plus que braises.") {
                set(FEU, 2)
                actor(MOUSSA, pose = Pose.DORT)
            }
            beat("La bougie s'éteint : on entend un lion ronfler… non, c'est Tonton !") {
                set(BOUGIE, 2)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte("Le poussin du chien", Backdrop.BROUSSE) {
            actor(POULE, 0.3f, Pose.ASSIS, Face.CONTENT)
            thing(OEUF, 0.5f)
            beat("À l'aube, la poule cache son œuf dans les hautes herbes.")
            beat("À midi, le chien renifle partout.") {
                sky(1)
                actor(CHIEN, 0.8f, Pose.MARCHE, Face.SURPRIS, L)
            }
            beat("Toc ! L'œuf se fêle.") {
                set(OEUF, 1)
                actor(CHIEN, 0.75f, Pose.DEBOUT)
            }
            beat("Le soleil se couche, la poule couve toujours.") {
                sky(2)
                actor(CHIEN, pose = Pose.ASSIS)
            }
            beat("Un poussin sort, tout ébouriffé.") {
                set(OEUF, 2)
                actor(POULE, pose = Pose.DEBOUT, face = Face.RIEUR)
                actor(CHIEN, face = Face.RIEUR)
            }
            beat("La nuit, le chien monte la garde : c'est un peu son poussin, maintenant.") {
                sky(3)
                actor(POULE, pose = Pose.DORT)
            }
        },
        conte("Le vent de midi", Backdrop.BROUSSE) {
            actor(KOFI, 0.25f, Pose.MARCHE, Face.CONTENT)
            thing(CERF_VOLANT, 0.5f)
            thing(MANGUE, 0.8f, lift = 0.05f)
            beat("À l'aube, Kofi emporte un cerf-volant en pièces et une mangue.")
            beat("Il monte le cerf-volant sous un baobab.") {
                set(CERF_VOLANT, 1)
                actor(KOFI, pose = Pose.ASSIS)
            }
            beat("Petite pause : une bouchée de mangue.") {
                set(MANGUE, 1)
                actor(KOFI, face = Face.RIEUR)
            }
            beat("Midi : enfin du vent !") {
                sky(1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
            beat("Le cerf-volant monte très haut.") {
                set(CERF_VOLANT, 2)
                actor(KOFI, 0.3f, Pose.COURT, Face.RIEUR)
            }
            beat("Pendant ce temps, le singe a fini la mangue.") {
                set(MANGUE, 2)
                actor(SINGE, 0.7f, Pose.ASSIS, Face.RIEUR, L)
            }
        },
        conte("Le grand goûter", Backdrop.BROUSSE) {
            sky(1)
            actor(MAMIE, 0.15f, Pose.DEBOUT, Face.RIEUR)
            actor(KOFI, 0.88f, Pose.DEBOUT, Face.CONTENT, L)
            thing(PLAT, 0.35f)
            thing(GLACE, 0.55f, lift = 0.05f)
            thing(CADEAU, 0.72f)
            beat("Mamie apporte un goûter en brousse.")
            beat("La glace commence à fondre.") { set(GLACE, 1) }
            beat("Surprise : un cadeau pour Kofi, une flûte en bambou !") {
                set(CADEAU, 1)
                actor(KOFI, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat("On attaque les beignets.") {
                set(PLAT, 1)
                actor(KOFI, pose = Pose.ASSIS)
            }
            beat("La glace a fondu, tant pis.") {
                set(GLACE, 2)
                actor(MAMIE, face = Face.SURPRIS)
            }
            beat("Plat vide : le singe s'enfuit avec le papier du cadeau.") {
                set(PLAT, 2)
                actor(SINGE, 0.6f, Pose.COURT, Face.RIEUR, R)
            }
        },
        conte("La pompe inutile", Backdrop.BROUSSE) {
            actor(AWA, 0.2f, Pose.DEBOUT, Face.CONTENT)
            actor(KOFI, 0.85f, Pose.DEBOUT, Face.CONTENT, L)
            thing(BALLON, 0.38f)
            thing(CADEAU, 0.66f)
            beat("Au matin, Awa a un ballon, Kofi un cadeau.")
            beat("Kofi ouvre son cadeau : une pompe à vélo !") {
                set(CADEAU, 1)
                actor(KOFI, face = Face.RIEUR)
            }
            beat("Midi : grand match en brousse.") {
                sky(1)
                actor(AWA, pose = Pose.COURT, face = Face.RIEUR)
                actor(KOFI, pose = Pose.SAUTE)
            }
            beat("Le ballon finit sur une épine d'acacia.") {
                set(BALLON, 1)
                actor(AWA, pose = Pose.DEBOUT, face = Face.TRISTE)
            }
            beat("Le soir, Kofi sort fièrement sa pompe.") {
                sky(2)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.CONTENT)
            }
            beat("Mais une pompe ne répare pas un ballon crevé ! Ils en rient encore la nuit.") {
                sky(3)
                actor(AWA, pose = Pose.ASSIS, face = Face.RIEUR)
                actor(KOFI, pose = Pose.ASSIS, face = Face.RIEUR)
            }
        },
        conte("Le noyau de Mamie", Backdrop.COUR) {
            sky(1)
            actor(MAMIE, 0.2f, Pose.DEBOUT, Face.CONTENT)
            thing(CANARI, 0.45f)
            thing(MANGUE, 0.45f, lift = 0.22f)
            beat("Mamie cache une mangue sur son canari.")
            beat("Le singe tape dessus : le canari se fêle !") {
                set(CANARI, 1)
                leave(MAMIE)
                actor(SINGE, 0.7f, Pose.SAUTE, Face.RIEUR, L)
            }
            beat("Le soir, il revient avec un caillou.") {
                sky(2)
                actor(SINGE, 0.75f, Pose.DEBOUT)
            }
            beat("Crac ! Le canari se casse.") {
                set(CANARI, 2)
                thing(MANGUE, lift = 0f)
                actor(SINGE, 0.65f, Pose.SAUTE, Face.SURPRIS)
            }
            beat("Le singe croque la mangue, très fier.") {
                set(MANGUE, 1)
                actor(SINGE, 0.62f, Pose.ASSIS, Face.RIEUR)
            }
            beat("Il ne reste que le noyau : Mamie le plante. Un jour, un manguier !") {
                set(MANGUE, 2)
                actor(MAMIE, 0.2f, Pose.ASSIS, Face.RIEUR)
                leave(SINGE)
            }
        },
        conte("Le tambour de la nuit", Backdrop.COUR) {
            sky(3)
            actor(MOUSSA, 0.25f, Pose.ASSIS, Face.RIEUR)
            thing(TAMBOUR, 0.4f)
            thing(PLAT, 0.6f)
            thing(BOUGIE, 0.8f, lift = 0.08f)
            thing(FEU, 0.9f)
            beat("La nuit, Tonton Moussa sort son tambour et une bougie neuve.")
            beat("On partage les arachides.") {
                set(PLAT, 1)
                actor(AWA, 0.7f, Pose.ASSIS, Face.RIEUR)
            }
            beat("Boum boum : la bougie fond doucement.") { set(BOUGIE, 1) }
            beat("Plus une arachide !") {
                set(PLAT, 2)
                actor(AWA, face = Face.SURPRIS)
            }
            beat("La bougie est consumée.") {
                set(BOUGIE, 2)
                actor(AWA, pose = Pose.DORT)
            }
            beat("Alors on allume un feu, et le tambour continue jusqu'à l'aube !") {
                set(FEU, 1)
                actor(AWA, pose = Pose.SAUTE, face = Face.RIEUR)
            }
        },
        conte("La glace sous le seau", Backdrop.COUR) {
            actor(KOFI, 0.25f, Pose.DEBOUT, Face.RIEUR)
            thing(GLACE, 0.5f)
            thing(BALLON, 0.78f)
            beat("Au matin, Kofi cache une glace pour plus tard.")
            beat("Midi : il fait très chaud.") {
                sky(1)
                actor(KOFI, pose = Pose.ASSIS, face = Face.CONTENT)
            }
            beat("La glace commence à fondre en cachette.") {
                set(GLACE, 1)
                actor(CHAT, 0.6f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat("Pour patienter, Kofi joue… et crève son ballon.") {
                set(BALLON, 1)
                actor(KOFI, 0.7f, Pose.DEBOUT, Face.TRISTE)
            }
            beat("Le soir arrive : Kofi va chercher sa glace.") {
                sky(2)
                actor(KOFI, 0.3f, Pose.MARCHE, Face.CONTENT)
            }
            beat("Il ne reste qu'une flaque rose : le chat se lèche les moustaches.") {
                set(GLACE, 2)
                actor(KOFI, face = Face.SURPRIS)
                actor(CHAT, pose = Pose.ASSIS, face = Face.RIEUR)
            }
        },
        conte("La longue journée de Mamie", Backdrop.COUR) {
            sky(1)
            actor(MAMIE, 0.15f, Pose.DEBOUT, Face.CONTENT)
            thing(TISSU, 0.35f, lift = 0.1f)
            thing(CANARI, 0.58f)
            thing(PLAT, 0.8f)
            beat("Mamie a trois choses à faire aujourd'hui.")
            beat("D'abord, couper le pagne.") {
                set(TISSU, 1)
                actor(MAMIE, pose = Pose.ASSIS)
            }
            beat("Le chat saute sur le canari : il se fêle.") {
                set(CANARI, 1)
                actor(CHAT, 0.68f, Pose.SAUTE, Face.SURPRIS)
            }
            beat("Kofi goûte le plat en cachette.") {
                set(PLAT, 1)
                leave(CHAT)
                actor(KOFI, 0.92f, Pose.ASSIS, Face.RIEUR, L)
            }
            beat("Mamie a fini de coudre.") {
                set(TISSU, 2)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
            beat("Le plat est vide : Kofi dort, le ventre plein, enroulé dans le pagne neuf !") {
                set(PLAT, 2)
                actor(KOFI, pose = Pose.DORT)
                actor(MAMIE, face = Face.SURPRIS)
            }
        },
    )
