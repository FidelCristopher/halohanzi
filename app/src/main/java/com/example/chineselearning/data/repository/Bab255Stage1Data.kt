package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 255 - Stage 1: Media Baru, Multimedia & Penyiar Live
 * Kosakata: 新媒体 (xīnméitǐ), 多媒体 (duōméitǐ), 主播 (zhǔbō)
 */

val bab255Stage1Part1Exercises = listOf(
    Exercise(
        id = "u255_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大学毕业后她从事新媒体内容运营",
        targetPinyin = "Dàxué bìyè hòu tā cóngshì xīnméitǐ nèiróng yùnyíng",
        targetTranslation = "Setelah lulus kuliah, dia bekerja di bidang konten media baru.",
        dialogueSpeakerText = "现在教室里都装有先进的多媒体设备",
        dialogueSpeakerPinyin = "Xiànzài jiàoshì lǐ dōu zhuāngyǒu xiānjìnde duōméitǐ shèbèi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大学:Dàxué", "运营:yùnyíng", "内容:nèiróng", "她:tā", "从事:cóngshì", "新媒体:xīnméitǐ", "后:hòu", "毕业:bìyè"),
        correctAnswer = "大学,毕业,后,她,从事,新媒体,内容,运营",
        audioToSpeak = "大学毕业后她从事新媒体内容运营。"
    ),
    Exercise(
        id = "u255_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在教室里都装有先进的多媒体设备",
        targetPinyin = "Xiànzài jiàoshì lǐ dōu zhuāngyǒu xiānjìnde duōméitǐ shèbèi",
        targetTranslation = "Sekarang ruang kelas sudah dilengkapi perangkat multimedia canggih.",
        dialogueSpeakerText = "大学毕业后她从事新媒体内容运营",
        dialogueSpeakerPinyin = "Dàxué bìyè hòu tā cóngshì xīnméitǐ nèiróng yùnyíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "先进的:xiānjìnde", "装有:zhuāngyǒu", "现在:Xiànzài", "都:dōu", "教室:jiàoshì", "多媒体:duōméitǐ", "设备:shèbèi"),
        correctAnswer = "现在,教室,里,都,装有,先进的,多媒体,设备",
        audioToSpeak = "现在教室里都装有先进的多媒体设备。"
    ),
    Exercise(
        id = "u255_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大学毕业后她从事新媒体内容运营",
        targetPinyin = "Dàxué bìyè hòu tā cóngshì xīnméitǐ nèiróng yùnyíng",
        targetTranslation = "Setelah lulus kuliah, dia bekerja di bidang konten media baru.",
        sentenceWithBlank = "____ 毕业 后 她 从事 新媒体 内容 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大学:Dàxué", "运营:yùnyíng", "内容:nèiróng", "她:tā"),
        correctAnswer = "大学,运营",
        audioToSpeak = "大学毕业后她从事新媒体内容运营。"
    ),
    Exercise(
        id = "u255_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在教室里都装有先进的多媒体设备",
        targetPinyin = "Xiànzài jiàoshì lǐ dōu zhuāngyǒu xiānjìnde duōméitǐ shèbèi",
        targetTranslation = "Sekarang ruang kelas sudah dilengkapi perangkat multimedia canggih.",
        sentenceWithBlank = "____ 教室 里 都 装有 先进的 多媒体 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "设备:shèbèi", "里:lǐ", "先进的:xiānjìnde"),
        correctAnswer = "现在,设备",
        audioToSpeak = "现在教室里都装有先进的多媒体设备。"
    ),
    Exercise(
        id = "u255_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s1_p1_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u255_s1_p1_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u255_s1_p1_p1_1", "media baru / digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s1_p1_p1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u255_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s1_p1_p2_1", "multimedia", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s1_p1_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u255_s1_p1_p2_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u255_s1_p1_p2_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u255_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主播",
        targetPinyin = "zhǔbō",
        targetTranslation = "penyiar / host live",
        correctAnswer = "penyiar / host live",
        audioToSpeak = "主播",
        pictureOptions = listOf(
            PictureOption("u255_s1_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u255_s1_p1_q3_pc1_opt4", "penyiar / host live", "", R.drawable.art_two_friends, true),
            PictureOption("u255_s1_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u255_s1_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u255_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报刊",
        targetPinyin = "bàokān",
        targetTranslation = "koran dan majalah",
        correctAnswer = "koran dan majalah",
        audioToSpeak = "报刊",
        pictureOptions = listOf(
            PictureOption("u255_s1_p1_q3_pc2_opt1", "koran dan majalah", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u255_s1_p1_q3_pc2_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u255_s1_p1_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u255_s1_p1_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u255_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s1_p1_q3_1", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s1_p1_q3_2", "多媒体", "duōméitǐ", "multimedia"),
            MatchPairItem("u255_s1_p1_q3_3", "主播", "zhǔbō", "penyiar / host live"),
            MatchPairItem("u255_s1_p1_q3_4", "报刊", "bàokān", "koran dan majalah")
        )
    ),
    Exercise(
        id = "u255_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "media baru / digital",
        sentenceWithBlank = "新媒体 (________)",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        correctAnswer = "xinmeiti",
        keyboardKeys = listOf("x", "i", "n", "m", "e", "t", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "新媒体"
    ),
    Exercise(
        id = "u255_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "multimedia",
        sentenceWithBlank = "多媒体 (________)",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        correctAnswer = "duomeiti",
        keyboardKeys = listOf("d", "u", "o", "m", "e", "i", "t", "a", "b", "g", "h", "j"),
        audioToSpeak = "多媒体"
    ),
    Exercise(
        id = "u255_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 毕业 后 她 从事 新媒体 内容 运营",
        targetPinyin = "Dàxué bìyè hòu tā cóngshì xīnméitǐ nèiróng yùnyíng",
        targetTranslation = "Setelah lulus kuliah, dia bekerja di bidang konten media baru.",
        options = listOf(
            "Setelah lulus kuliah, dia bekerja di bidang konten media baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah lulus kuliah, dia bekerja di bidang konten media baru.",
        audioToSpeak = "大学毕业后她从事新媒体内容运营。"
    ),
    Exercise(
        id = "u255_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 教室 里 都 装有 先进的 多媒体 设备",
        targetPinyin = "Xiànzài jiàoshì lǐ dōu zhuāngyǒu xiānjìnde duōméitǐ shèbèi",
        targetTranslation = "Sekarang ruang kelas sudah dilengkapi perangkat multimedia canggih.",
        options = listOf(
            "Sekarang ruang kelas sudah dilengkapi perangkat multimedia canggih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang ruang kelas sudah dilengkapi perangkat multimedia canggih.",
        audioToSpeak = "现在教室里都装有先进的多媒体设备。"
    ),
    Exercise(
        id = "u255_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大学 毕业 后 她 从事 新媒体 内容 运营",
        targetPinyin = "Dàxué bìyè hòu tā cóngshì xīnméitǐ nèiróng yùnyíng",
        targetTranslation = "Setelah lulus kuliah, dia bekerja di bidang konten media baru.",
        sentenceWithBlank = "Setelah lulus kuliah, dia bekerja di bidang konten ________.",
        options = listOf("media baru", "penyiar", "multimedia", "koran dan majalah"),
        correctAnswer = "media baru",
        audioToSpeak = "大学毕业后她从事新媒体内容运营。"
    ),
    Exercise(
        id = "u255_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah lulus kuliah, dia bekerja di bidang konten media baru.",
        targetHanzi = "大学 毕业 后 她 从事 新媒体 内容 运营",
        targetPinyin = "Dàxué bìyè hòu tā cóngshì xīnméitǐ nèiróng yùnyíng",
        wordChips = listOf("大学:Dàxué", "运营:yùnyíng", "内容:nèiróng", "她:tā", "从事:cóngshì", "新媒体:xīnméitǐ", "后:hòu", "毕业:bìyè"),
        correctAnswer = "大学,毕业,后,她,从事,新媒体,内容,运营",
        illustrationRes = 0,
        audioToSpeak = "大学毕业后她从事新媒体内容运营。"
    ),
    Exercise(
        id = "u255_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sekarang ruang kelas sudah dilengkapi perangkat multimedia canggih.",
        targetHanzi = "现在 教室 里 都 装有 先进的 多媒体 设备",
        targetPinyin = "Xiànzài jiàoshì lǐ dōu zhuāngyǒu xiānjìnde duōméitǐ shèbèi",
        wordChips = listOf("里:lǐ", "先进的:xiānjìnde", "装有:zhuāngyǒu", "现在:Xiànzài", "都:dōu", "教室:jiàoshì", "多媒体:duōméitǐ", "设备:shèbèi"),
        correctAnswer = "现在,教室,里,都,装有,先进的,多媒体,设备",
        audioToSpeak = "现在教室里都装有先进的多媒体设备。"
    )
)

val bab255Stage1Part2Exercises = listOf(
    Exercise(
        id = "u255_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s1_p2_p1_1", "multimedia", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s1_p2_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u255_s1_p2_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u255_s1_p2_p1_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u255_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主播",
        targetPinyin = "zhǔbō",
        targetTranslation = "penyiar / host live",
        correctAnswer = "penyiar / host live",
        audioToSpeak = "主播",
        pictureOptions = listOf(
            PictureOption("u255_s1_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u255_s1_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u255_s1_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u255_s1_p2_p2_1", "penyiar / host live", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u255_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s1_p2_q3_pc1_opt4", "media baru / digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s1_p2_q3_pc1_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u255_s1_p2_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u255_s1_p2_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u255_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报刊",
        targetPinyin = "bàokān",
        targetTranslation = "koran dan majalah",
        correctAnswer = "koran dan majalah",
        audioToSpeak = "报刊",
        pictureOptions = listOf(
            PictureOption("u255_s1_p2_q3_pc2_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u255_s1_p2_q3_pc2_opt3", "koran dan majalah", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u255_s1_p2_q3_pc2_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u255_s1_p2_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u255_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s1_p2_q3_1", "多媒体", "duōméitǐ", "multimedia"),
            MatchPairItem("u255_s1_p2_q3_2", "主播", "zhǔbō", "penyiar / host live"),
            MatchPairItem("u255_s1_p2_q3_3", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s1_p2_q3_4", "报刊", "bàokān", "koran dan majalah")
        )
    ),
    Exercise(
        id = "u255_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "multimedia",
        sentenceWithBlank = "多媒体 (________)",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        correctAnswer = "duomeiti",
        keyboardKeys = listOf("d", "u", "o", "m", "e", "i", "t", "a", "b", "g", "h", "j"),
        audioToSpeak = "多媒体"
    ),
    Exercise(
        id = "u255_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penyiar / host live",
        sentenceWithBlank = "主播 (________)",
        targetHanzi = "主播",
        targetPinyin = "zhǔbō",
        correctAnswer = "zhubo",
        keyboardKeys = listOf("z", "h", "u", "b", "o", "a", "e", "i", "d", "g", "j", "l"),
        audioToSpeak = "主播"
    ),
    Exercise(
        id = "u255_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 旅游 主播 每天 直播 介绍 当地 美食",
        targetPinyin = "Zhèwèi lǚyóu zhǔbō měitiān zhíbō jièshào dāngdì měishí",
        targetTranslation = "Host live wisata ini setiap hari siaran memperkenalkan kuliner lokal.",
        options = listOf(
            "Host live wisata ini setiap hari siaran memperkenalkan kuliner lokal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Host live wisata ini setiap hari siaran memperkenalkan kuliner lokal.",
        audioToSpeak = "这位旅游主播每天直播介绍当地美食。"
    ),
    Exercise(
        id = "u255_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新媒体 让 信息 传播 变得 更加 迅速",
        targetPinyin = "Xīnméitǐ ràng xìnxī chuánbō biànde gèngjiā xùnsù",
        targetTranslation = "Media baru membuat penyebaran informasi menjadi jauh lebih cepat.",
        options = listOf(
            "Media baru membuat penyebaran informasi menjadi jauh lebih cepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Media baru membuat penyebaran informasi menjadi jauh lebih cepat.",
        audioToSpeak = "新媒体让信息传播变得更加迅速。"
    ),
    Exercise(
        id = "u255_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这位 旅游 主播 每天 直播 介绍 当地 美食",
        targetPinyin = "Zhèwèi lǚyóu zhǔbō měitiān zhíbō jièshào dāngdì měishí",
        targetTranslation = "Host live wisata ini setiap hari siaran memperkenalkan kuliner lokal.",
        sentenceWithBlank = "Arti dari 「多媒体」 adalah ________.",
        options = listOf("media baru", "penyiar", "multimedia", "koran dan majalah"),
        correctAnswer = "multimedia",
        audioToSpeak = "这位旅游主播每天直播介绍当地美食。"
    ),
    Exercise(
        id = "u255_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Host live wisata ini setiap hari siaran memperkenalkan kuliner lokal.",
        targetHanzi = "这位 旅游 主播 每天 直播 介绍 当地 美食",
        targetPinyin = "Zhèwèi lǚyóu zhǔbō měitiān zhíbō jièshào dāngdì měishí",
        wordChips = listOf("当地:dāngdì", "每天:měitiān", "直播:zhíbō", "这位:Zhèwèi", "介绍:jièshào", "美食:měishí", "旅游:lǚyóu", "主播:zhǔbō"),
        correctAnswer = "这位,旅游,主播,每天,直播,介绍,当地,美食",
        illustrationRes = 0,
        audioToSpeak = "这位旅游主播每天直播介绍当地美食。"
    ),
    Exercise(
        id = "u255_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Media baru membuat penyebaran informasi menjadi jauh lebih cepat.",
        targetHanzi = "新媒体 让 信息 传播 变得 更加 迅速",
        targetPinyin = "Xīnméitǐ ràng xìnxī chuánbō biànde gèngjiā xùnsù",
        wordChips = listOf("更加:gèngjiā", "信息:xìnxī", "新媒体:Xīnméitǐ", "变得:biànde", "迅速:xùnsù", "传播:chuánbō", "让:ràng"),
        correctAnswer = "新媒体,让,信息,传播,变得,更加,迅速",
        audioToSpeak = "新媒体让信息传播变得更加迅速。"
    )
)
