package dev.kevin.kevconte.domain.story

import dev.kevin.kevconte.domain.model.ActorKind.AWA
import dev.kevin.kevconte.domain.model.ActorKind.CHAT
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

/** Cinquième veillée : la rivière et la nuit. Six vignettes, et parfois le soleil ne bouge plus. */
val TALES_5: List<Story> =
    listOf(
        conte("La maman de Kofi", Backdrop.RIVIERE) {
            actor(POULE, 0.2f, Pose.COURT, Face.SURPRIS)
            thing(OEUF, 0.6f)
            beat("À l'aube, l'œuf de la poule roule jusqu'à la rivière.")
            beat("À midi, la poule le cherche en criant.") {
                sky(1)
                actor(POULE, 0.15f, Pose.DEBOUT, Face.TRISTE, L)
            }
            beat("Kofi le trouve dans les roseaux : il est déjà fêlé !") {
                set(OEUF, 1)
                actor(KOFI, 0.8f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat("Le soir, il le ramène en courant.") {
                sky(2)
                actor(KOFI, 0.5f, Pose.COURT, Face.CONTENT, L)
            }
            beat("Le poussin sort… dans les mains de Kofi.") {
                set(OEUF, 2)
                actor(KOFI, 0.75f, Pose.ASSIS, Face.RIEUR)
            }
            beat("Depuis cette nuit, le poussin croit que Kofi est sa maman.") {
                sky(3)
                actor(KOFI, pose = Pose.DORT)
            }
        },
        conte("Le dessert de Tonton", Backdrop.COUR) {
            sky(1)
            actor(MOUSSA, 0.2f, Pose.DEBOUT, Face.RIEUR)
            thing(FEU, 0.4f)
            thing(PLAT, 0.62f)
            thing(MANGUE, 0.85f, lift = 0.05f)
            beat("Tonton Moussa prépare un festin.")
            beat("Il allume le feu.") { set(FEU, 1) }
            beat("Il goûte la mangue du dessert, juste un peu.") {
                set(MANGUE, 1)
                actor(MOUSSA, 0.75f, face = Face.SURPRIS)
            }
            beat("Les invités attaquent le plat.") {
                set(PLAT, 1)
                actor(AWA, 0.55f, Pose.ASSIS, Face.RIEUR)
                actor(MOUSSA, 0.2f, face = Face.RIEUR)
            }
            beat("Le feu n'est plus que braises.") {
                set(FEU, 2)
                actor(AWA, face = Face.CONTENT)
            }
            beat("Plat vide, place au dessert… que Tonton a goûté jusqu'au noyau !") {
                set(PLAT, 2)
                set(MANGUE, 2)
                actor(AWA, face = Face.SURPRIS)
                actor(MOUSSA, pose = Pose.ASSIS)
            }
        },
        conte("Le cerf-volant de nuit", Backdrop.COUR) {
            sky(2)
            actor(AWA, 0.25f, Pose.DEBOUT, Face.CONTENT)
            thing(CERF_VOLANT, 0.5f)
            thing(BOUGIE, 0.8f, lift = 0.08f)
            beat("Le soir, Awa veut faire voler un cerf-volant sous les étoiles.")
            beat("Elle le monte avec Kofi.") {
                set(CERF_VOLANT, 1)
                actor(KOFI, 0.68f, Pose.ASSIS, Face.RIEUR, L)
                actor(AWA, pose = Pose.ASSIS)
            }
            beat("La nuit tombe.") { sky(3) }
            beat("La bougie fond pendant qu'ils vérifient les nœuds.") { set(BOUGIE, 1) }
            beat("Le cerf-volant monte dans le noir.") {
                set(CERF_VOLANT, 2)
                actor(AWA, pose = Pose.COURT, face = Face.RIEUR)
                actor(KOFI, pose = Pose.SAUTE)
            }
            beat("La bougie est consumée : on ne voit plus rien, mais on l'entend claquer !") {
                set(BOUGIE, 2)
                actor(AWA, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
        },
        conte("Les beignets de l'aube", Backdrop.COUR) {
            actor(MAMIE, 0.25f, Pose.DEBOUT, Face.CONTENT)
            thing(FEU, 0.48f)
            thing(PLAT, 0.75f, lift = 0.05f)
            beat("À l'aube, Mamie pose un plat de beignets près du foyer.")
            beat("Elle allume le feu pour le thé.") {
                set(FEU, 1)
                actor(MAMIE, pose = Pose.ASSIS)
            }
            beat("Midi : les voisins arrivent.") {
                sky(1)
                actor(MOUSSA, 0.9f, Pose.MARCHE, Face.RIEUR, L)
            }
            beat("Chacun prend un beignet.") {
                set(PLAT, 1)
                actor(MOUSSA, pose = Pose.DEBOUT)
            }
            beat("Le feu s'éteint doucement.") {
                set(FEU, 2)
                actor(KOFI, 0.62f, Pose.ASSIS, Face.RIEUR)
            }
            beat("Plat vide : Mamie n'en a pas mangé un seul ! Elle rit quand même.") {
                set(PLAT, 2)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte("La bataille d'eau", Backdrop.RIVIERE) {
            sky(1)
            actor(AWA, 0.15f, Pose.DEBOUT, Face.RIEUR)
            actor(KOFI, 0.88f, Pose.DEBOUT, Face.RIEUR, L)
            thing(GLACE, 0.3f, lift = 0.25f)
            thing(BALLON, 0.5f)
            thing(CANARI, 0.7f)
            beat("Jour de fête au bord de la rivière.")
            beat("Le ballon crève sur un roseau.") {
                set(BALLON, 1)
                actor(KOFI, face = Face.TRISTE)
            }
            beat("La glace fond dans la main d'Awa.") {
                set(GLACE, 1)
                actor(AWA, face = Face.SURPRIS)
            }
            beat("Kofi cogne le canari avec sa pagaie.") {
                set(CANARI, 1)
                actor(KOFI, 0.82f, Pose.SAUTE, Face.SURPRIS)
            }
            beat("La glace a fondu.") {
                thing(GLACE, 0.28f, 2, 0f)
                actor(AWA, pose = Pose.ASSIS, face = Face.TRISTE)
            }
            beat("Le canari se casse : la fête finit en grande bataille d'eau !") {
                set(CANARI, 2)
                actor(AWA, pose = Pose.SAUTE, face = Face.RIEUR)
                actor(KOFI, pose = Pose.SAUTE, face = Face.RIEUR)
            }
        },
        conte("Awa la gourmande", Backdrop.CHAMP) {
            sky(1)
            actor(AWA, 0.2f, Pose.ASSIS, Face.CONTENT)
            thing(MANGUE, 0.3f, lift = 0.2f)
            thing(PANIER, 0.5f)
            thing(MANGUIER, 0.8f)
            beat("Mamie a un manguier ; Awa, une mangue de côté.")
            beat("Kofi cueille une mangue pour le panier.") {
                set(MANGUIER, 1)
                set(PANIER, 1)
                actor(KOFI, 0.7f, Pose.SAUTE, Face.RIEUR)
            }
            beat("Awa croque la mangue qu'elle avait gardée.") {
                set(MANGUE, 1)
                actor(AWA, face = Face.RIEUR)
            }
            beat("Le singe cueille la suivante.") {
                set(MANGUIER, 2)
                actor(SINGE, 0.92f, Pose.ASSIS, Face.RIEUR, L)
            }
            beat("La dernière va dans le panier : plein !") {
                set(MANGUIER, 3)
                set(PANIER, 2)
                actor(KOFI, 0.65f, Pose.DEBOUT)
            }
            beat("Awa a fini la sienne… et regarde le panier, gourmande.") {
                set(MANGUE, 2)
                actor(AWA, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
        },
        conte("La veillée du tambour", Backdrop.COUR) {
            sky(2)
            actor(MAMIE, 0.2f, Pose.ASSIS, Face.CONTENT)
            thing(BOUGIE, 0.35f, lift = 0.08f)
            thing(FEU, 0.6f)
            thing(TAMBOUR, 0.85f)
            beat("Le soir, Mamie allume une bougie neuve : le village se réunit.")
            beat("On allume le grand feu.") {
                set(FEU, 1)
                actor(MOUSSA, 0.8f, Pose.ASSIS, Face.RIEUR, L)
            }
            beat("Il fait nuit noire.") { sky(3) }
            beat("La bougie de Mamie a fondu de moitié.") {
                set(BOUGIE, 1)
                actor(MAMIE, face = Face.SURPRIS)
            }
            beat("Le feu n'est plus que braises.") {
                set(FEU, 2)
                actor(KOFI, 0.5f, Pose.DORT)
            }
            beat("La bougie est consumée, mais le tambour continue jusqu'à l'aube.") {
                set(BOUGIE, 2)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte("Le ballon et les mangues", Backdrop.CHAMP) {
            sky(1)
            actor(KOFI, 0.3f, Pose.DEBOUT, Face.CONTENT)
            thing(BALLON, 0.5f)
            thing(MANGUIER, 0.8f)
            beat("Kofi joue au ballon sous le manguier.")
            beat("Le ballon fait tomber une mangue !") {
                set(MANGUIER, 1)
                actor(KOFI, pose = Pose.SAUTE, face = Face.SURPRIS)
            }
            beat("Puis une deuxième !") {
                set(MANGUIER, 2)
                actor(KOFI, face = Face.RIEUR)
            }
            beat("Le soir, Kofi vise exprès.") {
                sky(2)
                actor(KOFI, 0.4f, Pose.DEBOUT)
            }
            beat("Mais le ballon crève sur une branche.") {
                set(BALLON, 1)
                actor(KOFI, face = Face.TRISTE)
            }
            beat("Alors Kofi grimpe : la dernière mangue est pour lui.") {
                set(MANGUIER, 3)
                actor(KOFI, 0.72f, Pose.SAUTE, Face.RIEUR)
            }
        },
        conte("Le cadeau des mariés", Backdrop.MARCHE) {
            actor(MAMIE, 0.2f, Pose.ASSIS, Face.CONTENT)
            thing(TISSU, 0.4f, lift = 0.1f)
            thing(CADEAU, 0.75f)
            beat("À l'aube, Mamie doit coudre la robe d'une mariée.")
            beat("Elle coupe le tissu.") { set(TISSU, 1) }
            beat("À midi, Awa garde le cadeau des mariés.") {
                sky(1)
                actor(AWA, 0.88f, Pose.ASSIS, Face.CONTENT, L)
            }
            beat("La robe est cousue.") {
                set(TISSU, 2)
                actor(MAMIE, face = Face.RIEUR)
            }
            beat("Le soir, la fête commence.") {
                sky(2)
                actor(AWA, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat("La mariée ouvre le cadeau : du fil et une aiguille, au cas où !") {
                set(CADEAU, 1)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte("Piou dans le noir", Backdrop.COUR) {
            sky(3)
            actor(MAMIE, 0.2f, Pose.ASSIS, Face.CONTENT)
            thing(BOUGIE, 0.38f, lift = 0.08f)
            thing(OEUF, 0.6f)
            thing(PLAT, 0.82f)
            beat("Une nuit, Mamie veille sur l'œuf de la poule.")
            beat("Elle grignote quelques arachides.") {
                set(PLAT, 1)
                actor(CHAT, 0.92f, Pose.DORT, facing = L)
            }
            beat("La bougie fond.") { set(BOUGIE, 1) }
            beat("Toc… l'œuf se fêle !") {
                set(OEUF, 1)
                actor(MAMIE, face = Face.SURPRIS)
            }
            beat("Plus d'arachides : Mamie se ronge les ongles.") {
                set(PLAT, 2)
                actor(MAMIE, face = Face.TRISTE)
            }
            beat("Le poussin sort pile quand la bougie s'éteint : « Piou ! » dans le noir.") {
                set(OEUF, 2)
                set(BOUGIE, 2)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
    )
