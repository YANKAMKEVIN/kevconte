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
import dev.kevin.kevconte.domain.model.ThingKind.CADEAU
import dev.kevin.kevconte.domain.model.ThingKind.CANARI
import dev.kevin.kevconte.domain.model.ThingKind.CERF_VOLANT
import dev.kevin.kevconte.domain.model.ThingKind.FEU
import dev.kevin.kevconte.domain.model.ThingKind.GLACE
import dev.kevin.kevconte.domain.model.ThingKind.MANGUIER
import dev.kevin.kevconte.domain.model.ThingKind.OEUF
import dev.kevin.kevconte.domain.model.ThingKind.PANIER
import dev.kevin.kevconte.domain.model.ThingKind.PLANTE
import dev.kevin.kevconte.domain.model.ThingKind.PLAT
import dev.kevin.kevconte.domain.model.ThingKind.TABOURET

/** Première veillée : la cour de Mamie. Contes courts, un indice à la fois. */
val TALES_1: List<Story> =
    listOf(
        conte("La journée d'Awa", Backdrop.COUR) {
            actor(AWA, 0.35f, Pose.DEBOUT, Face.CONTENT)
            beat("Le soleil se lève : Awa ouvre grand les yeux.")
            beat("À midi, Awa joue à la balle avec le chien.") {
                sky(1)
                actor(AWA, 0.3f, Pose.SAUTE, Face.RIEUR)
                actor(CHIEN, 0.7f, Pose.SAUTE, facing = L)
            }
            beat("Le soir, le chien s'endort… sur les pieds d'Awa !") {
                sky(2)
                actor(AWA, 0.4f, Pose.ASSIS, Face.SURPRIS)
                actor(CHIEN, 0.6f, Pose.DORT)
            }
        },
        conte("La glace de Kofi", Backdrop.COUR) {
            sky(1)
            actor(KOFI, 0.35f, Pose.DEBOUT, Face.RIEUR)
            thing(GLACE, 0.5f, lift = 0.3f)
            beat("Kofi s'achète une glace au bissap.")
            beat("Il fait si chaud qu'elle coule sur ses doigts.") {
                set(GLACE, 1)
                actor(KOFI, face = Face.SURPRIS)
            }
            beat("Il ne reste qu'une flaque rose… et un chat ravi.") {
                thing(GLACE, 0.6f, 2, 0f)
                actor(KOFI, 0.25f, Pose.ASSIS, Face.TRISTE)
                actor(CHAT, 0.8f, Pose.DEBOUT, Face.RIEUR, L)
            }
        },
        conte("La sieste de Tonton Moussa", Backdrop.COUR) {
            actor(MOUSSA, 0.45f, Pose.ASSIS, Face.CONTENT)
            thing(TABOURET, 0.75f)
            beat("À l'aube, Tonton Moussa s'assoit pour une petite sieste.")
            beat("À midi, il ferme un œil, puis l'autre.") {
                sky(1)
                actor(MOUSSA, pose = Pose.DORT)
            }
            beat("Le soir, il ronfle toujours.") {
                sky(2)
                actor(POULE, 0.8f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat("La nuit tombe : il se réveille et dit « Bonjour ! »") {
                sky(3)
                actor(MOUSSA, pose = Pose.DEBOUT, face = Face.RIEUR)
                actor(POULE, pose = Pose.DORT)
            }
        },
        conte("La chèvre et le canari", Backdrop.COUR) {
            actor(MAMIE, 0.2f, Pose.DEBOUT, Face.CONTENT)
            thing(CANARI, 0.55f)
            beat("Au matin, Mamie pose son canari d'eau fraîche.")
            beat("À midi, la chèvre s'approche, l'œil gourmand.") {
                sky(1)
                leave(MAMIE)
                actor(CHEVRE, 0.85f, Pose.MARCHE, Face.RIEUR, L)
            }
            beat("Bing ! Un coup de corne : le canari se fêle.") {
                set(CANARI, 1)
                actor(CHEVRE, 0.75f, Pose.SAUTE, Face.SURPRIS)
            }
            beat("Crac ! Le canari se casse… et la chèvre boit la flaque.") {
                set(CANARI, 2)
                actor(CHEVRE, 0.72f, Pose.DEBOUT, Face.RIEUR)
                actor(MAMIE, 0.15f, Pose.COURT, Face.SURPRIS, R)
            }
        },
        conte("Le poussin pressé", Backdrop.COUR) {
            actor(POULE, 0.3f, Pose.ASSIS, Face.CONTENT)
            thing(OEUF, 0.55f)
            beat("Au lever du jour, la poule couve son œuf.")
            beat("À midi, elle va boire un peu.") {
                sky(1)
                actor(POULE, 0.15f, Pose.MARCHE, facing = L)
            }
            beat("Toc toc ! L'œuf se fêle tout seul.") {
                set(OEUF, 1)
                actor(CHIEN, 0.8f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat("Le poussin sort… et suit le chien, qu'il prend pour sa mère !") {
                set(OEUF, 2)
                actor(CHIEN, 0.75f, Pose.MARCHE, Face.SURPRIS, R)
            }
        },
        conte("Le panier de mangues", Backdrop.COUR) {
            actor(KOFI, 0.72f, Pose.SAUTE, Face.CONTENT)
            thing(MANGUIER, 0.75f)
            thing(PANIER, 0.3f)
            beat("Au matin, Kofi grimpe dans le manguier.")
            beat("Une mangue tombe pile dans le panier.") {
                set(MANGUIER, 1)
                set(PANIER, 1)
            }
            beat("Puis deux, puis trois : panier plein !") {
                set(MANGUIER, 3)
                set(PANIER, 2)
                actor(KOFI, face = Face.RIEUR)
            }
            beat("Le soir, Kofi est toujours perché : il ne sait pas descendre !") {
                sky(2)
                actor(KOFI, face = Face.SURPRIS)
                actor(AWA, 0.25f, Pose.DEBOUT, Face.RIEUR)
            }
        },
        conte("Le cerf-volant", Backdrop.COUR) {
            actor(KOFI, 0.3f, Pose.ASSIS, Face.CONTENT)
            thing(CERF_VOLANT, 0.6f)
            beat("Au matin, Kofi étale les pièces de son cerf-volant.")
            beat("Awa l'aide à le monter.") {
                set(CERF_VOLANT, 1)
                actor(AWA, 0.8f, Pose.ASSIS, Face.RIEUR, L)
            }
            beat("À midi, le vent l'emporte dans le ciel !") {
                sky(1)
                set(CERF_VOLANT, 2)
                actor(KOFI, 0.35f, Pose.COURT, Face.RIEUR)
                actor(AWA, 0.7f, Pose.SAUTE)
            }
            beat("Le soir, il vole encore : personne ne veut rentrer.") {
                sky(2)
                actor(MAMIE, 0.85f, Pose.DEBOUT, Face.SURPRIS, L)
            }
        },
        conte("Les beignets d'anniversaire", Backdrop.COUR) {
            sky(1)
            actor(AWA, 0.25f, Pose.DEBOUT, Face.SURPRIS)
            thing(CADEAU, 0.5f)
            thing(PLAT, 0.75f, lift = 0.12f)
            thing(TABOURET, 0.75f)
            beat("C'est l'anniversaire d'Awa : un cadeau l'attend.")
            beat("Awa ouvre son cadeau : des perles de toutes les couleurs !") {
                set(CADEAU, 1)
                actor(AWA, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat("Tout le monde goûte les beignets.") {
                set(PLAT, 1)
                actor(KOFI, 0.9f, Pose.DEBOUT, Face.RIEUR, L)
            }
            beat("Le chien finit le plat… et lèche les doigts de Kofi.") {
                set(PLAT, 2)
                actor(CHIEN, 0.6f, Pose.SAUTE, Face.RIEUR, R)
                actor(KOFI, face = Face.SURPRIS)
            }
        },
        conte("La fleur de Kofi", Backdrop.COUR) {
            sky(1)
            actor(KOFI, 0.25f, Pose.ASSIS, Face.CONTENT)
            thing(PLANTE, 0.5f)
            thing(BALLON, 0.8f)
            beat("Kofi sème une graine, puis file jouer au ballon.")
            beat("Une pousse sort de terre !") {
                set(PLANTE, 1)
                actor(KOFI, 0.7f, Pose.SAUTE, Face.RIEUR)
            }
            beat("Pchhh ! Le ballon finit sur une épine.") {
                set(BALLON, 1)
                actor(KOFI, 0.75f, Pose.DEBOUT, Face.TRISTE)
            }
            beat("Pas grave : la fleur, elle, est magnifique.") {
                set(PLANTE, 2)
                actor(KOFI, 0.25f, Pose.ASSIS, Face.RIEUR)
            }
        },
        conte("Le feu de la veillée", Backdrop.COUR) {
            sky(2)
            actor(MOUSSA, 0.3f, Pose.DEBOUT, Face.CONTENT)
            thing(FEU, 0.6f)
            beat("Le soir, Tonton Moussa empile le bois.")
            beat("La nuit tombe : tout le monde attend le conte.") {
                sky(3)
                actor(AWA, 0.85f, Pose.ASSIS, Face.CONTENT, L)
            }
            beat("Le feu s'allume : place aux histoires !") {
                set(FEU, 1)
                actor(MOUSSA, pose = Pose.ASSIS, face = Face.RIEUR)
            }
            beat("Plus que des braises : tout le monde dort, sauf Tonton qui raconte encore.") {
                set(FEU, 2)
                actor(AWA, pose = Pose.DORT)
                actor(SINGE, 0.12f, Pose.DORT)
            }
        },
    )
