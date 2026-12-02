package dev.kevin.kevconte.domain.text.id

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

/** Les contes des veillées 1 à 3, en indonésien. */
internal val TALES_ID_A: Map<TaleId, TaleText> =
    mapOf(
        JOURNEE_AWA to
            tale(
                "Hari Awa",
                "Matahari terbit: Awa membuka matanya lebar-lebar.",
                "Siang hari, Awa main bola dengan si anjing.",
                "Sore hari, si anjing tertidur… di atas kaki Awa!",
            ),
        GLACE_KOFI to
            tale(
                "Es Krim Kofi",
                "Kofi membeli es krim rasa bunga rosela.",
                "Hari begitu panas sampai es krimnya meleleh di jari-jarinya.",
                "Yang tersisa hanya genangan merah muda… dan seekor kucing yang kegirangan.",
            ),
        SIESTE_MOUSSA to
            tale(
                "Tidur Siang Paman Moussa",
                "Saat fajar, Paman Moussa duduk untuk tidur sebentar.",
                "Siang hari, ia memejamkan satu mata, lalu mata yang satunya.",
                "Sore hari, ia masih mendengkur.",
                "Malam tiba: ia bangun dan berkata, “Selamat pagi!”",
            ),
        CHEVRE_CANARI to
            tale(
                "Kambing dan Kendi",
                "Pagi-pagi, Nenek menaruh kendi berisi air dingin.",
                "Siang hari, si kambing mendekat dengan mata rakus.",
                "Duk! Satu tandukan: kendinya retak.",
                "Prak! Kendinya pecah… dan si kambing meminum genangannya.",
            ),
        POUSSIN_PRESSE to
            tale(
                "Anak Ayam yang Tergesa-gesa",
                "Saat fajar menyingsing, induk ayam mengerami telurnya.",
                "Siang hari, ia pergi minum sebentar.",
                "Tok tok! Telurnya retak sendiri.",
                "Anak ayam keluar… dan mengikuti si anjing, mengira dialah ibunya!",
            ),
        PANIER_MANGUES to
            tale(
                "Keranjang Mangga",
                "Pagi-pagi, Kofi memanjat pohon mangga.",
                "Sebuah mangga jatuh tepat ke dalam keranjang.",
                "Lalu dua, lalu tiga: keranjang penuh!",
                "Sore hari, Kofi masih di atas pohon: ia tidak bisa turun!",
            ),
        CERF_VOLANT_COUR to
            tale(
                "Layang-layang",
                "Pagi-pagi, Kofi menjajarkan bagian-bagian layang-layangnya.",
                "Awa membantunya merakit.",
                "Siang hari, angin membawanya terbang ke langit!",
                "Sore hari, layang-layang masih terbang: tak ada yang mau pulang.",
            ),
        BEIGNETS_ANNIVERSAIRE to
            tale(
                "Donat Ulang Tahun",
                "Hari ini Awa berulang tahun: sebuah hadiah menunggunya.",
                "Awa membuka hadiahnya: manik-manik warna-warni!",
                "Semua orang mencicipi donat.",
                "Si anjing menghabiskan piringnya… lalu menjilati jari Kofi.",
            ),
        FLEUR_KOFI to
            tale(
                "Bunga Kofi",
                "Kofi menanam sebutir biji, lalu lari main bola.",
                "Sebuah tunas muncul dari tanah!",
                "Pssst! Bolanya kena duri.",
                "Tak apa: bunganya justru indah sekali.",
            ),
        FEU_VEILLEE to
            tale(
                "Api Unggun Dongeng",
                "Sore hari, Paman Moussa menumpuk kayu bakar.",
                "Malam tiba: semua menunggu dongeng.",
                "Api menyala: saatnya bercerita!",
                "Tinggal bara: semua tertidur, kecuali Paman yang masih terus bercerita.",
            ),
        BOUBOU_ENVERS to
            tale(
                "Jubah yang Terbalik",
                "Pagi-pagi, Paman Moussa membawa sehelai kain cantik untuk Nenek si penjahit.",
                "Siang hari, Nenek mencari guntingnya… yang ternyata ada di atas kepalanya.",
                "Kres, kres: kainnya sudah dipotong.",
                "Menjelang malam, ia menjahit tanpa henti.",
                "Paman Moussa memakai jubahnya… terbalik!",
            ),
        MANGUE_SINGE to
            tale(
                "Mangga Si Monyet",
                "Kofi membeli mangga paling bagus di pasar.",
                "Ia menggigit sepotong besar. Nyam!",
                "Matahari turun: Kofi meletakkan mangganya untuk mengikat sandal.",
                "Si monyet tak menyia-nyiakan kesempatan: ia melahap semuanya!",
                "Malamnya, si monyet sakit perut… dan kini Kofi yang tertawa.",
            ),
        BALLON_PIMENT to
            tale(
                "Bola dan Cabai",
                "Awa memenangkan bola dan es krim dalam undian.",
                "Es krimnya mulai meleleh.",
                "Pssst! Bolanya menggelinding ke tumpukan cabai… lalu kempis.",
                "Sementara Awa menangis, es krimnya meleleh habis.",
                "Sore hari, Kofi memberinya… sebuah cabai. Awa tertawa terbahak-bahak.",
            ),
        RIZ_TONTON to
            tale(
                "Nasi Paman",
                "Siang hari, Nenek menyajikan sepiring besar nasi gurih.",
                "Kofi dan Awa makan dengan lahap.",
                "Sore hari, Nenek menyisihkan sisanya untuk Paman Moussa.",
                "Tapi si kucing sudah datang lebih dulu!",
                "Malamnya, Paman Moussa bermimpi tentang nasi… di samping kucing yang kekenyangan.",
            ),
        NID_MAMIE to
            tale(
                "Sarang Nenek",
                "Awa pulang dari pasar membawa sebutir telur dan hadiah untuk Nenek.",
                "Nenek membuka hadiahnya: sebuah sarang jerami kecil!",
                "Ia menaruh telurnya di sana. Tok… tok…",
                "Seekor anak ayam keluar dari sarang!",
                "Sore hari, anak ayam mengikuti Nenek ke mana-mana: dikiranya Nenek induknya.",
            ),
        BOUGIE_TAILLEUR to
            tale(
                "Lilin Si Penjahit",
                "Malam hari, Paman Moussa menyalakan lilin baru untuk menjahit.",
                "Ia memotong kain untuk pesta.",
                "Lilinnya sudah meleleh separuh.",
                "Ia menjahit kancing terakhir.",
                "Lilinnya padam: ternyata ia menjahit lengan baju… ke celananya sendiri!",
            ),
        CERF_VOLANT_MARCHE to
            tale(
                "Layang-layang Pasar",
                "Saat fajar, Kofi membeli bilah bambu dan kertas.",
                "Ia dan Awa merakit layang-layang.",
                "Siang hari, angin akhirnya bertiup.",
                "Layang-layang melesat di atas lapak-lapak pasar!",
                "Sore hari, ia masih di atas sana: benangnya tersangkut di antena.",
            ),
        GLACE_BEIGNETS to
            tale(
                "Es Krim dan Donat",
                "Nenek membelikan es krim untuk Awa dan donat untuk Kofi.",
                "Kofi menggigit donat pertamanya.",
                "Awa bicara terus… dan es krimnya meleleh.",
                "Kofi sudah menghabiskan semua donatnya.",
                "Es krimnya sudah meleleh: si anjinglah yang menjilati genangannya.",
            ),
        CANARI_CLIENT to
            tale(
                "Kendi Si Pembeli",
                "Saat fajar, Nenek menata kendi-kendinya di pasar.",
                "Siang hari, seorang pembeli lama sekali menimbang-nimbang.",
                "Ia mengetuk-ngetuk sebuah kendi: kendinya retak!",
                "Sore hari, ia kembali untuk minta maaf.",
                "Sambil membungkuk dalam-dalam, ia menjatuhkannya. Prak!",
            ),
        CHIEN_CUEILLEUR to
            tale(
                "Anjing Pemetik Mangga",
                "Awa ingin mengisi keranjangnya dengan mangga untuk dijual di pasar.",
                "Sebuah mangga jatuh… di kepala si anjing.",
                "Si anjing membawanya ke keranjang!",
                "Awa mengguncang pohon: satu lagi jatuh bergulir.",
                "Si anjing sudah paham permainannya: keranjang penuh!",
            ),
        POULE_POUSSES to
            tale(
                "Induk Ayam dan Tunas",
                "Nenek menyemai benih; induk ayam mengeram tepat di sebelahnya.",
                "Tunas-tunas muncul dari tanah.",
                "Telur induk ayam retak.",
                "Seekor anak ayam keluar… dan langsung lari ke arah tunas!",
                "Terlambat: bunga-bunganya sudah terlalu tinggi.",
            ),
        POISSONS_TONTON to
            tale(
                "Ikan Paman",
                "Paman Moussa membawa pulang sepiring penuh ikan.",
                "Kofi menyalakan api untuk memanggangnya.",
                "Matahari terbenam; aromanya tercium sampai ke desa.",
                "Semua makan dengan nikmat.",
                "Tinggal bara dan tulang ikan: si kucing cemberut.",
            ),
        CUEILLETTE_VOLANTE to
            tale(
                "Panen Terbang",
                "Kofi membuat layang-layang di bawah pohon mangga.",
                "Nah, sudah jadi!",
                "Ia pun terbang…",
                "…dan sekalian menjatuhkan sebuah mangga!",
                "Lalu satu lagi: Kofi baru saja menemukan cara panen terbang.",
            ),
        PIQUE_NIQUE to
            tale(
                "Piknik",
                "Awa dan Kofi berpiknik di tepi sungai.",
                "Es krim Awa sudah meleleh.",
                "Bolanya jatuh ke alang-alang: kempis!",
                "Matahari terbenam di atas air.",
                "Es krimnya sudah meleleh: ikan-ikan berpesta.",
            ),
        ANNIVERSAIRE_KOFI to
            tale(
                "Ulang Tahun Kofi",
                "Malam ulang tahunnya, Kofi menunggu teman-temannya.",
                "Ia membuka hadiahnya: sebuah gendang!",
                "Lilin di kue meleleh selama mereka bernyanyi.",
                "Semua mencicipi kuenya.",
                "Piring kosong, lilin padam: si kambing dapat potongan terakhir.",
            ),
        CANARI_AWA to
            tale(
                "Kendi Awa",
                "Saat fajar, Awa pergi mengambil air di sungai.",
                "Siang hari, ia mengisi kendinya sambil bernyanyi.",
                "Ia tersandung akar: kendinya retak.",
                "Sore hari, ia pulang pelan-pelan… pelan sekali.",
                "Sampai di rumah, ia menaruh kendinya… prak! Nenek tertawa sampai berlinang air mata.",
            ),
        MAIS_KOFI to
            tale(
                "Jagung Kofi",
                "Kofi menanam jagung.",
                "Tunas-tunasnya muncul.",
                "Tanamannya berbunga.",
                "Induk ayam membantunya memanen… sambil mematuki separuhnya.",
                "Keranjang tetap penuh: Kofi pulang, bangga bagai raja.",
            ),
        SINGE_IMITATEUR to
            tale(
                "Monyet Peniru",
                "Si monyet memperhatikan Awa yang sedang memegang mangga.",
                "Awa menggigit mangganya.",
                "Si monyet memetik mangga supaya bisa ikut-ikutan.",
                "Mangga Awa sudah habis.",
                "Si monyet memetik satu lagi… dan memberikannya kepada Awa!",
            ),
        CAMP_BORD_EAU to
            tale(
                "Berkemah di Tepi Air",
                "Sore hari, anak-anak berkemah di tepi sungai.",
                "Paman Moussa menyalakan api.",
                "Malam tiba: saatnya saling bercerita.",
                "Semua berbagi kacang tanah sangrai.",
                "Bara dan piring kosong: si anjing mendengkur dengan perut buncit.",
            ),
        POT_FLEURS to
            tale(
                "Pot Bunga",
                "Nenek menyiapkan sarung untuk pesta, di tepi air.",
                "Ia memotong kainnya.",
                "Kofi membentur kendi dengan dayungnya: retak!",
                "Sarungnya sudah dijahit.",
                "Kendinya pecah: Nenek mengubahnya menjadi… pot bunga.",
            ),
    )
