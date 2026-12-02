package dev.kevin.kevconte.domain.text.id

import dev.kevin.kevconte.domain.model.ActorKind
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.Pose
import dev.kevin.kevconte.domain.model.TaleId
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.domain.text.Act
import dev.kevin.kevconte.domain.text.Lexicon
import dev.kevin.kevconte.domain.text.Name
import dev.kevin.kevconte.domain.text.TaleText
import dev.kevin.kevconte.domain.text.ThingWords
import dev.kevin.kevconte.domain.text.at
import dev.kevin.kevconte.domain.text.by
import dev.kevin.kevconte.domain.text.capitalized
import dev.kevin.kevconte.domain.text.line

/** L'indonésien. */
object Indonesian : Lexicon {
    override val actors: Map<ActorKind, Name> =
        mapOf(
            ActorKind.AWA to Name("Awa", true),
            ActorKind.KOFI to Name("Kofi", false),
            ActorKind.MAMIE to Name("Nenek Adjoa", true),
            ActorKind.MOUSSA to Name("Paman Moussa", false),
            ActorKind.CHEVRE to Name("si kambing", true),
            ActorKind.POULE to Name("induk ayam", true),
            ActorKind.CHIEN to Name("si anjing", false),
            ActorKind.SINGE to Name("si monyet", false),
            ActorKind.CHAT to Name("si kucing", false),
        )

    override val things: Map<ThingKind, ThingWords> =
        mapOf(
            ThingKind.SOLEIL to
                ThingWords(
                    "matahari",
                    "ia",
                    listOf(
                        "baru terbit",
                        "tinggi di langit",
                        "mulai terbenam",
                        "sudah terbenam",
                    ),
                    "Matahari terbit, naik, lalu terbenam.",
                ),
            ThingKind.CANARI to
                ThingWords(
                    "kendi",
                    "ia",
                    listOf(
                        "utuh",
                        "retak",
                        "pecah",
                    ),
                    "Kendi yang pecah tidak bisa menyatu sendiri.",
                ),
            ThingKind.OEUF to
                ThingWords(
                    "telur",
                    "ia",
                    listOf(
                        "utuh",
                        "retak",
                        "menetas",
                    ),
                    "Telur yang sudah menetas tidak bisa tertutup lagi.",
                ),
            ThingKind.MANGUE to
                ThingWords(
                    "mangga",
                    "ia",
                    listOf(
                        "utuh",
                        "tergigit",
                        "habis dimakan",
                    ),
                    "Mangga yang sudah digigit tidak bisa tumbuh lagi.",
                ),
            ThingKind.MANGUIER to
                ThingWords(
                    "pohon mangga",
                    "ia",
                    listOf(
                        "berbuah tiga",
                        "berbuah dua",
                        "berbuah satu",
                        "tanpa buah",
                    ),
                    "Mangga yang sudah dipetik tidak kembali ke pohonnya.",
                ),
            ThingKind.PANIER to
                ThingWords(
                    "keranjang",
                    "ia",
                    listOf(
                        "kosong",
                        "setengah penuh",
                        "penuh",
                    ),
                    "Keranjang makin penuh selama panen.",
                ),
            ThingKind.PLANTE to
                ThingWords(
                    "tanaman",
                    "ia",
                    listOf(
                        "baru disemai",
                        "bertunas",
                        "berbunga",
                    ),
                    "Tanaman tumbuh membesar, bukan mengecil.",
                ),
            ThingKind.FEU to
                ThingWords(
                    "api",
                    "ia",
                    listOf(
                        "belum menyala",
                        "berkobar",
                        "tinggal bara",
                    ),
                    "Bara datang sesudah nyala api.",
                ),
            ThingKind.PLAT to
                ThingWords(
                    "piring",
                    "ia",
                    listOf(
                        "penuh",
                        "sudah dicicipi",
                        "kosong",
                    ),
                    "Makanan yang sudah dimakan tidak kembali ke piring.",
                ),
            ThingKind.CERF_VOLANT to
                ThingWords(
                    "layang-layang",
                    "ia",
                    listOf(
                        "belum dirakit",
                        "sudah dirakit",
                        "di langit",
                    ),
                    "Layang-layang dirakit dulu sebelum diterbangkan.",
                ),
            ThingKind.CADEAU to
                ThingWords(
                    "hadiah",
                    "ia",
                    listOf(
                        "terbungkus",
                        "terbuka",
                    ),
                    "Hadiah yang sudah dibuka tidak terbungkus lagi dengan sendirinya.",
                ),
            ThingKind.BALLON to
                ThingWords(
                    "bola",
                    "ia",
                    listOf(
                        "berisi angin",
                        "kempis",
                    ),
                    "Bola yang bocor tidak bisa terisi angin lagi dengan sendirinya.",
                ),
            ThingKind.GLACE to
                ThingWords(
                    "es krim",
                    "ia",
                    listOf(
                        "utuh",
                        "meleleh",
                        "sudah cair",
                    ),
                    "Di bawah matahari, es krim meleleh; ia tidak membeku lagi.",
                ),
            ThingKind.TISSU to
                ThingWords(
                    "kain",
                    "ia",
                    listOf(
                        "belum dipotong",
                        "sudah dipotong",
                        "sudah dijahit",
                    ),
                    "Penjahit memotong kain sebelum menjahitnya.",
                ),
            ThingKind.BOUGIE to
                ThingWords(
                    "lilin",
                    "ia",
                    listOf(
                        "baru",
                        "meleleh separuh",
                        "habis terbakar",
                    ),
                    "Lilin makin pendek saat menyala.",
                ),
        )

    override val places: Map<Backdrop, String> =
        mapOf(
            Backdrop.COUR to "di halaman",
            Backdrop.MARCHE to "di pasar",
            Backdrop.CHAMP to "di ladang",
            Backdrop.RIVIERE to "di tepi sungai",
            Backdrop.BROUSSE to "di sabana",
            Backdrop.ECOLE to "di sekolah",
        )

    override val titles: List<(String) -> String> =
        listOf(
            { "Hari yang lucu $it" },
            { "Sebuah kisah $it" },
            { "Dongeng hari ini $it" },
            { "Petualangan $it" },
        )

    override val endings: List<String> =
        listOf(
            "Dan sang griot menutup: “Cric!” — “Crac!”",
            "Begitulah dongeng ini berakhir, dan tak ada yang berbohong.",
            "Dan sampai hari ini semua orang masih menertawakannya.",
            "Dongeng sudah selesai: sekarang giliranmu bercerita!",
        )

    override val steps: Map<ThingKind, List<Act>> =
        mapOf(
            ThingKind.SOLEIL to
                listOf(
                    line("Matahari naik tinggi di langit."),
                    line("Matahari mulai terbenam."),
                    at { "Malam turun $it." },
                ),
            ThingKind.CANARI to
                listOf(
                    by { "${it.name.capitalized()} membentur kendi: kendinya retak." },
                    line("Prak! Kendinya pecah."),
                ),
            ThingKind.OEUF to
                listOf(
                    line("Tok tok: telurnya retak."),
                    line("Seekor anak ayam keluar dari telur!"),
                ),
            ThingKind.MANGUE to
                listOf(
                    by { "${it.name.capitalized()} menggigit mangga." },
                    by { "${it.name.capitalized()} menghabiskan mangga sampai ke bijinya." },
                ),
            ThingKind.MANGUIER to
                listOf(
                    by { "${it.name.capitalized()} memetik mangga pertama." },
                    by { "${it.name.capitalized()} memetik mangga kedua." },
                    by { "${it.name.capitalized()} memetik mangga terakhir." },
                ),
            ThingKind.PANIER to
                listOf(
                    by { "${it.name.capitalized()} memasukkan buah ke keranjang." },
                    line("Keranjangnya penuh!"),
                ),
            ThingKind.PLANTE to
                listOf(
                    line("Sebuah tunas muncul dari tanah."),
                    line("Tanamannya berbunga."),
                ),
            ThingKind.FEU to
                listOf(
                    by { "${it.name.capitalized()} menyalakan api." },
                    line("Apinya tinggal bara."),
                ),
            ThingKind.PLAT to
                listOf(
                    by { "${it.name.capitalized()} mencicipi hidangan." },
                    by { "${it.name.capitalized()} menghabiskan isi piring." },
                ),
            ThingKind.CERF_VOLANT to
                listOf(
                    by { "${it.name.capitalized()} merakit layang-layang." },
                    line("Layang-layang terbang!"),
                ),
            ThingKind.CADEAU to
                listOf(
                    by { "${it.name.capitalized()} membuka hadiah." },
                ),
            ThingKind.BALLON to
                listOf(
                    line("Pssst! Bolanya kempis."),
                ),
            ThingKind.GLACE to
                listOf(
                    line("Es krimnya mulai meleleh."),
                    line("Es krimnya sudah meleleh."),
                ),
            ThingKind.TISSU to
                listOf(
                    by { "${it.name.capitalized()} memotong kain." },
                    by { "${it.name.capitalized()} menjahit kain." },
                ),
            ThingKind.BOUGIE to
                listOf(
                    line("Lilinnya meleleh perlahan."),
                    line("Lilinnya padam."),
                ),
        )

    override val poses: Map<Pose, (Name) -> String> =
        mapOf(
            Pose.DEBOUT to { "${it.name.capitalized()} berdiri" },
            Pose.MARCHE to { "${it.name.capitalized()} berjalan" },
            Pose.COURT to { "${it.name.capitalized()} berlari" },
            Pose.ASSIS to { "${it.name.capitalized()} duduk" },
            Pose.DORT to { "${it.name.capitalized()} tidur" },
            Pose.SAUTE to { "${it.name.capitalized()} melompat" },
        )

    override val tales: Map<TaleId, TaleText> by lazy { TALES_ID_A + TALES_ID_B }

    override fun opening(
        place: String,
        hero: Name,
        friend: Name,
    ): String =
        "Alkisah, $place, ada ${hero.name} dan ${friend.name}."

    override fun hint(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "${thing.noun.capitalized()}: $high di gambar $early, $low di gambar $late. Jadi gambar $late datang lebih dulu."

    override fun stop(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "Di gambar $late, ${thing.noun} masih $low, tapi di gambar $early sudah $high!"

    override fun seen(
        thing: ThingWords,
        state: String,
    ): String =
        "${thing.noun.capitalized()} $state"

    override fun sentences(parts: List<String>): String = parts.joinToString(". ", postfix = ".")
}
