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
import dev.kevin.kevconte.domain.model.TaleId.ANNIVERSAIRE_KOFI
import dev.kevin.kevconte.domain.model.TaleId.CAMP_BORD_EAU
import dev.kevin.kevconte.domain.model.TaleId.CANARI_AWA
import dev.kevin.kevconte.domain.model.TaleId.CUEILLETTE_VOLANTE
import dev.kevin.kevconte.domain.model.TaleId.MAIS_KOFI
import dev.kevin.kevconte.domain.model.TaleId.PIQUE_NIQUE
import dev.kevin.kevconte.domain.model.TaleId.POISSONS_TONTON
import dev.kevin.kevconte.domain.model.TaleId.POT_FLEURS
import dev.kevin.kevconte.domain.model.TaleId.POULE_POUSSES
import dev.kevin.kevconte.domain.model.TaleId.SINGE_IMITATEUR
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
        conte(POULE_POUSSES, Backdrop.CHAMP) {
            sky(1)
            actor(MAMIE, 0.2f, Pose.DEBOUT, Face.CONTENT)
            actor(POULE, 0.8f, Pose.ASSIS, facing = L)
            thing(PLANTE, 0.45f)
            thing(OEUF, 0.65f)
            beat()
            beat { set(PLANTE, 1) }
            beat {
                set(OEUF, 1)
                actor(POULE, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
            beat {
                set(OEUF, 2)
                actor(MAMIE, pose = Pose.COURT, face = Face.SURPRIS)
            }
            beat {
                set(PLANTE, 2)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
                actor(POULE, pose = Pose.ASSIS, face = Face.RIEUR)
            }
        },
        conte(POISSONS_TONTON, Backdrop.RIVIERE) {
            sky(1)
            actor(MOUSSA, 0.25f, Pose.DEBOUT, Face.RIEUR)
            thing(PLAT, 0.5f)
            thing(FEU, 0.75f)
            beat()
            beat {
                set(FEU, 1)
                actor(KOFI, 0.9f, Pose.ASSIS, Face.CONTENT, L)
            }
            beat {
                sky(2)
                actor(CHAT, 0.6f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat {
                set(PLAT, 1)
                actor(MOUSSA, pose = Pose.ASSIS)
            }
            beat {
                set(FEU, 2)
                set(PLAT, 2)
                actor(CHAT, pose = Pose.ASSIS, face = Face.TRISTE)
            }
        },
        conte(CUEILLETTE_VOLANTE, Backdrop.CHAMP) {
            sky(1)
            actor(KOFI, 0.3f, Pose.ASSIS, Face.CONTENT)
            thing(CERF_VOLANT, 0.48f)
            thing(MANGUIER, 0.8f)
            beat()
            beat {
                set(CERF_VOLANT, 1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
            beat {
                set(CERF_VOLANT, 2)
                actor(KOFI, pose = Pose.COURT)
            }
            beat {
                set(MANGUIER, 1)
                actor(KOFI, face = Face.SURPRIS)
            }
            beat {
                set(MANGUIER, 2)
                actor(KOFI, pose = Pose.SAUTE, face = Face.RIEUR)
            }
        },
        conte(PIQUE_NIQUE, Backdrop.RIVIERE) {
            sky(1)
            actor(AWA, 0.2f, Pose.ASSIS, Face.RIEUR)
            actor(KOFI, 0.8f, Pose.ASSIS, Face.RIEUR, L)
            thing(GLACE, 0.33f, lift = 0.22f)
            thing(BALLON, 0.6f)
            beat()
            beat { set(GLACE, 1) }
            beat {
                set(BALLON, 1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.TRISTE)
            }
            beat {
                sky(2)
                actor(KOFI, pose = Pose.ASSIS, face = Face.CONTENT)
            }
            beat {
                thing(GLACE, 0.4f, 2, 0f)
                actor(AWA, face = Face.SURPRIS)
            }
        },
        conte(ANNIVERSAIRE_KOFI, Backdrop.COUR) {
            sky(2)
            actor(KOFI, 0.2f, Pose.DEBOUT, Face.SURPRIS)
            thing(CADEAU, 0.38f)
            thing(PLAT, 0.62f, lift = 0.12f)
            thing(BOUGIE, 0.62f, lift = 0.25f)
            beat()
            beat {
                set(CADEAU, 1)
                actor(KOFI, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat {
                set(BOUGIE, 1)
                actor(AWA, 0.88f, Pose.DEBOUT, Face.RIEUR, L)
            }
            beat {
                set(PLAT, 1)
                actor(KOFI, pose = Pose.DEBOUT)
            }
            beat {
                set(PLAT, 2)
                set(BOUGIE, 2)
                actor(CHEVRE, 0.82f, Pose.DEBOUT, Face.RIEUR, L)
                leave(AWA)
            }
        },
        conte(CANARI_AWA, Backdrop.RIVIERE) {
            actor(AWA, 0.3f, Pose.MARCHE, Face.CONTENT)
            thing(CANARI, 0.52f, lift = 0f)
            beat()
            beat {
                sky(1)
                actor(AWA, pose = Pose.ASSIS, face = Face.RIEUR)
            }
            beat {
                set(CANARI, 1)
                actor(AWA, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
            beat {
                sky(2)
                actor(AWA, pose = Pose.MARCHE, face = Face.CONTENT)
            }
            beat {
                set(CANARI, 2)
                actor(MAMIE, 0.8f, Pose.DEBOUT, Face.RIEUR, L)
                actor(AWA, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
        },
        conte(MAIS_KOFI, Backdrop.CHAMP) {
            sky(1)
            actor(KOFI, 0.25f, Pose.ASSIS, Face.CONTENT)
            thing(PLANTE, 0.5f)
            thing(PANIER, 0.78f)
            beat()
            beat {
                set(PLANTE, 1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
            beat { set(PLANTE, 2) }
            beat {
                set(PANIER, 1)
                actor(POULE, 0.65f, Pose.DEBOUT, Face.RIEUR, R)
            }
            beat {
                set(PANIER, 2)
                actor(KOFI, 0.3f, Pose.MARCHE, Face.RIEUR)
            }
        },
        conte(SINGE_IMITATEUR, Backdrop.BROUSSE) {
            sky(1)
            actor(AWA, 0.22f, Pose.ASSIS, Face.CONTENT)
            actor(SINGE, 0.62f, Pose.ASSIS, Face.SURPRIS, L)
            thing(MANGUE, 0.33f, lift = 0.2f)
            thing(MANGUIER, 0.82f)
            beat()
            beat {
                set(MANGUE, 1)
                actor(AWA, face = Face.RIEUR)
            }
            beat {
                set(MANGUIER, 1)
                actor(SINGE, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat {
                set(MANGUE, 2)
                actor(SINGE, pose = Pose.ASSIS)
            }
            beat {
                set(MANGUIER, 2)
                actor(SINGE, 0.45f, Pose.DEBOUT, Face.RIEUR)
                actor(AWA, face = Face.SURPRIS)
            }
        },
        conte(CAMP_BORD_EAU, Backdrop.RIVIERE) {
            sky(2)
            actor(KOFI, 0.2f, Pose.ASSIS, Face.CONTENT)
            thing(FEU, 0.5f)
            thing(PLAT, 0.75f)
            beat()
            beat {
                set(FEU, 1)
                actor(MOUSSA, 0.88f, Pose.ASSIS, Face.RIEUR, L)
            }
            beat {
                sky(3)
                actor(KOFI, face = Face.SURPRIS)
            }
            beat {
                set(PLAT, 1)
                actor(CHIEN, 0.65f, Pose.ASSIS, Face.RIEUR)
            }
            beat {
                set(FEU, 2)
                set(PLAT, 2)
                actor(CHIEN, pose = Pose.DORT)
                actor(KOFI, pose = Pose.DORT)
            }
        },
        conte(POT_FLEURS, Backdrop.RIVIERE) {
            sky(1)
            actor(MAMIE, 0.2f, Pose.ASSIS, Face.CONTENT)
            thing(TISSU, 0.42f, lift = 0.1f)
            thing(CANARI, 0.72f)
            beat()
            beat { set(TISSU, 1) }
            beat {
                set(CANARI, 1)
                actor(KOFI, 0.88f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat {
                set(TISSU, 2)
                actor(MAMIE, face = Face.RIEUR)
            }
            beat {
                set(CANARI, 2)
                actor(KOFI, face = Face.RIEUR)
                actor(MAMIE, pose = Pose.DEBOUT)
            }
        },
    )
