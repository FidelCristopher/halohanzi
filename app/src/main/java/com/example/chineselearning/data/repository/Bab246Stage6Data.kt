package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 246 - Stage 6: Pulpen, Cincin & Ilmu Sosial
 * Kosakata: 钢笔 (gāngbǐ), 戒指 (jièzhi), 文科 (wénkē)
 */

val bab246Stage6Part1Exercises = listOf(
    Exercise(
        id = "u246_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷送给我一支非常精致的钢笔",
        targetPinyin = "Yéye sònggěi wǒ yìzhī fēicháng jīngzhìde gāngbǐ",
        targetTranslation = "Kakek menghadiahkan saya sebatang pulpen yang sangat indah.",
        dialogueSpeakerText = "她手上戴着一枚简洁的银戒指",
        dialogueSpeakerPinyin = "Tā shǒushàng dàizhe yìméi jiǎnjiéde yín jièzhi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("爷爷:Yéye", "送给:sònggěi", "精致的:jīngzhìde", "一支:yìzhī", "我:wǒ", "钢笔:gāngbǐ", "非常:fēicháng"),
        correctAnswer = "爷爷,送给,我,一支,非常,精致的,钢笔",
        audioToSpeak = "爷爷送给我一支非常精致的钢笔。"
    ),
    Exercise(
        id = "u246_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她手上戴着一枚简洁的银戒指",
        targetPinyin = "Tā shǒushàng dàizhe yìméi jiǎnjiéde yín jièzhi",
        targetTranslation = "Di jarinya melingkar sebuah cincin perak yang simpel.",
        dialogueSpeakerText = "爷爷送给我一支非常精致的钢笔",
        dialogueSpeakerPinyin = "Yéye sònggěi wǒ yìzhī fēicháng jīngzhìde gāngbǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("戒指:jièzhi", "银:yín", "简洁的:jiǎnjiéde", "一枚:yìméi", "她:Tā", "戴着:dàizhe", "手上:shǒushàng"),
        correctAnswer = "她,手上,戴着,一枚,简洁的,银,戒指",
        audioToSpeak = "她手上戴着一枚简洁的银戒指。"
    ),
    Exercise(
        id = "u246_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷送给我一支非常精致的钢笔",
        targetPinyin = "Yéye sònggěi wǒ yìzhī fēicháng jīngzhìde gāngbǐ",
        targetTranslation = "Kakek menghadiahkan saya sebatang pulpen yang sangat indah.",
        sentenceWithBlank = "____ 送给 我 一支 非常 精致的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "钢笔:gāngbǐ", "送给:sònggěi", "精致的:jīngzhìde"),
        correctAnswer = "爷爷,钢笔",
        audioToSpeak = "爷爷送给我一支非常精致的钢笔。"
    ),
    Exercise(
        id = "u246_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她手上戴着一枚简洁的银戒指",
        targetPinyin = "Tā shǒushàng dàizhe yìméi jiǎnjiéde yín jièzhi",
        targetTranslation = "Di jarinya melingkar sebuah cincin perak yang simpel.",
        sentenceWithBlank = "____ 手上 戴着 一枚 简洁的 银 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "戒指:jièzhi", "银:yín", "简洁的:jiǎnjiéde"),
        correctAnswer = "她,戒指",
        audioToSpeak = "她手上戴着一枚简洁的银戒指。"
    ),
    Exercise(
        id = "u246_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "钢笔",
        targetPinyin = "gāngbǐ",
        targetTranslation = "pulpen tinta",
        correctAnswer = "pulpen tinta",
        audioToSpeak = "钢笔",
        pictureOptions = listOf(
            PictureOption("u246_s6_p1_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u246_s6_p1_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u246_s6_p1_p1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u246_s6_p1_p1_1", "pulpen tinta", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u246_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戒指",
        targetPinyin = "jièzhi",
        targetTranslation = "cincin",
        correctAnswer = "cincin",
        audioToSpeak = "戒指",
        pictureOptions = listOf(
            PictureOption("u246_s6_p1_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u246_s6_p1_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u246_s6_p1_p2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u246_s6_p1_p2_1", "cincin", "", R.drawable.art_acc_wristwatch, true)
        )
    ),
    Exercise(
        id = "u246_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法定",
        targetPinyin = "fǎdìng",
        targetTranslation = "resmi menurut hukum",
        correctAnswer = "resmi menurut hukum",
        audioToSpeak = "法定",
        pictureOptions = listOf(
            PictureOption("u246_s6_p1_q3_pc1_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u246_s6_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u246_s6_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u246_s6_p1_q3_pc1_opt4", "resmi menurut hukum", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u246_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        targetTranslation = "peraturan perundang-undangan",
        correctAnswer = "peraturan perundang-undangan",
        audioToSpeak = "法规",
        pictureOptions = listOf(
            PictureOption("u246_s6_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u246_s6_p1_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u246_s6_p1_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u246_s6_p1_q3_pc2_opt3", "peraturan perundang-undangan", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u246_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s6_p1_q3_1", "钢笔", "gāngbǐ", "pulpen tinta"),
            MatchPairItem("u246_s6_p1_q3_2", "戒指", "jièzhi", "cincin"),
            MatchPairItem("u246_s6_p1_q3_3", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s6_p1_q3_4", "法规", "fǎguī", "peraturan perundang-undangan")
        )
    ),
    Exercise(
        id = "u246_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulpen tinta",
        sentenceWithBlank = "钢笔 (________)",
        targetHanzi = "钢笔",
        targetPinyin = "gāngbǐ",
        correctAnswer = "gangbi",
        keyboardKeys = listOf("g", "a", "n", "b", "i", "e", "o", "u", "d", "h", "j", "l"),
        audioToSpeak = "钢笔"
    ),
    Exercise(
        id = "u246_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cincin",
        sentenceWithBlank = "戒指 (________)",
        targetHanzi = "戒指",
        targetPinyin = "jièzhi",
        correctAnswer = "jiezhi",
        keyboardKeys = listOf("j", "i", "e", "z", "h", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "戒指"
    ),
    Exercise(
        id = "u246_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 送给 我 一支 非常 精致的 钢笔",
        targetPinyin = "Yéye sònggěi wǒ yìzhī fēicháng jīngzhìde gāngbǐ",
        targetTranslation = "Kakek menghadiahkan saya sebatang pulpen yang sangat indah.",
        options = listOf(
            "Kakek menghadiahkan saya sebatang pulpen yang sangat indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakek menghadiahkan saya sebatang pulpen yang sangat indah.",
        audioToSpeak = "爷爷送给我一支非常精致的钢笔。"
    ),
    Exercise(
        id = "u246_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 手上 戴着 一枚 简洁的 银 戒指",
        targetPinyin = "Tā shǒushàng dàizhe yìméi jiǎnjiéde yín jièzhi",
        targetTranslation = "Di jarinya melingkar sebuah cincin perak yang simpel.",
        options = listOf(
            "Di jarinya melingkar sebuah cincin perak yang simpel.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di jarinya melingkar sebuah cincin perak yang simpel.",
        audioToSpeak = "她手上戴着一枚简洁的银戒指。"
    ),
    Exercise(
        id = "u246_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爷爷 送给 我 一支 非常 精致的 钢笔",
        targetPinyin = "Yéye sònggěi wǒ yìzhī fēicháng jīngzhìde gāngbǐ",
        targetTranslation = "Kakek menghadiahkan saya sebatang pulpen yang sangat indah.",
        sentenceWithBlank = "Arti dari 「钢笔」 adalah ________.",
        options = listOf("resmi menurut hukum", "peraturan perundang-undangan", "pulpen tinta", "standar"),
        correctAnswer = "pulpen tinta",
        audioToSpeak = "爷爷送给我一支非常精致的钢笔。"
    ),
    Exercise(
        id = "u246_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek menghadiahkan saya sebatang pulpen yang sangat indah.",
        targetHanzi = "爷爷 送给 我 一支 非常 精致的 钢笔",
        targetPinyin = "Yéye sònggěi wǒ yìzhī fēicháng jīngzhìde gāngbǐ",
        wordChips = listOf("爷爷:Yéye", "送给:sònggěi", "精致的:jīngzhìde", "一支:yìzhī", "我:wǒ", "钢笔:gāngbǐ", "非常:fēicháng"),
        correctAnswer = "爷爷,送给,我,一支,非常,精致的,钢笔",
        illustrationRes = 0,
        audioToSpeak = "爷爷送给我一支非常精致的钢笔。"
    ),
    Exercise(
        id = "u246_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di jarinya melingkar sebuah cincin perak yang simpel.",
        targetHanzi = "她 手上 戴着 一枚 简洁的 银 戒指",
        targetPinyin = "Tā shǒushàng dàizhe yìméi jiǎnjiéde yín jièzhi",
        wordChips = listOf("戒指:jièzhi", "银:yín", "简洁的:jiǎnjiéde", "一枚:yìméi", "她:Tā", "戴着:dàizhe", "手上:shǒushàng"),
        correctAnswer = "她,手上,戴着,一枚,简洁的,银,戒指",
        audioToSpeak = "她手上戴着一枚简洁的银戒指。"
    )
)

val bab246Stage6Part2Exercises = listOf(
    Exercise(
        id = "u246_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戒指",
        targetPinyin = "jièzhi",
        targetTranslation = "cincin",
        correctAnswer = "cincin",
        audioToSpeak = "戒指",
        pictureOptions = listOf(
            PictureOption("u246_s6_p2_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u246_s6_p2_p1_1", "cincin", "", R.drawable.art_acc_wristwatch, true),
            PictureOption("u246_s6_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u246_s6_p2_p1_3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u246_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文科",
        targetPinyin = "wénkē",
        targetTranslation = "jurusan ilmu sosial/sastra",
        correctAnswer = "jurusan ilmu sosial/sastra",
        audioToSpeak = "文科",
        pictureOptions = listOf(
            PictureOption("u246_s6_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u246_s6_p2_p2_1", "jurusan ilmu sosial/sastra", "", R.drawable.art_two_friends, true),
            PictureOption("u246_s6_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u246_s6_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u246_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法定",
        targetPinyin = "fǎdìng",
        targetTranslation = "resmi menurut hukum",
        correctAnswer = "resmi menurut hukum",
        audioToSpeak = "法定",
        pictureOptions = listOf(
            PictureOption("u246_s6_p2_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u246_s6_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u246_s6_p2_q3_pc1_opt4", "resmi menurut hukum", "", R.drawable.art_law_court, true),
            PictureOption("u246_s6_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u246_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        targetTranslation = "peraturan perundang-undangan",
        correctAnswer = "peraturan perundang-undangan",
        audioToSpeak = "法规",
        pictureOptions = listOf(
            PictureOption("u246_s6_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u246_s6_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u246_s6_p2_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u246_s6_p2_q3_pc2_opt2", "peraturan perundang-undangan", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u246_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s6_p2_q3_1", "戒指", "jièzhi", "cincin"),
            MatchPairItem("u246_s6_p2_q3_2", "文科", "wénkē", "jurusan ilmu sosial/sastra"),
            MatchPairItem("u246_s6_p2_q3_3", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s6_p2_q3_4", "法规", "fǎguī", "peraturan perundang-undangan")
        )
    ),
    Exercise(
        id = "u246_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cincin",
        sentenceWithBlank = "戒指 (________)",
        targetHanzi = "戒指",
        targetPinyin = "jièzhi",
        correctAnswer = "jiezhi",
        keyboardKeys = listOf("j", "i", "e", "z", "h", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "戒指"
    ),
    Exercise(
        id = "u246_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jurusan ilmu sosial/sastra",
        sentenceWithBlank = "文科 (________)",
        targetHanzi = "文科",
        targetPinyin = "wénkē",
        correctAnswer = "wenke",
        keyboardKeys = listOf("w", "e", "n", "k", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "文科"
    ),
    Exercise(
        id = "u246_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "高中 分班 时 姐姐 选择 了 文科",
        targetPinyin = "Gāozhōng fēnbān shí jiějie xuǎnzé le wénkē",
        targetTranslation = "Saat penjurusan SMA, kakak perempuan memilih jurusan sastra dan sosial.",
        options = listOf(
            "Saat penjurusan SMA, kakak perempuan memilih jurusan sastra dan sosial.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat penjurusan SMA, kakak perempuan memilih jurusan sastra dan sosial.",
        audioToSpeak = "高中分班时姐姐选择了文科。"
    ),
    Exercise(
        id = "u246_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "用 钢笔 练字 可以 让 字体 更 好看",
        targetPinyin = "Yòng gāngbǐ liànzì kěyǐ ràng zìtǐ gèng hǎokàn",
        targetTranslation = "Berlatih menulis dengan pulpen membuat tulisan tangan lebih rapi.",
        options = listOf(
            "Berlatih menulis dengan pulpen membuat tulisan tangan lebih rapi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berlatih menulis dengan pulpen membuat tulisan tangan lebih rapi.",
        audioToSpeak = "用钢笔练字可以让字体更好看。"
    ),
    Exercise(
        id = "u246_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "高中 分班 时 姐姐 选择 了 文科",
        targetPinyin = "Gāozhōng fēnbān shí jiějie xuǎnzé le wénkē",
        targetTranslation = "Saat penjurusan SMA, kakak perempuan memilih jurusan sastra dan sosial.",
        sentenceWithBlank = "Arti dari 「戒指」 adalah ________.",
        options = listOf("cincin", "peraturan perundang-undangan", "standar", "resmi menurut hukum"),
        correctAnswer = "cincin",
        audioToSpeak = "高中分班时姐姐选择了文科。"
    ),
    Exercise(
        id = "u246_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat penjurusan SMA, kakak perempuan memilih jurusan sastra dan sosial.",
        targetHanzi = "高中 分班 时 姐姐 选择 了 文科",
        targetPinyin = "Gāozhōng fēnbān shí jiějie xuǎnzé le wénkē",
        wordChips = listOf("了:le", "姐姐:jiějie", "选择:xuǎnzé", "分班:fēnbān", "文科:wénkē", "时:shí", "高中:Gāozhōng"),
        correctAnswer = "高中,分班,时,姐姐,选择,了,文科",
        illustrationRes = 0,
        audioToSpeak = "高中分班时姐姐选择了文科。"
    ),
    Exercise(
        id = "u246_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Berlatih menulis dengan pulpen membuat tulisan tangan lebih rapi.",
        targetHanzi = "用 钢笔 练字 可以 让 字体 更 好看",
        targetPinyin = "Yòng gāngbǐ liànzì kěyǐ ràng zìtǐ gèng hǎokàn",
        wordChips = listOf("用:Yòng", "好看:hǎokàn", "可以:kěyǐ", "字体:zìtǐ", "更:gèng", "练字:liànzì", "让:ràng", "钢笔:gāngbǐ"),
        correctAnswer = "用,钢笔,练字,可以,让,字体,更,好看",
        audioToSpeak = "用钢笔练字可以让字体更好看。"
    )
)
