package dev.kevin.kevconte.domain.model

/** Décor d'une histoire : chaque vignette d'un même conte se passe au même endroit. */
enum class Backdrop { COUR, MARCHE, CHAMP, RIVIERE, BROUSSE, ECOLE }

/** Les personnages de la bibliothèque : des enfants, des grands, des bêtes. [person] : humain (sinon animal). */
enum class ActorKind(
    val label: String,
    val person: Boolean,
    val feminine: Boolean,
) {
    AWA("Awa", true, true),
    KOFI("Kofi", true, false),
    MAMIE("Mamie Adjoa", true, true),
    MOUSSA("Tonton Moussa", true, false),
    CHEVRE("la chèvre", false, true),
    POULE("la poule", false, true),
    CHIEN("le chien", false, false),
    SINGE("le singe", false, false),
    CHAT("le chat", false, false),
}

/** Attitude d'un personnage (purement décorative : elle ne prouve rien sur l'ordre). */
enum class Pose { DEBOUT, MARCHE, COURT, ASSIS, DORT, SAUTE }

/** Expression d'un visage. */
enum class Face { CONTENT, RIEUR, TRISTE, SURPRIS }

/**
 * Un personnage dans une vignette : [x] est la position horizontale du centre (0..1 de la largeur),
 * [facing] vaut 1 s'il regarde à droite, -1 à gauche.
 */
data class Actor(
    val kind: ActorKind,
    val x: Float,
    val pose: Pose = Pose.DEBOUT,
    val face: Face = Face.CONTENT,
    val facing: Int = 1,
)

/**
 * Les objets de la bibliothèque et leurs états, dans l'ordre où le temps les fait passer.
 * Un objet [monotone] ne revient jamais en arrière : c'est ce qui prouve l'ordre des vignettes.
 * [noun] et [pronoun] servent aux phrases d'explication, [states] sont des attributs (« le canari est fêlé »),
 * [rule] est la règle de bon sens qu'on rappelle au joueur.
 */
enum class ThingKind(
    val noun: String,
    val pronoun: String,
    val states: List<String>,
    val rule: String,
    val monotone: Boolean = true,
) {
    SOLEIL("le soleil", "il", listOf("levant", "haut dans le ciel", "couchant", "couché"), "Le soleil se lève, monte, puis se couche."),
    CANARI("le canari", "il", listOf("entier", "fêlé", "cassé"), "Un canari cassé ne se recolle pas tout seul."),
    OEUF("l'œuf", "il", listOf("entier", "fêlé", "éclos"), "Un œuf éclos ne se referme pas."),
    MANGUE("la mangue", "elle", listOf("entière", "croquée", "dévorée"), "Une mangue croquée ne repousse pas."),
    MANGUIER(
        "le manguier",
        "il",
        listOf("chargé de trois mangues", "chargé de deux mangues", "chargé d'une mangue", "sans mangue"),
        "Une mangue cueillie ne retourne pas sur l'arbre.",
    ),
    PANIER("le panier", "il", listOf("vide", "à moitié plein", "plein"), "Le panier se remplit au fil de la cueillette."),
    PLANTE("la plante", "elle", listOf("tout juste semée", "en pousse", "en fleur"), "Une plante grandit, elle ne rapetisse pas."),
    FEU("le feu", "il", listOf("pas encore allumé", "en flammes", "en braises"), "Les braises viennent après les flammes."),
    PLAT("le plat", "il", listOf("plein", "entamé", "vide"), "Ce qui est mangé ne revient pas dans le plat."),
    CERF_VOLANT("le cerf-volant", "il", listOf("en pièces", "monté", "dans le ciel"), "On monte un cerf-volant avant de le faire voler."),
    CADEAU("le cadeau", "il", listOf("emballé", "ouvert"), "Un cadeau ouvert ne se remballe pas tout seul."),
    BALLON("le ballon", "il", listOf("gonflé", "crevé"), "Un ballon crevé ne se regonfle pas tout seul."),
    GLACE("la glace", "elle", listOf("entière", "fondante", "fondue"), "Au soleil, la glace fond ; elle ne regèle pas."),
    TISSU("le tissu", "il", listOf("en coupon", "coupé", "cousu"), "Le tailleur coupe le tissu avant de le coudre."),
    BOUGIE("la bougie", "elle", listOf("neuve", "à moitié fondue", "consumée"), "Une bougie raccourcit en brûlant."),
    TAMBOUR("le tambour", "il", listOf("posé"), "", monotone = false),
    TABOURET("le tabouret", "il", listOf("posé"), "", monotone = false),
    CALEBASSE("la calebasse", "elle", listOf("posée"), "", monotone = false),
}

/** Un objet dans une vignette : [x] est son centre (0..1), [lift] sa hauteur au-dessus du sol (0..1 de la hauteur). */
data class Thing(
    val kind: ThingKind,
    val state: Int,
    val x: Float,
    val lift: Float = 0f,
)

/** Une vignette : le ciel (état du soleil), les personnages, les objets et la phrase que dit le griot. */
data class Panel(
    val sky: Int,
    val actors: List<Actor>,
    val things: List<Thing>,
    val caption: String,
)

/** Un conte : ses vignettes dans le bon ordre ; la dernière porte la chute. */
data class Story(
    val title: String,
    val backdrop: Backdrop,
    val panels: List<Panel>,
) {
    val size: Int get() = panels.size
}
