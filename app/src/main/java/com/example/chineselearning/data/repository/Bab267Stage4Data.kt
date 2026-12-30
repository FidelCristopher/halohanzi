package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 267 - Stage 4: Alasan Mengapa, Oleh Karena Itu & Lebih Lanjut
 * Kosakata: 之所以 (zhīsuǒyǐ), 为此 (wèicǐ), 进而 (jìn'ér)
 */

val bab267Stage4Part1Exercises = listOf(
    Exercise(
        id = "u267_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他之所以进步快是因为每天坚持练习",
        targetPinyin = "Tā zhīsuǒyǐ jìnbù kuàishì yīnwèi měitiān jiānchí liànxí",
        targetTranslation = "Alasan mengapa dia maju cepat adalah karena tekun berlatih tiap hari.",
        dialogueSpeakerText = "为了这次演出团队为此排练了两个月",
        dialogueSpeakerPinyin = "Wèile zhècì yǎnchū tuánduì wèicǐ páiliàn leliǎng gèyuè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("坚持:jiānchí", "因为:yīnwèi", "快是:kuàishì", "他:Tā", "之所以:zhīsuǒyǐ", "练习:liànxí", "每天:měitiān", "进步:jìnbù"),
        correctAnswer = "他,之所以,进步,快是,因为,每天,坚持,练习",
        audioToSpeak = "他之所以进步快是因为每天坚持练习。"
    ),
    Exercise(
        id = "u267_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "为了这次演出团队为此排练了两个月",
        targetPinyin = "Wèile zhècì yǎnchū tuánduì wèicǐ páiliàn leliǎng gèyuè",
        targetTranslation = "Demi pertunjukan ini, tim karenanya berlatih selama dua bulan.",
        dialogueSpeakerText = "他之所以进步快是因为每天坚持练习",
        dialogueSpeakerPinyin = "Tā zhīsuǒyǐ jìnbù kuàishì yīnwèi měitiān jiānchí liànxí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("个月:gèyuè", "了两:leliǎng", "演出:yǎnchū", "为此:wèicǐ", "这次:zhècì", "排练:páiliàn", "为了:Wèile", "团队:tuánduì"),
        correctAnswer = "为了,这次,演出,团队,为此,排练,了两,个月",
        audioToSpeak = "为了这次演出团队为此排练了两个月。"
    ),
    Exercise(
        id = "u267_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他之所以进步快是因为每天坚持练习",
        targetPinyin = "Tā zhīsuǒyǐ jìnbù kuàishì yīnwèi měitiān jiānchí liànxí",
        targetTranslation = "Alasan mengapa dia maju cepat adalah karena tekun berlatih tiap hari.",
        sentenceWithBlank = "____ 之所以 进步 快是 因为 每天 坚持 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "练习:liànxí", "坚持:jiānchí", "因为:yīnwèi"),
        correctAnswer = "他,练习",
        audioToSpeak = "他之所以进步快是因为每天坚持练习。"
    ),
    Exercise(
        id = "u267_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "为了这次演出团队为此排练了两个月",
        targetPinyin = "Wèile zhècì yǎnchū tuánduì wèicǐ páiliàn leliǎng gèyuè",
        targetTranslation = "Demi pertunjukan ini, tim karenanya berlatih selama dua bulan.",
        sentenceWithBlank = "____ 这次 演出 团队 为此 排练 了两 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("为了:Wèile", "个月:gèyuè", "了两:leliǎng", "演出:yǎnchū"),
        correctAnswer = "为了,个月",
        audioToSpeak = "为了这次演出团队为此排练了两个月。"
    ),
    Exercise(
        id = "u267_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之所以",
        targetPinyin = "zhīsuǒyǐ",
        targetTranslation = "alasan mengapa",
        correctAnswer = "alasan mengapa",
        audioToSpeak = "之所以",
        pictureOptions = listOf(
            PictureOption("u267_s4_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u267_s4_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u267_s4_p1_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u267_s4_p1_p1_1", "alasan mengapa", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u267_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为此",
        targetPinyin = "wèicǐ",
        targetTranslation = "untuk itu / karenanya",
        correctAnswer = "untuk itu / karenanya",
        audioToSpeak = "为此",
        pictureOptions = listOf(
            PictureOption("u267_s4_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u267_s4_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u267_s4_p1_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u267_s4_p1_p2_1", "untuk itu / karenanya", "", R.drawable.art_gram_pointer_far, true)
        )
    ),
    Exercise(
        id = "u267_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s4_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u267_s4_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u267_s4_p1_q3_pc1_opt2", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u267_s4_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u267_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s4_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u267_s4_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u267_s4_p1_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u267_s4_p1_q3_pc2_opt1", "kalaupun / meskipun", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u267_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s4_p1_q3_1", "之所以", "zhīsuǒyǐ", "alasan mengapa"),
            MatchPairItem("u267_s4_p1_q3_2", "为此", "wèicǐ", "untuk itu / karenanya"),
            MatchPairItem("u267_s4_p1_q3_3", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s4_p1_q3_4", "就算", "jiùsuàn", "kalaupun / meskipun")
        )
    ),
    Exercise(
        id = "u267_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alasan mengapa",
        sentenceWithBlank = "之所以 (________)",
        targetHanzi = "之所以",
        targetPinyin = "zhīsuǒyǐ",
        correctAnswer = "zhisuoyi",
        keyboardKeys = listOf("z", "h", "i", "s", "u", "o", "y", "a", "e", "b", "d", "g"),
        audioToSpeak = "之所以"
    ),
    Exercise(
        id = "u267_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "untuk itu / karenanya",
        sentenceWithBlank = "为此 (________)",
        targetHanzi = "为此",
        targetPinyin = "wèicǐ",
        correctAnswer = "weici",
        keyboardKeys = listOf("w", "e", "i", "c", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "为此"
    ),
    Exercise(
        id = "u267_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 之所以 进步 快是 因为 每天 坚持 练习",
        targetPinyin = "Tā zhīsuǒyǐ jìnbù kuàishì yīnwèi měitiān jiānchí liànxí",
        targetTranslation = "Alasan mengapa dia maju cepat adalah karena tekun berlatih tiap hari.",
        options = listOf(
            "Alasan mengapa dia maju cepat adalah karena tekun berlatih tiap hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Alasan mengapa dia maju cepat adalah karena tekun berlatih tiap hari.",
        audioToSpeak = "他之所以进步快是因为每天坚持练习。"
    ),
    Exercise(
        id = "u267_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 这次 演出 团队 为此 排练 了两 个月",
        targetPinyin = "Wèile zhècì yǎnchū tuánduì wèicǐ páiliàn leliǎng gèyuè",
        targetTranslation = "Demi pertunjukan ini, tim karenanya berlatih selama dua bulan.",
        options = listOf(
            "Demi pertunjukan ini, tim karenanya berlatih selama dua bulan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Demi pertunjukan ini, tim karenanya berlatih selama dua bulan.",
        audioToSpeak = "为了这次演出团队为此排练了两个月。"
    ),
    Exercise(
        id = "u267_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 之所以 进步 快是 因为 每天 坚持 练习",
        targetPinyin = "Tā zhīsuǒyǐ jìnbù kuàishì yīnwèi měitiān jiānchí liànxí",
        targetTranslation = "Alasan mengapa dia maju cepat adalah karena tekun berlatih tiap hari.",
        sentenceWithBlank = "________ dia maju cepat adalah karena tekun berlatih tiap hari.",
        options = listOf("kalaupun", "walaupun", "meskipun", "alasan mengapa"),
        correctAnswer = "alasan mengapa",
        audioToSpeak = "他之所以进步快是因为每天坚持练习。"
    ),
    Exercise(
        id = "u267_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Alasan mengapa dia maju cepat adalah karena tekun berlatih tiap hari.",
        targetHanzi = "他 之所以 进步 快是 因为 每天 坚持 练习",
        targetPinyin = "Tā zhīsuǒyǐ jìnbù kuàishì yīnwèi měitiān jiānchí liànxí",
        wordChips = listOf("坚持:jiānchí", "因为:yīnwèi", "快是:kuàishì", "他:Tā", "之所以:zhīsuǒyǐ", "练习:liànxí", "每天:měitiān", "进步:jìnbù"),
        correctAnswer = "他,之所以,进步,快是,因为,每天,坚持,练习",
        illustrationRes = 0,
        audioToSpeak = "他之所以进步快是因为每天坚持练习。"
    ),
    Exercise(
        id = "u267_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Demi pertunjukan ini, tim karenanya berlatih selama dua bulan.",
        targetHanzi = "为了 这次 演出 团队 为此 排练 了两 个月",
        targetPinyin = "Wèile zhècì yǎnchū tuánduì wèicǐ páiliàn leliǎng gèyuè",
        wordChips = listOf("个月:gèyuè", "了两:leliǎng", "演出:yǎnchū", "为此:wèicǐ", "这次:zhècì", "排练:páiliàn", "为了:Wèile", "团队:tuánduì"),
        correctAnswer = "为了,这次,演出,团队,为此,排练,了两,个月",
        audioToSpeak = "为了这次演出团队为此排练了两个月。"
    )
)

val bab267Stage4Part2Exercises = listOf(
    Exercise(
        id = "u267_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为此",
        targetPinyin = "wèicǐ",
        targetTranslation = "untuk itu / karenanya",
        correctAnswer = "untuk itu / karenanya",
        audioToSpeak = "为此",
        pictureOptions = listOf(
            PictureOption("u267_s4_p2_p1_1", "untuk itu / karenanya", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u267_s4_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u267_s4_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u267_s4_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u267_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进而",
        targetPinyin = "jìn'ér",
        targetTranslation = "lalu / lebih lanjut",
        correctAnswer = "lalu / lebih lanjut",
        audioToSpeak = "进而",
        pictureOptions = listOf(
            PictureOption("u267_s4_p2_p2_1", "lalu / lebih lanjut", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u267_s4_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u267_s4_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u267_s4_p2_p2_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u267_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s4_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u267_s4_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u267_s4_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u267_s4_p2_q3_pc1_opt2", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u267_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s4_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u267_s4_p2_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u267_s4_p2_q3_pc2_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u267_s4_p2_q3_pc2_opt3", "kalaupun / meskipun", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u267_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s4_p2_q3_1", "为此", "wèicǐ", "untuk itu / karenanya"),
            MatchPairItem("u267_s4_p2_q3_2", "进而", "jìn'ér", "lalu / lebih lanjut"),
            MatchPairItem("u267_s4_p2_q3_3", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s4_p2_q3_4", "就算", "jiùsuàn", "kalaupun / meskipun")
        )
    ),
    Exercise(
        id = "u267_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "untuk itu / karenanya",
        sentenceWithBlank = "为此 (________)",
        targetHanzi = "为此",
        targetPinyin = "wèicǐ",
        correctAnswer = "weici",
        keyboardKeys = listOf("w", "e", "i", "c", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "为此"
    ),
    Exercise(
        id = "u267_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lalu / lebih lanjut",
        sentenceWithBlank = "进而 (________)",
        targetHanzi = "进而",
        targetPinyin = "jìn'ér",
        correctAnswer = "jiner",
        keyboardKeys = listOf("j", "i", "n", "e", "r", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "进而"
    ),
    Exercise(
        id = "u267_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "先 听懂 基本 对话 进而 提升 口语 表达",
        targetPinyin = "Xiān tīngdǒng jīběn duìhuà jìn'ér tíshēng kǒuyǔ biǎodá",
        targetTranslation = "Pahami percakapan dasar dulu, lalu tingkatkan kemampuan berbicara.",
        options = listOf(
            "Pahami percakapan dasar dulu, lalu tingkatkan kemampuan berbicara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pahami percakapan dasar dulu, lalu tingkatkan kemampuan berbicara.",
        audioToSpeak = "先听懂基本对话进而提升口语表达。"
    ),
    Exercise(
        id = "u267_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本书 之所以 畅销 是 因为 内容 很 实用",
        targetPinyin = "Zhèběnshū zhīsuǒyǐ chàngxiāo shì yīnwèi nèiróng hěn shíyòng",
        targetTranslation = "Buku ini laris karena isinya sangat praktis.",
        options = listOf(
            "Buku ini laris karena isinya sangat praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku ini laris karena isinya sangat praktis.",
        audioToSpeak = "这本书之所以畅销是因为内容很实用。"
    ),
    Exercise(
        id = "u267_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "先 听懂 基本 对话 进而 提升 口语 表达",
        targetPinyin = "Xiān tīngdǒng jīběn duìhuà jìn'ér tíshēng kǒuyǔ biǎodá",
        targetTranslation = "Pahami percakapan dasar dulu, lalu tingkatkan kemampuan berbicara.",
        sentenceWithBlank = "Arti dari 「为此」 adalah ________.",
        options = listOf("meskipun", "walaupun", "kalaupun", "untuk itu"),
        correctAnswer = "untuk itu",
        audioToSpeak = "先听懂基本对话进而提升口语表达。"
    ),
    Exercise(
        id = "u267_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pahami percakapan dasar dulu, lalu tingkatkan kemampuan berbicara.",
        targetHanzi = "先 听懂 基本 对话 进而 提升 口语 表达",
        targetPinyin = "Xiān tīngdǒng jīběn duìhuà jìn'ér tíshēng kǒuyǔ biǎodá",
        wordChips = listOf("对话:duìhuà", "先:Xiān", "基本:jīběn", "听懂:tīngdǒng", "提升:tíshēng", "表达:biǎodá", "进而:jìn'ér", "口语:kǒuyǔ"),
        correctAnswer = "先,听懂,基本,对话,进而,提升,口语,表达",
        illustrationRes = 0,
        audioToSpeak = "先听懂基本对话进而提升口语表达。"
    ),
    Exercise(
        id = "u267_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Buku ini laris karena isinya sangat praktis.",
        targetHanzi = "这本书 之所以 畅销 是 因为 内容 很 实用",
        targetPinyin = "Zhèběnshū zhīsuǒyǐ chàngxiāo shì yīnwèi nèiróng hěn shíyòng",
        wordChips = listOf("这本书:Zhèběnshū", "实用:shíyòng", "畅销:chàngxiāo", "内容:nèiróng", "是:shì", "很:hěn", "因为:yīnwèi", "之所以:zhīsuǒyǐ"),
        correctAnswer = "这本书,之所以,畅销,是,因为,内容,很,实用",
        audioToSpeak = "这本书之所以畅销是因为内容很实用。"
    )
)
