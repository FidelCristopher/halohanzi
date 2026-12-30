package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 264 - Stage 6: Berlipat Ganda, Persegi & Pusing
 * Kosakata: 倍增 (bèizēng), 平方 (píngfāng), 晕 (yūn)
 */

val bab264Stage6Part1Exercises = listOf(
    Exercise(
        id = "u264_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "看到大家的支持我顿时信心倍增",
        targetPinyin = "Kàndào dàjiā de zhīchí wǒ dùnshí xìnxīn bèizēng",
        targetTranslation = "Melihat dukungan semua orang, rasa percaya diri saya langsung berlipat ganda.",
        dialogueSpeakerText = "这套两室一厅的房子大概八十平方",
        dialogueSpeakerPinyin = "Zhètào liǎngshìyìtīng de fángzi dàgài bāshí píngfāng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("倍增:bèizēng", "大家:dàjiā", "信心:xìnxīn", "我:wǒ", "看到:Kàndào", "顿时:dùnshí", "的:de", "支持:zhīchí"),
        correctAnswer = "看到,大家,的,支持,我,顿时,信心,倍增",
        audioToSpeak = "看到大家的支持我顿时信心倍增。"
    ),
    Exercise(
        id = "u264_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这套两室一厅的房子大概八十平方",
        targetPinyin = "Zhètào liǎngshìyìtīng de fángzi dàgài bāshí píngfāng",
        targetTranslation = "Apartemen dua kamar ini luasnya sekitar delapan puluh meter persegi.",
        dialogueSpeakerText = "看到大家的支持我顿时信心倍增",
        dialogueSpeakerPinyin = "Kàndào dàjiā de zhīchí wǒ dùnshí xìnxīn bèizēng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这套:Zhètào", "大概:dàgài", "八十:bāshí", "两室一厅:liǎngshìyìtīng", "的:de", "平方:píngfāng", "房子:fángzi"),
        correctAnswer = "这套,两室一厅,的,房子,大概,八十,平方",
        audioToSpeak = "这套两室一厅的房子大概八十平方。"
    ),
    Exercise(
        id = "u264_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "看到大家的支持我顿时信心倍增",
        targetPinyin = "Kàndào dàjiā de zhīchí wǒ dùnshí xìnxīn bèizēng",
        targetTranslation = "Melihat dukungan semua orang, rasa percaya diri saya langsung berlipat ganda.",
        sentenceWithBlank = "____ 大家 的 支持 我 顿时 信心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("看到:Kàndào", "倍增:bèizēng", "大家:dàjiā", "信心:xìnxīn"),
        correctAnswer = "看到,倍增",
        audioToSpeak = "看到大家的支持我顿时信心倍增。"
    ),
    Exercise(
        id = "u264_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这套两室一厅的房子大概八十平方",
        targetPinyin = "Zhètào liǎngshìyìtīng de fángzi dàgài bāshí píngfāng",
        targetTranslation = "Apartemen dua kamar ini luasnya sekitar delapan puluh meter persegi.",
        sentenceWithBlank = "____ 两室一厅 的 房子 大概 八十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这套:Zhètào", "平方:píngfāng", "大概:dàgài", "八十:bāshí"),
        correctAnswer = "这套,平方",
        audioToSpeak = "这套两室一厅的房子大概八十平方。"
    ),
    Exercise(
        id = "u264_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倍增",
        targetPinyin = "bèizēng",
        targetTranslation = "meningkat berlipat ganda",
        correctAnswer = "meningkat berlipat ganda",
        audioToSpeak = "倍增",
        pictureOptions = listOf(
            PictureOption("u264_s6_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u264_s6_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u264_s6_p1_p1_1", "meningkat berlipat ganda", "", R.drawable.art_pos_up, true),
            PictureOption("u264_s6_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u264_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平方",
        targetPinyin = "píngfāng",
        targetTranslation = "persegi / kuadrat",
        correctAnswer = "persegi / kuadrat",
        audioToSpeak = "平方",
        pictureOptions = listOf(
            PictureOption("u264_s6_p1_p2_1", "persegi / kuadrat", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u264_s6_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u264_s6_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u264_s6_p1_p2_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u264_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s6_p1_q3_pc1_opt3", "jiwa / batin", "", R.drawable.art_two_friends, true),
            PictureOption("u264_s6_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u264_s6_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u264_s6_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u264_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s6_p1_q3_pc2_opt3", "keyakinan teguh", "", R.drawable.art_action_think, true),
            PictureOption("u264_s6_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u264_s6_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u264_s6_p1_q3_pc2_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u264_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s6_p1_q3_1", "倍增", "bèizēng", "meningkat berlipat ganda"),
            MatchPairItem("u264_s6_p1_q3_2", "平方", "píngfāng", "persegi / kuadrat"),
            MatchPairItem("u264_s6_p1_q3_3", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s6_p1_q3_4", "信念", "xìnniàn", "keyakinan teguh")
        )
    ),
    Exercise(
        id = "u264_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meningkat berlipat ganda",
        sentenceWithBlank = "倍增 (________)",
        targetHanzi = "倍增",
        targetPinyin = "bèizēng",
        correctAnswer = "beizeng",
        keyboardKeys = listOf("b", "e", "i", "z", "n", "g", "a", "o", "u", "d", "h", "j"),
        audioToSpeak = "倍增"
    ),
    Exercise(
        id = "u264_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "persegi / kuadrat",
        sentenceWithBlank = "平方 (________)",
        targetHanzi = "平方",
        targetPinyin = "píngfāng",
        correctAnswer = "pingfang",
        keyboardKeys = listOf("p", "i", "n", "g", "f", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "平方"
    ),
    Exercise(
        id = "u264_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看到 大家 的 支持 我 顿时 信心 倍增",
        targetPinyin = "Kàndào dàjiā de zhīchí wǒ dùnshí xìnxīn bèizēng",
        targetTranslation = "Melihat dukungan semua orang, rasa percaya diri saya langsung berlipat ganda.",
        options = listOf(
            "Melihat dukungan semua orang, rasa percaya diri saya langsung berlipat ganda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Melihat dukungan semua orang, rasa percaya diri saya langsung berlipat ganda.",
        audioToSpeak = "看到大家的支持我顿时信心倍增。"
    ),
    Exercise(
        id = "u264_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这套 两室一厅 的 房子 大概 八十 平方",
        targetPinyin = "Zhètào liǎngshìyìtīng de fángzi dàgài bāshí píngfāng",
        targetTranslation = "Apartemen dua kamar ini luasnya sekitar delapan puluh meter persegi.",
        options = listOf(
            "Apartemen dua kamar ini luasnya sekitar delapan puluh meter persegi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apartemen dua kamar ini luasnya sekitar delapan puluh meter persegi.",
        audioToSpeak = "这套两室一厅的房子大概八十平方。"
    ),
    Exercise(
        id = "u264_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "看到 大家 的 支持 我 顿时 信心 倍增",
        targetPinyin = "Kàndào dàjiā de zhīchí wǒ dùnshí xìnxīn bèizēng",
        targetTranslation = "Melihat dukungan semua orang, rasa percaya diri saya langsung berlipat ganda.",
        sentenceWithBlank = "Arti dari 「倍增」 adalah ________.",
        options = listOf("jiwa", "meningkat berlipat ganda", "keyakinan teguh", "ajaib"),
        correctAnswer = "meningkat berlipat ganda",
        audioToSpeak = "看到大家的支持我顿时信心倍增。"
    ),
    Exercise(
        id = "u264_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melihat dukungan semua orang, rasa percaya diri saya langsung berlipat ganda.",
        targetHanzi = "看到 大家 的 支持 我 顿时 信心 倍增",
        targetPinyin = "Kàndào dàjiā de zhīchí wǒ dùnshí xìnxīn bèizēng",
        wordChips = listOf("倍增:bèizēng", "大家:dàjiā", "信心:xìnxīn", "我:wǒ", "看到:Kàndào", "顿时:dùnshí", "的:de", "支持:zhīchí"),
        correctAnswer = "看到,大家,的,支持,我,顿时,信心,倍增",
        illustrationRes = 0,
        audioToSpeak = "看到大家的支持我顿时信心倍增。"
    ),
    Exercise(
        id = "u264_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Apartemen dua kamar ini luasnya sekitar delapan puluh meter persegi.",
        targetHanzi = "这套 两室一厅 的 房子 大概 八十 平方",
        targetPinyin = "Zhètào liǎngshìyìtīng de fángzi dàgài bāshí píngfāng",
        wordChips = listOf("这套:Zhètào", "大概:dàgài", "八十:bāshí", "两室一厅:liǎngshìyìtīng", "的:de", "平方:píngfāng", "房子:fángzi"),
        correctAnswer = "这套,两室一厅,的,房子,大概,八十,平方",
        audioToSpeak = "这套两室一厅的房子大概八十平方。"
    )
)

val bab264Stage6Part2Exercises = listOf(
    Exercise(
        id = "u264_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平方",
        targetPinyin = "píngfāng",
        targetTranslation = "persegi / kuadrat",
        correctAnswer = "persegi / kuadrat",
        audioToSpeak = "平方",
        pictureOptions = listOf(
            PictureOption("u264_s6_p2_p1_1", "persegi / kuadrat", "", R.drawable.art_work_clipboard, true),
            PictureOption("u264_s6_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u264_s6_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u264_s6_p2_p1_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u264_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晕",
        targetPinyin = "yūn",
        targetTranslation = "pusing / pening",
        correctAnswer = "pusing / pening",
        audioToSpeak = "晕",
        pictureOptions = listOf(
            PictureOption("u264_s6_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u264_s6_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u264_s6_p2_p2_1", "pusing / pening", "", R.drawable.art_med_headache, true),
            PictureOption("u264_s6_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u264_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s6_p2_q3_pc1_opt2", "jiwa / batin", "", R.drawable.art_two_friends, true),
            PictureOption("u264_s6_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u264_s6_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u264_s6_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u264_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s6_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u264_s6_p2_q3_pc2_opt4", "keyakinan teguh", "", R.drawable.art_action_think, true),
            PictureOption("u264_s6_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u264_s6_p2_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u264_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s6_p2_q3_1", "平方", "píngfāng", "persegi / kuadrat"),
            MatchPairItem("u264_s6_p2_q3_2", "晕", "yūn", "pusing / pening"),
            MatchPairItem("u264_s6_p2_q3_3", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s6_p2_q3_4", "信念", "xìnniàn", "keyakinan teguh")
        )
    ),
    Exercise(
        id = "u264_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "persegi / kuadrat",
        sentenceWithBlank = "平方 (________)",
        targetHanzi = "平方",
        targetPinyin = "píngfāng",
        correctAnswer = "pingfang",
        keyboardKeys = listOf("p", "i", "n", "g", "f", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "平方"
    ),
    Exercise(
        id = "u264_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pusing / pening",
        sentenceWithBlank = "晕 (________)",
        targetHanzi = "晕",
        targetPinyin = "yūn",
        correctAnswer = "yun",
        keyboardKeys = listOf("y", "u", "n", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "晕"
    ),
    Exercise(
        id = "u264_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚没 睡好 今天 早上 起来 头 有点 晕",
        targetPinyin = "Zuówǎnméi shuìhǎo jīntiān zǎoshang qǐlái tóu yǒudiǎn yūn",
        targetTranslation = "Semalam kurang tidur, pagi ini bangun kepala terasa agak pusing.",
        options = listOf(
            "Semalam kurang tidur, pagi ini bangun kepala terasa agak pusing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semalam kurang tidur, pagi ini bangun kepala terasa agak pusing.",
        audioToSpeak = "昨晚没睡好今天早上起来头有点晕。"
    ),
    Exercise(
        id = "u264_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "喝杯 温水 坐下来 休息 一会儿 就不 晕 了",
        targetPinyin = "Hēbēi wēnshuǐ zuòxiàlái xiūxi yíhuìr jiùbù yūn le",
        targetTranslation = "Minum segelas air hangat dan duduk istirahat sebentar nanti tidak pusing lagi.",
        options = listOf(
            "Minum segelas air hangat dan duduk istirahat sebentar nanti tidak pusing lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Minum segelas air hangat dan duduk istirahat sebentar nanti tidak pusing lagi.",
        audioToSpeak = "喝杯温水坐下来休息一会儿就不晕了。"
    ),
    Exercise(
        id = "u264_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "昨晚没 睡好 今天 早上 起来 头 有点 晕",
        targetPinyin = "Zuówǎnméi shuìhǎo jīntiān zǎoshang qǐlái tóu yǒudiǎn yūn",
        targetTranslation = "Semalam kurang tidur, pagi ini bangun kepala terasa agak pusing.",
        sentenceWithBlank = "Arti dari 「平方」 adalah ________.",
        options = listOf("jiwa", "keyakinan teguh", "persegi", "ajaib"),
        correctAnswer = "persegi",
        audioToSpeak = "昨晚没睡好今天早上起来头有点晕。"
    ),
    Exercise(
        id = "u264_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semalam kurang tidur, pagi ini bangun kepala terasa agak pusing.",
        targetHanzi = "昨晚没 睡好 今天 早上 起来 头 有点 晕",
        targetPinyin = "Zuówǎnméi shuìhǎo jīntiān zǎoshang qǐlái tóu yǒudiǎn yūn",
        wordChips = listOf("早上:zǎoshang", "昨晚没:Zuówǎnméi", "头:tóu", "晕:yūn", "起来:qǐlái", "今天:jīntiān", "睡好:shuìhǎo", "有点:yǒudiǎn"),
        correctAnswer = "昨晚没,睡好,今天,早上,起来,头,有点,晕",
        illustrationRes = 0,
        audioToSpeak = "昨晚没睡好今天早上起来头有点晕。"
    ),
    Exercise(
        id = "u264_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Minum segelas air hangat dan duduk istirahat sebentar nanti tidak pusing lagi.",
        targetHanzi = "喝杯 温水 坐下来 休息 一会儿 就不 晕 了",
        targetPinyin = "Hēbēi wēnshuǐ zuòxiàlái xiūxi yíhuìr jiùbù yūn le",
        wordChips = listOf("温水:wēnshuǐ", "就不:jiùbù", "坐下来:zuòxiàlái", "休息:xiūxi", "晕:yūn", "了:le", "一会儿:yíhuìr", "喝杯:Hēbēi"),
        correctAnswer = "喝杯,温水,坐下来,休息,一会儿,就不,晕,了",
        audioToSpeak = "喝杯温水坐下来休息一会儿就不晕了。"
    )
)
