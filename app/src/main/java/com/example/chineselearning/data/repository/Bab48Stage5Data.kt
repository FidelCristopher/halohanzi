package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 48 - Stage 5: Peta, Di Mana-mana & Akhiran Benda
 * Kosakata: 地图 (dìtú), 到处 (dàochù), 子 (zi)
 */

val bab48Stage5Part1Exercises = listOf(
    Exercise(
        id = "u48_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出发前先看看景区地图",
        targetPinyin = "Chūfā qiánxiān kànkan jǐngqū dìtú",
        targetTranslation = "Sebelum berangkat lihat dulu peta kawasan wisata.",
        dialogueSpeakerText = "春天公园里到处都是花",
        dialogueSpeakerPinyin = "Chūntiān gōngyuánlǐ dàochù dōushì huā",
        dialogueBlankIsFirst = true,
        wordChips = listOf("地图:dìtú", "看看:kànkan", "景区:jǐngqū", "出发:Chūfā", "前先:qiánxiān"),
        correctAnswer = "出发,前先,看看,景区,地图",
        audioToSpeak = "出发前先看看景区地图。"
    ),
    Exercise(
        id = "u48_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天公园里到处都是花",
        targetPinyin = "Chūntiān gōngyuánlǐ dàochù dōushì huā",
        targetTranslation = "Musim semi di mana-mana di taman penuh bunga.",
        dialogueSpeakerText = "出发前先看看景区地图",
        dialogueSpeakerPinyin = "Chūfā qiánxiān kànkan jǐngqū dìtú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("到处:dàochù", "公园里:gōngyuánlǐ", "都是:dōushì", "春天:Chūntiān", "花:huā"),
        correctAnswer = "春天,公园里,到处,都是,花",
        audioToSpeak = "春天公园里到处都是花。"
    ),
    Exercise(
        id = "u48_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出发前先看看景区地图",
        targetPinyin = "Chūfā qiánxiān kànkan jǐngqū dìtú",
        targetTranslation = "Sebelum berangkat lihat dulu peta kawasan wisata.",
        sentenceWithBlank = "____ 前先 看看 景区 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出发:Chūfā", "地图:dìtú", "看看:kànkan", "景区:jǐngqū"),
        correctAnswer = "出发,地图",
        audioToSpeak = "出发前先看看景区地图。"
    ),
    Exercise(
        id = "u48_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天公园里到处都是花",
        targetPinyin = "Chūntiān gōngyuánlǐ dàochù dōushì huā",
        targetTranslation = "Musim semi di mana-mana di taman penuh bunga.",
        sentenceWithBlank = "____ 公园里 到处 都是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "花:huā", "到处:dàochù", "公园里:gōngyuánlǐ"),
        correctAnswer = "春天,花",
        audioToSpeak = "春天公园里到处都是花。"
    ),
    Exercise(
        id = "u48_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地图",
        targetPinyin = "dìtú",
        targetTranslation = "peta",
        correctAnswer = "peta",
        audioToSpeak = "地图",
        pictureOptions = listOf(
            PictureOption("u48_s5_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u48_s5_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u48_s5_p1_p1_1", "peta", "", R.drawable.art_tour_travel, true),
            PictureOption("u48_s5_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u48_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到处",
        targetPinyin = "dàochù",
        targetTranslation = "di mana-mana",
        correctAnswer = "di mana-mana",
        audioToSpeak = "到处",
        pictureOptions = listOf(
            PictureOption("u48_s5_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u48_s5_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u48_s5_p1_p2_1", "di mana-mana", "", R.drawable.art_log_question, true),
            PictureOption("u48_s5_p1_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u48_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s5_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u48_s5_p1_q3_pc1_opt4", "hewan / satwa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s5_p1_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u48_s5_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u48_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s5_p1_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u48_s5_p1_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u48_s5_p1_q3_pc2_opt1", "kebun binatang", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s5_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u48_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s5_p1_q3_1", "地图", "dìtú", "peta"),
            MatchPairItem("u48_s5_p1_q3_2", "到处", "dàochù", "di mana-mana"),
            MatchPairItem("u48_s5_p1_q3_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s5_p1_q3_4", "动物园", "dòngwùyuán", "kebun binatang")
        )
    ),
    Exercise(
        id = "u48_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peta",
        sentenceWithBlank = "地图 (________)",
        targetHanzi = "地图",
        targetPinyin = "dìtú",
        correctAnswer = "ditu",
        keyboardKeys = listOf("d", "i", "t", "u", "a", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "地图"
    ),
    Exercise(
        id = "u48_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di mana-mana",
        sentenceWithBlank = "到处 (________)",
        targetHanzi = "到处",
        targetPinyin = "dàochù",
        correctAnswer = "daochu",
        keyboardKeys = listOf("d", "a", "o", "c", "h", "u", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "到处"
    ),
    Exercise(
        id = "u48_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出发 前先 看看 景区 地图",
        targetPinyin = "Chūfā qiánxiān kànkan jǐngqū dìtú",
        targetTranslation = "Sebelum berangkat lihat dulu peta kawasan wisata.",
        options = listOf(
            "Sebelum berangkat lihat dulu peta kawasan wisata.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum berangkat lihat dulu peta kawasan wisata.",
        audioToSpeak = "出发前先看看景区地图。"
    ),
    Exercise(
        id = "u48_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 公园里 到处 都是 花",
        targetPinyin = "Chūntiān gōngyuánlǐ dàochù dōushì huā",
        targetTranslation = "Musim semi di mana-mana di taman penuh bunga.",
        options = listOf(
            "Musim semi di mana-mana di taman penuh bunga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim semi di mana-mana di taman penuh bunga.",
        audioToSpeak = "春天公园里到处都是花。"
    ),
    Exercise(
        id = "u48_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出发 前先 看看 景区 地图",
        targetPinyin = "Chūfā qiánxiān kànkan jǐngqū dìtú",
        targetTranslation = "Sebelum berangkat lihat dulu peta kawasan wisata.",
        sentenceWithBlank = "Sebelum berangkat lihat dulu ________ kawasan wisata.",
        options = listOf("peta", "panda raksasa", "hewan", "kebun binatang"),
        correctAnswer = "peta",
        audioToSpeak = "出发前先看看景区地图。"
    ),
    Exercise(
        id = "u48_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum berangkat lihat dulu peta kawasan wisata.",
        targetHanzi = "出发 前先 看看 景区 地图",
        targetPinyin = "Chūfā qiánxiān kànkan jǐngqū dìtú",
        wordChips = listOf("地图:dìtú", "看看:kànkan", "景区:jǐngqū", "出发:Chūfā", "前先:qiánxiān"),
        correctAnswer = "出发,前先,看看,景区,地图",
        illustrationRes = 0,
        audioToSpeak = "出发前先看看景区地图。"
    ),
    Exercise(
        id = "u48_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim semi di mana-mana di taman penuh bunga.",
        targetHanzi = "春天 公园里 到处 都是 花",
        targetPinyin = "Chūntiān gōngyuánlǐ dàochù dōushì huā",
        wordChips = listOf("到处:dàochù", "公园里:gōngyuánlǐ", "都是:dōushì", "春天:Chūntiān", "花:huā"),
        correctAnswer = "春天,公园里,到处,都是,花",
        audioToSpeak = "春天公园里到处都是花。"
    )
)

val bab48Stage5Part2Exercises = listOf(
    Exercise(
        id = "u48_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到处",
        targetPinyin = "dàochù",
        targetTranslation = "di mana-mana",
        correctAnswer = "di mana-mana",
        audioToSpeak = "到处",
        pictureOptions = listOf(
            PictureOption("u48_s5_p2_p1_1", "di mana-mana", "", R.drawable.art_log_question, true),
            PictureOption("u48_s5_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u48_s5_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u48_s5_p2_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u48_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "子",
        targetPinyin = "zi",
        targetTranslation = "akhiran benda",
        correctAnswer = "akhiran benda",
        audioToSpeak = "子",
        pictureOptions = listOf(
            PictureOption("u48_s5_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u48_s5_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u48_s5_p2_p2_1", "akhiran benda", "", R.drawable.art_tour_travel, true),
            PictureOption("u48_s5_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u48_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s5_p2_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u48_s5_p2_q3_pc1_opt2", "hewan / satwa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s5_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u48_s5_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u48_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s5_p2_q3_pc2_opt1", "kebun binatang", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s5_p2_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u48_s5_p2_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u48_s5_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u48_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s5_p2_q3_1", "到处", "dàochù", "di mana-mana"),
            MatchPairItem("u48_s5_p2_q3_2", "子", "zi", "akhiran benda"),
            MatchPairItem("u48_s5_p2_q3_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s5_p2_q3_4", "动物园", "dòngwùyuán", "kebun binatang")
        )
    ),
    Exercise(
        id = "u48_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di mana-mana",
        sentenceWithBlank = "到处 (________)",
        targetHanzi = "到处",
        targetPinyin = "dàochù",
        correctAnswer = "daochu",
        keyboardKeys = listOf("d", "a", "o", "c", "h", "u", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "到处"
    ),
    Exercise(
        id = "u48_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhiran benda",
        sentenceWithBlank = "子 (________)",
        targetHanzi = "子",
        targetPinyin = "zi",
        correctAnswer = "zi",
        keyboardKeys = listOf("z", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "子"
    ),
    Exercise(
        id = "u48_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门徒步 旅行时 手机里 提前下载 离线地图 非常实用",
        targetPinyin = "Chūméntúbù lǚxíngshí shǒujīlǐ tíqiánxiàzài líxiàndìtú fēichángshíyòng",
        targetTranslation = "Saat trekking sangat berguna mengunduh peta luring di ponsel lebih awal.",
        options = listOf(
            "Saat trekking sangat berguna mengunduh peta luring di ponsel lebih awal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat trekking sangat berguna mengunduh peta luring di ponsel lebih awal.",
        audioToSpeak = "出门徒步旅行时手机里提前下载离线地图非常实用。"
    ),
    Exercise(
        id = "u48_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天的 树林里到处 落满了 五颜六色 的树叶 和松果子",
        targetPinyin = "Qiūtiānde shùlínlǐdàochù luòmǎnle wǔyánliùsè deshùyè hésōngguǒzi",
        targetTranslation = "Di hutan musim gugur di mana-mana berguguran daun warna-warni dan buah pinus.",
        options = listOf(
            "Di hutan musim gugur di mana-mana berguguran daun warna-warni dan buah pinus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di hutan musim gugur di mana-mana berguguran daun warna-warni dan buah pinus.",
        audioToSpeak = "秋天的树林里到处落满了五颜六色的树叶和松果子。"
    ),
    Exercise(
        id = "u48_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出门徒步 旅行时 手机里 提前下载 离线地图 非常实用",
        targetPinyin = "Chūméntúbù lǚxíngshí shǒujīlǐ tíqiánxiàzài líxiàndìtú fēichángshíyòng",
        targetTranslation = "Saat trekking sangat berguna mengunduh peta luring di ponsel lebih awal.",
        sentenceWithBlank = "Arti dari 「到处」 adalah ________.",
        options = listOf("hewan", "panda raksasa", "kebun binatang", "di mana-mana"),
        correctAnswer = "di mana-mana",
        audioToSpeak = "出门徒步旅行时手机里提前下载离线地图非常实用。"
    ),
    Exercise(
        id = "u48_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat trekking sangat berguna mengunduh peta luring di ponsel lebih awal.",
        targetHanzi = "出门徒步 旅行时 手机里 提前下载 离线地图 非常实用",
        targetPinyin = "Chūméntúbù lǚxíngshí shǒujīlǐ tíqiánxiàzài líxiàndìtú fēichángshíyòng",
        wordChips = listOf("提前下载:tíqiánxiàzài", "手机里:shǒujīlǐ", "出门徒步:Chūméntúbù", "离线地图:líxiàndìtú", "旅行时:lǚxíngshí", "非常实用:fēichángshíyòng"),
        correctAnswer = "出门徒步,旅行时,手机里,提前下载,离线地图,非常实用",
        illustrationRes = 0,
        audioToSpeak = "出门徒步旅行时手机里提前下载离线地图非常实用。"
    ),
    Exercise(
        id = "u48_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di hutan musim gugur di mana-mana berguguran daun warna-warni dan buah pinus.",
        targetHanzi = "秋天的 树林里到处 落满了 五颜六色 的树叶 和松果子",
        targetPinyin = "Qiūtiānde shùlínlǐdàochù luòmǎnle wǔyánliùsè deshùyè hésōngguǒzi",
        wordChips = listOf("的树叶:deshùyè", "树林里到处:shùlínlǐdàochù", "秋天的:Qiūtiānde", "落满了:luòmǎnle", "和松果子:hésōngguǒzi", "五颜六色:wǔyánliùsè"),
        correctAnswer = "秋天的,树林里到处,落满了,五颜六色,的树叶,和松果子",
        audioToSpeak = "秋天的树林里到处落满了五颜六色的树叶和松果子。"
    )
)
