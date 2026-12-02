package dev.kevin.kevconte.domain.text.fr

import dev.kevin.kevconte.domain.model.TaleId
import dev.kevin.kevconte.domain.model.TaleId.ANNIVERSAIRE_KOFI
import dev.kevin.kevconte.domain.model.TaleId.BALLON_PIMENT
import dev.kevin.kevconte.domain.model.TaleId.BEIGNETS_ANNIVERSAIRE
import dev.kevin.kevconte.domain.model.TaleId.BOUBOU_ENVERS
import dev.kevin.kevconte.domain.model.TaleId.BOUGIE_TAILLEUR
import dev.kevin.kevconte.domain.model.TaleId.CAMP_BORD_EAU
import dev.kevin.kevconte.domain.model.TaleId.CANARI_AWA
import dev.kevin.kevconte.domain.model.TaleId.CANARI_CLIENT
import dev.kevin.kevconte.domain.model.TaleId.CERF_VOLANT_COUR
import dev.kevin.kevconte.domain.model.TaleId.CERF_VOLANT_MARCHE
import dev.kevin.kevconte.domain.model.TaleId.CHEVRE_CANARI
import dev.kevin.kevconte.domain.model.TaleId.CHIEN_CUEILLEUR
import dev.kevin.kevconte.domain.model.TaleId.CUEILLETTE_VOLANTE
import dev.kevin.kevconte.domain.model.TaleId.FEU_VEILLEE
import dev.kevin.kevconte.domain.model.TaleId.FLEUR_KOFI
import dev.kevin.kevconte.domain.model.TaleId.GLACE_BEIGNETS
import dev.kevin.kevconte.domain.model.TaleId.GLACE_KOFI
import dev.kevin.kevconte.domain.model.TaleId.JOURNEE_AWA
import dev.kevin.kevconte.domain.model.TaleId.MAIS_KOFI
import dev.kevin.kevconte.domain.model.TaleId.MANGUE_SINGE
import dev.kevin.kevconte.domain.model.TaleId.NID_MAMIE
import dev.kevin.kevconte.domain.model.TaleId.PANIER_MANGUES
import dev.kevin.kevconte.domain.model.TaleId.PIQUE_NIQUE
import dev.kevin.kevconte.domain.model.TaleId.POISSONS_TONTON
import dev.kevin.kevconte.domain.model.TaleId.POT_FLEURS
import dev.kevin.kevconte.domain.model.TaleId.POULE_POUSSES
import dev.kevin.kevconte.domain.model.TaleId.POUSSIN_PRESSE
import dev.kevin.kevconte.domain.model.TaleId.RIZ_TONTON
import dev.kevin.kevconte.domain.model.TaleId.SIESTE_MOUSSA
import dev.kevin.kevconte.domain.model.TaleId.SINGE_IMITATEUR
import dev.kevin.kevconte.domain.text.TaleText
import dev.kevin.kevconte.domain.text.tale

/** Les contes des veillées 1 à 3, en français. */
internal val TALES_FR_A: Map<TaleId, TaleText> =
    mapOf(
        JOURNEE_AWA to
            tale(
                "La journée d'Awa",
                "Le soleil se lève : Awa ouvre grand les yeux.",
                "À midi, Awa joue à la balle avec le chien.",
                "Le soir, le chien s'endort… sur les pieds d'Awa !",
            ),
        GLACE_KOFI to
            tale(
                "La glace de Kofi",
                "Kofi s'achète une glace au bissap.",
                "Il fait si chaud qu'elle coule sur ses doigts.",
                "Il ne reste qu'une flaque rose… et un chat ravi.",
            ),
        SIESTE_MOUSSA to
            tale(
                "La sieste de Tonton Moussa",
                "À l'aube, Tonton Moussa s'assoit pour une petite sieste.",
                "À midi, il ferme un œil, puis l'autre.",
                "Le soir, il ronfle toujours.",
                "La nuit tombe : il se réveille et dit « Bonjour ! »",
            ),
        CHEVRE_CANARI to
            tale(
                "La chèvre et le canari",
                "Au matin, Mamie pose son canari d'eau fraîche.",
                "À midi, la chèvre s'approche, l'œil gourmand.",
                "Bing ! Un coup de corne : le canari se fêle.",
                "Crac ! Le canari se casse… et la chèvre boit la flaque.",
            ),
        POUSSIN_PRESSE to
            tale(
                "Le poussin pressé",
                "Au lever du jour, la poule couve son œuf.",
                "À midi, elle va boire un peu.",
                "Toc toc ! L'œuf se fêle tout seul.",
                "Le poussin sort… et suit le chien, qu'il prend pour sa mère !",
            ),
        PANIER_MANGUES to
            tale(
                "Le panier de mangues",
                "Au matin, Kofi grimpe dans le manguier.",
                "Une mangue tombe pile dans le panier.",
                "Puis deux, puis trois : panier plein !",
                "Le soir, Kofi est toujours perché : il ne sait pas descendre !",
            ),
        CERF_VOLANT_COUR to
            tale(
                "Le cerf-volant",
                "Au matin, Kofi étale les pièces de son cerf-volant.",
                "Awa l'aide à le monter.",
                "À midi, le vent l'emporte dans le ciel !",
                "Le soir, il vole encore : personne ne veut rentrer.",
            ),
        BEIGNETS_ANNIVERSAIRE to
            tale(
                "Les beignets d'anniversaire",
                "C'est l'anniversaire d'Awa : un cadeau l'attend.",
                "Awa ouvre son cadeau : des perles de toutes les couleurs !",
                "Tout le monde goûte les beignets.",
                "Le chien finit le plat… et lèche les doigts de Kofi.",
            ),
        FLEUR_KOFI to
            tale(
                "La fleur de Kofi",
                "Kofi sème une graine, puis file jouer au ballon.",
                "Une pousse sort de terre !",
                "Pchhh ! Le ballon finit sur une épine.",
                "Pas grave : la fleur, elle, est magnifique.",
            ),
        FEU_VEILLEE to
            tale(
                "Le feu de la veillée",
                "Le soir, Tonton Moussa empile le bois.",
                "La nuit tombe : tout le monde attend le conte.",
                "Le feu s'allume : place aux histoires !",
                "Plus que des braises : tout le monde dort, sauf Tonton qui raconte encore.",
            ),
        BOUBOU_ENVERS to
            tale(
                "Le boubou à l'envers",
                "Au matin, Tonton Moussa apporte un beau coupon à Mamie la couturière.",
                "À midi, Mamie cherche ses ciseaux… posés sur sa tête.",
                "Clac, clac : le tissu est coupé.",
                "Le soir venu, elle coud sans s'arrêter.",
                "Tonton Moussa enfile son boubou… à l'envers !",
            ),
        MANGUE_SINGE to
            tale(
                "La mangue du singe",
                "Kofi achète la plus belle mangue du marché.",
                "Il en croque un gros morceau. Miam !",
                "Le soleil baisse : Kofi pose sa mangue pour lacer sa sandale.",
                "Le singe en profite : il dévore tout !",
                "La nuit, le singe a mal au ventre… et c'est Kofi qui rit.",
            ),
        BALLON_PIMENT to
            tale(
                "Le ballon et le piment",
                "Awa gagne un ballon et une glace à la tombola.",
                "La glace commence à couler.",
                "Pchhh ! Le ballon roule sur un tas de piments… et crève.",
                "Pendant qu'Awa pleure, la glace finit de fondre.",
                "Le soir, Kofi lui offre… un piment. Elle éclate de rire.",
            ),
        RIZ_TONTON to
            tale(
                "Le riz de Tonton",
                "À midi, Mamie sert un grand plat de riz au gras.",
                "Kofi et Awa mangent de bon appétit.",
                "Le soir, Mamie garde le reste pour Tonton Moussa.",
                "Mais le chat est passé avant lui !",
                "La nuit, Tonton Moussa rêve de riz… à côté du chat repu.",
            ),
        NID_MAMIE to
            tale(
                "Le nid de Mamie",
                "Awa rapporte du marché un œuf et un cadeau pour Mamie.",
                "Mamie ouvre le cadeau : un petit nid de paille !",
                "Elle y pose l'œuf. Toc… toc…",
                "Un poussin sort du nid !",
                "Le soir, le poussin suit Mamie partout : il la prend pour sa mère.",
            ),
        BOUGIE_TAILLEUR to
            tale(
                "La bougie du tailleur",
                "La nuit, Tonton Moussa allume une bougie neuve pour coudre.",
                "Il coupe le pagne de la fête.",
                "La bougie a fondu de moitié.",
                "Il coud le dernier bouton.",
                "La bougie s'éteint : il a cousu la manche… à son pantalon !",
            ),
        CERF_VOLANT_MARCHE to
            tale(
                "Le cerf-volant du marché",
                "À l'aube, Kofi achète des baguettes et du papier.",
                "Awa et lui montent le cerf-volant.",
                "À midi, le vent se lève enfin.",
                "Le cerf-volant file au-dessus des étals !",
                "Le soir, il est toujours là-haut : la ficelle s'est prise dans une antenne.",
            ),
        GLACE_BEIGNETS to
            tale(
                "La glace et les beignets",
                "Mamie offre une glace à Awa et des beignets à Kofi.",
                "Kofi croque un premier beignet.",
                "Awa parle, parle… et sa glace fond.",
                "Kofi a fini tous ses beignets.",
                "La glace a fondu : c'est le chien qui lèche la flaque.",
            ),
        CANARI_CLIENT to
            tale(
                "Le canari du client",
                "À l'aube, Mamie installe ses canaris au marché.",
                "À midi, un client hésite longtemps.",
                "Il tapote le canari : il se fêle !",
                "Le soir, il revient pour s'excuser.",
                "En s'inclinant bien bas, il le fait tomber. Crac !",
            ),
        CHIEN_CUEILLEUR to
            tale(
                "Le chien cueilleur",
                "Awa veut remplir son panier de mangues pour le marché.",
                "Une mangue tombe… sur la tête du chien.",
                "Le chien la rapporte dans le panier !",
                "Awa secoue l'arbre : une autre dégringole.",
                "Le chien a compris le jeu : panier plein !",
            ),
        POULE_POUSSES to
            tale(
                "La poule et les pousses",
                "Mamie sème ses graines ; la poule couve juste à côté.",
                "Les pousses sortent de terre.",
                "L'œuf de la poule se fêle.",
                "Un poussin sort… et file droit vers les pousses !",
                "Trop tard pour lui : les fleurs sont déjà trop hautes.",
            ),
        POISSONS_TONTON to
            tale(
                "Les poissons de Tonton",
                "Tonton Moussa rapporte un plat plein de poissons.",
                "Kofi allume le feu pour les griller.",
                "Le soleil se couche ; ça sent bon jusqu'au village.",
                "Tout le monde se régale.",
                "Plus que des braises et des arêtes : le chat boude.",
            ),
        CUEILLETTE_VOLANTE to
            tale(
                "La cueillette volante",
                "Kofi construit un cerf-volant sous le manguier.",
                "Le voilà monté !",
                "Il s'envole…",
                "…et décroche une mangue au passage !",
                "Puis une autre : Kofi vient d'inventer la cueillette volante.",
            ),
        PIQUE_NIQUE to
            tale(
                "Le pique-nique",
                "Awa et Kofi pique-niquent au bord de la rivière.",
                "La glace d'Awa coule déjà.",
                "Le ballon tombe dans les roseaux : crevé !",
                "Le soleil se couche sur l'eau.",
                "La glace a fondu : les poissons font la fête.",
            ),
        ANNIVERSAIRE_KOFI to
            tale(
                "L'anniversaire de Kofi",
                "Le soir de son anniversaire, Kofi attend ses amis.",
                "Il ouvre son cadeau : un tambour !",
                "La bougie du gâteau fond pendant les chansons.",
                "Tout le monde goûte au gâteau.",
                "Plat vide, bougie éteinte : la chèvre a eu la dernière part.",
            ),
        CANARI_AWA to
            tale(
                "Le canari d'Awa",
                "À l'aube, Awa va chercher de l'eau à la rivière.",
                "À midi, elle remplit son canari en chantant.",
                "Elle trébuche sur une racine : le canari se fêle.",
                "Le soir, elle rentre doucement… très doucement.",
                "Arrivée, elle pose le canari… crac ! Mamie rit aux larmes.",
            ),
        MAIS_KOFI to
            tale(
                "Le maïs de Kofi",
                "Kofi sème du maïs.",
                "Les pousses sortent.",
                "Les plantes fleurissent.",
                "La poule l'aide à récolter… en picorant la moitié.",
                "Panier plein quand même : Kofi rentre, fier comme un roi.",
            ),
        SINGE_IMITATEUR to
            tale(
                "Le singe imitateur",
                "Le singe regarde Awa qui tient une mangue.",
                "Awa croque sa mangue.",
                "Le singe cueille une mangue pour faire pareil.",
                "Awa a fini la sienne.",
                "Le singe en cueille une autre… et la lui offre !",
            ),
        CAMP_BORD_EAU to
            tale(
                "Le camp au bord de l'eau",
                "Le soir, les enfants campent au bord de la rivière.",
                "Tonton Moussa allume le feu.",
                "La nuit tombe : on se raconte des histoires.",
                "On partage les arachides grillées.",
                "Braises et plat vide : le chien ronfle, le ventre rond.",
            ),
        POT_FLEURS to
            tale(
                "Le pot de fleurs",
                "Mamie prépare un pagne pour la fête, au bord de l'eau.",
                "Elle coupe le tissu.",
                "Kofi cogne le canari avec sa pagaie : fêlé !",
                "Le pagne est cousu.",
                "Le canari se casse : Mamie en fait… un pot de fleurs.",
            ),
    )
