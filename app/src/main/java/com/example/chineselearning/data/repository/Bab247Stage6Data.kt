package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 247 - Stage 6: CEO, Motif & Perak
 * Kosakata: 总裁 (zǒngcái), 图案 (tú'àn), 银 (yín)
 */

val bab247Stage6Part1Exercises = listOf(
    Exercise(
        id = "u247_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总裁",
        targetPinyin = "zǒngcái",
        targetTranslation = "presiden direktur / CEO",
        correctAnswer = "presiden direktur / CEO",
        audioToSpeak = "总裁",
        pictureOptions = listOf(
            PictureOption("u247_s6_p1_p1_1", "presiden direktur / CEO", "", R.drawable.art_work_gentleman, true),
            PictureOption("u247_s6_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u247_s6_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u247_s6_p1_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u247_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图案",
        targetPinyin = "tú'àn",
        targetTranslation = "motif / pola gambar",
        correctAnswer = "motif / pola gambar",
        audioToSpeak = "图案",
        pictureOptions = listOf(
            PictureOption("u247_s6_p1_p2_1", "motif / pola gambar", "", R.drawable.art_hobby_painting, true),
            PictureOption("u247_s6_p1_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u247_s6_p1_p2_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u247_s6_p1_p2_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u247_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s6_p1_q3_1", "总裁", "zǒngcái", "presiden direktur / CEO"),
            MatchPairItem("u247_s6_p1_q3_2", "图案", "tú'àn", "motif / pola gambar"),
            MatchPairItem("u247_s6_p1_q3_3", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s6_p1_q3_4", "档案", "dàng'àn", "arsip / berkas")
        )
    ),
    Exercise(
        id = "u247_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "presiden direktur / CEO",
        sentenceWithBlank = "总裁 (________)",
        targetHanzi = "总裁",
        targetPinyin = "zǒngcái",
        correctAnswer = "zongcai",
        keyboardKeys = listOf("z", "o", "n", "g", "c", "a", "i", "e", "u", "b", "d", "h"),
        audioToSpeak = "总裁"
    ),
    Exercise(
        id = "u247_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "motif / pola gambar",
        sentenceWithBlank = "图案 (________)",
        targetHanzi = "图案",
        targetPinyin = "tú'àn",
        correctAnswer = "tuan",
        keyboardKeys = listOf("t", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "图案"
    ),
    Exercise(
        id = "u247_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 总裁在 年会 上 发表 了 热情 演讲",
        targetPinyin = "Gōngsī zǒngcáizài niánhuì shàng fābiǎo le rèqíng yǎnjiǎng",
        targetTranslation = "Presiden direktur perusahaan menyampaikan pidato hangat di acara tahunan.",
        options = listOf(
            "Presiden direktur perusahaan menyampaikan pidato hangat di acara tahunan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Presiden direktur perusahaan menyampaikan pidato hangat di acara tahunan.",
        audioToSpeak = "公司总裁在年会上发表了热情演讲。"
    ),
    Exercise(
        id = "u247_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这块 丝巾 上的 传统 花卉 图案 很 精美",
        targetPinyin = "Zhèkuài sījīn shàngde chuántǒng huāhuì tú'àn hěn jīngměi",
        targetTranslation = "Motif bunga tradisional pada syal sutra ini sangat indah.",
        options = listOf(
            "Motif bunga tradisional pada syal sutra ini sangat indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Motif bunga tradisional pada syal sutra ini sangat indah.",
        audioToSpeak = "这块丝巾上的传统花卉图案很精美。"
    ),
    Exercise(
        id = "u247_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "公司 总裁在 年会 上 发表 了 热情 演讲",
        targetPinyin = "Gōngsī zǒngcáizài niánhuì shàng fābiǎo le rèqíng yǎnjiǎng",
        targetTranslation = "Presiden direktur perusahaan menyampaikan pidato hangat di acara tahunan.",
        sentenceWithBlank = "Presiden direktur perusahaan menyampaikan pidato hangat di acara tahunan. (arti 总裁 = ________)",
        options = listOf("presiden direktur", "kasus", "arsip", "mengecek"),
        correctAnswer = "presiden direktur",
        audioToSpeak = "公司总裁在年会上发表了热情演讲。"
    ),
    Exercise(
        id = "u247_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Presiden direktur perusahaan menyampaikan pidato hangat di acara tahunan.",
        targetHanzi = "公司 总裁在 年会 上 发表 了 热情 演讲",
        targetPinyin = "Gōngsī zǒngcáizài niánhuì shàng fābiǎo le rèqíng yǎnjiǎng",
        wordChips = listOf("公司:Gōngsī", "总裁在:zǒngcáizài", "年会:niánhuì", "上:shàng", "发表:fābiǎo", "了:le", "热情:rèqíng", "演讲:yǎnjiǎng"),
        correctAnswer = "公司,总裁在,年会,上,发表,了,热情,演讲",
        illustrationRes = 0,
        audioToSpeak = "公司总裁在年会上发表了热情演讲。"
    ),
    Exercise(
        id = "u247_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Motif bunga tradisional pada syal sutra ini sangat indah.",
        targetHanzi = "这块 丝巾 上的 传统 花卉 图案 很 精美",
        targetPinyin = "Zhèkuài sījīn shàngde chuántǒng huāhuì tú'àn hěn jīngměi",
        wordChips = listOf("这块:Zhèkuài", "丝巾:sījīn", "上的:shàngde", "传统:chuántǒng", "花卉:huāhuì", "图案:tú'àn", "很:hěn", "精美:jīngměi"),
        correctAnswer = "这块,丝巾,上的,传统,花卉,图案,很,精美",
        audioToSpeak = "这块丝巾上的传统花卉图案很精美。"
    )
)

val bab247Stage6Part2Exercises = listOf(
    Exercise(
        id = "u247_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图案",
        targetPinyin = "tú'àn",
        targetTranslation = "motif / pola gambar",
        correctAnswer = "motif / pola gambar",
        audioToSpeak = "图案",
        pictureOptions = listOf(
            PictureOption("u247_s6_p2_p1_1", "motif / pola gambar", "", R.drawable.art_hobby_painting, true),
            PictureOption("u247_s6_p2_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u247_s6_p2_p1_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u247_s6_p2_p1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u247_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银",
        targetPinyin = "yín",
        targetTranslation = "perak",
        correctAnswer = "perak",
        audioToSpeak = "银",
        pictureOptions = listOf(
            PictureOption("u247_s6_p2_p2_1", "perak", "", R.drawable.art_tour_travel, true),
            PictureOption("u247_s6_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u247_s6_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u247_s6_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u247_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s6_p2_q3_1", "图案", "tú'àn", "motif / pola gambar"),
            MatchPairItem("u247_s6_p2_q3_2", "银", "yín", "perak"),
            MatchPairItem("u247_s6_p2_q3_3", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s6_p2_q3_4", "档案", "dàng'àn", "arsip / berkas")
        )
    ),
    Exercise(
        id = "u247_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "motif / pola gambar",
        sentenceWithBlank = "图案 (________)",
        targetHanzi = "图案",
        targetPinyin = "tú'àn",
        correctAnswer = "tuan",
        keyboardKeys = listOf("t", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "图案"
    ),
    Exercise(
        id = "u247_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perak",
        sentenceWithBlank = "银 (________)",
        targetHanzi = "银",
        targetPinyin = "yín",
        correctAnswer = "yin",
        keyboardKeys = listOf("y", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "银"
    ),
    Exercise(
        id = "u247_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这枚 银 胸针 是我 在 云南 旅游 买的",
        targetPinyin = "Zhèméi yín xiōngzhēn shìwǒ zài Yúnnán lǚyóu mǎide",
        targetTranslation = "Bros perak ini saya beli saat berwisata ke Yunnan.",
        options = listOf(
            "Bros perak ini saya beli saat berwisata ke Yunnan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bros perak ini saya beli saat berwisata ke Yunnan.",
        audioToSpeak = "这枚银胸针是我在云南旅游买的。"
    ),
    Exercise(
        id = "u247_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "设计师 为 咖啡杯 画了 可爱的 熊猫 图案",
        targetPinyin = "Shèjìshī wèi kāfēibēi huàle kě'àide xióngmāo tú'àn",
        targetTranslation = "Desainer menggambar motif panda lucu untuk cangkir kopi.",
        options = listOf(
            "Desainer menggambar motif panda lucu untuk cangkir kopi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Desainer menggambar motif panda lucu untuk cangkir kopi.",
        audioToSpeak = "设计师为咖啡杯画了可爱的熊猫图案。"
    ),
    Exercise(
        id = "u247_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这枚 银 胸针 是我 在 云南 旅游 买的",
        targetPinyin = "Zhèméi yín xiōngzhēn shìwǒ zài Yúnnán lǚyóu mǎide",
        targetTranslation = "Bros perak ini saya beli saat berwisata ke Yunnan.",
        sentenceWithBlank = "Bros perak ini saya beli saat berwisata ke Yunnan. (arti 图案 = ________)",
        options = listOf("motif", "kasus", "arsip", "mengecek"),
        correctAnswer = "motif",
        audioToSpeak = "这枚银胸针是我在云南旅游买的。"
    ),
    Exercise(
        id = "u247_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bros perak ini saya beli saat berwisata ke Yunnan.",
        targetHanzi = "这枚 银 胸针 是我 在 云南 旅游 买的",
        targetPinyin = "Zhèméi yín xiōngzhēn shìwǒ zài Yúnnán lǚyóu mǎide",
        wordChips = listOf("这枚:Zhèméi", "银:yín", "胸针:xiōngzhēn", "是我:shìwǒ", "在:zài", "云南:Yúnnán", "旅游:lǚyóu", "买的:mǎide"),
        correctAnswer = "这枚,银,胸针,是我,在,云南,旅游,买的",
        illustrationRes = 0,
        audioToSpeak = "这枚银胸针是我在云南旅游买的。"
    ),
    Exercise(
        id = "u247_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Desainer menggambar motif panda lucu untuk cangkir kopi.",
        targetHanzi = "设计师 为 咖啡杯 画了 可爱的 熊猫 图案",
        targetPinyin = "Shèjìshī wèi kāfēibēi huàle kě'àide xióngmāo tú'àn",
        wordChips = listOf("设计师:Shèjìshī", "为:wèi", "咖啡杯:kāfēibēi", "画了:huàle", "可爱的:kě'àide", "熊猫:xióngmāo", "图案:tú'àn"),
        correctAnswer = "设计师,为,咖啡杯,画了,可爱的,熊猫,图案",
        audioToSpeak = "设计师为咖啡杯画了可爱的熊猫图案。"
    )
)
