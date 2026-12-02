package dev.kevin.kevconte.domain.text.fr

import dev.kevin.kevconte.domain.model.TaleId
import dev.kevin.kevconte.domain.model.TaleId.AWA_GOURMANDE
import dev.kevin.kevconte.domain.model.TaleId.BALLON_MANGUES
import dev.kevin.kevconte.domain.model.TaleId.BATAILLE_EAU
import dev.kevin.kevconte.domain.model.TaleId.BEIGNETS_AUBE
import dev.kevin.kevconte.domain.model.TaleId.CADEAU_MARIES
import dev.kevin.kevconte.domain.model.TaleId.CERF_VOLANT_NUIT
import dev.kevin.kevconte.domain.model.TaleId.CHEVRE_INNOCENTE
import dev.kevin.kevconte.domain.model.TaleId.DERNIER_CONTE
import dev.kevin.kevconte.domain.model.TaleId.DESSERT_TONTON
import dev.kevin.kevconte.domain.model.TaleId.FETE_VILLAGE
import dev.kevin.kevconte.domain.model.TaleId.GLACE_GRILLEE
import dev.kevin.kevconte.domain.model.TaleId.GLACE_SEAU
import dev.kevin.kevconte.domain.model.TaleId.GRANDE_JOURNEE_KOFI
import dev.kevin.kevconte.domain.model.TaleId.GRAND_GOUTER
import dev.kevin.kevconte.domain.model.TaleId.GRAND_MATCH
import dev.kevin.kevconte.domain.model.TaleId.LONGUE_JOURNEE_MAMIE
import dev.kevin.kevconte.domain.model.TaleId.MAMAN_KOFI
import dev.kevin.kevconte.domain.model.TaleId.MAMIE_MARCHE
import dev.kevin.kevconte.domain.model.TaleId.NOYAU_MAMIE
import dev.kevin.kevconte.domain.model.TaleId.NUIT_POULE
import dev.kevin.kevconte.domain.model.TaleId.PAGNE_MOUILLE
import dev.kevin.kevconte.domain.model.TaleId.PIOU_NOIR
import dev.kevin.kevconte.domain.model.TaleId.POMPE_INUTILE
import dev.kevin.kevconte.domain.model.TaleId.POUSSIN_ASTRONOME
import dev.kevin.kevconte.domain.model.TaleId.POUSSIN_CHIEN
import dev.kevin.kevconte.domain.model.TaleId.RONFLEUR_BROUSSE
import dev.kevin.kevconte.domain.model.TaleId.SINGE_VOLEUR
import dev.kevin.kevconte.domain.model.TaleId.TAMBOUR_NUIT
import dev.kevin.kevconte.domain.model.TaleId.VEILLEE_TAMBOUR
import dev.kevin.kevconte.domain.model.TaleId.VENT_MIDI
import dev.kevin.kevconte.domain.text.TaleText
import dev.kevin.kevconte.domain.text.tale

/** Les contes des veillées 4 à 6, en français. */
internal val TALES_FR_B: Map<TaleId, TaleText> =
    mapOf(
        CHEVRE_INNOCENTE to
            tale(
                "La chèvre innocente",
                "À l'aube, Awa part cueillir des mangues en brousse.",
                "Une première mangue dans le panier.",
                "À midi, il fait chaud : Awa fait une pause à l'ombre.",
                "La chèvre secoue l'arbre : une mangue tombe… dans sa bouche.",
                "Awa cueille la dernière : panier plein.",
                "Le soir, la chèvre la suit jusqu'à la maison, l'air innocent.",
            ),
        RONFLEUR_BROUSSE to
            tale(
                "Le ronfleur de la brousse",
                "Le soir, Tonton Moussa installe le campement et une bougie neuve.",
                "Le feu crépite.",
                "La nuit tombe sur la brousse.",
                "La bougie fond doucement.",
                "Le feu n'est plus que braises.",
                "La bougie s'éteint : on entend un lion ronfler… non, c'est Tonton !",
            ),
        POUSSIN_CHIEN to
            tale(
                "Le poussin du chien",
                "À l'aube, la poule cache son œuf dans les hautes herbes.",
                "À midi, le chien renifle partout.",
                "Toc ! L'œuf se fêle.",
                "Le soleil se couche, la poule couve toujours.",
                "Un poussin sort, tout ébouriffé.",
                "La nuit, le chien monte la garde : c'est un peu son poussin, maintenant.",
            ),
        VENT_MIDI to
            tale(
                "Le vent de midi",
                "À l'aube, Kofi emporte un cerf-volant en pièces et une mangue.",
                "Il monte le cerf-volant sous un baobab.",
                "Petite pause : une bouchée de mangue.",
                "Midi : enfin du vent !",
                "Le cerf-volant monte très haut.",
                "Pendant ce temps, le singe a fini la mangue.",
            ),
        GRAND_GOUTER to
            tale(
                "Le grand goûter",
                "Mamie apporte un goûter en brousse.",
                "La glace commence à fondre.",
                "Surprise : un cadeau pour Kofi, une flûte en bambou !",
                "On attaque les beignets.",
                "La glace a fondu, tant pis.",
                "Plat vide : le singe s'enfuit avec le papier du cadeau.",
            ),
        POMPE_INUTILE to
            tale(
                "La pompe inutile",
                "Au matin, Awa a un ballon, Kofi un cadeau.",
                "Kofi ouvre son cadeau : une pompe à vélo !",
                "Midi : grand match en brousse.",
                "Le ballon finit sur une épine d'acacia.",
                "Le soir, Kofi sort fièrement sa pompe.",
                "Mais une pompe ne répare pas un ballon crevé ! Ils en rient encore la nuit.",
            ),
        NOYAU_MAMIE to
            tale(
                "Le noyau de Mamie",
                "Mamie cache une mangue sur son canari.",
                "Le singe tape dessus : le canari se fêle !",
                "Le soir, il revient avec un caillou.",
                "Crac ! Le canari se casse.",
                "Le singe croque la mangue, très fier.",
                "Il ne reste que le noyau : Mamie le plante. Un jour, un manguier !",
            ),
        TAMBOUR_NUIT to
            tale(
                "Le tambour de la nuit",
                "La nuit, Tonton Moussa sort son tambour et une bougie neuve.",
                "On partage les arachides.",
                "Boum boum : la bougie fond doucement.",
                "Plus une arachide !",
                "La bougie est consumée.",
                "Alors on allume un feu, et le tambour continue jusqu'à l'aube !",
            ),
        GLACE_SEAU to
            tale(
                "La glace sous le seau",
                "Au matin, Kofi cache une glace pour plus tard.",
                "Midi : il fait très chaud.",
                "La glace commence à fondre en cachette.",
                "Pour patienter, Kofi joue… et crève son ballon.",
                "Le soir arrive : Kofi va chercher sa glace.",
                "Il ne reste qu'une flaque rose : le chat se lèche les moustaches.",
            ),
        LONGUE_JOURNEE_MAMIE to
            tale(
                "La longue journée de Mamie",
                "Mamie a trois choses à faire aujourd'hui.",
                "D'abord, couper le pagne.",
                "Le chat saute sur le canari : il se fêle.",
                "Kofi goûte le plat en cachette.",
                "Mamie a fini de coudre.",
                "Le plat est vide : Kofi dort, le ventre plein, enroulé dans le pagne neuf !",
            ),
        MAMAN_KOFI to
            tale(
                "La maman de Kofi",
                "À l'aube, l'œuf de la poule roule jusqu'à la rivière.",
                "À midi, la poule le cherche en criant.",
                "Kofi le trouve dans les roseaux : il est déjà fêlé !",
                "Le soir, il le ramène en courant.",
                "Le poussin sort… dans les mains de Kofi.",
                "Depuis cette nuit, le poussin croit que Kofi est sa maman.",
            ),
        DESSERT_TONTON to
            tale(
                "Le dessert de Tonton",
                "Tonton Moussa prépare un festin.",
                "Il allume le feu.",
                "Il goûte la mangue du dessert, juste un peu.",
                "Les invités attaquent le plat.",
                "Le feu n'est plus que braises.",
                "Plat vide, place au dessert… que Tonton a goûté jusqu'au noyau !",
            ),
        CERF_VOLANT_NUIT to
            tale(
                "Le cerf-volant de nuit",
                "Le soir, Awa veut faire voler un cerf-volant sous les étoiles.",
                "Elle le monte avec Kofi.",
                "La nuit tombe.",
                "La bougie fond pendant qu'ils vérifient les nœuds.",
                "Le cerf-volant monte dans le noir.",
                "La bougie est consumée : on ne voit plus rien, mais on l'entend claquer !",
            ),
        BEIGNETS_AUBE to
            tale(
                "Les beignets de l'aube",
                "À l'aube, Mamie pose un plat de beignets près du foyer.",
                "Elle allume le feu pour le thé.",
                "Midi : les voisins arrivent.",
                "Chacun prend un beignet.",
                "Le feu s'éteint doucement.",
                "Plat vide : Mamie n'en a pas mangé un seul ! Elle rit quand même.",
            ),
        BATAILLE_EAU to
            tale(
                "La bataille d'eau",
                "Jour de fête au bord de la rivière.",
                "Le ballon crève sur un roseau.",
                "La glace fond dans la main d'Awa.",
                "Kofi cogne le canari avec sa pagaie.",
                "La glace a fondu.",
                "Le canari se casse : la fête finit en grande bataille d'eau !",
            ),
        AWA_GOURMANDE to
            tale(
                "Awa la gourmande",
                "Mamie a un manguier ; Awa, une mangue de côté.",
                "Kofi cueille une mangue pour le panier.",
                "Awa croque la mangue qu'elle avait gardée.",
                "Le singe cueille la suivante.",
                "La dernière va dans le panier : plein !",
                "Awa a fini la sienne… et regarde le panier, gourmande.",
            ),
        VEILLEE_TAMBOUR to
            tale(
                "La veillée du tambour",
                "Le soir, Mamie allume une bougie neuve : le village se réunit.",
                "On allume le grand feu.",
                "Il fait nuit noire.",
                "La bougie de Mamie a fondu de moitié.",
                "Le feu n'est plus que braises.",
                "La bougie est consumée, mais le tambour continue jusqu'à l'aube.",
            ),
        BALLON_MANGUES to
            tale(
                "Le ballon et les mangues",
                "Kofi joue au ballon sous le manguier.",
                "Le ballon fait tomber une mangue !",
                "Puis une deuxième !",
                "Le soir, Kofi vise exprès.",
                "Mais le ballon crève sur une branche.",
                "Alors Kofi grimpe : la dernière mangue est pour lui.",
            ),
        CADEAU_MARIES to
            tale(
                "Le cadeau des mariés",
                "À l'aube, Mamie doit coudre la robe d'une mariée.",
                "Elle coupe le tissu.",
                "À midi, Awa garde le cadeau des mariés.",
                "La robe est cousue.",
                "Le soir, la fête commence.",
                "La mariée ouvre le cadeau : du fil et une aiguille, au cas où !",
            ),
        PIOU_NOIR to
            tale(
                "Piou dans le noir",
                "Une nuit, Mamie veille sur l'œuf de la poule.",
                "Elle grignote quelques arachides.",
                "La bougie fond.",
                "Toc… l'œuf se fêle !",
                "Plus d'arachides : Mamie se ronge les ongles.",
                "Le poussin sort pile quand la bougie s'éteint : « Piou ! » dans le noir.",
            ),
        GRANDE_JOURNEE_KOFI to
            tale(
                "La grande journée de Kofi",
                "Kofi se lève avec un plan : faire voler un cerf-volant.",
                "Il le monte avant même le petit déjeuner.",
                "Petit déjeuner : une bouchée de mangue.",
                "À midi, toujours pas de vent.",
                "Il finit sa mangue en attendant.",
                "Le soir, une brise se lève !",
                "Le cerf-volant s'envole… et Kofi s'endort, la ficelle à la main.",
            ),
        MAMIE_MARCHE to
            tale(
                "Mamie au marché",
                "À l'aube, Mamie part vendre ses canaris.",
                "Elle achète des tomates en chemin.",
                "Midi : le marché déborde de monde.",
                "Le chien bouscule l'étal : le canari se fêle.",
                "Elle remplit son panier d'oignons.",
                "Le soir, elle rentre, fatiguée.",
                "Elle s'assoit… sur le canari. Crac ! Elle rit aux larmes.",
            ),
        POUSSIN_ASTRONOME to
            tale(
                "Le poussin astronome",
                "Awa surveille un œuf ; Kofi a un cerf-volant à monter.",
                "Le cerf-volant est prêt.",
                "L'œuf se fêle !",
                "Kofi recule… et marche sur le ballon. Pchhh.",
                "Le cerf-volant décolle.",
                "Le poussin sort de l'œuf…",
                "…et passe la soirée le bec en l'air, à regarder le cerf-volant.",
            ),
        FETE_VILLAGE to
            tale(
                "La fête au village",
                "Le soir de la fête, tout est prêt.",
                "Mamie ouvre le cadeau du village : un tambour tout neuf !",
                "La nuit tombe : on danse.",
                "On mange.",
                "Les bougies fondent.",
                "Le plat est vide.",
                "Bougies consumées : Mamie, elle, danse encore !",
            ),
        SINGE_VOLEUR to
            tale(
                "Le singe voleur",
                "Le singe guette le manguier d'Awa.",
                "Awa cueille une mangue pour son panier.",
                "Le singe croque la mangue qu'Awa avait posée sur le mur.",
                "Il cueille la suivante en cachette.",
                "Il dévore celle du mur jusqu'au noyau.",
                "Awa cueille la dernière : panier plein.",
                "Le soir, le singe a le ventre si rond qu'il ne peut plus grimper !",
            ),
        GLACE_GRILLEE to
            tale(
                "La glace grillée",
                "Au matin, Kofi rapporte une glace ; Tonton prépare le feu.",
                "Le feu crépite.",
                "Kofi s'approche trop près : sa glace coule.",
                "Midi : il fait de plus en plus chaud.",
                "Plus de glace du tout.",
                "Le feu s'éteint en braises.",
                "Le soir, Kofi demande à Tonton une glace… grillée !",
            ),
        PAGNE_MOUILLE to
            tale(
                "Le pagne mouillé",
                "À l'aube, Mamie et Awa vont coudre au bord de la rivière.",
                "Le tissu est coupé.",
                "Le canari d'eau se fêle sur un caillou.",
                "Midi : pause à l'ombre.",
                "Le pagne est cousu.",
                "Le canari se casse : tout est trempé.",
                "Le soir, Awa porte le pagne… mouillé, mais magnifique.",
            ),
        NUIT_POULE to
            tale(
                "La nuit de la poule",
                "Cette nuit, la poule ne dort pas : son œuf va éclore.",
                "Tonton allume un feu pour la réchauffer.",
                "Mamie veille à la lueur d'une bougie qui fond.",
                "L'œuf se fêle.",
                "Le feu baisse.",
                "La bougie s'éteint.",
                "Le poussin sort dans le noir… la seule réveillée, c'est la poule !",
            ),
        GRAND_MATCH to
            tale(
                "Le grand match",
                "Grand match de la cour contre le champ !",
                "Mamie sert des beignets aux joueurs.",
                "La glace de l'arbitre commence à fondre.",
                "Le ballon crève sur le poteau.",
                "Le soir, on cherche un autre ballon.",
                "La glace a fondu.",
                "Plus de beignets : on rejoue demain, avec une calebasse pour ballon.",
            ),
        DERNIER_CONTE to
            tale(
                "Le dernier conte",
                "Le dernier conte : celui de toute la cour.",
                "La plante de Kofi sort de terre.",
                "Awa ouvre son cadeau.",
                "La chèvre cogne le canari.",
                "Mamie croque la mangue.",
                "La plante fleurit.",
                "Canari cassé, mangue finie… Le griot dit « Cric ! » : à toi de dire « Crac ! »",
            ),
    )
