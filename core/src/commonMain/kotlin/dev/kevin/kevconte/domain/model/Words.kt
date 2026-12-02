package dev.kevin.kevconte.domain.model

/**
 * Les soixante contes écrits à la main, dans l'ordre de la route. Leur texte (titre et phrase de chaque vignette)
 * est dans le recueil de chaque langue ; la mise en scène, dans `domain/story`.
 */
enum class TaleId {
    // Veillée 1
    JOURNEE_AWA,
    GLACE_KOFI,
    SIESTE_MOUSSA,
    CHEVRE_CANARI,
    POUSSIN_PRESSE,
    PANIER_MANGUES,
    CERF_VOLANT_COUR,
    BEIGNETS_ANNIVERSAIRE,
    FLEUR_KOFI,
    FEU_VEILLEE,

    // Veillée 2
    BOUBOU_ENVERS,
    MANGUE_SINGE,
    BALLON_PIMENT,
    RIZ_TONTON,
    NID_MAMIE,
    BOUGIE_TAILLEUR,
    CERF_VOLANT_MARCHE,
    GLACE_BEIGNETS,
    CANARI_CLIENT,
    CHIEN_CUEILLEUR,

    // Veillée 3
    POULE_POUSSES,
    POISSONS_TONTON,
    CUEILLETTE_VOLANTE,
    PIQUE_NIQUE,
    ANNIVERSAIRE_KOFI,
    CANARI_AWA,
    MAIS_KOFI,
    SINGE_IMITATEUR,
    CAMP_BORD_EAU,
    POT_FLEURS,

    // Veillée 4
    CHEVRE_INNOCENTE,
    RONFLEUR_BROUSSE,
    POUSSIN_CHIEN,
    VENT_MIDI,
    GRAND_GOUTER,
    POMPE_INUTILE,
    NOYAU_MAMIE,
    TAMBOUR_NUIT,
    GLACE_SEAU,
    LONGUE_JOURNEE_MAMIE,

    // Veillée 5
    MAMAN_KOFI,
    DESSERT_TONTON,
    CERF_VOLANT_NUIT,
    BEIGNETS_AUBE,
    BATAILLE_EAU,
    AWA_GOURMANDE,
    VEILLEE_TAMBOUR,
    BALLON_MANGUES,
    CADEAU_MARIES,
    PIOU_NOIR,

    // Veillée 6
    GRANDE_JOURNEE_KOFI,
    MAMIE_MARCHE,
    POUSSIN_ASTRONOME,
    FETE_VILLAGE,
    SINGE_VOLEUR,
    GLACE_GRILLEE,
    PAGNE_MOUILLE,
    NUIT_POULE,
    GRAND_MATCH,
    DERNIER_CONTE,
}

/** Titre d'un conte, sans langue : l'interface le dit dans la langue du joueur. */
sealed interface Title {
    /** Conte écrit à la main. */
    data class Written(
        val tale: TaleId,
    ) : Title

    /** Conte généré : une des formules de titre ([pick]), suivie du décor. */
    data class Generated(
        val pick: Int,
        val backdrop: Backdrop,
    ) : Title
}

/** Phrase du griot pour une vignette, sans langue : l'interface la dit dans la langue du joueur. */
sealed interface Caption {
    /** Vignette [beat] (à partir de 0) d'un conte écrit à la main. */
    data class Written(
        val tale: TaleId,
        val beat: Int,
    ) : Caption

    /** Première vignette d'un conte généré : le décor et les deux personnages. */
    data class Opening(
        val backdrop: Backdrop,
        val hero: ActorKind,
        val friend: ActorKind,
    ) : Caption

    /**
     * Vignette d'un conte généré : [kind] passe à l'état [state] (à partir de 1), du fait de [who], dans le décor [backdrop].
     * [ending] : formule de fin ajoutée à la dernière vignette, ou `null`.
     */
    data class Step(
        val kind: ThingKind,
        val state: Int,
        val who: ActorKind,
        val backdrop: Backdrop,
        val ending: Int? = null,
    ) : Caption
}
