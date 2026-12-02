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
import dev.kevin.kevconte.domain.model.TaleId.DERNIER_CONTE
import dev.kevin.kevconte.domain.model.TaleId.FETE_VILLAGE
import dev.kevin.kevconte.domain.model.TaleId.GLACE_GRILLEE
import dev.kevin.kevconte.domain.model.TaleId.GRANDE_JOURNEE_KOFI
import dev.kevin.kevconte.domain.model.TaleId.GRAND_MATCH
import dev.kevin.kevconte.domain.model.TaleId.MAMIE_MARCHE
import dev.kevin.kevconte.domain.model.TaleId.NUIT_POULE
import dev.kevin.kevconte.domain.model.TaleId.PAGNE_MOUILLE
import dev.kevin.kevconte.domain.model.TaleId.POUSSIN_ASTRONOME
import dev.kevin.kevconte.domain.model.TaleId.SINGE_VOLEUR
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
        conte(GRANDE_JOURNEE_KOFI, Backdrop.CHAMP) {
            actor(KOFI, 0.25f, Pose.DEBOUT, Face.RIEUR)
            thing(CERF_VOLANT, 0.5f)
            thing(MANGUE, 0.8f, lift = 0.05f)
            beat()
            beat {
                set(CERF_VOLANT, 1)
                actor(KOFI, pose = Pose.ASSIS)
            }
            beat {
                set(MANGUE, 1)
                actor(KOFI, face = Face.CONTENT)
            }
            beat {
                sky(1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.TRISTE)
            }
            beat {
                set(MANGUE, 2)
                actor(KOFI, pose = Pose.ASSIS)
            }
            beat {
                sky(2)
                actor(KOFI, pose = Pose.SAUTE, face = Face.SURPRIS)
            }
            beat {
                set(CERF_VOLANT, 2)
                actor(KOFI, pose = Pose.DORT, face = Face.CONTENT)
            }
        },
        conte(MAMIE_MARCHE, Backdrop.MARCHE) {
            actor(MAMIE, 0.2f, Pose.MARCHE, Face.CONTENT)
            thing(CANARI, 0.45f)
            thing(PANIER, 0.75f)
            beat()
            beat {
                set(PANIER, 1)
                actor(MAMIE, pose = Pose.DEBOUT)
            }
            beat {
                sky(1)
                actor(MOUSSA, 0.9f, Pose.DEBOUT, Face.RIEUR, L)
            }
            beat {
                set(CANARI, 1)
                actor(CHIEN, 0.6f, Pose.COURT, Face.SURPRIS)
            }
            beat {
                set(PANIER, 2)
                leave(CHIEN)
            }
            beat {
                sky(2)
                leave(MOUSSA)
                actor(MAMIE, pose = Pose.MARCHE, face = Face.TRISTE)
            }
            beat {
                set(CANARI, 2)
                actor(MAMIE, 0.4f, Pose.ASSIS, Face.RIEUR)
            }
        },
        conte(POUSSIN_ASTRONOME, Backdrop.COUR) {
            sky(1)
            actor(AWA, 0.15f, Pose.ASSIS, Face.CONTENT)
            actor(KOFI, 0.85f, Pose.ASSIS, Face.CONTENT, L)
            thing(OEUF, 0.32f)
            thing(BALLON, 0.5f)
            thing(CERF_VOLANT, 0.68f)
            beat()
            beat {
                set(CERF_VOLANT, 1)
                actor(KOFI, face = Face.RIEUR)
            }
            beat {
                set(OEUF, 1)
                actor(AWA, face = Face.SURPRIS)
            }
            beat {
                set(BALLON, 1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
            beat {
                set(CERF_VOLANT, 2)
                actor(KOFI, pose = Pose.COURT, face = Face.RIEUR)
            }
            beat {
                set(OEUF, 2)
                actor(AWA, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
            beat {
                sky(2)
                actor(AWA, pose = Pose.ASSIS)
            }
        },
        conte(FETE_VILLAGE, Backdrop.COUR) {
            sky(2)
            actor(MAMIE, 0.2f, Pose.DEBOUT, Face.CONTENT)
            thing(CADEAU, 0.4f)
            thing(PLAT, 0.62f, lift = 0.05f)
            thing(BOUGIE, 0.84f, lift = 0.08f)
            beat()
            beat {
                set(CADEAU, 1)
                actor(MAMIE, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat {
                sky(3)
                actor(AWA, 0.75f, Pose.SAUTE, Face.RIEUR, L)
                actor(MAMIE, pose = Pose.DEBOUT)
            }
            beat {
                set(PLAT, 1)
                actor(AWA, pose = Pose.ASSIS)
            }
            beat { set(BOUGIE, 1) }
            beat {
                set(PLAT, 2)
                actor(AWA, pose = Pose.DORT)
            }
            beat {
                set(BOUGIE, 2)
                actor(MAMIE, pose = Pose.SAUTE, face = Face.RIEUR)
            }
        },
        conte(SINGE_VOLEUR, Backdrop.CHAMP) {
            sky(1)
            actor(AWA, 0.25f, Pose.DEBOUT, Face.CONTENT)
            actor(SINGE, 0.9f, Pose.ASSIS, Face.RIEUR, L)
            thing(MANGUE, 0.45f, lift = 0.12f)
            thing(PANIER, 0.12f)
            thing(MANGUIER, 0.75f)
            beat()
            beat {
                set(MANGUIER, 1)
                set(PANIER, 1)
                actor(AWA, 0.6f, Pose.SAUTE)
            }
            beat {
                set(MANGUE, 1)
                actor(SINGE, 0.5f, Pose.ASSIS, Face.RIEUR)
            }
            beat {
                set(MANGUIER, 2)
                actor(SINGE, 0.85f, Pose.SAUTE)
                actor(AWA, 0.25f, Pose.DEBOUT, Face.SURPRIS)
            }
            beat {
                set(MANGUE, 2)
                actor(SINGE, 0.55f, Pose.ASSIS)
            }
            beat {
                set(MANGUIER, 3)
                set(PANIER, 2)
                actor(AWA, 0.7f, Pose.SAUTE, Face.RIEUR)
            }
            beat {
                sky(2)
                actor(SINGE, 0.5f, Pose.ASSIS, Face.TRISTE)
                actor(AWA, 0.25f, Pose.DEBOUT, Face.RIEUR)
            }
        },
        conte(GLACE_GRILLEE, Backdrop.COUR) {
            actor(KOFI, 0.2f, Pose.DEBOUT, Face.RIEUR)
            actor(MOUSSA, 0.85f, Pose.DEBOUT, Face.CONTENT, L)
            thing(GLACE, 0.33f, lift = 0.28f)
            thing(FEU, 0.62f)
            beat()
            beat {
                set(FEU, 1)
                actor(MOUSSA, pose = Pose.ASSIS)
            }
            beat {
                set(GLACE, 1)
                actor(KOFI, 0.45f, face = Face.SURPRIS)
                thing(GLACE, 0.5f)
            }
            beat {
                sky(1)
                actor(KOFI, 0.3f, Pose.ASSIS, Face.CONTENT)
                thing(GLACE, 0.4f)
            }
            beat {
                thing(GLACE, 0.4f, 2, 0f)
                actor(KOFI, face = Face.TRISTE)
            }
            beat {
                set(FEU, 2)
                actor(MOUSSA, pose = Pose.DORT)
            }
            beat {
                sky(2)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.RIEUR)
                actor(MOUSSA, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
        },
        conte(PAGNE_MOUILLE, Backdrop.RIVIERE) {
            actor(MAMIE, 0.15f, Pose.ASSIS, Face.CONTENT)
            actor(AWA, 0.85f, Pose.ASSIS, Face.CONTENT, L)
            thing(TISSU, 0.38f, lift = 0.1f)
            thing(CANARI, 0.62f)
            beat()
            beat { set(TISSU, 1) }
            beat {
                set(CANARI, 1)
                actor(AWA, face = Face.SURPRIS)
            }
            beat {
                sky(1)
                actor(AWA, pose = Pose.DORT)
            }
            beat {
                set(TISSU, 2)
                actor(MAMIE, face = Face.RIEUR)
            }
            beat {
                set(CANARI, 2)
                actor(AWA, pose = Pose.SAUTE, face = Face.SURPRIS)
            }
            beat {
                sky(2)
                actor(AWA, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte(NUIT_POULE, Backdrop.COUR) {
            sky(3)
            actor(POULE, 0.2f, Pose.ASSIS, Face.SURPRIS)
            thing(OEUF, 0.36f)
            thing(FEU, 0.58f)
            thing(BOUGIE, 0.82f, lift = 0.08f)
            beat()
            beat {
                set(FEU, 1)
                actor(MOUSSA, 0.72f, Pose.ASSIS, Face.CONTENT, L)
            }
            beat {
                set(BOUGIE, 1)
                actor(MAMIE, 0.92f, Pose.ASSIS, Face.CONTENT, L)
            }
            beat {
                set(OEUF, 1)
                actor(MOUSSA, face = Face.SURPRIS)
            }
            beat {
                set(FEU, 2)
                actor(MOUSSA, pose = Pose.DORT)
            }
            beat {
                set(BOUGIE, 2)
                actor(MAMIE, pose = Pose.DORT)
            }
            beat {
                set(OEUF, 2)
                actor(POULE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte(GRAND_MATCH, Backdrop.CHAMP) {
            sky(1)
            actor(KOFI, 0.2f, Pose.COURT, Face.RIEUR)
            actor(MAMIE, 0.9f, Pose.DEBOUT, Face.CONTENT, L)
            thing(BALLON, 0.4f)
            thing(GLACE, 0.6f, lift = 0.05f)
            thing(PLAT, 0.78f, lift = 0.05f)
            beat()
            beat {
                set(PLAT, 1)
                actor(KOFI, 0.5f, Pose.DEBOUT)
            }
            beat {
                set(GLACE, 1)
                actor(CHEVRE, 0.3f, Pose.DEBOUT, Face.SURPRIS)
            }
            beat {
                set(BALLON, 1)
                actor(KOFI, face = Face.TRISTE)
            }
            beat {
                sky(2)
                actor(KOFI, 0.2f, Pose.MARCHE, Face.CONTENT)
            }
            beat {
                set(GLACE, 2)
                actor(CHEVRE, face = Face.RIEUR)
            }
            beat {
                set(PLAT, 2)
                actor(KOFI, pose = Pose.SAUTE, face = Face.RIEUR)
            }
        },
        conte(DERNIER_CONTE, Backdrop.COUR) {
            sky(1)
            actor(AWA, 0.12f, Pose.DEBOUT, Face.CONTENT)
            thing(PLANTE, 0.28f)
            thing(CADEAU, 0.45f)
            thing(CANARI, 0.65f)
            thing(MANGUE, 0.85f, lift = 0.05f)
            beat()
            beat {
                set(PLANTE, 1)
                actor(KOFI, 0.5f, Pose.ASSIS, Face.RIEUR)
            }
            beat {
                set(CADEAU, 1)
                actor(AWA, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat {
                set(CANARI, 1)
                actor(CHEVRE, 0.75f, Pose.SAUTE, Face.SURPRIS)
            }
            beat {
                set(MANGUE, 1)
                leave(CHEVRE)
                actor(MAMIE, 0.92f, Pose.DEBOUT, Face.RIEUR, L)
            }
            beat {
                set(PLANTE, 2)
                actor(KOFI, pose = Pose.SAUTE)
            }
            beat {
                set(CANARI, 2)
                set(MANGUE, 2)
                actor(AWA, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
    )
