package dev.kevin.kevconte.domain.text.es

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

/** Les contes des veillées 1 à 3, en espagnol. */
internal val TALES_ES_A: Map<TaleId, TaleText> =
    mapOf(
        JOURNEE_AWA to
            tale(
                "El día de Awa",
                "Sale el sol: Awa abre bien los ojos.",
                "A mediodía, Awa juega a la pelota con el perro.",
                "Por la tarde, el perro se duerme… ¡sobre los pies de Awa!",
            ),
        GLACE_KOFI to
            tale(
                "El helado de Kofi",
                "Kofi se compra un helado de bissap.",
                "Hace tanto calor que le chorrea por los dedos.",
                "Solo queda un charco rosa… y un gato encantado.",
            ),
        SIESTE_MOUSSA to
            tale(
                "La siesta del tío Moussa",
                "Al alba, el tío Moussa se sienta a echar una siestecita.",
                "A mediodía, cierra un ojo, y luego el otro.",
                "Por la tarde, sigue roncando.",
                "Cae la noche: se despierta y dice «¡Buenos días!».",
            ),
        CHEVRE_CANARI to
            tale(
                "La cabra y el cántaro",
                "Por la mañana, la abuela deja su cántaro de agua fresca.",
                "A mediodía, la cabra se acerca con mirada golosa.",
                "¡Bing! Un golpe de cuerno: el cántaro se raja.",
                "¡Crac! El cántaro se rompe… y la cabra se bebe el charco.",
            ),
        POUSSIN_PRESSE to
            tale(
                "El pollito con prisa",
                "Al despuntar el día, la gallina empolla su huevo.",
                "A mediodía, se va a beber un poco.",
                "¡Toc, toc! El huevo se raja solito.",
                "El pollito sale… ¡y sigue al perro, creyendo que es su madre!",
            ),
        PANIER_MANGUES to
            tale(
                "La cesta de mangos",
                "Por la mañana, Kofi trepa al mango.",
                "Un mango cae justo en la cesta.",
                "Luego dos, luego tres: ¡cesta llena!",
                "Por la tarde, Kofi sigue ahí arriba: ¡no sabe bajar!",
            ),
        CERF_VOLANT_COUR to
            tale(
                "La cometa",
                "Por la mañana, Kofi extiende las piezas de su cometa.",
                "Awa le ayuda a montarla.",
                "¡A mediodía, el viento se la lleva al cielo!",
                "Por la tarde, sigue volando: nadie quiere volver a casa.",
            ),
        BEIGNETS_ANNIVERSAIRE to
            tale(
                "Los buñuelos de cumpleaños",
                "Es el cumpleaños de Awa: un regalo la espera.",
                "Awa abre su regalo: ¡cuentas de todos los colores!",
                "Todos prueban los buñuelos.",
                "El perro se acaba la fuente… y le lame los dedos a Kofi.",
            ),
        FLEUR_KOFI to
            tale(
                "La flor de Kofi",
                "Kofi siembra una semilla y se va corriendo a jugar a la pelota.",
                "¡Un brote sale de la tierra!",
                "¡Pfff! La pelota acaba en una espina.",
                "No pasa nada: la flor, en cambio, es preciosa.",
            ),
        FEU_VEILLEE to
            tale(
                "La hoguera de los cuentos",
                "Por la tarde, el tío Moussa amontona la leña.",
                "Cae la noche: todos esperan el cuento.",
                "Se enciende el fuego: ¡que empiecen las historias!",
                "Solo quedan brasas: todos duermen, menos el tío, que sigue contando.",
            ),
        BOUBOU_ENVERS to
            tale(
                "El bubú del revés",
                "Por la mañana, el tío Moussa le lleva una bonita tela a la abuela costurera.",
                "A mediodía, la abuela busca sus tijeras… que tiene en la cabeza.",
                "Tris, tras: la tela está cortada.",
                "Al caer la tarde, cose sin parar.",
                "El tío Moussa se pone su bubú… ¡del revés!",
            ),
        MANGUE_SINGE to
            tale(
                "El mango del mono",
                "Kofi compra el mango más hermoso del mercado.",
                "Le da un buen mordisco. ¡Ñam!",
                "El sol baja: Kofi deja su mango para atarse la sandalia.",
                "El mono aprovecha: ¡se lo zampa entero!",
                "Por la noche, al mono le duele la barriga… y el que se ríe es Kofi.",
            ),
        BALLON_PIMENT to
            tale(
                "La pelota y la guindilla",
                "Awa gana una pelota y un helado en la rifa.",
                "El helado empieza a chorrear.",
                "¡Pfff! La pelota rueda sobre un montón de guindillas… y se pincha.",
                "Mientras Awa llora, el helado termina de derretirse.",
                "Por la tarde, Kofi le regala… una guindilla. Ella se echa a reír.",
            ),
        RIZ_TONTON to
            tale(
                "El arroz del tío",
                "A mediodía, la abuela sirve una gran fuente de arroz jollof.",
                "Kofi y Awa comen con mucho apetito.",
                "Por la tarde, la abuela guarda lo que sobra para el tío Moussa.",
                "¡Pero el gato pasó antes que él!",
                "Por la noche, el tío Moussa sueña con arroz… junto al gato bien harto.",
            ),
        NID_MAMIE to
            tale(
                "El nido de la abuela",
                "Awa trae del mercado un huevo y un regalo para la abuela.",
                "La abuela abre el regalo: ¡un nidito de paja!",
                "Pone dentro el huevo. Toc… toc…",
                "¡Un pollito sale del nido!",
                "Por la tarde, el pollito sigue a la abuela a todas partes: cree que es su madre.",
            ),
        BOUGIE_TAILLEUR to
            tale(
                "La vela del sastre",
                "Por la noche, el tío Moussa enciende una vela nueva para coser.",
                "Corta el pareo de la fiesta.",
                "La vela se ha derretido a medias.",
                "Cose el último botón.",
                "La vela se apaga: ha cosido la manga… ¡a su pantalón!",
            ),
        CERF_VOLANT_MARCHE to
            tale(
                "La cometa del mercado",
                "Al alba, Kofi compra varillas y papel.",
                "Awa y él montan la cometa.",
                "A mediodía, por fin se levanta viento.",
                "¡La cometa pasa volando sobre los puestos!",
                "Por la tarde, sigue allá arriba: el hilo se enredó en una antena.",
            ),
        GLACE_BEIGNETS to
            tale(
                "El helado y los buñuelos",
                "La abuela le compra un helado a Awa y buñuelos a Kofi.",
                "Kofi muerde su primer buñuelo.",
                "Awa habla y habla… y su helado se derrite.",
                "Kofi se ha comido todos sus buñuelos.",
                "El helado se ha derretido: es el perro quien lame el charco.",
            ),
        CANARI_CLIENT to
            tale(
                "El cántaro del cliente",
                "Al alba, la abuela coloca sus cántaros en el mercado.",
                "A mediodía, un cliente duda mucho rato.",
                "Le da golpecitos a un cántaro: ¡se raja!",
                "Por la tarde, vuelve para disculparse.",
                "Al hacer una gran reverencia, lo tira al suelo. ¡Crac!",
            ),
        CHIEN_CUEILLEUR to
            tale(
                "El perro recolector",
                "Awa quiere llenar su cesta de mangos para el mercado.",
                "Un mango cae… en la cabeza del perro.",
                "¡El perro lo lleva a la cesta!",
                "Awa sacude el árbol: otro cae rodando.",
                "El perro ha entendido el juego: ¡cesta llena!",
            ),
        POULE_POUSSES to
            tale(
                "La gallina y los brotes",
                "La abuela siembra sus semillas; la gallina empolla justo al lado.",
                "Los brotes salen de la tierra.",
                "El huevo de la gallina se raja.",
                "Un pollito sale… ¡y va derecho a los brotes!",
                "Demasiado tarde para él: las flores ya están muy altas.",
            ),
        POISSONS_TONTON to
            tale(
                "Los pescados del tío",
                "El tío Moussa trae una fuente llena de pescados.",
                "Kofi enciende el fuego para asarlos.",
                "Se pone el sol; el olorcito llega hasta el pueblo.",
                "Todos se dan un festín.",
                "Solo quedan brasas y espinas: el gato pone mala cara.",
            ),
        CUEILLETTE_VOLANTE to
            tale(
                "La cosecha voladora",
                "Kofi construye una cometa bajo el mango.",
                "¡Ya está montada!",
                "Se echa a volar…",
                "…¡y de paso arranca un mango!",
                "Luego otro: Kofi acaba de inventar la cosecha voladora.",
            ),
        PIQUE_NIQUE to
            tale(
                "El pícnic",
                "Awa y Kofi hacen un pícnic a orillas del río.",
                "El helado de Awa ya chorrea.",
                "La pelota cae entre los juncos: ¡pinchada!",
                "El sol se pone sobre el agua.",
                "El helado se ha derretido: los peces están de fiesta.",
            ),
        ANNIVERSAIRE_KOFI to
            tale(
                "El cumpleaños de Kofi",
                "La tarde de su cumpleaños, Kofi espera a sus amigos.",
                "Abre su regalo: ¡un tambor!",
                "La vela del pastel se derrite mientras cantan.",
                "Todos prueban el pastel.",
                "Fuente vacía, vela apagada: la cabra se llevó el último trozo.",
            ),
        CANARI_AWA to
            tale(
                "El cántaro de Awa",
                "Al alba, Awa va a buscar agua al río.",
                "A mediodía, llena su cántaro cantando.",
                "Tropieza con una raíz: el cántaro se raja.",
                "Por la tarde, vuelve a casa despacio… muy despacio.",
                "Al llegar, deja el cántaro… ¡crac! La abuela llora de risa.",
            ),
        MAIS_KOFI to
            tale(
                "El maíz de Kofi",
                "Kofi siembra maíz.",
                "Salen los brotes.",
                "Las plantas florecen.",
                "La gallina le ayuda a cosechar… picoteando la mitad.",
                "Aun así, cesta llena: Kofi vuelve a casa orgulloso como un rey.",
            ),
        SINGE_IMITATEUR to
            tale(
                "El mono imitador",
                "El mono mira a Awa, que tiene un mango en la mano.",
                "Awa muerde su mango.",
                "El mono coge un mango para hacer lo mismo.",
                "Awa se ha terminado el suyo.",
                "El mono coge otro… ¡y se lo regala!",
            ),
        CAMP_BORD_EAU to
            tale(
                "El campamento junto al agua",
                "Por la tarde, los niños acampan a orillas del río.",
                "El tío Moussa enciende el fuego.",
                "Cae la noche: es hora de contar historias.",
                "Todos comparten el maní tostado.",
                "Brasas y fuente vacía: el perro ronca con la barriga redonda.",
            ),
        POT_FLEURS to
            tale(
                "La maceta",
                "La abuela prepara un pareo para la fiesta, a orillas del agua.",
                "Corta la tela.",
                "Kofi golpea el cántaro con su remo: ¡rajado!",
                "El pareo está cosido.",
                "El cántaro se rompe: la abuela lo convierte en… una maceta.",
            ),
    )
