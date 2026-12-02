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
import dev.kevin.kevconte.domain.model.TaleId.BEIGNETS_ANNIVERSAIRE
import dev.kevin.kevconte.domain.model.TaleId.CERF_VOLANT_COUR
import dev.kevin.kevconte.domain.model.TaleId.CHEVRE_CANARI
import dev.kevin.kevconte.domain.model.TaleId.FEU_VEILLEE
import dev.kevin.kevconte.domain.model.TaleId.FLEUR_KOFI
import dev.kevin.kevconte.domain.model.TaleId.GLACE_KOFI
import dev.kevin.kevconte.domain.model.TaleId.JOURNEE_AWA
import dev.kevin.kevconte.domain.model.TaleId.PANIER_MANGUES
import dev.kevin.kevconte.domain.model.TaleId.POUSSIN_PRESSE
import dev.kevin.kevconte.domain.model.TaleId.SIESTE_MOUSSA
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
        conte(JOURNEE_AWA, Backdrop.COUR) {
            actor(AWA, 0.35f, Pose.DEBOUT, Face.CONTENT)
            beat()
            beat {
                sky(1)
                actor(AWA, 0.3f, Pose.SAUTE, Face.RIEUR)
                actor(CHIEN, 0.7f, Pose.SAUTE, facing = L)
            }
            beat {
                sky(2)
                actor(AWA, 0.4f, Pose.ASSIS, Face.SURPRIS)
                actor(CHIEN, 0.6f, Pose.DORT)
            }
        },
        conte(GLACE_KOFI, Backdrop.COUR) {
            sky(1)
            actor(KOFI, 0.35f, Pose.DEBOUT, Face.RIEUR)
            thing(GLACE, 0.5f, lift = 0.3f)
            beat()
            beat {
                set(GLACE, 1)
                actor(KOFI, face = Face.SURPRIS)
            }
            beat {
                thing(GLACE, 0.6f, 2, 0f)
                actor(KOFI, 0.25f, Pose.ASSIS, Face.TRISTE)
                actor(CHAT, 0.8f, Pose.DEBOUT, Face.RIEUR, L)
            }
        },
        conte(SIESTE_MOUSSA, Backdrop.COUR) {
            actor(MOUSSA, 0.45f, Pose.ASSIS, Face.CONTENT)
            thing(TABOURET, 0.75f)
            beat()
            beat {
                sky(1)
                actor(MOUSSA, pose = Pose.DORT)
            }
            beat {
                sky(2)
                actor(POULE, 0.8f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat {
                sky(3)
                actor(MOUSSA, pose = Pose.DEBOUT, face = Face.RIEUR)
                actor(POULE, pose = Pose.DORT)
            }
        },
        conte(CHEVRE_CANARI, Backdrop.COUR) {
            actor(MAMIE, 0.2f, Pose.DEBOUT, Face.CONTENT)
            thing(CANARI, 0.55f)
            beat()
            beat {
                sky(1)
                leave(MAMIE)
                actor(CHEVRE, 0.85f, Pose.MARCHE, Face.RIEUR, L)
            }
            beat {
                set(CANARI, 1)
                actor(CHEVRE, 0.75f, Pose.SAUTE, Face.SURPRIS)
            }
            beat {
                set(CANARI, 2)
                actor(CHEVRE, 0.72f, Pose.DEBOUT, Face.RIEUR)
                actor(MAMIE, 0.15f, Pose.COURT, Face.SURPRIS, R)
            }
        },
        conte(POUSSIN_PRESSE, Backdrop.COUR) {
            actor(POULE, 0.3f, Pose.ASSIS, Face.CONTENT)
            thing(OEUF, 0.55f)
            beat()
            beat {
                sky(1)
                actor(POULE, 0.15f, Pose.MARCHE, facing = L)
            }
            beat {
                set(OEUF, 1)
                actor(CHIEN, 0.8f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat {
                set(OEUF, 2)
                actor(CHIEN, 0.75f, Pose.MARCHE, Face.SURPRIS, R)
            }
        },
        conte(PANIER_MANGUES, Backdrop.COUR) {
            actor(KOFI, 0.72f, Pose.SAUTE, Face.CONTENT)
            thing(MANGUIER, 0.75f)
            thing(PANIER, 0.3f)
            beat()
            beat {
                set(MANGUIER, 1)
                set(PANIER, 1)
            }
            beat {
                set(MANGUIER, 3)
                set(PANIER, 2)
                actor(KOFI, face = Face.RIEUR)
            }
            beat {
                sky(2)
                actor(KOFI, face = Face.SURPRIS)
                actor(AWA, 0.25f, Pose.DEBOUT, Face.RIEUR)
            }
        },
        conte(CERF_VOLANT_COUR, Backdrop.COUR) {
            actor(KOFI, 0.3f, Pose.ASSIS, Face.CONTENT)
            thing(CERF_VOLANT, 0.6f)
            beat()
            beat {
                set(CERF_VOLANT, 1)
                actor(AWA, 0.8f, Pose.ASSIS, Face.RIEUR, L)
            }
            beat {
                sky(1)
                set(CERF_VOLANT, 2)
                actor(KOFI, 0.35f, Pose.COURT, Face.RIEUR)
                actor(AWA, 0.7f, Pose.SAUTE)
            }
            beat {
                sky(2)
                actor(MAMIE, 0.85f, Pose.DEBOUT, Face.SURPRIS, L)
            }
        },
        conte(BEIGNETS_ANNIVERSAIRE, Backdrop.COUR) {
            sky(1)
            actor(AWA, 0.25f, Pose.DEBOUT, Face.SURPRIS)
            thing(CADEAU, 0.5f)
            thing(PLAT, 0.75f, lift = 0.12f)
            thing(TABOURET, 0.75f)
            beat()
            beat {
                set(CADEAU, 1)
                actor(AWA, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat {
                set(PLAT, 1)
                actor(KOFI, 0.9f, Pose.DEBOUT, Face.RIEUR, L)
            }
            beat {
                set(PLAT, 2)
                actor(CHIEN, 0.6f, Pose.SAUTE, Face.RIEUR, R)
                actor(KOFI, face = Face.SURPRIS)
            }
        },
        conte(FLEUR_KOFI, Backdrop.COUR) {
            sky(1)
            actor(KOFI, 0.25f, Pose.ASSIS, Face.CONTENT)
            thing(PLANTE, 0.5f)
            thing(BALLON, 0.8f)
            beat()
            beat {
                set(PLANTE, 1)
                actor(KOFI, 0.7f, Pose.SAUTE, Face.RIEUR)
            }
            beat {
                set(BALLON, 1)
                actor(KOFI, 0.75f, Pose.DEBOUT, Face.TRISTE)
            }
            beat {
                set(PLANTE, 2)
                actor(KOFI, 0.25f, Pose.ASSIS, Face.RIEUR)
            }
        },
        conte(FEU_VEILLEE, Backdrop.COUR) {
            sky(2)
            actor(MOUSSA, 0.3f, Pose.DEBOUT, Face.CONTENT)
            thing(FEU, 0.6f)
            beat()
            beat {
                sky(3)
                actor(AWA, 0.85f, Pose.ASSIS, Face.CONTENT, L)
            }
            beat {
                set(FEU, 1)
                actor(MOUSSA, pose = Pose.ASSIS, face = Face.RIEUR)
            }
            beat {
                set(FEU, 2)
                actor(AWA, pose = Pose.DORT)
                actor(SINGE, 0.12f, Pose.DORT)
            }
        },
    )
