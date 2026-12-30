package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 247 - Stage 7: Parit & Kematian
 * Kosakata: 沟 (gōu), 死亡 (sǐwáng)
 */

val bab247Stage7Part1Exercises = listOf(
    Exercise(
        id = "u247_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "路边有一条排水沟走路小心别踩空",
        targetPinyin = "Lùbiānyǒu yìtiáo páishuǐ gōu zǒulù xiǎoxīn bié cǎikōng",
        targetTranslation = "Di pinggir jalan ada selokan air, hati-hati berjalan jangan terperosok.",
        dialogueSpeakerText = "及时抢救有效降低了事故的死亡率",
        dialogueSpeakerPinyin = "Jíshí qiǎngjiù yǒuxiào jiàngdīle shìgù de sǐwáng lǜ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("路边有:Lùbiānyǒu", "小心:xiǎoxīn", "沟:gōu", "别:bié", "踩空:cǎikōng", "排水:páishuǐ", "走路:zǒulù", "一条:yìtiáo"),
        correctAnswer = "路边有,一条,排水,沟,走路,小心,别,踩空",
        audioToSpeak = "路边有一条排水沟走路小心别踩空。"
    ),
    Exercise(
        id = "u247_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "及时抢救有效降低了事故的死亡率",
        targetPinyin = "Jíshí qiǎngjiù yǒuxiào jiàngdīle shìgù de sǐwáng lǜ",
        targetTranslation = "Pertolongan cepat efektif menurunkan tingkat kematian akibat kecelakaan.",
        dialogueSpeakerText = "路边有一条排水沟走路小心别踩空",
        dialogueSpeakerPinyin = "Lùbiānyǒu yìtiáo páishuǐ gōu zǒulù xiǎoxīn bié cǎikōng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("死亡:sǐwáng", "有效:yǒuxiào", "事故:shìgù", "的:de", "率:lǜ", "抢救:qiǎngjiù", "及时:Jíshí", "降低了:jiàngdīle"),
        correctAnswer = "及时,抢救,有效,降低了,事故,的,死亡,率",
        audioToSpeak = "及时抢救有效降低了事故的死亡率。"
    ),
    Exercise(
        id = "u247_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "路边有一条排水沟走路小心别踩空",
        targetPinyin = "Lùbiānyǒu yìtiáo páishuǐ gōu zǒulù xiǎoxīn bié cǎikōng",
        targetTranslation = "Di pinggir jalan ada selokan air, hati-hati berjalan jangan terperosok.",
        sentenceWithBlank = "____ 一条 排水 沟 走路 小心 别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("路边有:Lùbiānyǒu", "踩空:cǎikōng", "小心:xiǎoxīn", "沟:gōu"),
        correctAnswer = "路边有,踩空",
        audioToSpeak = "路边有一条排水沟走路小心别踩空。"
    ),
    Exercise(
        id = "u247_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "及时抢救有效降低了事故的死亡率",
        targetPinyin = "Jíshí qiǎngjiù yǒuxiào jiàngdīle shìgù de sǐwáng lǜ",
        targetTranslation = "Pertolongan cepat efektif menurunkan tingkat kematian akibat kecelakaan.",
        sentenceWithBlank = "____ 抢救 有效 降低了 事故 的 死亡 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("及时:Jíshí", "率:lǜ", "死亡:sǐwáng", "有效:yǒuxiào"),
        correctAnswer = "及时,率",
        audioToSpeak = "及时抢救有效降低了事故的死亡率。"
    ),
    Exercise(
        id = "u247_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沟",
        targetPinyin = "gōu",
        targetTranslation = "parit / selokan",
        correctAnswer = "parit / selokan",
        audioToSpeak = "沟",
        pictureOptions = listOf(
            PictureOption("u247_s7_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u247_s7_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u247_s7_p1_p1_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u247_s7_p1_p1_1", "parit / selokan", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u247_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "死亡",
        targetPinyin = "sǐwáng",
        targetTranslation = "kematian",
        correctAnswer = "kematian",
        audioToSpeak = "死亡",
        pictureOptions = listOf(
            PictureOption("u247_s7_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u247_s7_p1_p2_1", "kematian", "", R.drawable.art_tour_travel, true),
            PictureOption("u247_s7_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u247_s7_p1_p2_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u247_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "案例",
        targetPinyin = "ànlì",
        targetTranslation = "kasus / studi kasus",
        correctAnswer = "kasus / studi kasus",
        audioToSpeak = "案例",
        pictureOptions = listOf(
            PictureOption("u247_s7_p1_q3_pc1_opt1", "kasus / studi kasus", "", R.drawable.art_edu_study, true),
            PictureOption("u247_s7_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u247_s7_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u247_s7_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u247_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        targetTranslation = "arsip / berkas",
        correctAnswer = "arsip / berkas",
        audioToSpeak = "档案",
        pictureOptions = listOf(
            PictureOption("u247_s7_p1_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u247_s7_p1_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u247_s7_p1_q3_pc2_opt4", "arsip / berkas", "", R.drawable.art_edu_notebook, true),
            PictureOption("u247_s7_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u247_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s7_p1_q3_1", "沟", "gōu", "parit / selokan"),
            MatchPairItem("u247_s7_p1_q3_2", "死亡", "sǐwáng", "kematian"),
            MatchPairItem("u247_s7_p1_q3_3", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s7_p1_q3_4", "档案", "dàng'àn", "arsip / berkas")
        )
    ),
    Exercise(
        id = "u247_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "parit / selokan",
        sentenceWithBlank = "沟 (________)",
        targetHanzi = "沟",
        targetPinyin = "gōu",
        correctAnswer = "gou",
        keyboardKeys = listOf("g", "o", "u", "a", "e", "i", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "沟"
    ),
    Exercise(
        id = "u247_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kematian",
        sentenceWithBlank = "死亡 (________)",
        targetHanzi = "死亡",
        targetPinyin = "sǐwáng",
        correctAnswer = "siwang",
        keyboardKeys = listOf("s", "i", "w", "a", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "死亡"
    ),
    Exercise(
        id = "u247_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "路边有 一条 排水 沟 走路 小心 别 踩空",
        targetPinyin = "Lùbiānyǒu yìtiáo páishuǐ gōu zǒulù xiǎoxīn bié cǎikōng",
        targetTranslation = "Di pinggir jalan ada selokan air, hati-hati berjalan jangan terperosok.",
        options = listOf(
            "Di pinggir jalan ada selokan air, hati-hati berjalan jangan terperosok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di pinggir jalan ada selokan air, hati-hati berjalan jangan terperosok.",
        audioToSpeak = "路边有一条排水沟走路小心别踩空。"
    ),
    Exercise(
        id = "u247_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "及时 抢救 有效 降低了 事故 的 死亡 率",
        targetPinyin = "Jíshí qiǎngjiù yǒuxiào jiàngdīle shìgù de sǐwáng lǜ",
        targetTranslation = "Pertolongan cepat efektif menurunkan tingkat kematian akibat kecelakaan.",
        options = listOf(
            "Pertolongan cepat efektif menurunkan tingkat kematian akibat kecelakaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pertolongan cepat efektif menurunkan tingkat kematian akibat kecelakaan.",
        audioToSpeak = "及时抢救有效降低了事故的死亡率。"
    ),
    Exercise(
        id = "u247_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "路边有 一条 排水 沟 走路 小心 别 踩空",
        targetPinyin = "Lùbiānyǒu yìtiáo páishuǐ gōu zǒulù xiǎoxīn bié cǎikōng",
        targetTranslation = "Di pinggir jalan ada selokan air, hati-hati berjalan jangan terperosok.",
        sentenceWithBlank = "Arti dari 「沟」 adalah ________.",
        options = listOf("arsip", "parit", "mengecek", "kasus"),
        correctAnswer = "parit",
        audioToSpeak = "路边有一条排水沟走路小心别踩空。"
    ),
    Exercise(
        id = "u247_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di pinggir jalan ada selokan air, hati-hati berjalan jangan terperosok.",
        targetHanzi = "路边有 一条 排水 沟 走路 小心 别 踩空",
        targetPinyin = "Lùbiānyǒu yìtiáo páishuǐ gōu zǒulù xiǎoxīn bié cǎikōng",
        wordChips = listOf("路边有:Lùbiānyǒu", "小心:xiǎoxīn", "沟:gōu", "别:bié", "踩空:cǎikōng", "排水:páishuǐ", "走路:zǒulù", "一条:yìtiáo"),
        correctAnswer = "路边有,一条,排水,沟,走路,小心,别,踩空",
        illustrationRes = 0,
        audioToSpeak = "路边有一条排水沟走路小心别踩空。"
    ),
    Exercise(
        id = "u247_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pertolongan cepat efektif menurunkan tingkat kematian akibat kecelakaan.",
        targetHanzi = "及时 抢救 有效 降低了 事故 的 死亡 率",
        targetPinyin = "Jíshí qiǎngjiù yǒuxiào jiàngdīle shìgù de sǐwáng lǜ",
        wordChips = listOf("死亡:sǐwáng", "有效:yǒuxiào", "事故:shìgù", "的:de", "率:lǜ", "抢救:qiǎngjiù", "及时:Jíshí", "降低了:jiàngdīle"),
        correctAnswer = "及时,抢救,有效,降低了,事故,的,死亡,率",
        audioToSpeak = "及时抢救有效降低了事故的死亡率。"
    )
)

val bab247Stage7Part2Exercises = listOf(
    Exercise(
        id = "u247_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沟",
        targetPinyin = "gōu",
        targetTranslation = "parit / selokan",
        correctAnswer = "parit / selokan",
        audioToSpeak = "沟",
        pictureOptions = listOf(
            PictureOption("u247_s7_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u247_s7_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u247_s7_p2_p1_1", "parit / selokan", "", R.drawable.art_two_friends, true),
            PictureOption("u247_s7_p2_p1_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u247_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "死亡",
        targetPinyin = "sǐwáng",
        targetTranslation = "kematian",
        correctAnswer = "kematian",
        audioToSpeak = "死亡",
        pictureOptions = listOf(
            PictureOption("u247_s7_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u247_s7_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u247_s7_p2_p2_1", "kematian", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u247_s7_p2_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u247_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "案例",
        targetPinyin = "ànlì",
        targetTranslation = "kasus / studi kasus",
        correctAnswer = "kasus / studi kasus",
        audioToSpeak = "案例",
        pictureOptions = listOf(
            PictureOption("u247_s7_p2_q3_pc1_opt3", "kasus / studi kasus", "", R.drawable.art_edu_study, true),
            PictureOption("u247_s7_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u247_s7_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u247_s7_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u247_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        targetTranslation = "arsip / berkas",
        correctAnswer = "arsip / berkas",
        audioToSpeak = "档案",
        pictureOptions = listOf(
            PictureOption("u247_s7_p2_q3_pc2_opt3", "arsip / berkas", "", R.drawable.art_edu_notebook, true),
            PictureOption("u247_s7_p2_q3_pc2_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u247_s7_p2_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u247_s7_p2_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u247_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s7_p2_q3_1", "沟", "gōu", "parit / selokan"),
            MatchPairItem("u247_s7_p2_q3_2", "死亡", "sǐwáng", "kematian"),
            MatchPairItem("u247_s7_p2_q3_3", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s7_p2_q3_4", "档案", "dàng'àn", "arsip / berkas")
        )
    ),
    Exercise(
        id = "u247_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "parit / selokan",
        sentenceWithBlank = "沟 (________)",
        targetHanzi = "沟",
        targetPinyin = "gōu",
        correctAnswer = "gou",
        keyboardKeys = listOf("g", "o", "u", "a", "e", "i", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "沟"
    ),
    Exercise(
        id = "u247_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kematian",
        sentenceWithBlank = "死亡 (________)",
        targetHanzi = "死亡",
        targetPinyin = "sǐwáng",
        correctAnswer = "siwang",
        keyboardKeys = listOf("s", "i", "w", "a", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "死亡"
    ),
    Exercise(
        id = "u247_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨季 来临前 村里 清理 了 所有 排水 沟",
        targetPinyin = "Yǔjì láilínqián cūnlǐ qīnglǐ le suǒyǒu páishuǐ gōu",
        targetTranslation = "Sebelum musim hujan tiba, warga desa membersihkan semua parit saluran air.",
        options = listOf(
            "Sebelum musim hujan tiba, warga desa membersihkan semua parit saluran air.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum musim hujan tiba, warga desa membersihkan semua parit saluran air.",
        audioToSpeak = "雨季来临前村里清理了所有排水沟。"
    ),
    Exercise(
        id = "u247_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "珍爱 生命 遵守 交通 规则 远离 危险",
        targetPinyin = "Zhēn'ài shēngmìng zūnshǒu jiāotōng guīzé yuǎnlí wēixiǎn",
        targetTranslation = "Hargai nyawa, patuhi aturan lalu lintas, dan jauhi bahaya.",
        options = listOf(
            "Hargai nyawa, patuhi aturan lalu lintas, dan jauhi bahaya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hargai nyawa, patuhi aturan lalu lintas, dan jauhi bahaya.",
        audioToSpeak = "珍爱生命遵守交通规则远离危险。"
    ),
    Exercise(
        id = "u247_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "雨季 来临前 村里 清理 了 所有 排水 沟",
        targetPinyin = "Yǔjì láilínqián cūnlǐ qīnglǐ le suǒyǒu páishuǐ gōu",
        targetTranslation = "Sebelum musim hujan tiba, warga desa membersihkan semua parit saluran air.",
        sentenceWithBlank = "Sebelum musim hujan tiba, warga desa membersihkan semua ________ saluran air.",
        options = listOf("arsip", "parit", "mengecek", "kasus"),
        correctAnswer = "parit",
        audioToSpeak = "雨季来临前村里清理了所有排水沟。"
    ),
    Exercise(
        id = "u247_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum musim hujan tiba, warga desa membersihkan semua parit saluran air.",
        targetHanzi = "雨季 来临前 村里 清理 了 所有 排水 沟",
        targetPinyin = "Yǔjì láilínqián cūnlǐ qīnglǐ le suǒyǒu páishuǐ gōu",
        wordChips = listOf("来临前:láilínqián", "排水:páishuǐ", "雨季:Yǔjì", "沟:gōu", "所有:suǒyǒu", "清理:qīnglǐ", "村里:cūnlǐ", "了:le"),
        correctAnswer = "雨季,来临前,村里,清理,了,所有,排水,沟",
        illustrationRes = 0,
        audioToSpeak = "雨季来临前村里清理了所有排水沟。"
    ),
    Exercise(
        id = "u247_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hargai nyawa, patuhi aturan lalu lintas, dan jauhi bahaya.",
        targetHanzi = "珍爱 生命 遵守 交通 规则 远离 危险",
        targetPinyin = "Zhēn'ài shēngmìng zūnshǒu jiāotōng guīzé yuǎnlí wēixiǎn",
        wordChips = listOf("遵守:zūnshǒu", "珍爱:Zhēn'ài", "交通:jiāotōng", "规则:guīzé", "生命:shēngmìng", "危险:wēixiǎn", "远离:yuǎnlí"),
        correctAnswer = "珍爱,生命,遵守,交通,规则,远离,危险",
        audioToSpeak = "珍爱生命遵守交通规则远离危险。"
    )
)
