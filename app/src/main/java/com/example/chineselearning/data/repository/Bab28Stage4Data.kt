package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 28 - Stage 4: Sebegini & Seperti Ini
 * Kosakata: 这么 (zhème), 这样 (zhèyàng)
 */

val bab28Stage4Part1Exercises = listOf(
    Exercise(
        id = "u28_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气这么好",
        targetPinyin = "Jīntiān tiānqì zhème hǎo",
        targetTranslation = "Cuaca hari ini secerah ini.",
        dialogueSpeakerText = "这样写汉字更整齐",
        dialogueSpeakerPinyin = "Zhèyàng xiě Hànzì gèng zhěngqí",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:Jīntiān", "好:hǎo", "天气:tiānqì", "这么:zhème"),
        correctAnswer = "今天,天气,这么,好",
        audioToSpeak = "今天天气这么好。"
    ),
    Exercise(
        id = "u28_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这样写汉字更整齐",
        targetPinyin = "Zhèyàng xiě Hànzì gèng zhěngqí",
        targetTranslation = "Menulis Hanzi seperti ini lebih rapi.",
        dialogueSpeakerText = "今天天气这么好",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zhème hǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("写:xiě", "这样:Zhèyàng", "更:gèng", "整齐:zhěngqí", "汉字:Hànzì"),
        correctAnswer = "这样,写,汉字,更,整齐",
        audioToSpeak = "这样写汉字更整齐。"
    ),
    Exercise(
        id = "u28_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气这么好",
        targetPinyin = "Jīntiān tiānqì zhème hǎo",
        targetTranslation = "Cuaca hari ini secerah ini.",
        sentenceWithBlank = "____ 天气 这么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "好:hǎo", "天气:tiānqì", "这么:zhème"),
        correctAnswer = "今天,好",
        audioToSpeak = "今天天气这么好。"
    ),
    Exercise(
        id = "u28_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这样写汉字更整齐",
        targetPinyin = "Zhèyàng xiě Hànzì gèng zhěngqí",
        targetTranslation = "Menulis Hanzi seperti ini lebih rapi.",
        sentenceWithBlank = "____ 写 汉字 更 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这样:Zhèyàng", "整齐:zhěngqí", "写:xiě", "更:gèng"),
        correctAnswer = "这样,整齐",
        audioToSpeak = "这样写汉字更整齐。"
    ),
    Exercise(
        id = "u28_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这么",
        targetPinyin = "zhème",
        targetTranslation = "sebegini / begitu",
        correctAnswer = "sebegini / begitu",
        audioToSpeak = "这么",
        pictureOptions = listOf(
            PictureOption("u28_s4_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u28_s4_p1_p1_1", "sebegini / begitu", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u28_s4_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u28_s4_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u28_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这样",
        targetPinyin = "zhèyàng",
        targetTranslation = "seperti ini",
        correctAnswer = "seperti ini",
        audioToSpeak = "这样",
        pictureOptions = listOf(
            PictureOption("u28_s4_p1_p2_1", "seperti ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u28_s4_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u28_s4_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u28_s4_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u28_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s4_p1_q3_pc1_opt4", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u28_s4_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u28_s4_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u28_s4_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u28_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s4_p1_q3_pc2_opt2", "paling", "", R.drawable.art_tour_travel, true),
            PictureOption("u28_s4_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u28_s4_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u28_s4_p1_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u28_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s4_p1_q3_1", "这么", "zhème", "sebegini / begitu"),
            MatchPairItem("u28_s4_p1_q3_2", "这样", "zhèyàng", "seperti ini"),
            MatchPairItem("u28_s4_p1_q3_3", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s4_p1_q3_4", "最", "zuì", "paling")
        )
    ),
    Exercise(
        id = "u28_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebegini / begitu",
        sentenceWithBlank = "这么 (________)",
        targetHanzi = "这么",
        targetPinyin = "zhème",
        correctAnswer = "zheme",
        keyboardKeys = listOf("z", "h", "e", "m", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "这么"
    ),
    Exercise(
        id = "u28_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seperti ini",
        sentenceWithBlank = "这样 (________)",
        targetHanzi = "这样",
        targetPinyin = "zhèyàng",
        correctAnswer = "zheyang",
        keyboardKeys = listOf("z", "h", "e", "y", "a", "n", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "这样"
    ),
    Exercise(
        id = "u28_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 这么 好",
        targetPinyin = "Jīntiān tiānqì zhème hǎo",
        targetTranslation = "Cuaca hari ini secerah ini.",
        options = listOf(
            "Cuaca hari ini secerah ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca hari ini secerah ini.",
        audioToSpeak = "今天天气这么好。"
    ),
    Exercise(
        id = "u28_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这样 写 汉字 更 整齐",
        targetPinyin = "Zhèyàng xiě Hànzì gèng zhěngqí",
        targetTranslation = "Menulis Hanzi seperti ini lebih rapi.",
        options = listOf(
            "Menulis Hanzi seperti ini lebih rapi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menulis Hanzi seperti ini lebih rapi.",
        audioToSpeak = "这样写汉字更整齐。"
    ),
    Exercise(
        id = "u28_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 天气 这么 好",
        targetPinyin = "Jīntiān tiānqì zhème hǎo",
        targetTranslation = "Cuaca hari ini secerah ini.",
        sentenceWithBlank = "Arti dari 「这么」 adalah ________.",
        options = listOf("paling", "sebegini", "dibandingkan dengan", "partikel derajat"),
        correctAnswer = "sebegini",
        audioToSpeak = "今天天气这么好。"
    ),
    Exercise(
        id = "u28_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca hari ini secerah ini.",
        targetHanzi = "今天 天气 这么 好",
        targetPinyin = "Jīntiān tiānqì zhème hǎo",
        wordChips = listOf("今天:Jīntiān", "好:hǎo", "天气:tiānqì", "这么:zhème"),
        correctAnswer = "今天,天气,这么,好",
        illustrationRes = 0,
        audioToSpeak = "今天天气这么好。"
    ),
    Exercise(
        id = "u28_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menulis Hanzi seperti ini lebih rapi.",
        targetHanzi = "这样 写 汉字 更 整齐",
        targetPinyin = "Zhèyàng xiě Hànzì gèng zhěngqí",
        wordChips = listOf("写:xiě", "这样:Zhèyàng", "更:gèng", "整齐:zhěngqí", "汉字:Hànzì"),
        correctAnswer = "这样,写,汉字,更,整齐",
        audioToSpeak = "这样写汉字更整齐。"
    )
)

val bab28Stage4Part2Exercises = listOf(
    Exercise(
        id = "u28_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这么",
        targetPinyin = "zhème",
        targetTranslation = "sebegini / begitu",
        correctAnswer = "sebegini / begitu",
        audioToSpeak = "这么",
        pictureOptions = listOf(
            PictureOption("u28_s4_p2_p1_1", "sebegini / begitu", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u28_s4_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u28_s4_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u28_s4_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u28_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这样",
        targetPinyin = "zhèyàng",
        targetTranslation = "seperti ini",
        correctAnswer = "seperti ini",
        audioToSpeak = "这样",
        pictureOptions = listOf(
            PictureOption("u28_s4_p2_p2_1", "seperti ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u28_s4_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u28_s4_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u28_s4_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u28_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s4_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u28_s4_p2_q3_pc1_opt3", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u28_s4_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u28_s4_p2_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u28_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s4_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u28_s4_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u28_s4_p2_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u28_s4_p2_q3_pc2_opt3", "paling", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u28_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s4_p2_q3_1", "这么", "zhème", "sebegini / begitu"),
            MatchPairItem("u28_s4_p2_q3_2", "这样", "zhèyàng", "seperti ini"),
            MatchPairItem("u28_s4_p2_q3_3", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s4_p2_q3_4", "最", "zuì", "paling")
        )
    ),
    Exercise(
        id = "u28_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebegini / begitu",
        sentenceWithBlank = "这么 (________)",
        targetHanzi = "这么",
        targetPinyin = "zhème",
        correctAnswer = "zheme",
        keyboardKeys = listOf("z", "h", "e", "m", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "这么"
    ),
    Exercise(
        id = "u28_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seperti ini",
        sentenceWithBlank = "这样 (________)",
        targetHanzi = "这样",
        targetPinyin = "zhèyàng",
        correctAnswer = "zheyang",
        keyboardKeys = listOf("z", "h", "e", "y", "a", "n", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "这样"
    ),
    Exercise(
        id = "u28_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "没想到 这碗 面条儿 这么 便宜又 大碗",
        targetPinyin = "Méixiǎngdào zhèwǎn miàntiáor zhème piányiyòu dàwǎn",
        targetTranslation = "Tak disangka semangkuk mi ini semurah ini dan porsinya besar.",
        options = listOf(
            "Tak disangka semangkuk mi ini semurah ini dan porsinya besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tak disangka semangkuk mi ini semurah ini dan porsinya besar.",
        audioToSpeak = "没想到这碗面条儿这么便宜又大碗。"
    ),
    Exercise(
        id = "u28_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 坚持练 对话这样 口语 进步 最快",
        targetPinyin = "Měitiān jiānchíliàn duìhuàzhèyàng kǒuyǔ jìnbù zuìkuài",
        targetTranslation = "Rutin latihan percakapan tiap hari, cara ini paling cepat melancarkan lisan.",
        options = listOf(
            "Rutin latihan percakapan tiap hari, cara ini paling cepat melancarkan lisan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rutin latihan percakapan tiap hari, cara ini paling cepat melancarkan lisan.",
        audioToSpeak = "每天坚持练对话这样口语进步最快。"
    ),
    Exercise(
        id = "u28_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "没想到 这碗 面条儿 这么 便宜又 大碗",
        targetPinyin = "Méixiǎngdào zhèwǎn miàntiáor zhème piányiyòu dàwǎn",
        targetTranslation = "Tak disangka semangkuk mi ini semurah ini dan porsinya besar.",
        sentenceWithBlank = "Arti dari 「这么」 adalah ________.",
        options = listOf("paling", "dibandingkan dengan", "partikel derajat", "sebegini"),
        correctAnswer = "sebegini",
        audioToSpeak = "没想到这碗面条儿这么便宜又大碗。"
    ),
    Exercise(
        id = "u28_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tak disangka semangkuk mi ini semurah ini dan porsinya besar.",
        targetHanzi = "没想到 这碗 面条儿 这么 便宜又 大碗",
        targetPinyin = "Méixiǎngdào zhèwǎn miàntiáor zhème piányiyòu dàwǎn",
        wordChips = listOf("这么:zhème", "大碗:dàwǎn", "便宜又:piányiyòu", "没想到:Méixiǎngdào", "这碗:zhèwǎn", "面条儿:miàntiáor"),
        correctAnswer = "没想到,这碗,面条儿,这么,便宜又,大碗",
        illustrationRes = 0,
        audioToSpeak = "没想到这碗面条儿这么便宜又大碗。"
    ),
    Exercise(
        id = "u28_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Rutin latihan percakapan tiap hari, cara ini paling cepat melancarkan lisan.",
        targetHanzi = "每天 坚持练 对话这样 口语 进步 最快",
        targetPinyin = "Měitiān jiānchíliàn duìhuàzhèyàng kǒuyǔ jìnbù zuìkuài",
        wordChips = listOf("坚持练:jiānchíliàn", "进步:jìnbù", "对话这样:duìhuàzhèyàng", "每天:Měitiān", "口语:kǒuyǔ", "最快:zuìkuài"),
        correctAnswer = "每天,坚持练,对话这样,口语,进步,最快",
        audioToSpeak = "每天坚持练对话这样口语进步最快。"
    )
)
