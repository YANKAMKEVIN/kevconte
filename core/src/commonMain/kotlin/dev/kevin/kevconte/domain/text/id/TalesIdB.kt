package dev.kevin.kevconte.domain.text.id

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

/** Les contes des veillées 4 à 6, en indonésien. */
internal val TALES_ID_B: Map<TaleId, TaleText> =
    mapOf(
        CHEVRE_INNOCENTE to
            tale(
                "Kambing yang Tak Bersalah",
                "Saat fajar, Awa berangkat memetik mangga di sabana.",
                "Mangga pertama masuk keranjang.",
                "Siang hari panas: Awa beristirahat di tempat teduh.",
                "Si kambing mengguncang pohon: sebuah mangga jatuh… ke mulutnya.",
                "Awa memetik yang terakhir: keranjang penuh.",
                "Sore hari, si kambing mengikutinya sampai rumah, dengan wajah tak bersalah.",
            ),
        RONFLEUR_BROUSSE to
            tale(
                "Pendengkur dari Sabana",
                "Sore hari, Paman Moussa mendirikan kemah dan memasang lilin baru.",
                "Api berderak-derak.",
                "Malam turun di sabana.",
                "Lilin meleleh perlahan.",
                "Apinya tinggal bara.",
                "Lilin padam: terdengar singa mendengkur… bukan, itu Paman!",
            ),
        POUSSIN_CHIEN to
            tale(
                "Anak Ayam Si Anjing",
                "Saat fajar, induk ayam menyembunyikan telurnya di rumput tinggi.",
                "Siang hari, si anjing mengendus ke mana-mana.",
                "Tok! Telurnya retak.",
                "Matahari terbenam, induk ayam masih mengeram.",
                "Seekor anak ayam keluar, bulunya acak-acakan.",
                "Malamnya, si anjing berjaga: sekarang anak ayam itu agak-agak anaknya juga.",
            ),
        VENT_MIDI to
            tale(
                "Angin Siang",
                "Saat fajar, Kofi membawa layang-layang yang belum dirakit dan sebuah mangga.",
                "Ia merakit layang-layang di bawah pohon baobab.",
                "Istirahat sebentar: segigit mangga.",
                "Siang: akhirnya ada angin!",
                "Layang-layang naik tinggi sekali.",
                "Sementara itu, si monyet sudah menghabiskan mangganya.",
            ),
        GRAND_GOUTER to
            tale(
                "Kudapan Besar",
                "Nenek membawa kudapan ke sabana.",
                "Es krimnya mulai meleleh.",
                "Kejutan: hadiah untuk Kofi, sebuah seruling bambu!",
                "Semua menyerbu donat.",
                "Es krimnya sudah meleleh, ya sudahlah.",
                "Piring kosong: si monyet kabur membawa kertas kado.",
            ),
        POMPE_INUTILE to
            tale(
                "Pompa yang Tak Berguna",
                "Pagi-pagi, Awa punya bola dan Kofi punya hadiah.",
                "Kofi membuka hadiahnya: pompa sepeda!",
                "Siang: pertandingan besar di sabana.",
                "Bolanya tertusuk duri akasia.",
                "Sore hari, Kofi mengeluarkan pompanya dengan bangga.",
                "Tapi pompa tak bisa memperbaiki bola yang bocor! Malamnya mereka masih tertawa.",
            ),
        NOYAU_MAMIE to
            tale(
                "Biji Mangga Nenek",
                "Nenek menyembunyikan sebuah mangga di atas kendinya.",
                "Si monyet memukulnya: kendinya retak!",
                "Sore hari, ia kembali membawa batu kerikil.",
                "Prak! Kendinya pecah.",
                "Si monyet menggigit mangga, bangga sekali.",
                "Tinggal bijinya: Nenek menanamnya. Suatu hari nanti, pohon mangga!",
            ),
        TAMBOUR_NUIT to
            tale(
                "Gendang Malam",
                "Malam hari, Paman Moussa mengeluarkan gendang dan lilin baru.",
                "Semua berbagi kacang.",
                "Dum dum: lilinnya meleleh perlahan.",
                "Kacangnya habis!",
                "Lilinnya habis terbakar.",
                "Maka mereka menyalakan api, dan gendang terus berbunyi sampai fajar!",
            ),
        GLACE_SEAU to
            tale(
                "Es Krim di Bawah Ember",
                "Pagi-pagi, Kofi menyembunyikan es krim untuk nanti.",
                "Siang: panas sekali.",
                "Diam-diam, es krimnya mulai meleleh.",
                "Sambil menunggu, Kofi bermain… dan bolanya bocor.",
                "Sore tiba: Kofi mengambil es krimnya.",
                "Yang tersisa hanya genangan merah muda: si kucing menjilati kumisnya.",
            ),
        LONGUE_JOURNEE_MAMIE to
            tale(
                "Hari Panjang Nenek",
                "Hari ini Nenek punya tiga pekerjaan.",
                "Pertama, memotong kain sarung.",
                "Si kucing melompat ke kendi: kendinya retak.",
                "Kofi diam-diam mencicipi masakan.",
                "Nenek selesai menjahit.",
                "Piringnya kosong: Kofi tertidur kekenyangan, tergulung dalam sarung baru!",
            ),
        MAMAN_KOFI to
            tale(
                "Kofi Sang Induk",
                "Saat fajar, telur induk ayam menggelinding sampai ke sungai.",
                "Siang hari, induk ayam mencarinya sambil berkotek.",
                "Kofi menemukannya di alang-alang: sudah retak!",
                "Sore hari, ia berlari membawanya pulang.",
                "Anak ayam menetas… di tangan Kofi.",
                "Sejak malam itu, si anak ayam mengira Kofi adalah induknya.",
            ),
        DESSERT_TONTON to
            tale(
                "Hidangan Penutup Paman",
                "Paman Moussa menyiapkan pesta makan.",
                "Ia menyalakan api.",
                "Ia mencicipi mangga untuk pencuci mulut, sedikit saja.",
                "Para tamu menyerbu hidangan.",
                "Apinya tinggal bara.",
                "Piring kosong, saatnya pencuci mulut… yang sudah dicicipi Paman sampai ke bijinya!",
            ),
        CERF_VOLANT_NUIT to
            tale(
                "Layang-layang Malam",
                "Sore hari, Awa ingin menerbangkan layang-layang di bawah bintang.",
                "Ia merakitnya bersama Kofi.",
                "Malam tiba.",
                "Lilin meleleh selagi mereka memeriksa simpul-simpul.",
                "Layang-layang naik dalam gelap.",
                "Lilinnya habis: tak terlihat apa-apa, tapi terdengar layang-layang berkepak!",
            ),
        BEIGNETS_AUBE to
            tale(
                "Donat Subuh",
                "Saat fajar, Nenek menaruh sepiring donat di dekat tungku.",
                "Ia menyalakan api untuk teh.",
                "Siang: para tetangga datang.",
                "Masing-masing mengambil satu donat.",
                "Apinya padam perlahan.",
                "Piring kosong: Nenek tidak makan satu pun! Tapi ia tetap tertawa.",
            ),
        BATAILLE_EAU to
            tale(
                "Perang Air",
                "Hari pesta di tepi sungai.",
                "Bolanya bocor tertusuk alang-alang.",
                "Es krim meleleh di tangan Awa.",
                "Kofi membentur kendi dengan dayungnya.",
                "Es krimnya sudah meleleh.",
                "Kendinya pecah: pesta berakhir dengan perang air besar-besaran!",
            ),
        AWA_GOURMANDE to
            tale(
                "Awa si Rakus",
                "Nenek punya pohon mangga; Awa menyimpan sebuah mangga.",
                "Kofi memetik mangga untuk keranjang.",
                "Awa menggigit mangga yang ia simpan.",
                "Si monyet memetik mangga berikutnya.",
                "Yang terakhir masuk keranjang: penuh!",
                "Mangga Awa sudah habis… dan ia memandangi keranjang dengan rakus.",
            ),
        VEILLEE_TAMBOUR to
            tale(
                "Malam Gendang",
                "Sore hari, Nenek menyalakan lilin baru: warga desa berkumpul.",
                "Api unggun besar dinyalakan.",
                "Malam gelap gulita.",
                "Lilin Nenek sudah meleleh separuh.",
                "Apinya tinggal bara.",
                "Lilinnya habis, tapi gendang terus berbunyi sampai fajar.",
            ),
        BALLON_MANGUES to
            tale(
                "Bola dan Mangga",
                "Kofi main bola di bawah pohon mangga.",
                "Bolanya menjatuhkan sebuah mangga!",
                "Lalu satu lagi!",
                "Sore hari, Kofi sengaja membidik.",
                "Tapi bolanya bocor tertusuk ranting.",
                "Maka Kofi memanjat: mangga terakhir untuknya.",
            ),
        CADEAU_MARIES to
            tale(
                "Hadiah Pengantin",
                "Saat fajar, Nenek harus menjahit gaun pengantin.",
                "Ia memotong kainnya.",
                "Siang hari, Awa menjaga hadiah untuk pengantin.",
                "Gaunnya sudah dijahit.",
                "Sore hari, pesta dimulai.",
                "Pengantin membuka hadiahnya: benang dan jarum, untuk jaga-jaga!",
            ),
        PIOU_NOIR to
            tale(
                "Ciap dalam Gelap",
                "Suatu malam, Nenek menjaga telur induk ayam.",
                "Ia mengunyah beberapa kacang.",
                "Lilinnya meleleh.",
                "Tok… telurnya retak!",
                "Kacangnya habis: Nenek menggigiti kukunya.",
                "Anak ayam keluar tepat saat lilin padam: “Ciap!” dalam gelap.",
            ),
        GRANDE_JOURNEE_KOFI to
            tale(
                "Hari Besar Kofi",
                "Kofi bangun dengan sebuah rencana: menerbangkan layang-layang.",
                "Ia merakitnya bahkan sebelum sarapan.",
                "Sarapan: segigit mangga.",
                "Siang hari, masih belum ada angin.",
                "Ia menghabiskan mangganya sambil menunggu.",
                "Sore hari, angin sepoi-sepoi bertiup!",
                "Layang-layang terbang… dan Kofi tertidur, benang masih di tangan.",
            ),
        MAMIE_MARCHE to
            tale(
                "Nenek di Pasar",
                "Saat fajar, Nenek berangkat menjual kendi-kendinya.",
                "Di jalan, ia membeli tomat.",
                "Siang: pasar penuh sesak.",
                "Si anjing menyenggol lapak: kendinya retak.",
                "Ia mengisi keranjangnya dengan bawang.",
                "Sore hari, ia pulang dengan lelah.",
                "Ia duduk… di atas kendi. Prak! Ia tertawa sampai berlinang air mata.",
            ),
        POUSSIN_ASTRONOME to
            tale(
                "Anak Ayam Peneropong Bintang",
                "Awa menjaga sebutir telur; Kofi harus merakit layang-layang.",
                "Layang-layangnya sudah siap.",
                "Telurnya retak!",
                "Kofi mundur… dan menginjak bola. Pssst.",
                "Layang-layang lepas landas.",
                "Anak ayam keluar dari telur…",
                "…dan menghabiskan sore dengan paruh mendongak, memandangi layang-layang.",
            ),
        FETE_VILLAGE to
            tale(
                "Pesta Desa",
                "Malam pesta, semuanya sudah siap.",
                "Nenek membuka hadiah dari warga desa: gendang baru!",
                "Malam tiba: semua menari.",
                "Semua makan.",
                "Lilin-lilin meleleh.",
                "Piringnya kosong.",
                "Lilin habis: tapi Nenek masih terus menari!",
            ),
        SINGE_VOLEUR to
            tale(
                "Monyet Pencuri",
                "Si monyet mengintai pohon mangga Awa.",
                "Awa memetik mangga untuk keranjangnya.",
                "Si monyet menggigit mangga yang Awa taruh di atas tembok.",
                "Diam-diam ia memetik mangga berikutnya.",
                "Ia melahap mangga dari tembok sampai ke bijinya.",
                "Awa memetik yang terakhir: keranjang penuh.",
                "Sore hari, perut si monyet begitu buncit sampai ia tak bisa memanjat lagi!",
            ),
        GLACE_GRILLEE to
            tale(
                "Es Krim Bakar",
                "Pagi-pagi, Kofi membawa es krim; Paman menyiapkan api.",
                "Api berderak-derak.",
                "Kofi terlalu dekat: es krimnya meleleh.",
                "Siang: makin lama makin panas.",
                "Es krimnya habis sama sekali.",
                "Apinya padam menjadi bara.",
                "Sore hari, Kofi minta es krim kepada Paman… yang dibakar!",
            ),
        PAGNE_MOUILLE to
            tale(
                "Sarung Basah",
                "Saat fajar, Nenek dan Awa pergi menjahit di tepi sungai.",
                "Kainnya sudah dipotong.",
                "Kendi airnya retak membentur batu.",
                "Siang: istirahat di tempat teduh.",
                "Sarungnya sudah dijahit.",
                "Kendinya pecah: semuanya basah kuyup.",
                "Sore hari, Awa memakai sarungnya… basah, tapi cantik sekali.",
            ),
        NUIT_POULE to
            tale(
                "Malam Induk Ayam",
                "Malam ini, induk ayam tidak tidur: telurnya akan menetas.",
                "Paman menyalakan api untuk menghangatkannya.",
                "Nenek berjaga diterangi lilin yang meleleh.",
                "Telurnya retak.",
                "Apinya mengecil.",
                "Lilinnya padam.",
                "Anak ayam keluar dalam gelap… dan yang masih bangun hanya induk ayam!",
            ),
        GRAND_MATCH to
            tale(
                "Pertandingan Besar",
                "Pertandingan besar: tim halaman melawan tim ladang!",
                "Nenek membagikan donat kepada para pemain.",
                "Es krim wasit mulai meleleh.",
                "Bolanya bocor kena tiang gawang.",
                "Sore hari, mereka mencari bola lain.",
                "Es krimnya sudah meleleh.",
                "Donat habis: tanding ulang besok, dengan labu sebagai bola.",
            ),
        DERNIER_CONTE to
            tale(
                "Dongeng Terakhir",
                "Dongeng terakhir: tentang seluruh halaman.",
                "Tanaman Kofi muncul dari tanah.",
                "Awa membuka hadiahnya.",
                "Si kambing menyeruduk kendi.",
                "Nenek menggigit mangga.",
                "Tanamannya berbunga.",
                "Kendi pecah, mangga habis… Sang griot berkata “Cric!”: sekarang giliranmu menjawab “Crac!”",
            ),
    )
