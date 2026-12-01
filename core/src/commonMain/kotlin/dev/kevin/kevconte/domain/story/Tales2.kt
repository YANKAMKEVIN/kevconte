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
        conte("Le boubou à l'envers", Backdrop.MARCHE) {
            actor(MAMIE, 0.3f, Pose.DEBOUT, Face.CONTENT)
            actor(MOUSSA, 0.8f, Pose.DEBOUT, Face.RIEUR, L)
            thing(TISSU, 0.55f, lift = 0.1f)
            beat("Au matin, Tonton Moussa apporte un beau coupon à Mamie la couturière.")
            beat("À midi, Mamie cherche ses ciseaux… posés sur sa tête.") {
                sky(1)
                leave(MOUSSA)
                actor(MAMIE, face = Face.SURPRIS)
            }
            beat("Clac, clac : le tissu est coupé.") {
                set(TISSU, 1)
                actor(MAMIE, face = Face.RIEUR)
            }
            beat("Le soir venu, elle coud sans s'arrêter.") {
                sky(2)
                actor(MAMIE, pose = Pose.ASSIS, face = Face.CONTENT)
            }
            beat("Tonton Moussa enfile son boubou… à l'envers !") {
                set(TISSU, 2)
                actor(MOUSSA, 0.8f, Pose.SAUTE, Face.SURPRIS, L)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte("La mangue du singe", Backdrop.MARCHE) {
            sky(1)
            actor(KOFI, 0.3f, Pose.DEBOUT, Face.RIEUR)
            thing(MANGUE, 0.45f, lift = 0.3f)
            beat("Kofi achète la plus belle mangue du marché.")
            beat("Il en croque un gros morceau. Miam !") { set(MANGUE, 1) }
            beat("Le soleil baisse : Kofi pose sa mangue pour lacer sa sandale.") {
                sky(2)
                thing(MANGUE, 0.6f, lift = 0f)
                actor(KOFI, 0.3f, Pose.ASSIS, Face.CONTENT)
            }
            beat("Le singe en profite : il dévore tout !") {
                set(MANGUE, 2)
                actor(SINGE, 0.75f, Pose.ASSIS, Face.RIEUR, L)
                actor(KOFI, face = Face.SURPRIS)
            }
            beat("La nuit, le singe a mal au ventre… et c'est Kofi qui rit.") {
                sky(3)
                actor(SINGE, pose = Pose.DORT, face = Face.TRISTE)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte("Le ballon et le piment", Backdrop.MARCHE) {
            sky(1)
            actor(AWA, 0.3f, Pose.DEBOUT, Face.RIEUR)
            thing(GLACE, 0.42f, lift = 0.3f)
            thing(BALLON, 0.7f)
            beat("Awa gagne un ballon et une glace à la tombola.")
            beat("La glace commence à couler.") { set(GLACE, 1) }
            beat("Pchhh ! Le ballon roule sur un tas de piments… et crève.") {
                set(BALLON, 1)
                actor(AWA, face = Face.TRISTE)
            }
            beat("Pendant qu'Awa pleure, la glace finit de fondre.") {
                thing(GLACE, 0.45f, 2, 0f)
                actor(AWA, pose = Pose.ASSIS)
            }
            beat("Le soir, Kofi lui offre… un piment. Elle éclate de rire.") {
                sky(2)
                actor(KOFI, 0.75f, Pose.DEBOUT, Face.RIEUR, L)
                actor(AWA, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte("Le riz de Tonton", Backdrop.MARCHE) {
            sky(1)
            actor(MAMIE, 0.25f, Pose.DEBOUT, Face.CONTENT)
            thing(PLAT, 0.55f, lift = 0.12f)
            thing(TABOURET, 0.55f)
            beat("À midi, Mamie sert un grand plat de riz au gras.")
            beat("Kofi et Awa mangent de bon appétit.") {
                set(PLAT, 1)
                actor(KOFI, 0.8f, Pose.ASSIS, Face.RIEUR, L)
            }
            beat("Le soir, Mamie garde le reste pour Tonton Moussa.") {
                sky(2)
                leave(KOFI)
            }
            beat("Mais le chat est passé avant lui !") {
                set(PLAT, 2)
                actor(CHAT, 0.8f, Pose.ASSIS, Face.RIEUR, L)
                actor(MAMIE, face = Face.SURPRIS)
            }
            beat("La nuit, Tonton Moussa rêve de riz… à côté du chat repu.") {
                sky(3)
                leave(MAMIE)
                actor(MOUSSA, 0.3f, Pose.DORT, Face.CONTENT)
                actor(CHAT, pose = Pose.DORT)
            }
        },
        conte("Le nid de Mamie", Backdrop.MARCHE) {
            sky(1)
            actor(AWA, 0.2f, Pose.DEBOUT, Face.CONTENT)
            actor(MAMIE, 0.85f, Pose.DEBOUT, Face.CONTENT, L)
            thing(OEUF, 0.4f)
            thing(CADEAU, 0.62f)
            beat("Awa rapporte du marché un œuf et un cadeau pour Mamie.")
            beat("Mamie ouvre le cadeau : un petit nid de paille !") {
                set(CADEAU, 1)
                actor(MAMIE, face = Face.RIEUR)
            }
            beat("Elle y pose l'œuf. Toc… toc…") {
                set(OEUF, 1)
                actor(AWA, face = Face.SURPRIS)
            }
            beat("Un poussin sort du nid !") {
                set(OEUF, 2)
                actor(AWA, pose = Pose.SAUTE, face = Face.RIEUR)
            }
            beat("Le soir, le poussin suit Mamie partout : il la prend pour sa mère.") {
                sky(2)
                actor(MAMIE, 0.6f, Pose.MARCHE, Face.RIEUR, R)
            }
        },
        conte("La bougie du tailleur", Backdrop.MARCHE) {
            sky(3)
            actor(MOUSSA, 0.3f, Pose.ASSIS, Face.CONTENT)
            thing(TISSU, 0.55f, lift = 0.1f)
            thing(BOUGIE, 0.82f, lift = 0.1f)
            beat("La nuit, Tonton Moussa allume une bougie neuve pour coudre.")
            beat("Il coupe le pagne de la fête.") { set(TISSU, 1) }
            beat("La bougie a fondu de moitié.") {
                set(BOUGIE, 1)
                actor(MOUSSA, face = Face.SURPRIS)
            }
            beat("Il coud le dernier bouton.") {
                set(TISSU, 2)
                actor(MOUSSA, face = Face.RIEUR)
            }
            beat("La bougie s'éteint : il a cousu la manche… à son pantalon !") {
                set(BOUGIE, 2)
                actor(MOUSSA, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
        },
        conte("Le cerf-volant du marché", Backdrop.MARCHE) {
            actor(KOFI, 0.3f, Pose.DEBOUT, Face.CONTENT)
            thing(CERF_VOLANT, 0.6f)
            beat("À l'aube, Kofi achète des baguettes et du papier.")
            beat("Awa et lui montent le cerf-volant.") {
                set(CERF_VOLANT, 1)
                actor(AWA, 0.85f, Pose.ASSIS, Face.RIEUR, L)
                actor(KOFI, pose = Pose.ASSIS)
            }
            beat("À midi, le vent se lève enfin.") {
                sky(1)
                actor(KOFI, pose = Pose.DEBOUT, face = Face.SURPRIS)
            }
            beat("Le cerf-volant file au-dessus des étals !") {
                set(CERF_VOLANT, 2)
                actor(KOFI, pose = Pose.COURT, face = Face.RIEUR)
                actor(AWA, pose = Pose.SAUTE)
            }
            beat("Le soir, il est toujours là-haut : la ficelle s'est prise dans une antenne.") {
                sky(2)
                actor(KOFI, pose = Pose.ASSIS, face = Face.TRISTE)
                actor(AWA, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte("La glace et les beignets", Backdrop.MARCHE) {
            sky(1)
            actor(AWA, 0.2f, Pose.DEBOUT, Face.RIEUR)
            actor(KOFI, 0.8f, Pose.DEBOUT, Face.RIEUR, L)
            thing(GLACE, 0.32f, lift = 0.3f)
            thing(PLAT, 0.62f, lift = 0.25f)
            beat("Mamie offre une glace à Awa et des beignets à Kofi.")
            beat("Kofi croque un premier beignet.") { set(PLAT, 1) }
            beat("Awa parle, parle… et sa glace fond.") {
                set(GLACE, 1)
                actor(AWA, face = Face.SURPRIS)
            }
            beat("Kofi a fini tous ses beignets.") {
                set(PLAT, 2)
                actor(KOFI, pose = Pose.ASSIS)
            }
            beat("La glace a fondu : c'est le chien qui lèche la flaque.") {
                thing(GLACE, 0.4f, 2, 0f)
                actor(CHIEN, 0.45f, Pose.DEBOUT, Face.RIEUR, L)
                actor(AWA, 0.15f, face = Face.TRISTE)
            }
        },
        conte("Le canari du client", Backdrop.MARCHE) {
            actor(MAMIE, 0.25f, Pose.ASSIS, Face.CONTENT)
            thing(CANARI, 0.5f)
            beat("À l'aube, Mamie installe ses canaris au marché.")
            beat("À midi, un client hésite longtemps.") {
                sky(1)
                actor(MOUSSA, 0.8f, Pose.DEBOUT, Face.SURPRIS, L)
            }
            beat("Il tapote le canari : il se fêle !") {
                set(CANARI, 1)
                actor(MOUSSA, 0.72f, face = Face.TRISTE)
            }
            beat("Le soir, il revient pour s'excuser.") {
                sky(2)
                actor(MOUSSA, 0.8f, Pose.MARCHE, Face.CONTENT)
            }
            beat("En s'inclinant bien bas, il le fait tomber. Crac !") {
                set(CANARI, 2)
                actor(MOUSSA, 0.72f, Pose.DEBOUT, Face.SURPRIS)
                actor(MAMIE, pose = Pose.DEBOUT, face = Face.RIEUR)
            }
        },
        conte("Le chien cueilleur", Backdrop.CHAMP) {
            sky(1)
            actor(AWA, 0.4f, Pose.DEBOUT, Face.CONTENT)
            thing(MANGUIER, 0.78f)
            thing(PANIER, 0.2f)
            beat("Awa veut remplir son panier de mangues pour le marché.")
            beat("Une mangue tombe… sur la tête du chien.") {
                set(MANGUIER, 1)
                actor(CHIEN, 0.6f, Pose.SAUTE, Face.SURPRIS)
            }
            beat("Le chien la rapporte dans le panier !") {
                set(PANIER, 1)
                actor(CHIEN, 0.3f, Pose.DEBOUT, Face.RIEUR, L)
            }
            beat("Awa secoue l'arbre : une autre dégringole.") {
                set(MANGUIER, 2)
                actor(AWA, 0.65f, Pose.SAUTE, Face.RIEUR)
                actor(CHIEN, 0.5f, Pose.COURT, facing = R)
            }
            beat("Le chien a compris le jeu : panier plein !") {
                set(MANGUIER, 3)
                set(PANIER, 2)
                actor(CHIEN, 0.35f, Pose.ASSIS, Face.RIEUR, L)
                actor(POULE, 0.1f, Pose.DEBOUT, Face.SURPRIS)
            }
        },
    )
