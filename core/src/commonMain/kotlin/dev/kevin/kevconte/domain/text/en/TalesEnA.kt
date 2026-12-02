package dev.kevin.kevconte.domain.text.en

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

/** Les contes des veillées 1 à 3, en anglais. */
internal val TALES_EN_A: Map<TaleId, TaleText> =
    mapOf(
        JOURNEE_AWA to
            tale(
                "Awa's Day",
                "The sun comes up: Awa opens her eyes wide.",
                "At noon, Awa plays ball with the dog.",
                "In the evening, the dog falls asleep… right on Awa's feet!",
            ),
        GLACE_KOFI to
            tale(
                "Kofi's Ice Cream",
                "Kofi buys himself a hibiscus ice cream.",
                "It's so hot that it drips down his fingers.",
                "All that's left is a pink puddle… and a delighted cat.",
            ),
        SIESTE_MOUSSA to
            tale(
                "Uncle Moussa's Nap",
                "At dawn, Uncle Moussa sits down for a little nap.",
                "At noon, he closes one eye, then the other.",
                "By evening, he's still snoring.",
                "Night falls: he wakes up and says, “Good morning!”",
            ),
        CHEVRE_CANARI to
            tale(
                "The Goat and the Clay Pot",
                "In the morning, Grandma sets down her pot of cool water.",
                "At noon, the goat creeps closer with a hungry eye.",
                "Bonk! One butt of the horns: the pot cracks.",
                "Crack! The pot breaks… and the goat drinks the puddle.",
            ),
        POUSSIN_PRESSE to
            tale(
                "The Chick in a Hurry",
                "At daybreak, the hen sits on her egg.",
                "At noon, she goes off for a little drink.",
                "Tap tap! The egg cracks all by itself.",
                "Out comes the chick… and it follows the dog, thinking he's its mother!",
            ),
        PANIER_MANGUES to
            tale(
                "The Basket of Mangoes",
                "In the morning, Kofi climbs up the mango tree.",
                "A mango drops right into the basket.",
                "Then two, then three: the basket is full!",
                "In the evening, Kofi is still up there: he can't get down!",
            ),
        CERF_VOLANT_COUR to
            tale(
                "The Kite",
                "In the morning, Kofi lays out the pieces of his kite.",
                "Awa helps him put it together.",
                "At noon, the wind sweeps it up into the sky!",
                "In the evening, it's still flying: nobody wants to go home.",
            ),
        BEIGNETS_ANNIVERSAIRE to
            tale(
                "The Birthday Doughnuts",
                "It's Awa's birthday: a present is waiting for her.",
                "Awa opens her present: beads of every colour!",
                "Everyone tries the doughnuts.",
                "The dog finishes the plate… and licks Kofi's fingers.",
            ),
        FLEUR_KOFI to
            tale(
                "Kofi's Flower",
                "Kofi plants a seed, then runs off to play ball.",
                "A shoot pops out of the ground!",
                "Pssss! The ball lands on a thorn.",
                "Never mind: the flower is simply beautiful.",
            ),
        FEU_VEILLEE to
            tale(
                "The Storytelling Fire",
                "In the evening, Uncle Moussa stacks up the wood.",
                "Night falls: everyone is waiting for the story.",
                "The fire is lit: on with the tales!",
                "Only embers left: everyone's asleep, except Uncle, who's still telling stories.",
            ),
        BOUBOU_ENVERS to
            tale(
                "The Inside-Out Boubou",
                "In the morning, Uncle Moussa brings a lovely length of cloth to Grandma the seamstress.",
                "At noon, Grandma hunts for her scissors… which are sitting on her head.",
                "Snip, snip: the cloth is cut.",
                "When evening comes, she sews and sews without stopping.",
                "Uncle Moussa puts on his boubou… inside out!",
            ),
        MANGUE_SINGE to
            tale(
                "The Monkey's Mango",
                "Kofi buys the finest mango in the market.",
                "He takes a big bite. Yum!",
                "The sun sinks low: Kofi puts down his mango to tie his sandal.",
                "The monkey seizes his chance: he gobbles it all up!",
                "That night, the monkey has a tummy ache… and it's Kofi's turn to laugh.",
            ),
        BALLON_PIMENT to
            tale(
                "The Ball and the Chilli",
                "Awa wins a ball and an ice cream in the raffle.",
                "The ice cream starts to drip.",
                "Pssss! The ball rolls onto a pile of chillies… and pops.",
                "While Awa cries, the ice cream finishes melting.",
                "In the evening, Kofi gives her… a chilli. She bursts out laughing.",
            ),
        RIZ_TONTON to
            tale(
                "Uncle's Rice",
                "At noon, Grandma serves a big dish of jollof rice.",
                "Kofi and Awa tuck in happily.",
                "In the evening, Grandma saves the rest for Uncle Moussa.",
                "But the cat got there first!",
                "That night, Uncle Moussa dreams of rice… next to a very full cat.",
            ),
        NID_MAMIE to
            tale(
                "Grandma's Nest",
                "Awa brings back an egg and a present for Grandma from the market.",
                "Grandma opens the present: a little straw nest!",
                "She puts the egg in it. Tap… tap…",
                "A chick climbs out of the nest!",
                "In the evening, the chick follows Grandma everywhere: it thinks she's its mother.",
            ),
        BOUGIE_TAILLEUR to
            tale(
                "The Tailor's Candle",
                "At night, Uncle Moussa lights a new candle to sew by.",
                "He cuts out the party wrap.",
                "The candle has melted halfway.",
                "He sews on the last button.",
                "The candle goes out: he has sewn the sleeve… to his trousers!",
            ),
        CERF_VOLANT_MARCHE to
            tale(
                "The Market Kite",
                "At dawn, Kofi buys some sticks and paper.",
                "He and Awa put the kite together.",
                "At noon, the wind finally picks up.",
                "The kite zooms over the market stalls!",
                "In the evening, it's still up there: the string got caught on an aerial.",
            ),
        GLACE_BEIGNETS to
            tale(
                "Ice Cream and Doughnuts",
                "Grandma buys Awa an ice cream and Kofi some doughnuts.",
                "Kofi bites into his first doughnut.",
                "Awa talks and talks… and her ice cream melts.",
                "Kofi has finished all his doughnuts.",
                "The ice cream has melted: the dog licks up the puddle.",
            ),
        CANARI_CLIENT to
            tale(
                "The Customer's Pot",
                "At dawn, Grandma sets out her clay pots at the market.",
                "At noon, a customer dithers for ages.",
                "He taps a pot: it cracks!",
                "In the evening, he comes back to say sorry.",
                "Bowing down low, he knocks it over. Crack!",
            ),
        CHIEN_CUEILLEUR to
            tale(
                "The Fruit-Picking Dog",
                "Awa wants to fill her basket with mangoes for the market.",
                "A mango falls… onto the dog's head.",
                "The dog carries it back to the basket!",
                "Awa shakes the tree: another one tumbles down.",
                "The dog has got the hang of it: the basket is full!",
            ),
        POULE_POUSSES to
            tale(
                "The Hen and the Shoots",
                "Grandma sows her seeds; the hen is sitting on her egg right next to them.",
                "The shoots come up out of the ground.",
                "The hen's egg cracks.",
                "Out comes a chick… and it heads straight for the shoots!",
                "Too late for him: the flowers have already grown too tall.",
            ),
        POISSONS_TONTON to
            tale(
                "Uncle's Fish",
                "Uncle Moussa brings home a dish full of fish.",
                "Kofi lights the fire to grill them.",
                "The sun sets; the smell drifts all the way to the village.",
                "Everyone has a feast.",
                "Only embers and fishbones left: the cat sulks.",
            ),
        CUEILLETTE_VOLANTE to
            tale(
                "Flying Fruit-Picking",
                "Kofi builds a kite under the mango tree.",
                "There, it's ready!",
                "Up it flies…",
                "…and knocks down a mango on the way!",
                "Then another: Kofi has just invented flying fruit-picking.",
            ),
        PIQUE_NIQUE to
            tale(
                "The Picnic",
                "Awa and Kofi have a picnic by the river.",
                "Awa's ice cream is already dripping.",
                "The ball falls into the reeds: popped!",
                "The sun sets over the water.",
                "The ice cream has melted: the fish have a party.",
            ),
        ANNIVERSAIRE_KOFI to
            tale(
                "Kofi's Birthday",
                "On the evening of his birthday, Kofi waits for his friends.",
                "He opens his present: a drum!",
                "The candle on the cake melts during the songs.",
                "Everyone has some cake.",
                "Empty plate, candle out: the goat got the last slice.",
            ),
        CANARI_AWA to
            tale(
                "Awa's Clay Pot",
                "At dawn, Awa goes to fetch water from the river.",
                "At noon, she fills her pot, singing as she goes.",
                "She trips on a root: the pot cracks.",
                "In the evening, she walks home slowly… very slowly.",
                "Home at last, she puts the pot down… crack! Grandma laughs till she cries.",
            ),
        MAIS_KOFI to
            tale(
                "Kofi's Corn",
                "Kofi sows some corn.",
                "The shoots come up.",
                "The plants flower.",
                "The hen helps him harvest… by pecking up half of it.",
                "A full basket all the same: Kofi walks home as proud as a king.",
            ),
        SINGE_IMITATEUR to
            tale(
                "The Copycat Monkey",
                "The monkey watches Awa, who is holding a mango.",
                "Awa bites into her mango.",
                "The monkey picks a mango to do the same.",
                "Awa has finished hers.",
                "The monkey picks another one… and gives it to her!",
            ),
        CAMP_BORD_EAU to
            tale(
                "Camping by the Water",
                "In the evening, the children camp by the river.",
                "Uncle Moussa lights the fire.",
                "Night falls: time to tell stories.",
                "Everyone shares the roasted peanuts.",
                "Embers and an empty dish: the dog snores, his belly round.",
            ),
        POT_FLEURS to
            tale(
                "The Flowerpot",
                "Grandma is making a party wrap by the water.",
                "She cuts the cloth.",
                "Kofi bumps the clay pot with his paddle: cracked!",
                "The wrap is sewn.",
                "The pot breaks: Grandma turns it into… a flowerpot.",
            ),
    )
