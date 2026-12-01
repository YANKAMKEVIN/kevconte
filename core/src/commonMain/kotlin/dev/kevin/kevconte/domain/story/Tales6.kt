package dev.kevin.kevconte.domain.story

import dev.kevin.kevconte.domain.model.ActorKind.AWA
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
import dev.kevin.kevconte.domain.model.ThingKind.PLANTE
import dev.kevin.kevconte.domain.model.ThingKind.PLAT
import dev.kevin.kevconte.domain.model.ThingKind.TISSU

/** Sixième veillée : la grande veillée. Sept vignettes, tous les indices se mêlent. */
val TALES_6: List<Story> =
    listOf(
        conte("La grande journée de Kofi", Backdrop.CHAMP) {
            actor(KOFI, 0.25f, Pose.DEBOUT, Face.RIEUR)
            thing(CERF_VOLANT, 0.5f)
            thing(MANGUE, 0.8f, lift = 0.05f)
            beat("Kofi se lève avec un plan : faire voler un cerf-volant.")
            beat("Il le monte avant même le petit déjeuner.") {
                set(CERF_VOLANT, 1)
                actor(KOFI, pose = Pose.ASSIS)
            }
            beat("Petit déjeuner : une bouchée de mangue.") {
                set(MANGUE, 1)
                actor(KOFI, face = Face.CONTENT)
            }
            beat("À midi, toujours pas de vent.") {
                sky(1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.TRISTE)
            }
            beat("Il finit sa mangue en attendant.") {
                set(MANGUE, 2)
                actor(KOFI, pose = Pose.ASSIS)
            }
            beat("Le soir, une brise se lève !") {
                sky(2)
                actor(KOFI, pose = Pose.SAUTE, face = Face.SURPRIS)
            }
            beat("Le cerf-volant s'envole… et Kofi s'endort, la ficelle à la main.") {
                set(CERF_VOLANT, 2)
                actor(KOFI, pose = Pose.DORT, face = Face.CONTENT)
            }
        },
        conte("Mamie au marché", Backdrop.MARCHE) {
            actor(MAMIE, 0.2f, Pose.MARCHE, Face.CONTENT)
            thing(CANARI, 0.45f)
            thing(PANIER, 0.75f)
            beat("À l'aube, Mamie part vendre ses canaris.")
            beat("Elle achète des tomates en chemin.") {
                set(PANIER, 1)
                actor(MAMIE, pose = Pose.DEBOUT)
            }
            beat("Midi : le marché déborde de monde.") {
                sky(1)
                actor(MOUSSA, 0.9f, Pose.DEBOUT, Face.RIEUR, L)
            }
            beat("Le chien bouscule l'étal : le canari se fêle.") {
                set(CANARI, 1)
                actor(CHIEN, 0.6f, Pose.COURT, Face.SURPRIS)
            }
            beat("Elle remplit son panier d'oignons.") {
                set(PANIER, 2)
                leave(CHIEN)
            }
            beat("Le soir, elle rentre, fatiguée.") {
                sky(2)
                leave(MOUSSA)
                actor(MAMIE, pose = Pose.MARCHE, face = Face.TRISTE)
            }
            beat("Elle s'assoit… sur le canari. Crac ! Elle rit aux larmes.") {
                set(CANARI, 2)
                actor(MAMIE, 0.4f, Pose.ASSIS, Face.RIEUR)
            }
        },
        conte("Le poussin astronome", Backdrop.COUR) {
            sky(1)
            actor(AWA, 0.15f, Pose.ASSIS, Face.CONTENT)
            actor(KOFI, 0.85f, Pose.ASSIS, Face.CONTENT, L)
            thing(OEUF, 0.32f)
            thing(BALLON, 0.5f)
            thing(CERF_VOLANT, 0.68f)
            beat("Awa surveille un œuf ; Kofi a un cerf-volant à monter.")
            beat("Le cerf-volant est prêt.") {
                set(CERF_VOLANT, 1)
                actor(KOFI, face = Face.RIEUR)
            }
            beat("L'œuf se fêle !") {
                set(OEUF, 1)
                actor(AWA, face = Face.SURPRIS)
            }
            beat("Kofi recule… et marche sur le ballon. Pchhh.") {
                set(BALLON, 1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
            beat("Le cerf-volant décolle.") {
                set(CERF_VOLANT, 2)
                actor(KOFI, pose = Pose.COURT, face = Face.RIEUR)
            }
            beat("Le poussin sort de l'œuf…") {
                set(OEUF, 2)
                actor(AWA, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
            beat("…et passe la soirée le bec en l'air, à regarder le cerf-volant.") {
                sky(2)
                actor(AWA, pose = Pose.ASSIS)
            }
        },
        conte("La fête au village", Backdrop.COUR) {
            sky(2)
            actor(MAMIE, 0.2f, Pose.DEBOUT, Face.CONTENT)
            thing(CADEAU, 0.4f)
            thing(PLAT, 0.62f, lift = 0.05f)
            thing(BOUGIE, 0.84f, lift = 0.08f)
            beat("Le soir de la fête, tout est prêt.")
            beat("Mamie ouvre le cadeau du village : un tambour tout neuf !") {
                set(CADEAU, 1)
                actor(MAMIE, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat("La nuit tombe : on danse.") {
                sky(3)
                actor(AWA, 0.75f, Pose.SAUTE, Face.RIEUR, L)
                actor(MAMIE, pose = Pose.DEBOUT)
            }
            beat("On mange.") {
                set(PLAT, 1)
                actor(AWA, pose = Pose.ASSIS)
            }
            beat("Les bougies fondent.") { set(BOUGIE, 1) }
            beat("Le plat est vide.") {
                set(PLAT, 2)
                actor(AWA, pose = Pose.DORT)
            }
            beat("Bougies consumées : Mamie, elle, danse encore !") {
                set(BOUGIE, 2)
                actor(MAMIE, pose = Pose.SAUTE, face = Face.RIEUR)
            }
        },
        conte("Le singe voleur", Backdrop.CHAMP) {
            sky(1)
            actor(AWA, 0.25f, Pose.DEBOUT, Face.CONTENT)
            actor(SINGE, 0.9f, Pose.ASSIS, Face.RIEUR, L)
            thing(MANGUE, 0.45f, lift = 0.12f)
            thing(PANIER, 0.12f)
            thing(MANGUIER, 0.75f)
            beat("Le singe guette le manguier d'Awa.")
            beat("Awa cueille une mangue pour son panier.") {
                set(MANGUIER, 1)
                set(PANIER, 1)
                actor(AWA, 0.6f, Pose.SAUTE)
            }
            beat("Le singe croque la mangue qu'Awa avait posée sur le mur.") {
                set(MANGUE, 1)
                actor(SINGE, 0.5f, Pose.ASSIS, Face.RIEUR)
            }
            beat("Il cueille la suivante en cachette.") {
                set(MANGUIER, 2)
                actor(SINGE, 0.85f, Pose.SAUTE)
                actor(AWA, 0.25f, Pose.DEBOUT, Face.SURPRIS)
            }
            beat("Il dévore celle du mur jusqu'au noyau.") {
                set(MANGUE, 2)
                actor(SINGE, 0.55f, Pose.ASSIS)
            }
            beat("Awa cueille la dernière : panier plein.") {
                set(MANGUIER, 3)
                set(PANIER, 2)
                actor(AWA, 0.7f, Pose.SAUTE, Face.RIEUR)
            }
            beat("Le soir, le singe a le ventre si rond qu'il ne peut plus grimper !") {
                sky(2)
                actor(SINGE, 0.5f, Pose.ASSIS, Face.TRISTE)
                actor(AWA, 0.25f, Pose.DEBOUT, Face.RIEUR)
            }
        },
        conte("La glace grillée", Backdrop.COUR) {
            actor(KOFI, 0.2f, Pose.DEBOUT, Face.RIEUR)
            actor(MOUSSA, 0.85f, Pose.DEBOUT, Face.CONTENT, L)
            thing(GLACE, 0.33f, lift = 0.28f)
            thing(FEU, 0.62f)
            beat("Au matin, Kofi rapporte une glace ; Tonton prépare le feu.")
            beat("Le feu crépite.") {
                set(FEU, 1)
                actor(MOUSSA, pose = Pose.ASSIS)
            }
            beat("Kofi s'approche trop près : sa glace coule.") {
                set(GLACE, 1)
                actor(KOFI, 0.45f, face = Face.SURPRIS)
                thing(GLACE, 0.5f)
            }
            beat("Midi : il fait de plus en plus chaud.") {
                sky(1)
                actor(KOFI, 0.3f, Pose.ASSIS, Face.CONTENT)
                thing(GLACE, 0.4f)
            }
            beat("Plus de glace du tout.") {
                thing(GLACE, 0.4f, 2, 0f)
                actor(KOFI, face = Face.TRISTE)
            }
            beat("Le feu s'éteint en braises.") {
                set(FEU, 2)
                actor(MOUSSA, pose = Pose.DORT)
            }
            beat("Le soir, Kofi demande à Tonton une glace… grillée !") {
                sky(2)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.RIEUR)
                actor(MOUSSA, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
        },
        conte("Le pagne mouillé", Backdrop.RIVIERE) {
            actor(MAMIE, 0.15f, Pose.ASSIS, Face.CONTENT)
            actor(AWA, 0.85f, Pose.ASSIS, Face.CONTENT, L)
            thing(TISSU, 0.38f, lift = 0.1f)
            thing(CANARI, 0.62f)
            beat("À l'aube, Mamie et Awa vont coudre au bord de la rivière.")
            beat("Le tissu est coupé.") { set(TISSU, 1) }
            beat("Le canari d'eau se fêle sur un caillou.") {
                set(CANARI, 1)
                actor(AWA, face = Face.SURPRIS)
            }
            beat("Midi : pause à l'ombre.") {
                sky(1)
                actor(AWA, pose = Pose.DORT)
            }
            beat("Le pagne est cousu.") {
                set(TISSU, 2)
                actor(MAMIE, face = Face.RIEUR)
            }
            beat("Le canari se casse : tout est trempé.") {
                set(CANARI, 2)
                actor(AWA, pose = Pose.SAUTE, face = Face.SURPRIS)
            }
            beat("Le soir, Awa porte le pagne… mouillé, mais magnifique.") {
                sky(2)
                actor(AWA, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte("La nuit de la poule", Backdrop.COUR) {
            sky(3)
            actor(POULE, 0.2f, Pose.ASSIS, Face.SURPRIS)
            thing(OEUF, 0.36f)
            thing(FEU, 0.58f)
            thing(BOUGIE, 0.82f, lift = 0.08f)
            beat("Cette nuit, la poule ne dort pas : son œuf va éclore.")
            beat("Tonton allume un feu pour la réchauffer.") {
                set(FEU, 1)
                actor(MOUSSA, 0.72f, Pose.ASSIS, Face.CONTENT, L)
            }
            beat("Mamie veille à la lueur d'une bougie qui fond.") {
                set(BOUGIE, 1)
                actor(MAMIE, 0.92f, Pose.ASSIS, Face.CONTENT, L)
            }
            beat("L'œuf se fêle.") {
                set(OEUF, 1)
                actor(MOUSSA, face = Face.SURPRIS)
            }
            beat("Le feu baisse.") {
                set(FEU, 2)
                actor(MOUSSA, pose = Pose.DORT)
            }
            beat("La bougie s'éteint.") {
                set(BOUGIE, 2)
                actor(MAMIE, pose = Pose.DORT)
            }
            beat("Le poussin sort dans le noir… la seule réveillée, c'est la poule !") {
                set(OEUF, 2)
                actor(POULE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte("Le grand match", Backdrop.CHAMP) {
            sky(1)
            actor(KOFI, 0.2f, Pose.COURT, Face.RIEUR)
            actor(MAMIE, 0.9f, Pose.DEBOUT, Face.CONTENT, L)
            thing(BALLON, 0.4f)
            thing(GLACE, 0.6f, lift = 0.05f)
            thing(PLAT, 0.78f, lift = 0.05f)
            beat("Grand match de la cour contre le champ !")
            beat("Mamie sert des beignets aux joueurs.") {
                set(PLAT, 1)
                actor(KOFI, 0.5f, Pose.DEBOUT)
            }
            beat("La glace de l'arbitre commence à fondre.") {
                set(GLACE, 1)
                actor(CHEVRE, 0.3f, Pose.DEBOUT, Face.SURPRIS)
            }
            beat("Le ballon crève sur le poteau.") {
                set(BALLON, 1)
                actor(KOFI, face = Face.TRISTE)
            }
            beat("Le soir, on cherche un autre ballon.") {
                sky(2)
                actor(KOFI, 0.2f, Pose.MARCHE, Face.CONTENT)
            }
            beat("La glace a fondu.") {
                set(GLACE, 2)
                actor(CHEVRE, face = Face.RIEUR)
            }
            beat("Plus de beignets : on rejoue demain, avec une calebasse pour ballon.") {
                set(PLAT, 2)
                actor(KOFI, pose = Pose.SAUTE, face = Face.RIEUR)
            }
        },
        conte("Le dernier conte", Backdrop.COUR) {
            sky(1)
            actor(AWA, 0.12f, Pose.DEBOUT, Face.CONTENT)
            thing(PLANTE, 0.28f)
            thing(CADEAU, 0.45f)
            thing(CANARI, 0.65f)
            thing(MANGUE, 0.85f, lift = 0.05f)
            beat("Le dernier conte : celui de toute la cour.")
            beat("La plante de Kofi sort de terre.") {
                set(PLANTE, 1)
                actor(KOFI, 0.5f, Pose.ASSIS, Face.RIEUR)
            }
            beat("Awa ouvre son cadeau.") {
                set(CADEAU, 1)
                actor(AWA, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat("La chèvre cogne le canari.") {
                set(CANARI, 1)
                actor(CHEVRE, 0.75f, Pose.SAUTE, Face.SURPRIS)
            }
            beat("Mamie croque la mangue.") {
                set(MANGUE, 1)
                leave(CHEVRE)
                actor(MAMIE, 0.92f, Pose.DEBOUT, Face.RIEUR, L)
            }
            beat("La plante fleurit.") {
                set(PLANTE, 2)
                actor(KOFI, pose = Pose.SAUTE)
            }
            beat("Canari cassé, mangue finie… Le griot dit « Cric ! » : à toi de dire « Crac ! »") {
                set(CANARI, 2)
                set(MANGUE, 2)
                actor(AWA, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
    )
