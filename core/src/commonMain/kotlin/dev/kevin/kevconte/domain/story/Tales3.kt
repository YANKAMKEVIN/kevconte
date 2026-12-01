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
import dev.kevin.kevconte.domain.model.ThingKind.PLANTE
import dev.kevin.kevconte.domain.model.ThingKind.PLAT
import dev.kevin.kevconte.domain.model.ThingKind.TISSU

/** Troisième veillée : le champ et la rivière. Plus d'image clouée pour s'appuyer. */
val TALES_3: List<Story> =
    listOf(
        conte("La poule et les pousses", Backdrop.CHAMP) {
            sky(1)
            actor(MAMIE, 0.2f, Pose.DEBOUT, Face.CONTENT)
            actor(POULE, 0.8f, Pose.ASSIS, facing = L)
            thing(PLANTE, 0.45f)
            thing(OEUF, 0.65f)
            beat("Mamie sème ses graines ; la poule couve juste à côté.")
            beat("Les pousses sortent de terre.") { set(PLANTE, 1) }
            beat("L'œuf de la poule se fêle.") {
                set(OEUF, 1)
                actor(POULE, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
            beat("Un poussin sort… et file droit vers les pousses !") {
                set(OEUF, 2)
                actor(MAMIE, pose = Pose.COURT, face = Face.SURPRIS)
            }
            beat("Trop tard pour lui : les fleurs sont déjà trop hautes.") {
                set(PLANTE, 2)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
                actor(POULE, pose = Pose.ASSIS, face = Face.RIEUR)
            }
        },
        conte("Les poissons de Tonton", Backdrop.RIVIERE) {
            sky(1)
            actor(MOUSSA, 0.25f, Pose.DEBOUT, Face.RIEUR)
            thing(PLAT, 0.5f)
            thing(FEU, 0.75f)
            beat("Tonton Moussa rapporte un plat plein de poissons.")
            beat("Kofi allume le feu pour les griller.") {
                set(FEU, 1)
                actor(KOFI, 0.9f, Pose.ASSIS, Face.CONTENT, L)
            }
            beat("Le soleil se couche ; ça sent bon jusqu'au village.") {
                sky(2)
                actor(CHAT, 0.6f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat("Tout le monde se régale.") {
                set(PLAT, 1)
                actor(MOUSSA, pose = Pose.ASSIS)
            }
            beat("Plus que des braises et des arêtes : le chat boude.") {
                set(FEU, 2)
                set(PLAT, 2)
                actor(CHAT, pose = Pose.ASSIS, face = Face.TRISTE)
            }
        },
        conte("La cueillette volante", Backdrop.CHAMP) {
            sky(1)
            actor(KOFI, 0.3f, Pose.ASSIS, Face.CONTENT)
            thing(CERF_VOLANT, 0.48f)
            thing(MANGUIER, 0.8f)
            beat("Kofi construit un cerf-volant sous le manguier.")
            beat("Le voilà monté !") {
                set(CERF_VOLANT, 1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
            beat("Il s'envole…") {
                set(CERF_VOLANT, 2)
                actor(KOFI, pose = Pose.COURT)
            }
            beat("…et décroche une mangue au passage !") {
                set(MANGUIER, 1)
                actor(KOFI, face = Face.SURPRIS)
            }
            beat("Puis une autre : Kofi vient d'inventer la cueillette volante.") {
                set(MANGUIER, 2)
                actor(KOFI, pose = Pose.SAUTE, face = Face.RIEUR)
            }
        },
        conte("Le pique-nique", Backdrop.RIVIERE) {
            sky(1)
            actor(AWA, 0.2f, Pose.ASSIS, Face.RIEUR)
            actor(KOFI, 0.8f, Pose.ASSIS, Face.RIEUR, L)
            thing(GLACE, 0.33f, lift = 0.22f)
            thing(BALLON, 0.6f)
            beat("Awa et Kofi pique-niquent au bord de la rivière.")
            beat("La glace d'Awa coule déjà.") { set(GLACE, 1) }
            beat("Le ballon tombe dans les roseaux : crevé !") {
                set(BALLON, 1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.TRISTE)
            }
            beat("Le soleil se couche sur l'eau.") {
                sky(2)
                actor(KOFI, pose = Pose.ASSIS, face = Face.CONTENT)
            }
            beat("La glace a fondu : les poissons font la fête.") {
                thing(GLACE, 0.4f, 2, 0f)
                actor(AWA, face = Face.SURPRIS)
            }
        },
        conte("L'anniversaire de Kofi", Backdrop.COUR) {
            sky(2)
            actor(KOFI, 0.2f, Pose.DEBOUT, Face.SURPRIS)
            thing(CADEAU, 0.38f)
            thing(PLAT, 0.62f, lift = 0.12f)
            thing(BOUGIE, 0.62f, lift = 0.25f)
            beat("Le soir de son anniversaire, Kofi attend ses amis.")
            beat("Il ouvre son cadeau : un tambour !") {
                set(CADEAU, 1)
                actor(KOFI, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat("La bougie du gâteau fond pendant les chansons.") {
                set(BOUGIE, 1)
                actor(AWA, 0.88f, Pose.DEBOUT, Face.RIEUR, L)
            }
            beat("Tout le monde goûte au gâteau.") {
                set(PLAT, 1)
                actor(KOFI, pose = Pose.DEBOUT)
            }
            beat("Plat vide, bougie éteinte : la chèvre a eu la dernière part.") {
                set(PLAT, 2)
                set(BOUGIE, 2)
                actor(CHEVRE, 0.82f, Pose.DEBOUT, Face.RIEUR, L)
                leave(AWA)
            }
        },
        conte("Le canari d'Awa", Backdrop.RIVIERE) {
            actor(AWA, 0.3f, Pose.MARCHE, Face.CONTENT)
            thing(CANARI, 0.52f, lift = 0f)
            beat("À l'aube, Awa va chercher de l'eau à la rivière.")
            beat("À midi, elle remplit son canari en chantant.") {
                sky(1)
                actor(AWA, pose = Pose.ASSIS, face = Face.RIEUR)
            }
            beat("Elle trébuche sur une racine : le canari se fêle.") {
                set(CANARI, 1)
                actor(AWA, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
            beat("Le soir, elle rentre doucement… très doucement.") {
                sky(2)
                actor(AWA, pose = Pose.MARCHE, face = Face.CONTENT)
            }
            beat("Arrivée, elle pose le canari… crac ! Mamie rit aux larmes.") {
                set(CANARI, 2)
                actor(MAMIE, 0.8f, Pose.DEBOUT, Face.RIEUR, L)
                actor(AWA, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
        },
        conte("Le maïs de Kofi", Backdrop.CHAMP) {
            sky(1)
            actor(KOFI, 0.25f, Pose.ASSIS, Face.CONTENT)
            thing(PLANTE, 0.5f)
            thing(PANIER, 0.78f)
            beat("Kofi sème du maïs.")
            beat("Les pousses sortent.") {
                set(PLANTE, 1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
            beat("Les plantes fleurissent.") { set(PLANTE, 2) }
            beat("La poule l'aide à récolter… en picorant la moitié.") {
                set(PANIER, 1)
                actor(POULE, 0.65f, Pose.DEBOUT, Face.RIEUR, R)
            }
            beat("Panier plein quand même : Kofi rentre, fier comme un roi.") {
                set(PANIER, 2)
                actor(KOFI, 0.3f, Pose.MARCHE, Face.RIEUR)
            }
        },
        conte("Le singe imitateur", Backdrop.BROUSSE) {
            sky(1)
            actor(AWA, 0.22f, Pose.ASSIS, Face.CONTENT)
            actor(SINGE, 0.62f, Pose.ASSIS, Face.SURPRIS, L)
            thing(MANGUE, 0.33f, lift = 0.2f)
            thing(MANGUIER, 0.82f)
            beat("Le singe regarde Awa qui tient une mangue.")
            beat("Awa croque sa mangue.") {
                set(MANGUE, 1)
                actor(AWA, face = Face.RIEUR)
            }
            beat("Le singe cueille une mangue pour faire pareil.") {
                set(MANGUIER, 1)
                actor(SINGE, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat("Awa a fini la sienne.") {
                set(MANGUE, 2)
                actor(SINGE, pose = Pose.ASSIS)
            }
            beat("Le singe en cueille une autre… et la lui offre !") {
                set(MANGUIER, 2)
                actor(SINGE, 0.45f, Pose.DEBOUT, Face.RIEUR)
                actor(AWA, face = Face.SURPRIS)
            }
        },
        conte("Le camp au bord de l'eau", Backdrop.RIVIERE) {
            sky(2)
            actor(KOFI, 0.2f, Pose.ASSIS, Face.CONTENT)
            thing(FEU, 0.5f)
            thing(PLAT, 0.75f)
            beat("Le soir, les enfants campent au bord de la rivière.")
            beat("Tonton Moussa allume le feu.") {
                set(FEU, 1)
                actor(MOUSSA, 0.88f, Pose.ASSIS, Face.RIEUR, L)
            }
            beat("La nuit tombe : on se raconte des histoires.") {
                sky(3)
                actor(KOFI, face = Face.SURPRIS)
            }
            beat("On partage les arachides grillées.") {
                set(PLAT, 1)
                actor(CHIEN, 0.65f, Pose.ASSIS, Face.RIEUR)
            }
            beat("Braises et plat vide : le chien ronfle, le ventre rond.") {
                set(FEU, 2)
                set(PLAT, 2)
                actor(CHIEN, pose = Pose.DORT)
                actor(KOFI, pose = Pose.DORT)
            }
        },
        conte("Le pot de fleurs", Backdrop.RIVIERE) {
            sky(1)
            actor(MAMIE, 0.2f, Pose.ASSIS, Face.CONTENT)
            thing(TISSU, 0.42f, lift = 0.1f)
            thing(CANARI, 0.72f)
            beat("Mamie prépare un pagne pour la fête, au bord de l'eau.")
            beat("Elle coupe le tissu.") { set(TISSU, 1) }
            beat("Kofi cogne le canari avec sa pagaie : fêlé !") {
                set(CANARI, 1)
                actor(KOFI, 0.88f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat("Le pagne est cousu.") {
                set(TISSU, 2)
                actor(MAMIE, face = Face.RIEUR)
            }
            beat("Le canari se casse : Mamie en fait… un pot de fleurs.") {
                set(CANARI, 2)
                actor(KOFI, face = Face.RIEUR)
                actor(MAMIE, pose = Pose.DEBOUT)
            }
        },
    )
