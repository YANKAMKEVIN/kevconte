package dev.kevin.kevconte.domain.model

/** Décor d'une histoire : chaque vignette d'un même conte se passe au même endroit. */
enum class Backdrop { COUR, MARCHE, CHAMP, RIVIERE, BROUSSE, ECOLE }

/**
 * Les personnages de la bibliothèque : des enfants, des grands, des bêtes. [person] : humain (sinon animal).
 * Leurs noms sont dans les lexiques de chaque langue.
 */
enum class ActorKind(
    val person: Boolean,
) {
    AWA(true),
    KOFI(true),
    MAMIE(true),
    MOUSSA(true),
    CHEVRE(false),
    POULE(false),
    CHIEN(false),
    SINGE(false),
    CHAT(false),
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
 * Les objets de la bibliothèque, avec le nombre d'états ([states]) que le temps leur fait traverser, dans l'ordre.
 * Un objet [monotone] ne revient jamais en arrière : c'est ce qui prouve l'ordre des vignettes.
 * Leurs noms, leurs états en mots et la règle de bon sens qu'on rappelle au joueur sont dans les lexiques.
 */
enum class ThingKind(
    val states: Int,
    val monotone: Boolean = true,
) {
    SOLEIL(4),
    CANARI(3),
    OEUF(3),
    MANGUE(3),
    MANGUIER(4),
    PANIER(3),
    PLANTE(3),
    FEU(3),
    PLAT(3),
    CERF_VOLANT(3),
    CADEAU(2),
    BALLON(2),
    GLACE(3),
    TISSU(3),
    BOUGIE(3),
    TAMBOUR(1, monotone = false),
    TABOURET(1, monotone = false),
    CALEBASSE(1, monotone = false),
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
    val caption: Caption,
)

/** Un conte : ses vignettes dans le bon ordre ; la dernière porte la chute. */
data class Story(
    val title: Title,
    val backdrop: Backdrop,
    val panels: List<Panel>,
) {
    val size: Int get() = panels.size
}
