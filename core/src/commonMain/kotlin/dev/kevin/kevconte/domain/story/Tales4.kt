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
import dev.kevin.kevconte.domain.model.TaleId.CHEVRE_INNOCENTE
import dev.kevin.kevconte.domain.model.TaleId.GLACE_SEAU
import dev.kevin.kevconte.domain.model.TaleId.GRAND_GOUTER
import dev.kevin.kevconte.domain.model.TaleId.LONGUE_JOURNEE_MAMIE
import dev.kevin.kevconte.domain.model.TaleId.NOYAU_MAMIE
import dev.kevin.kevconte.domain.model.TaleId.POMPE_INUTILE
import dev.kevin.kevconte.domain.model.TaleId.POUSSIN_CHIEN
import dev.kevin.kevconte.domain.model.TaleId.RONFLEUR_BROUSSE
import dev.kevin.kevconte.domain.model.TaleId.TAMBOUR_NUIT
import dev.kevin.kevconte.domain.model.TaleId.VENT_MIDI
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
        conte(CHEVRE_INNOCENTE, Backdrop.BROUSSE) {
            actor(AWA, 0.3f, Pose.MARCHE, Face.CONTENT)
            thing(PANIER, 0.15f)
            thing(MANGUIER, 0.75f)
            beat()
            beat {
                set(MANGUIER, 1)
                set(PANIER, 1)
                actor(AWA, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
            beat {
                sky(1)
                actor(AWA, 0.45f, Pose.ASSIS)
            }
            beat {
                set(MANGUIER, 2)
                actor(CHEVRE, 0.85f, Pose.SAUTE, Face.RIEUR, L)
                actor(AWA, face = Face.SURPRIS)
            }
            beat {
                set(MANGUIER, 3)
                set(PANIER, 2)
                actor(AWA, 0.6f, Pose.SAUTE, Face.RIEUR)
                actor(CHEVRE, 0.9f, Pose.DEBOUT)
            }
            beat {
                sky(2)
                actor(AWA, 0.35f, Pose.MARCHE, Face.CONTENT, R)
                actor(CHEVRE, 0.6f, Pose.MARCHE, Face.CONTENT, R)
            }
        },
        conte(RONFLEUR_BROUSSE, Backdrop.BROUSSE) {
            sky(2)
            actor(MOUSSA, 0.25f, Pose.DEBOUT, Face.CONTENT)
            thing(FEU, 0.5f)
            thing(BOUGIE, 0.8f, lift = 0.08f)
            beat()
            beat {
                set(FEU, 1)
                actor(MOUSSA, pose = Pose.ASSIS, face = Face.RIEUR)
            }
            beat {
                sky(3)
                actor(KOFI, 0.68f, Pose.ASSIS, Face.SURPRIS, L)
            }
            beat { set(BOUGIE, 1) }
            beat {
                set(FEU, 2)
                actor(MOUSSA, pose = Pose.DORT)
            }
            beat {
                set(BOUGIE, 2)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte(POUSSIN_CHIEN, Backdrop.BROUSSE) {
            actor(POULE, 0.3f, Pose.ASSIS, Face.CONTENT)
            thing(OEUF, 0.5f)
            beat()
            beat {
                sky(1)
                actor(CHIEN, 0.8f, Pose.MARCHE, Face.SURPRIS, L)
            }
            beat {
                set(OEUF, 1)
                actor(CHIEN, 0.75f, Pose.DEBOUT)
            }
            beat {
                sky(2)
                actor(CHIEN, pose = Pose.ASSIS)
            }
            beat {
                set(OEUF, 2)
                actor(POULE, pose = Pose.DEBOUT, face = Face.RIEUR)
                actor(CHIEN, face = Face.RIEUR)
            }
            beat {
                sky(3)
                actor(POULE, pose = Pose.DORT)
            }
        },
        conte(VENT_MIDI, Backdrop.BROUSSE) {
            actor(KOFI, 0.25f, Pose.MARCHE, Face.CONTENT)
            thing(CERF_VOLANT, 0.5f)
            thing(MANGUE, 0.8f, lift = 0.05f)
            beat()
            beat {
                set(CERF_VOLANT, 1)
                actor(KOFI, pose = Pose.ASSIS)
            }
            beat {
                set(MANGUE, 1)
                actor(KOFI, face = Face.RIEUR)
            }
            beat {
                sky(1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
            beat {
                set(CERF_VOLANT, 2)
                actor(KOFI, 0.3f, Pose.COURT, Face.RIEUR)
            }
            beat {
                set(MANGUE, 2)
                actor(SINGE, 0.7f, Pose.ASSIS, Face.RIEUR, L)
            }
        },
        conte(GRAND_GOUTER, Backdrop.BROUSSE) {
            sky(1)
            actor(MAMIE, 0.15f, Pose.DEBOUT, Face.RIEUR)
            actor(KOFI, 0.88f, Pose.DEBOUT, Face.CONTENT, L)
            thing(PLAT, 0.35f)
            thing(GLACE, 0.55f, lift = 0.05f)
            thing(CADEAU, 0.72f)
            beat()
            beat { set(GLACE, 1) }
            beat {
                set(CADEAU, 1)
                actor(KOFI, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat {
                set(PLAT, 1)
                actor(KOFI, pose = Pose.ASSIS)
            }
            beat {
                set(GLACE, 2)
                actor(MAMIE, face = Face.SURPRIS)
            }
            beat {
                set(PLAT, 2)
                actor(SINGE, 0.6f, Pose.COURT, Face.RIEUR, R)
            }
        },
        conte(POMPE_INUTILE, Backdrop.BROUSSE) {
            actor(AWA, 0.2f, Pose.DEBOUT, Face.CONTENT)
            actor(KOFI, 0.85f, Pose.DEBOUT, Face.CONTENT, L)
            thing(BALLON, 0.38f)
            thing(CADEAU, 0.66f)
            beat()
            beat {
                set(CADEAU, 1)
                actor(KOFI, face = Face.RIEUR)
            }
            beat {
                sky(1)
                actor(AWA, pose = Pose.COURT, face = Face.RIEUR)
                actor(KOFI, pose = Pose.SAUTE)
            }
            beat {
                set(BALLON, 1)
                actor(AWA, pose = Pose.DEBOUT, face = Face.TRISTE)
            }
            beat {
                sky(2)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.CONTENT)
            }
            beat {
                sky(3)
                actor(AWA, pose = Pose.ASSIS, face = Face.RIEUR)
                actor(KOFI, pose = Pose.ASSIS, face = Face.RIEUR)
            }
        },
        conte(NOYAU_MAMIE, Backdrop.COUR) {
            sky(1)
            actor(MAMIE, 0.2f, Pose.DEBOUT, Face.CONTENT)
            thing(CANARI, 0.45f)
            thing(MANGUE, 0.45f, lift = 0.22f)
            beat()
            beat {
                set(CANARI, 1)
                leave(MAMIE)
                actor(SINGE, 0.7f, Pose.SAUTE, Face.RIEUR, L)
            }
            beat {
                sky(2)
                actor(SINGE, 0.75f, Pose.DEBOUT)
            }
            beat {
                set(CANARI, 2)
                thing(MANGUE, lift = 0f)
                actor(SINGE, 0.65f, Pose.SAUTE, Face.SURPRIS)
            }
            beat {
                set(MANGUE, 1)
                actor(SINGE, 0.62f, Pose.ASSIS, Face.RIEUR)
            }
            beat {
                set(MANGUE, 2)
                actor(MAMIE, 0.2f, Pose.ASSIS, Face.RIEUR)
                leave(SINGE)
            }
        },
        conte(TAMBOUR_NUIT, Backdrop.COUR) {
            sky(3)
            actor(MOUSSA, 0.25f, Pose.ASSIS, Face.RIEUR)
            thing(TAMBOUR, 0.4f)
            thing(PLAT, 0.6f)
            thing(BOUGIE, 0.8f, lift = 0.08f)
            thing(FEU, 0.9f)
            beat()
            beat {
                set(PLAT, 1)
                actor(AWA, 0.7f, Pose.ASSIS, Face.RIEUR)
            }
            beat { set(BOUGIE, 1) }
            beat {
                set(PLAT, 2)
                actor(AWA, face = Face.SURPRIS)
            }
            beat {
                set(BOUGIE, 2)
                actor(AWA, pose = Pose.DORT)
            }
            beat {
                set(FEU, 1)
                actor(AWA, pose = Pose.SAUTE, face = Face.RIEUR)
            }
        },
        conte(GLACE_SEAU, Backdrop.COUR) {
            actor(KOFI, 0.25f, Pose.DEBOUT, Face.RIEUR)
            thing(GLACE, 0.5f)
            thing(BALLON, 0.78f)
            beat()
            beat {
                sky(1)
                actor(KOFI, pose = Pose.ASSIS, face = Face.CONTENT)
            }
            beat {
                set(GLACE, 1)
                actor(CHAT, 0.6f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat {
                set(BALLON, 1)
                actor(KOFI, 0.7f, Pose.DEBOUT, Face.TRISTE)
            }
            beat {
                sky(2)
                actor(KOFI, 0.3f, Pose.MARCHE, Face.CONTENT)
            }
            beat {
                set(GLACE, 2)
                actor(KOFI, face = Face.SURPRIS)
                actor(CHAT, pose = Pose.ASSIS, face = Face.RIEUR)
            }
        },
        conte(LONGUE_JOURNEE_MAMIE, Backdrop.COUR) {
            sky(1)
            actor(MAMIE, 0.15f, Pose.DEBOUT, Face.CONTENT)
            thing(TISSU, 0.35f, lift = 0.1f)
            thing(CANARI, 0.58f)
            thing(PLAT, 0.8f)
            beat()
            beat {
                set(TISSU, 1)
                actor(MAMIE, pose = Pose.ASSIS)
            }
            beat {
                set(CANARI, 1)
                actor(CHAT, 0.68f, Pose.SAUTE, Face.SURPRIS)
            }
            beat {
                set(PLAT, 1)
                leave(CHAT)
                actor(KOFI, 0.92f, Pose.ASSIS, Face.RIEUR, L)
            }
            beat {
                set(TISSU, 2)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
            beat {
                set(PLAT, 2)
                actor(KOFI, pose = Pose.DORT)
                actor(MAMIE, face = Face.SURPRIS)
            }
        },
    )
