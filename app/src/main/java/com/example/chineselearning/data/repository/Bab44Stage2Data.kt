package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 44 - Stage 2: Kartu, Jin & Kilogram
 * Kosakata: 卡 (kǎ), 斤 (jīn), 公斤 (gōngjīn)
 */

val bab44Stage2Part1Exercises = listOf(
    Exercise(
        id = "u44_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "进地铁站要刷交通卡",
        targetPinyin = "Jìndìtiě zhànyào shuā jiāotōng kǎ",
        targetTranslation = "Masuk stasiun MRT harus tempel kartu transportasi.",
        dialogueSpeakerText = "老板来两斤新鲜苹果",
        dialogueSpeakerPinyin = "Lǎobǎn láiliǎng jīn xīnxiān píngguǒ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("进地铁:Jìndìtiě", "站要:zhànyào", "交通:jiāotōng", "刷:shuā", "卡:kǎ"),
        correctAnswer = "进地铁,站要,刷,交通,卡",
        audioToSpeak = "进地铁站要刷交通卡。"
    ),
    Exercise(
        id = "u44_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老板来两斤新鲜苹果",
        targetPinyin = "Lǎobǎn láiliǎng jīn xīnxiān píngguǒ",
        targetTranslation = "Pak, beli dua jin apel segar ya.",
        dialogueSpeakerText = "进地铁站要刷交通卡",
        dialogueSpeakerPinyin = "Jìndìtiě zhànyào shuā jiāotōng kǎ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("老板:Lǎobǎn", "苹果:píngguǒ", "来两:láiliǎng", "斤:jīn", "新鲜:xīnxiān"),
        correctAnswer = "老板,来两,斤,新鲜,苹果",
        audioToSpeak = "老板来两斤新鲜苹果。"
    ),
    Exercise(
        id = "u44_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "进地铁站要刷交通卡",
        targetPinyin = "Jìndìtiě zhànyào shuā jiāotōng kǎ",
        targetTranslation = "Masuk stasiun MRT harus tempel kartu transportasi.",
        sentenceWithBlank = "____ 站要 刷 交通 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("进地铁:Jìndìtiě", "卡:kǎ", "站要:zhànyào", "交通:jiāotōng"),
        correctAnswer = "进地铁,卡",
        audioToSpeak = "进地铁站要刷交通卡。"
    ),
    Exercise(
        id = "u44_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老板来两斤新鲜苹果",
        targetPinyin = "Lǎobǎn láiliǎng jīn xīnxiān píngguǒ",
        targetTranslation = "Pak, beli dua jin apel segar ya.",
        sentenceWithBlank = "____ 来两 斤 新鲜 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老板:Lǎobǎn", "苹果:píngguǒ", "来两:láiliǎng", "斤:jīn"),
        correctAnswer = "老板,苹果",
        audioToSpeak = "老板来两斤新鲜苹果。"
    ),
    Exercise(
        id = "u44_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卡",
        targetPinyin = "kǎ",
        targetTranslation = "kartu",
        correctAnswer = "kartu",
        audioToSpeak = "卡",
        pictureOptions = listOf(
            PictureOption("u44_s2_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u44_s2_p1_p1_1", "kartu", "", R.drawable.art_tour_passport, true),
            PictureOption("u44_s2_p1_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u44_s2_p1_p1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u44_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "斤",
        targetPinyin = "jīn",
        targetTranslation = "jin (500 gram)",
        correctAnswer = "jin (500 gram)",
        audioToSpeak = "斤",
        pictureOptions = listOf(
            PictureOption("u44_s2_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u44_s2_p1_p2_1", "jin (500 gram)", "", R.drawable.art_edu_study, true),
            PictureOption("u44_s2_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u44_s2_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u44_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s2_p1_q3_pc1_opt4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u44_s2_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u44_s2_p1_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u44_s2_p1_q3_pc1_opt2", "bank", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u44_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank / debit",
        correctAnswer = "kartu bank / debit",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s2_p1_q3_pc2_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u44_s2_p1_q3_pc2_opt4", "kartu bank / debit", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s2_p1_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u44_s2_p1_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u44_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s2_p1_q3_1", "卡", "kǎ", "kartu"),
            MatchPairItem("u44_s2_p1_q3_2", "斤", "jīn", "jin (500 gram)"),
            MatchPairItem("u44_s2_p1_q3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s2_p1_q3_4", "银行卡", "yínhángkǎ", "kartu bank / debit")
        )
    ),
    Exercise(
        id = "u44_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu",
        sentenceWithBlank = "卡 (________)",
        targetHanzi = "卡",
        targetPinyin = "kǎ",
        correctAnswer = "ka",
        keyboardKeys = listOf("k", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "卡"
    ),
    Exercise(
        id = "u44_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jin (500 gram)",
        sentenceWithBlank = "斤 (________)",
        targetHanzi = "斤",
        targetPinyin = "jīn",
        correctAnswer = "jin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "斤"
    ),
    Exercise(
        id = "u44_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "进地铁 站要 刷 交通 卡",
        targetPinyin = "Jìndìtiě zhànyào shuā jiāotōng kǎ",
        targetTranslation = "Masuk stasiun MRT harus tempel kartu transportasi.",
        options = listOf(
            "Masuk stasiun MRT harus tempel kartu transportasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Masuk stasiun MRT harus tempel kartu transportasi.",
        audioToSpeak = "进地铁站要刷交通卡。"
    ),
    Exercise(
        id = "u44_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老板 来两 斤 新鲜 苹果",
        targetPinyin = "Lǎobǎn láiliǎng jīn xīnxiān píngguǒ",
        targetTranslation = "Pak, beli dua jin apel segar ya.",
        options = listOf(
            "Pak, beli dua jin apel segar ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pak, beli dua jin apel segar ya.",
        audioToSpeak = "老板来两斤新鲜苹果。"
    ),
    Exercise(
        id = "u44_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "进地铁 站要 刷 交通 卡",
        targetPinyin = "Jìndìtiě zhànyào shuā jiāotōng kǎ",
        targetTranslation = "Masuk stasiun MRT harus tempel kartu transportasi.",
        sentenceWithBlank = "Masuk stasiun MRT harus tempel ________ transportasi.",
        options = listOf("bank", "kartu", "kartu kredit", "kartu bank"),
        correctAnswer = "kartu",
        audioToSpeak = "进地铁站要刷交通卡。"
    ),
    Exercise(
        id = "u44_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masuk stasiun MRT harus tempel kartu transportasi.",
        targetHanzi = "进地铁 站要 刷 交通 卡",
        targetPinyin = "Jìndìtiě zhànyào shuā jiāotōng kǎ",
        wordChips = listOf("进地铁:Jìndìtiě", "站要:zhànyào", "交通:jiāotōng", "刷:shuā", "卡:kǎ"),
        correctAnswer = "进地铁,站要,刷,交通,卡",
        illustrationRes = 0,
        audioToSpeak = "进地铁站要刷交通卡。"
    ),
    Exercise(
        id = "u44_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pak, beli dua jin apel segar ya.",
        targetHanzi = "老板 来两 斤 新鲜 苹果",
        targetPinyin = "Lǎobǎn láiliǎng jīn xīnxiān píngguǒ",
        wordChips = listOf("老板:Lǎobǎn", "苹果:píngguǒ", "来两:láiliǎng", "斤:jīn", "新鲜:xīnxiān"),
        correctAnswer = "老板,来两,斤,新鲜,苹果",
        audioToSpeak = "老板来两斤新鲜苹果。"
    )
)

val bab44Stage2Part2Exercises = listOf(
    Exercise(
        id = "u44_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "斤",
        targetPinyin = "jīn",
        targetTranslation = "jin (500 gram)",
        correctAnswer = "jin (500 gram)",
        audioToSpeak = "斤",
        pictureOptions = listOf(
            PictureOption("u44_s2_p2_p1_1", "jin (500 gram)", "", R.drawable.art_tour_travel, true),
            PictureOption("u44_s2_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u44_s2_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u44_s2_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u44_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公斤",
        targetPinyin = "gōngjīn",
        targetTranslation = "kilogram (kg)",
        correctAnswer = "kilogram (kg)",
        audioToSpeak = "公斤",
        pictureOptions = listOf(
            PictureOption("u44_s2_p2_p2_1", "kilogram (kg)", "", R.drawable.art_two_friends, true),
            PictureOption("u44_s2_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u44_s2_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u44_s2_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u44_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s2_p2_q3_pc1_opt2", "bank", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s2_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u44_s2_p2_q3_pc1_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u44_s2_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u44_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank / debit",
        correctAnswer = "kartu bank / debit",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s2_p2_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u44_s2_p2_q3_pc2_opt4", "kartu bank / debit", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s2_p2_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u44_s2_p2_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u44_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s2_p2_q3_1", "斤", "jīn", "jin (500 gram)"),
            MatchPairItem("u44_s2_p2_q3_2", "公斤", "gōngjīn", "kilogram (kg)"),
            MatchPairItem("u44_s2_p2_q3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s2_p2_q3_4", "银行卡", "yínhángkǎ", "kartu bank / debit")
        )
    ),
    Exercise(
        id = "u44_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jin (500 gram)",
        sentenceWithBlank = "斤 (________)",
        targetHanzi = "斤",
        targetPinyin = "jīn",
        correctAnswer = "jin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "斤"
    ),
    Exercise(
        id = "u44_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kilogram (kg)",
        sentenceWithBlank = "公斤 (________)",
        targetHanzi = "公斤",
        targetPinyin = "gōngjīn",
        correctAnswer = "gongjin",
        keyboardKeys = listOf("g", "o", "n", "j", "i", "a", "e", "u", "b", "d", "h", "l"),
        audioToSpeak = "公斤"
    ),
    Exercise(
        id = "u44_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一公斤 正好等于 两斤 买菜时 换算很 容易",
        targetPinyin = "Yìgōngjīn zhènghǎoděngyú liǎngjīn mǎicàishí huànsuànhěn róngyì",
        targetTranslation = "Satu kilogram tepat sama dengan dua jin, mudah dihitung saat belanja sayur.",
        options = listOf(
            "Satu kilogram tepat sama dengan dua jin, mudah dihitung saat belanja sayur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Satu kilogram tepat sama dengan dua jin, mudah dihitung saat belanja sayur.",
        audioToSpeak = "一公斤正好等于两斤买菜时换算很容易。"
    ),
    Exercise(
        id = "u44_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "办理超市 会员卡 结账时 可以积分 换小 礼品",
        targetPinyin = "Bànlǐchāoshì huìyuánkǎ jiézhàngshí kěyǐjīfēn huànxiǎo lǐpǐn",
        targetTranslation = "Membuat kartu anggota supermarket bisa kumpulkan poin tukar hadiah kecil.",
        options = listOf(
            "Membuat kartu anggota supermarket bisa kumpulkan poin tukar hadiah kecil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Membuat kartu anggota supermarket bisa kumpulkan poin tukar hadiah kecil.",
        audioToSpeak = "办理超市会员卡结账时可以积分换小礼品。"
    ),
    Exercise(
        id = "u44_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "一公斤 正好等于 两斤 买菜时 换算很 容易",
        targetPinyin = "Yìgōngjīn zhènghǎoděngyú liǎngjīn mǎicàishí huànsuànhěn róngyì",
        targetTranslation = "Satu kilogram tepat sama dengan dua jin, mudah dihitung saat belanja sayur.",
        sentenceWithBlank = "Satu kilogram tepat sama dengan dua ________, mudah dihitung saat belanja sayur.",
        options = listOf("kartu bank", "jin (500 gram)", "bank", "kartu kredit"),
        correctAnswer = "jin (500 gram)",
        audioToSpeak = "一公斤正好等于两斤买菜时换算很容易。"
    ),
    Exercise(
        id = "u44_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Satu kilogram tepat sama dengan dua jin, mudah dihitung saat belanja sayur.",
        targetHanzi = "一公斤 正好等于 两斤 买菜时 换算很 容易",
        targetPinyin = "Yìgōngjīn zhènghǎoděngyú liǎngjīn mǎicàishí huànsuànhěn róngyì",
        wordChips = listOf("正好等于:zhènghǎoděngyú", "两斤:liǎngjīn", "一公斤:Yìgōngjīn", "买菜时:mǎicàishí", "容易:róngyì", "换算很:huànsuànhěn"),
        correctAnswer = "一公斤,正好等于,两斤,买菜时,换算很,容易",
        illustrationRes = 0,
        audioToSpeak = "一公斤正好等于两斤买菜时换算很容易。"
    ),
    Exercise(
        id = "u44_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Membuat kartu anggota supermarket bisa kumpulkan poin tukar hadiah kecil.",
        targetHanzi = "办理超市 会员卡 结账时 可以积分 换小 礼品",
        targetPinyin = "Bànlǐchāoshì huìyuánkǎ jiézhàngshí kěyǐjīfēn huànxiǎo lǐpǐn",
        wordChips = listOf("可以积分:kěyǐjīfēn", "换小:huànxiǎo", "会员卡:huìyuánkǎ", "结账时:jiézhàngshí", "办理超市:Bànlǐchāoshì", "礼品:lǐpǐn"),
        correctAnswer = "办理超市,会员卡,结账时,可以积分,换小,礼品",
        audioToSpeak = "办理超市会员卡结账时可以积分换小礼品。"
    )
)
