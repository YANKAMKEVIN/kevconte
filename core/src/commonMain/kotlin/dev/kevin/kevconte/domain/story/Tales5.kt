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
import dev.kevin.kevconte.domain.model.TaleId.AWA_GOURMANDE
import dev.kevin.kevconte.domain.model.TaleId.BALLON_MANGUES
import dev.kevin.kevconte.domain.model.TaleId.BATAILLE_EAU
import dev.kevin.kevconte.domain.model.TaleId.BEIGNETS_AUBE
import dev.kevin.kevconte.domain.model.TaleId.CADEAU_MARIES
import dev.kevin.kevconte.domain.model.TaleId.CERF_VOLANT_NUIT
import dev.kevin.kevconte.domain.model.TaleId.DESSERT_TONTON
import dev.kevin.kevconte.domain.model.TaleId.MAMAN_KOFI
import dev.kevin.kevconte.domain.model.TaleId.PIOU_NOIR
import dev.kevin.kevconte.domain.model.TaleId.VEILLEE_TAMBOUR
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
        conte(MAMAN_KOFI, Backdrop.RIVIERE) {
            actor(POULE, 0.2f, Pose.COURT, Face.SURPRIS)
            thing(OEUF, 0.6f)
            beat()
            beat {
                sky(1)
                actor(POULE, 0.15f, Pose.DEBOUT, Face.TRISTE, L)
            }
            beat {
                set(OEUF, 1)
                actor(KOFI, 0.8f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat {
                sky(2)
                actor(KOFI, 0.5f, Pose.COURT, Face.CONTENT, L)
            }
            beat {
                set(OEUF, 2)
                actor(KOFI, 0.75f, Pose.ASSIS, Face.RIEUR)
            }
            beat {
                sky(3)
                actor(KOFI, pose = Pose.DORT)
            }
        },
        conte(DESSERT_TONTON, Backdrop.COUR) {
            sky(1)
            actor(MOUSSA, 0.2f, Pose.DEBOUT, Face.RIEUR)
            thing(FEU, 0.4f)
            thing(PLAT, 0.62f)
            thing(MANGUE, 0.85f, lift = 0.05f)
            beat()
            beat { set(FEU, 1) }
            beat {
                set(MANGUE, 1)
                actor(MOUSSA, 0.75f, face = Face.SURPRIS)
            }
            beat {
                set(PLAT, 1)
                actor(AWA, 0.55f, Pose.ASSIS, Face.RIEUR)
                actor(MOUSSA, 0.2f, face = Face.RIEUR)
            }
            beat {
                set(FEU, 2)
                actor(AWA, face = Face.CONTENT)
            }
            beat {
                set(PLAT, 2)
                set(MANGUE, 2)
                actor(AWA, face = Face.SURPRIS)
                actor(MOUSSA, pose = Pose.ASSIS)
            }
        },
        conte(CERF_VOLANT_NUIT, Backdrop.COUR) {
            sky(2)
            actor(AWA, 0.25f, Pose.DEBOUT, Face.CONTENT)
            thing(CERF_VOLANT, 0.5f)
            thing(BOUGIE, 0.8f, lift = 0.08f)
            beat()
            beat {
                set(CERF_VOLANT, 1)
                actor(KOFI, 0.68f, Pose.ASSIS, Face.RIEUR, L)
                actor(AWA, pose = Pose.ASSIS)
            }
            beat { sky(3) }
            beat { set(BOUGIE, 1) }
            beat {
                set(CERF_VOLANT, 2)
                actor(AWA, pose = Pose.COURT, face = Face.RIEUR)
                actor(KOFI, pose = Pose.SAUTE)
            }
            beat {
                set(BOUGIE, 2)
                actor(AWA, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
        },
        conte(BEIGNETS_AUBE, Backdrop.COUR) {
            actor(MAMIE, 0.25f, Pose.DEBOUT, Face.CONTENT)
            thing(FEU, 0.48f)
            thing(PLAT, 0.75f, lift = 0.05f)
            beat()
            beat {
                set(FEU, 1)
                actor(MAMIE, pose = Pose.ASSIS)
            }
            beat {
                sky(1)
                actor(MOUSSA, 0.9f, Pose.MARCHE, Face.RIEUR, L)
            }
            beat {
                set(PLAT, 1)
                actor(MOUSSA, pose = Pose.DEBOUT)
            }
            beat {
                set(FEU, 2)
                actor(KOFI, 0.62f, Pose.ASSIS, Face.RIEUR)
            }
            beat {
                set(PLAT, 2)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte(BATAILLE_EAU, Backdrop.RIVIERE) {
            sky(1)
            actor(AWA, 0.15f, Pose.DEBOUT, Face.RIEUR)
            actor(KOFI, 0.88f, Pose.DEBOUT, Face.RIEUR, L)
            thing(GLACE, 0.3f, lift = 0.25f)
            thing(BALLON, 0.5f)
            thing(CANARI, 0.7f)
            beat()
            beat {
                set(BALLON, 1)
                actor(KOFI, face = Face.TRISTE)
            }
            beat {
                set(GLACE, 1)
                actor(AWA, face = Face.SURPRIS)
            }
            beat {
                set(CANARI, 1)
                actor(KOFI, 0.82f, Pose.SAUTE, Face.SURPRIS)
            }
            beat {
                thing(GLACE, 0.28f, 2, 0f)
                actor(AWA, pose = Pose.ASSIS, face = Face.TRISTE)
            }
            beat {
                set(CANARI, 2)
                actor(AWA, pose = Pose.SAUTE, face = Face.RIEUR)
                actor(KOFI, pose = Pose.SAUTE, face = Face.RIEUR)
            }
        },
        conte(AWA_GOURMANDE, Backdrop.CHAMP) {
            sky(1)
            actor(AWA, 0.2f, Pose.ASSIS, Face.CONTENT)
            thing(MANGUE, 0.3f, lift = 0.2f)
            thing(PANIER, 0.5f)
            thing(MANGUIER, 0.8f)
            beat()
            beat {
                set(MANGUIER, 1)
                set(PANIER, 1)
                actor(KOFI, 0.7f, Pose.SAUTE, Face.RIEUR)
            }
            beat {
                set(MANGUE, 1)
                actor(AWA, face = Face.RIEUR)
            }
            beat {
                set(MANGUIER, 2)
                actor(SINGE, 0.92f, Pose.ASSIS, Face.RIEUR, L)
            }
            beat {
                set(MANGUIER, 3)
                set(PANIER, 2)
                actor(KOFI, 0.65f, Pose.DEBOUT)
            }
            beat {
                set(MANGUE, 2)
                actor(AWA, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
        },
        conte(VEILLEE_TAMBOUR, Backdrop.COUR) {
            sky(2)
            actor(MAMIE, 0.2f, Pose.ASSIS, Face.CONTENT)
            thing(BOUGIE, 0.35f, lift = 0.08f)
            thing(FEU, 0.6f)
            thing(TAMBOUR, 0.85f)
            beat()
            beat {
                set(FEU, 1)
                actor(MOUSSA, 0.8f, Pose.ASSIS, Face.RIEUR, L)
            }
            beat { sky(3) }
            beat {
                set(BOUGIE, 1)
                actor(MAMIE, face = Face.SURPRIS)
            }
            beat {
                set(FEU, 2)
                actor(KOFI, 0.5f, Pose.DORT)
            }
            beat {
                set(BOUGIE, 2)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte(BALLON_MANGUES, Backdrop.CHAMP) {
            sky(1)
            actor(KOFI, 0.3f, Pose.DEBOUT, Face.CONTENT)
            thing(BALLON, 0.5f)
            thing(MANGUIER, 0.8f)
            beat()
            beat {
                set(MANGUIER, 1)
                actor(KOFI, pose = Pose.SAUTE, face = Face.SURPRIS)
            }
            beat {
                set(MANGUIER, 2)
                actor(KOFI, face = Face.RIEUR)
            }
            beat {
                sky(2)
                actor(KOFI, 0.4f, Pose.DEBOUT)
            }
            beat {
                set(BALLON, 1)
                actor(KOFI, face = Face.TRISTE)
            }
            beat {
                set(MANGUIER, 3)
                actor(KOFI, 0.72f, Pose.SAUTE, Face.RIEUR)
            }
        },
        conte(CADEAU_MARIES, Backdrop.MARCHE) {
            actor(MAMIE, 0.2f, Pose.ASSIS, Face.CONTENT)
            thing(TISSU, 0.4f, lift = 0.1f)
            thing(CADEAU, 0.75f)
            beat()
            beat { set(TISSU, 1) }
            beat {
                sky(1)
                actor(AWA, 0.88f, Pose.ASSIS, Face.CONTENT, L)
            }
            beat {
                set(TISSU, 2)
                actor(MAMIE, face = Face.RIEUR)
            }
            beat {
                sky(2)
                actor(AWA, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat {
                set(CADEAU, 1)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte(PIOU_NOIR, Backdrop.COUR) {
            sky(3)
            actor(MAMIE, 0.2f, Pose.ASSIS, Face.CONTENT)
            thing(BOUGIE, 0.38f, lift = 0.08f)
            thing(OEUF, 0.6f)
            thing(PLAT, 0.82f)
            beat()
            beat {
                set(PLAT, 1)
                actor(CHAT, 0.92f, Pose.DORT, facing = L)
            }
            beat { set(BOUGIE, 1) }
            beat {
                set(OEUF, 1)
                actor(MAMIE, face = Face.SURPRIS)
            }
            beat {
                set(PLAT, 2)
                actor(MAMIE, face = Face.TRISTE)
            }
            beat {
                set(OEUF, 2)
                set(BOUGIE, 2)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
    )
