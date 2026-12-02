package dev.kevin.kevconte.domain.text.es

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

/** Les contes des veillées 4 à 6, en espagnol. */
internal val TALES_ES_B: Map<TaleId, TaleText> =
    mapOf(
        CHEVRE_INNOCENTE to
            tale(
                "La cabra inocente",
                "Al alba, Awa sale a recoger mangos a la sabana.",
                "Un primer mango en la cesta.",
                "A mediodía hace calor: Awa descansa a la sombra.",
                "La cabra sacude el árbol: un mango cae… en su boca.",
                "Awa coge el último: cesta llena.",
                "Por la tarde, la cabra la sigue hasta casa, con cara de inocente.",
            ),
        RONFLEUR_BROUSSE to
            tale(
                "El roncador de la sabana",
                "Por la tarde, el tío Moussa monta el campamento y pone una vela nueva.",
                "El fuego crepita.",
                "Cae la noche sobre la sabana.",
                "La vela se derrite despacio.",
                "El fuego ya no es más que brasas.",
                "La vela se apaga: se oye roncar a un león… ¡no, es el tío!",
            ),
        POUSSIN_CHIEN to
            tale(
                "El pollito del perro",
                "Al alba, la gallina esconde su huevo entre la hierba alta.",
                "A mediodía, el perro lo olfatea todo.",
                "¡Toc! El huevo se raja.",
                "Se pone el sol y la gallina sigue empollando.",
                "Sale un pollito, todo despeinado.",
                "Por la noche, el perro monta guardia: ahora es un poco su pollito.",
            ),
        VENT_MIDI to
            tale(
                "El viento de mediodía",
                "Al alba, Kofi se lleva una cometa en piezas y un mango.",
                "Monta la cometa bajo un baobab.",
                "Pequeña pausa: un mordisco de mango.",
                "Mediodía: ¡por fin hay viento!",
                "La cometa sube muy alto.",
                "Mientras tanto, el mono se ha terminado el mango.",
            ),
        GRAND_GOUTER to
            tale(
                "La gran merienda",
                "La abuela lleva la merienda a la sabana.",
                "El helado empieza a derretirse.",
                "Sorpresa: ¡un regalo para Kofi, una flauta de bambú!",
                "Todos atacan los buñuelos.",
                "El helado se ha derretido, qué se le va a hacer.",
                "Fuente vacía: el mono huye con el papel del regalo.",
            ),
        POMPE_INUTILE to
            tale(
                "La bomba inútil",
                "Por la mañana, Awa tiene una pelota y Kofi, un regalo.",
                "Kofi abre su regalo: ¡una bomba de bicicleta!",
                "Mediodía: gran partido en la sabana.",
                "La pelota acaba en una espina de acacia.",
                "Por la tarde, Kofi saca muy orgulloso su bomba.",
                "¡Pero una bomba no arregla una pelota pinchada! Por la noche aún se ríen.",
            ),
        NOYAU_MAMIE to
            tale(
                "El hueso de la abuela",
                "La abuela esconde un mango sobre su cántaro.",
                "El mono le da un golpe: ¡el cántaro se raja!",
                "Por la tarde, vuelve con una piedra.",
                "¡Crac! El cántaro se rompe.",
                "El mono muerde el mango, muy orgulloso.",
                "Solo queda el hueso: la abuela lo planta. ¡Algún día, un mango!",
            ),
        TAMBOUR_NUIT to
            tale(
                "El tambor de la noche",
                "Por la noche, el tío Moussa saca su tambor y una vela nueva.",
                "Todos comparten el maní.",
                "Bum, bum: la vela se derrite despacio.",
                "¡No queda ni un maní!",
                "La vela se ha consumido.",
                "Así que encienden un fuego, ¡y el tambor sigue hasta el alba!",
            ),
        GLACE_SEAU to
            tale(
                "El helado bajo el cubo",
                "Por la mañana, Kofi esconde un helado para después.",
                "Mediodía: hace mucho calor.",
                "El helado empieza a derretirse a escondidas.",
                "Para matar el tiempo, Kofi juega… y pincha su pelota.",
                "Llega la tarde: Kofi va a buscar su helado.",
                "Solo queda un charco rosa: el gato se relame los bigotes.",
            ),
        LONGUE_JOURNEE_MAMIE to
            tale(
                "El largo día de la abuela",
                "La abuela tiene tres cosas que hacer hoy.",
                "Primero, cortar el pareo.",
                "El gato salta sobre el cántaro: se raja.",
                "Kofi prueba la comida a escondidas.",
                "La abuela ha terminado de coser.",
                "La fuente está vacía: ¡Kofi duerme con la barriga llena, envuelto en el pareo nuevo!",
            ),
        MAMAN_KOFI to
            tale(
                "Kofi, mamá gallina",
                "Al alba, el huevo de la gallina rueda hasta el río.",
                "A mediodía, la gallina lo busca a gritos.",
                "Kofi lo encuentra entre los juncos: ¡ya está rajado!",
                "Por la tarde, lo lleva de vuelta corriendo.",
                "El pollito sale… en las manos de Kofi.",
                "Desde esa noche, el pollito cree que Kofi es su mamá.",
            ),
        DESSERT_TONTON to
            tale(
                "El postre del tío",
                "El tío Moussa prepara un festín.",
                "Enciende el fuego.",
                "Prueba el mango del postre, solo un poquito.",
                "Los invitados atacan la fuente.",
                "El fuego ya no es más que brasas.",
                "Fuente vacía, llega el postre… ¡que el tío ha probado hasta el hueso!",
            ),
        CERF_VOLANT_NUIT to
            tale(
                "La cometa nocturna",
                "Por la tarde, Awa quiere volar una cometa bajo las estrellas.",
                "La monta con Kofi.",
                "Cae la noche.",
                "La vela se derrite mientras revisan los nudos.",
                "La cometa sube en la oscuridad.",
                "La vela se ha consumido: ya no se ve nada, ¡pero se la oye restallar!",
            ),
        BEIGNETS_AUBE to
            tale(
                "Los buñuelos del alba",
                "Al alba, la abuela pone una fuente de buñuelos junto al fogón.",
                "Enciende el fuego para el té.",
                "Mediodía: llegan los vecinos.",
                "Cada uno coge un buñuelo.",
                "El fuego se apaga poco a poco.",
                "Fuente vacía: ¡la abuela no se ha comido ni uno! Aun así, se ríe.",
            ),
        BATAILLE_EAU to
            tale(
                "La batalla de agua",
                "Día de fiesta a orillas del río.",
                "La pelota se pincha con un junco.",
                "El helado se derrite en la mano de Awa.",
                "Kofi golpea el cántaro con su remo.",
                "El helado se ha derretido.",
                "El cántaro se rompe: ¡la fiesta acaba en una gran batalla de agua!",
            ),
        AWA_GOURMANDE to
            tale(
                "Awa la golosa",
                "La abuela tiene un mango; Awa, un mango guardado.",
                "Kofi coge un mango para la cesta.",
                "Awa muerde el mango que se había guardado.",
                "El mono coge el siguiente.",
                "El último va a la cesta: ¡llena!",
                "Awa se ha terminado el suyo… y mira la cesta, golosa.",
            ),
        VEILLEE_TAMBOUR to
            tale(
                "La velada del tambor",
                "Por la tarde, la abuela enciende una vela nueva: el pueblo se reúne.",
                "Encienden la gran hoguera.",
                "Es noche cerrada.",
                "La vela de la abuela se ha derretido a medias.",
                "El fuego ya no es más que brasas.",
                "La vela se ha consumido, pero el tambor sigue hasta el alba.",
            ),
        BALLON_MANGUES to
            tale(
                "La pelota y los mangos",
                "Kofi juega a la pelota bajo el mango.",
                "¡La pelota tumba un mango!",
                "¡Y luego otro!",
                "Por la tarde, Kofi apunta a propósito.",
                "Pero la pelota se pincha en una rama.",
                "Así que Kofi trepa: el último mango es para él.",
            ),
        CADEAU_MARIES to
            tale(
                "El regalo de los novios",
                "Al alba, la abuela tiene que coser el vestido de una novia.",
                "Corta la tela.",
                "A mediodía, Awa cuida el regalo de los novios.",
                "El vestido está cosido.",
                "Por la tarde, empieza la fiesta.",
                "La novia abre el regalo: ¡hilo y aguja, por si acaso!",
            ),
        PIOU_NOIR to
            tale(
                "Pío en la oscuridad",
                "Una noche, la abuela vela el huevo de la gallina.",
                "Picotea unos cuantos maníes.",
                "La vela se derrite.",
                "Toc… ¡el huevo se raja!",
                "No queda maní: la abuela se muerde las uñas.",
                "El pollito sale justo cuando la vela se apaga: «¡Pío!» en la oscuridad.",
            ),
        GRANDE_JOURNEE_KOFI to
            tale(
                "El gran día de Kofi",
                "Kofi se levanta con un plan: hacer volar una cometa.",
                "La monta incluso antes del desayuno.",
                "Desayuno: un mordisco de mango.",
                "A mediodía, todavía no hay viento.",
                "Se acaba el mango mientras espera.",
                "¡Por la tarde, se levanta una brisa!",
                "La cometa sale volando… y Kofi se duerme con el hilo en la mano.",
            ),
        MAMIE_MARCHE to
            tale(
                "La abuela en el mercado",
                "Al alba, la abuela sale a vender sus cántaros.",
                "Compra tomates por el camino.",
                "Mediodía: el mercado rebosa de gente.",
                "El perro empuja el puesto: el cántaro se raja.",
                "Llena su cesta de cebollas.",
                "Por la tarde, vuelve a casa, cansada.",
                "Se sienta… sobre el cántaro. ¡Crac! Llora de risa.",
            ),
        POUSSIN_ASTRONOME to
            tale(
                "El pollito astrónomo",
                "Awa vigila un huevo; Kofi tiene una cometa que montar.",
                "La cometa está lista.",
                "¡El huevo se raja!",
                "Kofi retrocede… y pisa la pelota. Pfff.",
                "La cometa despega.",
                "El pollito sale del huevo…",
                "…y pasa la tarde con el pico al aire, mirando la cometa.",
            ),
        FETE_VILLAGE to
            tale(
                "La fiesta del pueblo",
                "La tarde de la fiesta, todo está listo.",
                "La abuela abre el regalo del pueblo: ¡un tambor nuevecito!",
                "Cae la noche: todos bailan.",
                "Todos comen.",
                "Las velas se derriten.",
                "La fuente está vacía.",
                "Velas consumidas: ¡pero la abuela sigue bailando!",
            ),
        SINGE_VOLEUR to
            tale(
                "El mono ladrón",
                "El mono vigila el mango de Awa.",
                "Awa coge un mango para su cesta.",
                "El mono muerde el mango que Awa había dejado en el muro.",
                "Coge el siguiente a escondidas.",
                "Devora el del muro hasta el hueso.",
                "Awa coge el último: cesta llena.",
                "¡Por la tarde, el mono tiene la barriga tan redonda que ya no puede trepar!",
            ),
        GLACE_GRILLEE to
            tale(
                "El helado a la parrilla",
                "Por la mañana, Kofi trae un helado; el tío prepara el fuego.",
                "El fuego crepita.",
                "Kofi se acerca demasiado: su helado chorrea.",
                "Mediodía: cada vez hace más calor.",
                "Ya no queda nada de helado.",
                "El fuego se apaga en brasas.",
                "Por la tarde, Kofi le pide al tío un helado… ¡a la parrilla!",
            ),
        PAGNE_MOUILLE to
            tale(
                "El pareo mojado",
                "Al alba, la abuela y Awa van a coser a orillas del río.",
                "La tela está cortada.",
                "El cántaro de agua se raja contra una piedra.",
                "Mediodía: descanso a la sombra.",
                "El pareo está cosido.",
                "El cántaro se rompe: todo queda empapado.",
                "Por la tarde, Awa luce el pareo… mojado, pero precioso.",
            ),
        NUIT_POULE to
            tale(
                "La noche de la gallina",
                "Esta noche, la gallina no duerme: su huevo va a eclosionar.",
                "El tío enciende un fuego para darle calor.",
                "La abuela vela a la luz de una vela que se derrite.",
                "El huevo se raja.",
                "El fuego baja.",
                "La vela se apaga.",
                "El pollito sale en la oscuridad… ¡y la única despierta es la gallina!",
            ),
        GRAND_MATCH to
            tale(
                "El gran partido",
                "¡Gran partido: el patio contra el campo!",
                "La abuela sirve buñuelos a los jugadores.",
                "El helado del árbitro empieza a derretirse.",
                "La pelota se pincha contra el poste.",
                "Por la tarde, buscan otra pelota.",
                "El helado se ha derretido.",
                "No quedan buñuelos: la revancha, mañana, con una calabaza por pelota.",
            ),
        DERNIER_CONTE to
            tale(
                "El último cuento",
                "El último cuento: el de todo el patio.",
                "La planta de Kofi sale de la tierra.",
                "Awa abre su regalo.",
                "La cabra golpea el cántaro.",
                "La abuela muerde el mango.",
                "La planta florece.",
                "Cántaro roto, mango acabado… El griot dice «¡Cric!»: ¡ahora te toca decir «¡Crac!»!",
            ),
    )
