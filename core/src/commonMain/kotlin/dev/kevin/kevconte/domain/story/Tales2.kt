package dev.kevin.kevconte.domain.story

import dev.kevin.kevconte.domain.model.ActorKind.AWA
import dev.kevin.kevconte.domain.model.ActorKind.CHAT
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
import dev.kevin.kevconte.domain.model.TaleId.BALLON_PIMENT
import dev.kevin.kevconte.domain.model.TaleId.BOUBOU_ENVERS
import dev.kevin.kevconte.domain.model.TaleId.BOUGIE_TAILLEUR
import dev.kevin.kevconte.domain.model.TaleId.CANARI_CLIENT
import dev.kevin.kevconte.domain.model.TaleId.CERF_VOLANT_MARCHE
import dev.kevin.kevconte.domain.model.TaleId.CHIEN_CUEILLEUR
import dev.kevin.kevconte.domain.model.TaleId.GLACE_BEIGNETS
import dev.kevin.kevconte.domain.model.TaleId.MANGUE_SINGE
import dev.kevin.kevconte.domain.model.TaleId.NID_MAMIE
import dev.kevin.kevconte.domain.model.TaleId.RIZ_TONTON
import dev.kevin.kevconte.domain.model.ThingKind.BALLON
import dev.kevin.kevconte.domain.model.ThingKind.BOUGIE
import dev.kevin.kevconte.domain.model.ThingKind.CADEAU
import dev.kevin.kevconte.domain.model.ThingKind.CANARI
import dev.kevin.kevconte.domain.model.ThingKind.CERF_VOLANT
import dev.kevin.kevconte.domain.model.ThingKind.GLACE
import dev.kevin.kevconte.domain.model.ThingKind.MANGUE
import dev.kevin.kevconte.domain.model.ThingKind.MANGUIER
import dev.kevin.kevconte.domain.model.ThingKind.OEUF
import dev.kevin.kevconte.domain.model.ThingKind.PANIER
import dev.kevin.kevconte.domain.model.ThingKind.PLAT
import dev.kevin.kevconte.domain.model.ThingKind.TABOURET
import dev.kevin.kevconte.domain.model.ThingKind.TISSU

/** Deuxième veillée : le marché. Cinq vignettes, deux indices qui se croisent. */
val TALES_2: List<Story> =
    listOf(
        conte(BOUBOU_ENVERS, Backdrop.MARCHE) {
            actor(MAMIE, 0.3f, Pose.DEBOUT, Face.CONTENT)
            actor(MOUSSA, 0.8f, Pose.DEBOUT, Face.RIEUR, L)
            thing(TISSU, 0.55f, lift = 0.1f)
            beat()
            beat {
                sky(1)
                leave(MOUSSA)
                actor(MAMIE, face = Face.SURPRIS)
            }
            beat {
                set(TISSU, 1)
                actor(MAMIE, face = Face.RIEUR)
            }
            beat {
                sky(2)
                actor(MAMIE, pose = Pose.ASSIS, face = Face.CONTENT)
            }
            beat {
                set(TISSU, 2)
                actor(MOUSSA, 0.8f, Pose.SAUTE, Face.SURPRIS, L)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte(MANGUE_SINGE, Backdrop.MARCHE) {
            sky(1)
            actor(KOFI, 0.3f, Pose.DEBOUT, Face.RIEUR)
            thing(MANGUE, 0.45f, lift = 0.3f)
            beat()
            beat { set(MANGUE, 1) }
            beat {
                sky(2)
                thing(MANGUE, 0.6f, lift = 0f)
                actor(KOFI, 0.3f, Pose.ASSIS, Face.CONTENT)
            }
            beat {
                set(MANGUE, 2)
                actor(SINGE, 0.75f, Pose.ASSIS, Face.RIEUR, L)
                actor(KOFI, face = Face.SURPRIS)
            }
            beat {
                sky(3)
                actor(SINGE, pose = Pose.DORT, face = Face.TRISTE)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte(BALLON_PIMENT, Backdrop.MARCHE) {
            sky(1)
            actor(AWA, 0.3f, Pose.DEBOUT, Face.RIEUR)
            thing(GLACE, 0.42f, lift = 0.3f)
            thing(BALLON, 0.7f)
            beat()
            beat { set(GLACE, 1) }
            beat {
                set(BALLON, 1)
                actor(AWA, face = Face.TRISTE)
            }
            beat {
                thing(GLACE, 0.45f, 2, 0f)
                actor(AWA, pose = Pose.ASSIS)
            }
            beat {
                sky(2)
                actor(KOFI, 0.75f, Pose.DEBOUT, Face.RIEUR, L)
                actor(AWA, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte(RIZ_TONTON, Backdrop.MARCHE) {
            sky(1)
            actor(MAMIE, 0.25f, Pose.DEBOUT, Face.CONTENT)
            thing(PLAT, 0.55f, lift = 0.12f)
            thing(TABOURET, 0.55f)
            beat()
            beat {
                set(PLAT, 1)
                actor(KOFI, 0.8f, Pose.ASSIS, Face.RIEUR, L)
            }
            beat {
                sky(2)
                leave(KOFI)
            }
            beat {
                set(PLAT, 2)
                actor(CHAT, 0.8f, Pose.ASSIS, Face.RIEUR, L)
                actor(MAMIE, face = Face.SURPRIS)
            }
            beat {
                sky(3)
                leave(MAMIE)
                actor(MOUSSA, 0.3f, Pose.DORT, Face.CONTENT)
                actor(CHAT, pose = Pose.DORT)
            }
        },
        conte(NID_MAMIE, Backdrop.MARCHE) {
            sky(1)
            actor(AWA, 0.2f, Pose.DEBOUT, Face.CONTENT)
            actor(MAMIE, 0.85f, Pose.DEBOUT, Face.CONTENT, L)
            thing(OEUF, 0.4f)
            thing(CADEAU, 0.62f)
            beat()
            beat {
                set(CADEAU, 1)
                actor(MAMIE, face = Face.RIEUR)
            }
            beat {
                set(OEUF, 1)
                actor(AWA, face = Face.SURPRIS)
            }
            beat {
                set(OEUF, 2)
                actor(AWA, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat {
                sky(2)
                actor(MAMIE, 0.6f, Pose.MARCHE, Face.RIEUR, R)
            }
        },
        conte(BOUGIE_TAILLEUR, Backdrop.MARCHE) {
            sky(3)
            actor(MOUSSA, 0.3f, Pose.ASSIS, Face.CONTENT)
            thing(TISSU, 0.55f, lift = 0.1f)
            thing(BOUGIE, 0.82f, lift = 0.1f)
            beat()
            beat { set(TISSU, 1) }
            beat {
                set(BOUGIE, 1)
                actor(MOUSSA, face = Face.SURPRIS)
            }
            beat {
                set(TISSU, 2)
                actor(MOUSSA, face = Face.RIEUR)
            }
            beat {
                set(BOUGIE, 2)
                actor(MOUSSA, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
        },
        conte(CERF_VOLANT_MARCHE, Backdrop.MARCHE) {
            actor(KOFI, 0.3f, Pose.DEBOUT, Face.CONTENT)
            thing(CERF_VOLANT, 0.6f)
            beat()
            beat {
                set(CERF_VOLANT, 1)
                actor(AWA, 0.85f, Pose.ASSIS, Face.RIEUR, L)
                actor(KOFI, pose = Pose.ASSIS)
            }
            beat {
                sky(1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
            beat {
                set(CERF_VOLANT, 2)
                actor(KOFI, pose = Pose.COURT, face = Face.RIEUR)
                actor(AWA, pose = Pose.SAUTE)
            }
            beat {
                sky(2)
                actor(KOFI, pose = Pose.ASSIS, face = Face.TRISTE)
                actor(AWA, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte(GLACE_BEIGNETS, Backdrop.MARCHE) {
            sky(1)
            actor(AWA, 0.2f, Pose.DEBOUT, Face.RIEUR)
            actor(KOFI, 0.8f, Pose.DEBOUT, Face.RIEUR, L)
            thing(GLACE, 0.32f, lift = 0.3f)
            thing(PLAT, 0.62f, lift = 0.25f)
            beat()
            beat { set(PLAT, 1) }
            beat {
                set(GLACE, 1)
                actor(AWA, face = Face.SURPRIS)
            }
            beat {
                set(PLAT, 2)
                actor(KOFI, pose = Pose.ASSIS)
            }
            beat {
                thing(GLACE, 0.4f, 2, 0f)
                actor(CHIEN, 0.45f, Pose.DEBOUT, Face.RIEUR, L)
                actor(AWA, 0.15f, face = Face.TRISTE)
            }
        },
        conte(CANARI_CLIENT, Backdrop.MARCHE) {
            actor(MAMIE, 0.25f, Pose.ASSIS, Face.CONTENT)
            thing(CANARI, 0.5f)
            beat()
            beat {
                sky(1)
                actor(MOUSSA, 0.8f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat {
                set(CANARI, 1)
                actor(MOUSSA, 0.72f, face = Face.TRISTE)
            }
            beat {
                sky(2)
                actor(MOUSSA, 0.8f, Pose.MARCHE, Face.CONTENT)
            }
            beat {
                set(CANARI, 2)
                actor(MOUSSA, 0.72f, Pose.DEBOUT, Face.SURPRIS)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte(CHIEN_CUEILLEUR, Backdrop.CHAMP) {
            sky(1)
            actor(AWA, 0.4f, Pose.DEBOUT, Face.CONTENT)
            thing(MANGUIER, 0.78f)
            thing(PANIER, 0.2f)
            beat()
            beat {
                set(MANGUIER, 1)
                actor(CHIEN, 0.6f, Pose.SAUTE, Face.SURPRIS)
            }
            beat {
                set(PANIER, 1)
                actor(CHIEN, 0.3f, Pose.DEBOUT, Face.RIEUR, L)
            }
            beat {
                set(MANGUIER, 2)
                actor(AWA, 0.65f, Pose.SAUTE, Face.RIEUR)
                actor(CHIEN, 0.5f, Pose.COURT, facing = R)
            }
            beat {
                set(MANGUIER, 3)
                set(PANIER, 2)
                actor(CHIEN, 0.35f, Pose.ASSIS, Face.RIEUR, L)
                actor(POULE, 0.1f, Pose.DEBOUT, Face.SURPRIS)
            }
        },
    )
