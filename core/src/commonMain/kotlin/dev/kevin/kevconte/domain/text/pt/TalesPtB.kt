package dev.kevin.kevconte.domain.text.pt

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

/** Les contes des veillées 4 à 6, en portugais. */
internal val TALES_PT_B: Map<TaleId, TaleText> =
    mapOf(
        CHEVRE_INNOCENTE to
            tale(
                "A cabra inocente",
                "De madrugada, Awa vai colher mangas no mato.",
                "A primeira manga vai para o cesto.",
                "Ao meio-dia, está quente: Awa descansa na sombra.",
                "A cabra sacode a árvore: uma manga cai… direto na boca dela.",
                "Awa colhe a última: cesto cheio.",
                "À tardinha, a cabra a segue até em casa, com cara de inocente.",
            ),
        RONFLEUR_BROUSSE to
            tale(
                "O roncador do mato",
                "À tardinha, o tio Moussa monta o acampamento e acende uma vela nova.",
                "O fogo crepita.",
                "A noite cai sobre o mato.",
                "A vela derrete devagar.",
                "O fogo virou só brasas.",
                "A vela apaga: ouve-se um leão roncando… não, é o tio!",
            ),
        POUSSIN_CHIEN to
            tale(
                "O pintinho do cachorro",
                "De madrugada, a galinha esconde o ovo no capim alto.",
                "Ao meio-dia, o cachorro fareja tudo.",
                "Toc! O ovo racha.",
                "O sol se põe, e a galinha continua chocando.",
                "Sai um pintinho, todo descabelado.",
                "De noite, o cachorro monta guarda: agora o pintinho é um pouco dele.",
            ),
        VENT_MIDI to
            tale(
                "O vento do meio-dia",
                "De madrugada, Kofi leva uma pipa desmontada e uma manga.",
                "Ele monta a pipa debaixo de um baobá.",
                "Uma pausa: uma mordida de manga.",
                "Meio-dia: finalmente, vento!",
                "A pipa sobe bem alto.",
                "Enquanto isso, o macaco terminou a manga.",
            ),
        GRAND_GOUTER to
            tale(
                "O grande lanche",
                "A vovó leva um lanche para o mato.",
                "O sorvete começa a derreter.",
                "Surpresa: um presente para Kofi, uma flauta de bambu!",
                "Todo mundo ataca os bolinhos.",
                "O sorvete derreteu, paciência.",
                "Travessa vazia: o macaco foge com o papel do presente.",
            ),
        POMPE_INUTILE to
            tale(
                "A bomba inútil",
                "De manhã, Awa tem uma bola e Kofi, um presente.",
                "Kofi abre o presente: uma bomba de bicicleta!",
                "Meio-dia: grande jogo no mato.",
                "A bola acaba num espinho de acácia.",
                "À tardinha, Kofi tira a bomba, todo orgulhoso.",
                "Mas bomba não conserta bola furada! De noite, eles ainda estão rindo.",
            ),
        NOYAU_MAMIE to
            tale(
                "O caroço da vovó",
                "A vovó esconde uma manga em cima do pote.",
                "O macaco bate nele: o pote racha!",
                "À tardinha, ele volta com uma pedra.",
                "Crac! O pote quebra.",
                "O macaco morde a manga, todo prosa.",
                "Só sobra o caroço: a vovó o planta. Um dia, uma mangueira!",
            ),
        TAMBOUR_NUIT to
            tale(
                "O tambor da noite",
                "De noite, o tio Moussa traz o tambor e uma vela nova.",
                "Todos dividem o amendoim.",
                "Bum bum: a vela derrete devagar.",
                "Não sobrou nem um amendoim!",
                "A vela se consumiu.",
                "Então acendem uma fogueira, e o tambor continua até o amanhecer!",
            ),
        GLACE_SEAU to
            tale(
                "O sorvete debaixo do balde",
                "De manhã, Kofi esconde um sorvete para mais tarde.",
                "Meio-dia: está muito quente.",
                "O sorvete começa a derreter escondido.",
                "Para passar o tempo, Kofi brinca… e fura a bola.",
                "Chega a tardinha: Kofi vai buscar o sorvete.",
                "Só sobra uma poça cor-de-rosa: o gato lambe os bigodes.",
            ),
        LONGUE_JOURNEE_MAMIE to
            tale(
                "O longo dia da vovó",
                "A vovó tem três coisas para fazer hoje.",
                "Primeiro, cortar a canga.",
                "O gato pula no pote: ele racha.",
                "Kofi prova a comida escondido.",
                "A vovó terminou de costurar.",
                "A travessa está vazia: Kofi dorme de barriga cheia, enrolado na canga nova!",
            ),
        MAMAN_KOFI to
            tale(
                "Kofi, a mamãe",
                "De madrugada, o ovo da galinha rola até o rio.",
                "Ao meio-dia, a galinha o procura cacarejando.",
                "Kofi o encontra nos juncos: já está rachado!",
                "À tardinha, ele o leva de volta correndo.",
                "O pintinho sai… nas mãos de Kofi.",
                "Desde aquela noite, o pintinho acha que Kofi é a mamãe dele.",
            ),
        DESSERT_TONTON to
            tale(
                "A sobremesa do tio",
                "O tio Moussa prepara um banquete.",
                "Ele acende o fogo.",
                "Ele prova a manga da sobremesa, só um pouquinho.",
                "Os convidados atacam a travessa.",
                "O fogo virou só brasas.",
                "Travessa vazia, hora da sobremesa… que o tio provou até o caroço!",
            ),
        CERF_VOLANT_NUIT to
            tale(
                "A pipa da noite",
                "À tardinha, Awa quer soltar pipa debaixo das estrelas.",
                "Ela monta a pipa com Kofi.",
                "Cai a noite.",
                "A vela derrete enquanto eles conferem os nós.",
                "A pipa sobe no escuro.",
                "A vela se consumiu: não se vê mais nada, mas dá para ouvir a pipa estalar!",
            ),
        BEIGNETS_AUBE to
            tale(
                "Os bolinhos da madrugada",
                "De madrugada, a vovó põe uma travessa de bolinhos perto do fogão.",
                "Ela acende o fogo para o chá.",
                "Meio-dia: os vizinhos chegam.",
                "Cada um pega um bolinho.",
                "O fogo vai se apagando devagar.",
                "Travessa vazia: a vovó não comeu nenhum! Mesmo assim, ela ri.",
            ),
        BATAILLE_EAU to
            tale(
                "A guerra de água",
                "Dia de festa na beira do rio.",
                "A bola fura num junco.",
                "O sorvete derrete na mão de Awa.",
                "Kofi bate no pote com o remo.",
                "O sorvete derreteu.",
                "O pote quebra: a festa termina numa grande guerra de água!",
            ),
        AWA_GOURMANDE to
            tale(
                "Awa, a gulosa",
                "A vovó tem uma mangueira; Awa, uma manga guardada.",
                "Kofi colhe uma manga para o cesto.",
                "Awa morde a manga que tinha guardado.",
                "O macaco colhe a seguinte.",
                "A última vai para o cesto: cheio!",
                "Awa terminou a dela… e olha para o cesto, gulosa.",
            ),
        VEILLEE_TAMBOUR to
            tale(
                "A noite do tambor",
                "À tardinha, a vovó acende uma vela nova: a aldeia se reúne.",
                "Acendem a grande fogueira.",
                "A noite está escura como breu.",
                "A vela da vovó derreteu pela metade.",
                "O fogo virou só brasas.",
                "A vela se consumiu, mas o tambor continua até o amanhecer.",
            ),
        BALLON_MANGUES to
            tale(
                "A bola e as mangas",
                "Kofi joga bola debaixo da mangueira.",
                "A bola derruba uma manga!",
                "Depois uma segunda!",
                "À tardinha, Kofi mira de propósito.",
                "Mas a bola fura num galho.",
                "Então Kofi sobe: a última manga é dele.",
            ),
        CADEAU_MARIES to
            tale(
                "O presente dos noivos",
                "De madrugada, a vovó precisa costurar o vestido de uma noiva.",
                "Ela corta o tecido.",
                "Ao meio-dia, Awa toma conta do presente dos noivos.",
                "O vestido está costurado.",
                "À tardinha, a festa começa.",
                "A noiva abre o presente: linha e agulha, por via das dúvidas!",
            ),
        PIOU_NOIR to
            tale(
                "Piu no escuro",
                "Uma noite, a vovó vigia o ovo da galinha.",
                "Ela belisca uns amendoins.",
                "A vela derrete.",
                "Toc… o ovo racha!",
                "Acabou o amendoim: a vovó rói as unhas.",
                "O pintinho sai bem na hora em que a vela apaga: «Piu!» no escuro.",
            ),
        GRANDE_JOURNEE_KOFI to
            tale(
                "O grande dia de Kofi",
                "Kofi acorda com um plano: soltar pipa.",
                "Ele monta a pipa antes mesmo do café da manhã.",
                "Café da manhã: uma mordida de manga.",
                "Ao meio-dia, nada de vento.",
                "Ele termina a manga enquanto espera.",
                "À tardinha, sopra uma brisa!",
                "A pipa sobe… e Kofi adormece, com a linha na mão.",
            ),
        MAMIE_MARCHE to
            tale(
                "A vovó na feira",
                "De madrugada, a vovó sai para vender os seus potes.",
                "Ela compra tomates no caminho.",
                "Meio-dia: a feira está lotada.",
                "O cachorro esbarra na barraca: o pote racha.",
                "Ela enche o cesto de cebolas.",
                "À tardinha, ela volta para casa, cansada.",
                "Ela se senta… em cima do pote. Crac! Ela chora de rir.",
            ),
        POUSSIN_ASTRONOME to
            tale(
                "O pintinho astrônomo",
                "Awa vigia um ovo; Kofi tem uma pipa para montar.",
                "A pipa está pronta.",
                "O ovo racha!",
                "Kofi dá um passo para trás… e pisa na bola. Pfff.",
                "A pipa decola.",
                "O pintinho sai do ovo…",
                "…e passa a noite de bico para cima, olhando a pipa.",
            ),
        FETE_VILLAGE to
            tale(
                "A festa na aldeia",
                "Na noite da festa, está tudo pronto.",
                "A vovó abre o presente da aldeia: um tambor novinho!",
                "Cai a noite: todo mundo dança.",
                "Todo mundo come.",
                "As velas derretem.",
                "A travessa está vazia.",
                "Velas consumidas: e a vovó continua dançando!",
            ),
        SINGE_VOLEUR to
            tale(
                "O macaco ladrão",
                "O macaco fica de olho na mangueira de Awa.",
                "Awa colhe uma manga para o cesto.",
                "O macaco morde a manga que Awa tinha deixado no muro.",
                "Ele colhe a seguinte escondido.",
                "Ele devora a do muro até o caroço.",
                "Awa colhe a última: cesto cheio.",
                "À tardinha, o macaco está com a barriga tão redonda que não consegue mais subir!",
            ),
        GLACE_GRILLEE to
            tale(
                "O sorvete grelhado",
                "De manhã, Kofi traz um sorvete; o tio prepara o fogo.",
                "O fogo crepita.",
                "Kofi chega perto demais: o sorvete escorre.",
                "Meio-dia: está cada vez mais quente.",
                "Não sobrou nada do sorvete.",
                "O fogo vira brasa.",
                "À tardinha, Kofi pede ao tio um sorvete… grelhado!",
            ),
        PAGNE_MOUILLE to
            tale(
                "A canga molhada",
                "De madrugada, a vovó e Awa vão costurar na beira do rio.",
                "O tecido está cortado.",
                "O pote d'água racha numa pedra.",
                "Meio-dia: pausa na sombra.",
                "A canga está costurada.",
                "O pote quebra: fica tudo encharcado.",
                "À tardinha, Awa veste a canga… molhada, mas linda.",
            ),
        NUIT_POULE to
            tale(
                "A noite da galinha",
                "Esta noite, a galinha não dorme: o ovo dela vai chocar.",
                "O tio acende um fogo para aquecê-la.",
                "A vovó vigia à luz de uma vela que derrete.",
                "O ovo racha.",
                "O fogo diminui.",
                "A vela apaga.",
                "O pintinho sai no escuro… e a única acordada é a galinha!",
            ),
        GRAND_MATCH to
            tale(
                "O grande jogo",
                "Grande jogo: o quintal contra o campo!",
                "A vovó serve bolinhos aos jogadores.",
                "O sorvete do juiz começa a derreter.",
                "A bola fura na trave.",
                "À tardinha, procuram outra bola.",
                "O sorvete derreteu.",
                "Acabaram os bolinhos: revanche amanhã, com uma cabaça no lugar da bola.",
            ),
        DERNIER_CONTE to
            tale(
                "A última história",
                "A última história: a do quintal inteiro.",
                "A planta de Kofi sai da terra.",
                "Awa abre o presente.",
                "A cabra bate no pote.",
                "A vovó morde a manga.",
                "A planta floresce.",
                "Pote quebrado, manga acabada… O griô diz «Cric!»: agora é a sua vez de dizer «Crac!»",
            ),
    )
