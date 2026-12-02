package dev.kevin.kevconte.domain.text.en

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

/** Les contes des veillées 4 à 6, en anglais. */
internal val TALES_EN_B: Map<TaleId, TaleText> =
    mapOf(
        CHEVRE_INNOCENTE to
            tale(
                "The Innocent Goat",
                "At dawn, Awa sets off to pick mangoes in the bush.",
                "The first mango goes into the basket.",
                "At noon, it's hot: Awa takes a break in the shade.",
                "The goat shakes the tree: a mango falls… right into its mouth.",
                "Awa picks the last one: the basket is full.",
                "In the evening, the goat follows her all the way home, looking innocent.",
            ),
        RONFLEUR_BROUSSE to
            tale(
                "The Snorer in the Bush",
                "In the evening, Uncle Moussa sets up camp with a new candle.",
                "The fire crackles.",
                "Night falls over the bush.",
                "The candle slowly melts.",
                "The fire is nothing but embers.",
                "The candle goes out: a lion is snoring… no, it's Uncle!",
            ),
        POUSSIN_CHIEN to
            tale(
                "The Dog's Chick",
                "At dawn, the hen hides her egg in the tall grass.",
                "At noon, the dog sniffs around everywhere.",
                "Tap! The egg cracks.",
                "The sun goes down; the hen is still sitting on her egg.",
                "Out comes a chick, all ruffled.",
                "At night, the dog stands guard: it's sort of his chick now.",
            ),
        VENT_MIDI to
            tale(
                "The Noon Wind",
                "At dawn, Kofi takes along a kite in pieces and a mango.",
                "He puts the kite together under a baobab tree.",
                "A little break: a bite of mango.",
                "Noon: wind at last!",
                "The kite climbs very high.",
                "Meanwhile, the monkey has finished the mango.",
            ),
        GRAND_GOUTER to
            tale(
                "The Big Snack",
                "Grandma brings a snack out to the bush.",
                "The ice cream starts to melt.",
                "Surprise: a present for Kofi, a bamboo flute!",
                "Everyone digs into the doughnuts.",
                "The ice cream has melted, oh well.",
                "Empty plate: the monkey runs off with the gift wrap.",
            ),
        POMPE_INUTILE to
            tale(
                "The Useless Pump",
                "In the morning, Awa has a ball and Kofi has a present.",
                "Kofi opens his present: a bicycle pump!",
                "Noon: big match in the bush.",
                "The ball ends up on an acacia thorn.",
                "In the evening, Kofi proudly brings out his pump.",
                "But a pump can't fix a burst ball! They're still laughing about it that night.",
            ),
        NOYAU_MAMIE to
            tale(
                "Grandma's Mango Stone",
                "Grandma hides a mango on top of her clay pot.",
                "The monkey bangs on it: the pot cracks!",
                "In the evening, he comes back with a pebble.",
                "Crack! The pot breaks.",
                "The monkey bites into the mango, very pleased with himself.",
                "Only the stone is left: Grandma plants it. One day, a mango tree!",
            ),
        TAMBOUR_NUIT to
            tale(
                "The Night Drum",
                "At night, Uncle Moussa brings out his drum and a new candle.",
                "Everyone shares the peanuts.",
                "Boom boom: the candle slowly melts.",
                "Not a peanut left!",
                "The candle has burnt down.",
                "So they light a fire, and the drum plays on until dawn!",
            ),
        GLACE_SEAU to
            tale(
                "The Ice Cream Under the Bucket",
                "In the morning, Kofi hides an ice cream for later.",
                "Noon: it's very hot.",
                "The ice cream secretly starts to melt.",
                "To pass the time, Kofi plays… and pops his ball.",
                "Evening comes: Kofi goes to fetch his ice cream.",
                "All that's left is a pink puddle: the cat licks its whiskers.",
            ),
        LONGUE_JOURNEE_MAMIE to
            tale(
                "Grandma's Long Day",
                "Grandma has three things to do today.",
                "First, cut out the wrap.",
                "The cat jumps onto the clay pot: it cracks.",
                "Kofi sneaks a taste from the dish.",
                "Grandma has finished sewing.",
                "The dish is empty: Kofi is asleep, tummy full, rolled up in the new wrap!",
            ),
        MAMAN_KOFI to
            tale(
                "Kofi the Mum",
                "At dawn, the hen's egg rolls all the way to the river.",
                "At noon, the hen looks for it, clucking loudly.",
                "Kofi finds it in the reeds: it's already cracked!",
                "In the evening, he runs it back home.",
                "Out comes the chick… right in Kofi's hands.",
                "Ever since that night, the chick has believed Kofi is its mum.",
            ),
        DESSERT_TONTON to
            tale(
                "Uncle's Dessert",
                "Uncle Moussa is preparing a feast.",
                "He lights the fire.",
                "He tastes the mango for dessert, just a little bit.",
                "The guests dig into the dish.",
                "The fire is nothing but embers.",
                "Empty dish, time for dessert… which Uncle has tasted right down to the stone!",
            ),
        CERF_VOLANT_NUIT to
            tale(
                "The Night Kite",
                "In the evening, Awa wants to fly a kite under the stars.",
                "She puts it together with Kofi.",
                "Night falls.",
                "The candle melts while they check the knots.",
                "The kite rises into the dark.",
                "The candle has burnt down: you can't see a thing, but you can hear it flapping!",
            ),
        BEIGNETS_AUBE to
            tale(
                "The Dawn Doughnuts",
                "At dawn, Grandma sets a plate of doughnuts by the hearth.",
                "She lights the fire for the tea.",
                "Noon: the neighbours arrive.",
                "Everyone takes a doughnut.",
                "The fire slowly dies down.",
                "Empty plate: Grandma didn't eat a single one! She laughs anyway.",
            ),
        BATAILLE_EAU to
            tale(
                "The Water Fight",
                "A party day by the river.",
                "The ball pops on a reed.",
                "The ice cream melts in Awa's hand.",
                "Kofi bumps the clay pot with his paddle.",
                "The ice cream has melted.",
                "The pot breaks: the party ends in a great big water fight!",
            ),
        AWA_GOURMANDE to
            tale(
                "Greedy Awa",
                "Grandma has a mango tree; Awa has a mango tucked away.",
                "Kofi picks a mango for the basket.",
                "Awa bites into the mango she had saved.",
                "The monkey picks the next one.",
                "The last one goes in the basket: full!",
                "Awa has finished hers… and eyes the basket greedily.",
            ),
        VEILLEE_TAMBOUR to
            tale(
                "The Drum Night",
                "In the evening, Grandma lights a new candle: the village gathers.",
                "The big fire is lit.",
                "It's pitch dark.",
                "Grandma's candle has melted halfway.",
                "The fire is nothing but embers.",
                "The candle has burnt down, but the drum plays on until dawn.",
            ),
        BALLON_MANGUES to
            tale(
                "The Ball and the Mangoes",
                "Kofi plays ball under the mango tree.",
                "The ball knocks down a mango!",
                "Then a second one!",
                "In the evening, Kofi aims on purpose.",
                "But the ball pops on a branch.",
                "So Kofi climbs up: the last mango is all his.",
            ),
        CADEAU_MARIES to
            tale(
                "The Wedding Present",
                "At dawn, Grandma has a bride's dress to sew.",
                "She cuts the cloth.",
                "At noon, Awa looks after the wedding present.",
                "The dress is sewn.",
                "In the evening, the party begins.",
                "The bride opens the present: a needle and thread, just in case!",
            ),
        PIOU_NOIR to
            tale(
                "Cheep in the Dark",
                "One night, Grandma keeps watch over the hen's egg.",
                "She nibbles a few peanuts.",
                "The candle melts.",
                "Tap… the egg cracks!",
                "No more peanuts: Grandma bites her nails.",
                "The chick hatches just as the candle goes out: “Cheep!” in the dark.",
            ),
        GRANDE_JOURNEE_KOFI to
            tale(
                "Kofi's Big Day",
                "Kofi wakes up with a plan: to fly a kite.",
                "He puts it together before breakfast.",
                "Breakfast: a bite of mango.",
                "At noon, still no wind.",
                "He finishes his mango while he waits.",
                "In the evening, a breeze picks up!",
                "The kite takes off… and Kofi falls asleep, string in hand.",
            ),
        MAMIE_MARCHE to
            tale(
                "Grandma at the Market",
                "At dawn, Grandma sets off to sell her clay pots.",
                "She buys tomatoes on the way.",
                "Noon: the market is bursting with people.",
                "The dog bumps into the stall: the pot cracks.",
                "She fills her basket with onions.",
                "In the evening, she heads home, tired.",
                "She sits down… on the pot. Crack! She laughs till she cries.",
            ),
        POUSSIN_ASTRONOME to
            tale(
                "The Stargazing Chick",
                "Awa is watching an egg; Kofi has a kite to put together.",
                "The kite is ready.",
                "The egg cracks!",
                "Kofi steps back… right onto the ball. Pssss.",
                "The kite takes off.",
                "The chick comes out of the egg…",
                "…and spends the evening beak in the air, watching the kite.",
            ),
        FETE_VILLAGE to
            tale(
                "The Village Party",
                "On the evening of the party, everything is ready.",
                "Grandma opens the village's present: a brand-new drum!",
                "Night falls: everyone dances.",
                "Everyone eats.",
                "The candles melt.",
                "The dish is empty.",
                "Candles burnt down: but Grandma is still dancing!",
            ),
        SINGE_VOLEUR to
            tale(
                "The Thieving Monkey",
                "The monkey keeps an eye on Awa's mango tree.",
                "Awa picks a mango for her basket.",
                "The monkey bites into the mango Awa had left on the wall.",
                "He secretly picks the next one.",
                "He gobbles the one from the wall right down to the stone.",
                "Awa picks the last one: the basket is full.",
                "In the evening, the monkey's belly is so round he can't climb anymore!",
            ),
        GLACE_GRILLEE to
            tale(
                "Grilled Ice Cream",
                "In the morning, Kofi brings home an ice cream; Uncle gets the fire ready.",
                "The fire crackles.",
                "Kofi gets too close: his ice cream drips.",
                "Noon: it's getting hotter and hotter.",
                "No ice cream left at all.",
                "The fire dies down to embers.",
                "In the evening, Kofi asks Uncle for an ice cream… grilled!",
            ),
        PAGNE_MOUILLE to
            tale(
                "The Soggy Wrap",
                "At dawn, Grandma and Awa go to sew by the river.",
                "The cloth is cut.",
                "The water pot cracks on a stone.",
                "Noon: a rest in the shade.",
                "The wrap is sewn.",
                "The pot breaks: everything is soaked.",
                "In the evening, Awa wears the wrap… soggy, but gorgeous.",
            ),
        NUIT_POULE to
            tale(
                "The Hen's Night",
                "Tonight, the hen isn't sleeping: her egg is about to hatch.",
                "Uncle lights a fire to keep her warm.",
                "Grandma keeps watch by the glow of a melting candle.",
                "The egg cracks.",
                "The fire burns low.",
                "The candle goes out.",
                "The chick hatches in the dark… and the only one awake is the hen!",
            ),
        GRAND_MATCH to
            tale(
                "The Big Match",
                "The big match: the yard against the field!",
                "Grandma serves doughnuts to the players.",
                "The referee's ice cream starts to melt.",
                "The ball pops on the goalpost.",
                "In the evening, everyone looks for another ball.",
                "The ice cream has melted.",
                "No more doughnuts: the rematch is tomorrow, with a gourd for a ball.",
            ),
        DERNIER_CONTE to
            tale(
                "The Last Tale",
                "The last tale: the one about the whole yard.",
                "Kofi's plant pops out of the ground.",
                "Awa opens her present.",
                "The goat bumps the clay pot.",
                "Grandma bites into the mango.",
                "The plant flowers.",
                "Pot broken, mango gone… The griot says “Krik!”: now it's your turn to say “Krak!”",
            ),
    )
