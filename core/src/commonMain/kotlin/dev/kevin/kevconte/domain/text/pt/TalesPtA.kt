package dev.kevin.kevconte.domain.text.pt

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

/** Les contes des veillées 1 à 3, en portugais. */
internal val TALES_PT_A: Map<TaleId, TaleText> =
    mapOf(
        JOURNEE_AWA to
            tale(
                "O dia de Awa",
                "O sol nasce: Awa abre bem os olhos.",
                "Ao meio-dia, Awa brinca de bola com o cachorro.",
                "À tardinha, o cachorro adormece… em cima dos pés de Awa!",
            ),
        GLACE_KOFI to
            tale(
                "O sorvete de Kofi",
                "Kofi compra um sorvete de hibisco.",
                "Está tão quente que ele escorre pelos dedos.",
                "Só sobra uma poça cor-de-rosa… e um gato todo feliz.",
            ),
        SIESTE_MOUSSA to
            tale(
                "A soneca do tio Moussa",
                "De madrugada, o tio Moussa se senta para tirar uma soneca.",
                "Ao meio-dia, ele fecha um olho, depois o outro.",
                "À tardinha, ele continua roncando.",
                "Cai a noite: ele acorda e diz «Bom dia!»",
            ),
        CHEVRE_CANARI to
            tale(
                "A cabra e o pote",
                "De manhã, a vovó deixa o seu pote de água fresquinha.",
                "Ao meio-dia, a cabra chega perto, com olhar guloso.",
                "Bum! Uma chifrada: o pote racha.",
                "Crac! O pote quebra… e a cabra bebe a poça.",
            ),
        POUSSIN_PRESSE to
            tale(
                "O pintinho apressado",
                "Ao raiar do dia, a galinha choca o seu ovo.",
                "Ao meio-dia, ela vai beber um pouquinho.",
                "Toc toc! O ovo racha sozinho.",
                "O pintinho sai… e segue o cachorro, achando que ele é a mãe!",
            ),
        PANIER_MANGUES to
            tale(
                "O cesto de mangas",
                "De manhã, Kofi sobe na mangueira.",
                "Uma manga cai direitinho no cesto.",
                "Depois duas, depois três: cesto cheio!",
                "À tardinha, Kofi continua lá em cima: ele não sabe descer!",
            ),
        CERF_VOLANT_COUR to
            tale(
                "A pipa",
                "De manhã, Kofi espalha as peças da sua pipa.",
                "Awa ajuda a montá-la.",
                "Ao meio-dia, o vento a leva para o céu!",
                "À tardinha, ela ainda voa: ninguém quer voltar para casa.",
            ),
        BEIGNETS_ANNIVERSAIRE to
            tale(
                "Os bolinhos de aniversário",
                "É aniversário de Awa: um presente está esperando por ela.",
                "Awa abre o presente: miçangas de todas as cores!",
                "Todo mundo prova os bolinhos.",
                "O cachorro acaba com a travessa… e lambe os dedos de Kofi.",
            ),
        FLEUR_KOFI to
            tale(
                "A flor de Kofi",
                "Kofi planta uma semente e sai correndo para jogar bola.",
                "Um broto sai da terra!",
                "Pfff! A bola cai num espinho.",
                "Não faz mal: a flor, essa sim, está linda.",
            ),
        FEU_VEILLEE to
            tale(
                "A fogueira das histórias",
                "À tardinha, o tio Moussa empilha a lenha.",
                "Cai a noite: todo mundo espera a história.",
                "O fogo acende: hora das histórias!",
                "Só restam brasas: todos dormem, menos o tio, que continua contando.",
            ),
        BOUBOU_ENVERS to
            tale(
                "O bubu do avesso",
                "De manhã, o tio Moussa leva um belo corte de tecido para a vovó costureira.",
                "Ao meio-dia, a vovó procura a tesoura… que está na cabeça dela.",
                "Tec, tec: o tecido está cortado.",
                "Quando a noite chega, ela costura sem parar.",
                "O tio Moussa veste o bubu… do avesso!",
            ),
        MANGUE_SINGE to
            tale(
                "A manga do macaco",
                "Kofi compra a manga mais bonita da feira.",
                "Ele dá uma mordida enorme. Hum!",
                "O sol se põe: Kofi larga a manga para amarrar a sandália.",
                "O macaco aproveita: devora tudo!",
                "De noite, o macaco está com dor de barriga… e quem ri é Kofi.",
            ),
        BALLON_PIMENT to
            tale(
                "A bola e a pimenta",
                "Awa ganha uma bola e um sorvete na rifa.",
                "O sorvete começa a escorrer.",
                "Pfff! A bola rola num monte de pimentas… e fura.",
                "Enquanto Awa chora, o sorvete acaba de derreter.",
                "À tardinha, Kofi dá a ela… uma pimenta. Ela cai na gargalhada.",
            ),
        RIZ_TONTON to
            tale(
                "O arroz do tio",
                "Ao meio-dia, a vovó serve uma travessa grande de arroz jollof.",
                "Kofi e Awa comem com vontade.",
                "À tardinha, a vovó guarda o resto para o tio Moussa.",
                "Mas o gato passou antes dele!",
                "De noite, o tio Moussa sonha com arroz… ao lado do gato empanturrado.",
            ),
        NID_MAMIE to
            tale(
                "O ninho da vovó",
                "Awa traz da feira um ovo e um presente para a vovó.",
                "A vovó abre o presente: um ninho de palha!",
                "Ela põe o ovo dentro. Toc… toc…",
                "Um pintinho sai do ninho!",
                "À tardinha, o pintinho segue a vovó por todo lado: acha que ela é a mãe dele.",
            ),
        BOUGIE_TAILLEUR to
            tale(
                "A vela do alfaiate",
                "De noite, o tio Moussa acende uma vela nova para costurar.",
                "Ele corta a canga da festa.",
                "A vela já derreteu pela metade.",
                "Ele costura o último botão.",
                "A vela apaga: ele costurou a manga… na própria calça!",
            ),
        CERF_VOLANT_MARCHE to
            tale(
                "A pipa da feira",
                "De madrugada, Kofi compra varetas e papel.",
                "Ele e Awa montam a pipa.",
                "Ao meio-dia, o vento enfim aparece.",
                "A pipa passa voando por cima das barracas!",
                "À tardinha, ela continua lá no alto: a linha enroscou numa antena.",
            ),
        GLACE_BEIGNETS to
            tale(
                "O sorvete e os bolinhos",
                "A vovó dá um sorvete para Awa e bolinhos para Kofi.",
                "Kofi morde o primeiro bolinho.",
                "Awa fala, fala… e o sorvete derrete.",
                "Kofi já comeu todos os bolinhos.",
                "O sorvete derreteu: quem lambe a poça é o cachorro.",
            ),
        CANARI_CLIENT to
            tale(
                "O pote do freguês",
                "De madrugada, a vovó arruma os seus potes na feira.",
                "Ao meio-dia, um freguês fica muito tempo em dúvida.",
                "Ele dá batidinhas no pote: o pote racha!",
                "À tardinha, ele volta para pedir desculpas.",
                "Fazendo uma reverência bem baixa, ele derruba o pote. Crac!",
            ),
        CHIEN_CUEILLEUR to
            tale(
                "O cachorro colhedor",
                "Awa quer encher o cesto de mangas para a feira.",
                "Uma manga cai… na cabeça do cachorro.",
                "O cachorro leva a manga para o cesto!",
                "Awa sacode a árvore: outra despenca.",
                "O cachorro entendeu a brincadeira: cesto cheio!",
            ),
        POULE_POUSSES to
            tale(
                "A galinha e os brotos",
                "A vovó planta as sementes; a galinha choca bem ao lado.",
                "Os brotos saem da terra.",
                "O ovo da galinha racha.",
                "Um pintinho sai… e vai direto para os brotos!",
                "Tarde demais para ele: as flores já estão altas demais.",
            ),
        POISSONS_TONTON to
            tale(
                "Os peixes do tio",
                "O tio Moussa traz uma travessa cheia de peixes.",
                "Kofi acende o fogo para assá-los.",
                "O sol se põe; o cheirinho chega até a aldeia.",
                "Todo mundo se esbalda.",
                "Só restam brasas e espinhas: o gato fica emburrado.",
            ),
        CUEILLETTE_VOLANTE to
            tale(
                "A colheita voadora",
                "Kofi constrói uma pipa debaixo da mangueira.",
                "Pronto, está montada!",
                "Ela sobe…",
                "…e de passagem derruba uma manga!",
                "Depois outra: Kofi acaba de inventar a colheita voadora.",
            ),
        PIQUE_NIQUE to
            tale(
                "O piquenique",
                "Awa e Kofi fazem um piquenique na beira do rio.",
                "O sorvete de Awa já está escorrendo.",
                "A bola cai entre os juncos: furada!",
                "O sol se põe sobre a água.",
                "O sorvete derreteu: os peixes fazem a festa.",
            ),
        ANNIVERSAIRE_KOFI to
            tale(
                "O aniversário de Kofi",
                "Na noite do seu aniversário, Kofi espera os amigos.",
                "Ele abre o presente: um tambor!",
                "A vela do bolo derrete durante as músicas.",
                "Todo mundo prova o bolo.",
                "Prato vazio, vela apagada: a cabra comeu o último pedaço.",
            ),
        CANARI_AWA to
            tale(
                "O pote de Awa",
                "De madrugada, Awa vai buscar água no rio.",
                "Ao meio-dia, ela enche o pote cantando.",
                "Ela tropeça numa raiz: o pote racha.",
                "À tardinha, ela volta devagar… bem devagarinho.",
                "Ao chegar, ela pousa o pote… crac! A vovó chora de rir.",
            ),
        MAIS_KOFI to
            tale(
                "O milho de Kofi",
                "Kofi planta milho.",
                "Os brotos saem.",
                "As plantas florescem.",
                "A galinha ajuda na colheita… bicando metade.",
                "Cesto cheio mesmo assim: Kofi volta para casa, orgulhoso como um rei.",
            ),
        SINGE_IMITATEUR to
            tale(
                "O macaco imitador",
                "O macaco observa Awa, que segura uma manga.",
                "Awa morde a manga.",
                "O macaco colhe uma manga para fazer igual.",
                "Awa terminou a dela.",
                "O macaco colhe outra… e dá para ela!",
            ),
        CAMP_BORD_EAU to
            tale(
                "O acampamento na beira d'água",
                "À tardinha, as crianças acampam na beira do rio.",
                "O tio Moussa acende o fogo.",
                "Cai a noite: hora de contar histórias.",
                "Todos dividem o amendoim torrado.",
                "Brasas e travessa vazia: o cachorro ronca de barriga cheia.",
            ),
        POT_FLEURS to
            tale(
                "O vaso de flores",
                "A vovó prepara uma canga para a festa, na beira d'água.",
                "Ela corta o tecido.",
                "Kofi bate no pote com o remo: rachado!",
                "A canga está costurada.",
                "O pote quebra: a vovó faz dele… um vaso de flores.",
            ),
    )
