package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 251 - Stage 7: Putri Raja & Mengagetkan
 * Kosakata: 公主 (gōngzhǔ), 吓 (xià)
 */

val bab251Stage7Part1Exercises = listOf(
    Exercise(
        id = "u251_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小女孩穿着粉色裙子像童话公主",
        targetPinyin = "Xiǎonǚhái chuānzhe fěnsè qúnzi xiàng tónghuà gōngzhǔ",
        targetTranslation = "Gadis kecil itu memakai gaun merah muda seperti putri dongeng.",
        dialogueSpeakerText = "突然响起的雷声吓了小猫一跳",
        dialogueSpeakerPinyin = "Tūrán xiǎngqǐ de léishēng xià le xiǎomāo yítiào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("裙子:qúnzi", "穿着:chuānzhe", "粉色:fěnsè", "童话:tónghuà", "小女孩:Xiǎonǚhái", "像:xiàng", "公主:gōngzhǔ"),
        correctAnswer = "小女孩,穿着,粉色,裙子,像,童话,公主",
        audioToSpeak = "小女孩穿着粉色裙子像童话公主。"
    ),
    Exercise(
        id = "u251_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "突然响起的雷声吓了小猫一跳",
        targetPinyin = "Tūrán xiǎngqǐ de léishēng xià le xiǎomāo yítiào",
        targetTranslation = "Suara petir mendadak mengagetkan anak kucing itu.",
        dialogueSpeakerText = "小女孩穿着粉色裙子像童话公主",
        dialogueSpeakerPinyin = "Xiǎonǚhái chuānzhe fěnsè qúnzi xiàng tónghuà gōngzhǔ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一跳:yítiào", "突然:Tūrán", "小猫:xiǎomāo", "响起:xiǎngqǐ", "的:de", "吓:xià", "雷声:léishēng", "了:le"),
        correctAnswer = "突然,响起,的,雷声,吓,了,小猫,一跳",
        audioToSpeak = "突然响起的雷声吓了小猫一跳。"
    ),
    Exercise(
        id = "u251_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小女孩穿着粉色裙子像童话公主",
        targetPinyin = "Xiǎonǚhái chuānzhe fěnsè qúnzi xiàng tónghuà gōngzhǔ",
        targetTranslation = "Gadis kecil itu memakai gaun merah muda seperti putri dongeng.",
        sentenceWithBlank = "____ 穿着 粉色 裙子 像 童话 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小女孩:Xiǎonǚhái", "公主:gōngzhǔ", "裙子:qúnzi", "穿着:chuānzhe"),
        correctAnswer = "小女孩,公主",
        audioToSpeak = "小女孩穿着粉色裙子像童话公主。"
    ),
    Exercise(
        id = "u251_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "突然响起的雷声吓了小猫一跳",
        targetPinyin = "Tūrán xiǎngqǐ de léishēng xià le xiǎomāo yítiào",
        targetTranslation = "Suara petir mendadak mengagetkan anak kucing itu.",
        sentenceWithBlank = "____ 响起 的 雷声 吓 了 小猫 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("突然:Tūrán", "一跳:yítiào", "小猫:xiǎomāo", "响起:xiǎngqǐ"),
        correctAnswer = "突然,一跳",
        audioToSpeak = "突然响起的雷声吓了小猫一跳。"
    ),
    Exercise(
        id = "u251_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公主",
        targetPinyin = "gōngzhǔ",
        targetTranslation = "putri raja",
        correctAnswer = "putri raja",
        audioToSpeak = "公主",
        pictureOptions = listOf(
            PictureOption("u251_s7_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u251_s7_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u251_s7_p1_p1_1", "putri raja", "", R.drawable.art_person_king, true),
            PictureOption("u251_s7_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u251_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吓",
        targetPinyin = "xià",
        targetTranslation = "mengagetkan / menakuti",
        correctAnswer = "mengagetkan / menakuti",
        audioToSpeak = "吓",
        pictureOptions = listOf(
            PictureOption("u251_s7_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u251_s7_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u251_s7_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u251_s7_p1_p2_1", "mengagetkan / menakuti", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u251_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公民",
        targetPinyin = "gōngmín",
        targetTranslation = "warga negara",
        correctAnswer = "warga negara",
        audioToSpeak = "公民",
        pictureOptions = listOf(
            PictureOption("u251_s7_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u251_s7_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u251_s7_p1_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u251_s7_p1_q3_pc1_opt1", "warga negara", "", R.drawable.art_rel_neighbor, true)
        )
    ),
    Exercise(
        id = "u251_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        targetTranslation = "demokrasi",
        correctAnswer = "demokrasi",
        audioToSpeak = "民主",
        pictureOptions = listOf(
            PictureOption("u251_s7_p1_q3_pc2_opt2", "demokrasi", "", R.drawable.art_law_court, true),
            PictureOption("u251_s7_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u251_s7_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u251_s7_p1_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u251_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s7_p1_q3_1", "公主", "gōngzhǔ", "putri raja"),
            MatchPairItem("u251_s7_p1_q3_2", "吓", "xià", "mengagetkan / menakuti"),
            MatchPairItem("u251_s7_p1_q3_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s7_p1_q3_4", "民主", "mínzhǔ", "demokrasi")
        )
    ),
    Exercise(
        id = "u251_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "putri raja",
        sentenceWithBlank = "公主 (________)",
        targetHanzi = "公主",
        targetPinyin = "gōngzhǔ",
        correctAnswer = "gongzhu",
        keyboardKeys = listOf("g", "o", "n", "z", "h", "u", "a", "e", "i", "b", "d", "j"),
        audioToSpeak = "公主"
    ),
    Exercise(
        id = "u251_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengagetkan / menakuti",
        sentenceWithBlank = "吓 (________)",
        targetHanzi = "吓",
        targetPinyin = "xià",
        correctAnswer = "xia",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "吓"
    ),
    Exercise(
        id = "u251_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小女孩 穿着 粉色 裙子 像 童话 公主",
        targetPinyin = "Xiǎonǚhái chuānzhe fěnsè qúnzi xiàng tónghuà gōngzhǔ",
        targetTranslation = "Gadis kecil itu memakai gaun merah muda seperti putri dongeng.",
        options = listOf(
            "Gadis kecil itu memakai gaun merah muda seperti putri dongeng.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Gadis kecil itu memakai gaun merah muda seperti putri dongeng.",
        audioToSpeak = "小女孩穿着粉色裙子像童话公主。"
    ),
    Exercise(
        id = "u251_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "突然 响起 的 雷声 吓 了 小猫 一跳",
        targetPinyin = "Tūrán xiǎngqǐ de léishēng xià le xiǎomāo yítiào",
        targetTranslation = "Suara petir mendadak mengagetkan anak kucing itu.",
        options = listOf(
            "Suara petir mendadak mengagetkan anak kucing itu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Suara petir mendadak mengagetkan anak kucing itu.",
        audioToSpeak = "突然响起的雷声吓了小猫一跳。"
    ),
    Exercise(
        id = "u251_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小女孩 穿着 粉色 裙子 像 童话 公主",
        targetPinyin = "Xiǎonǚhái chuānzhe fěnsè qúnzi xiàng tónghuà gōngzhǔ",
        targetTranslation = "Gadis kecil itu memakai gaun merah muda seperti putri dongeng.",
        sentenceWithBlank = "Arti dari 「公主」 adalah ________.",
        options = listOf("putri raja", "demokrasi", "setara", "warga negara"),
        correctAnswer = "putri raja",
        audioToSpeak = "小女孩穿着粉色裙子像童话公主。"
    ),
    Exercise(
        id = "u251_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gadis kecil itu memakai gaun merah muda seperti putri dongeng.",
        targetHanzi = "小女孩 穿着 粉色 裙子 像 童话 公主",
        targetPinyin = "Xiǎonǚhái chuānzhe fěnsè qúnzi xiàng tónghuà gōngzhǔ",
        wordChips = listOf("裙子:qúnzi", "穿着:chuānzhe", "粉色:fěnsè", "童话:tónghuà", "小女孩:Xiǎonǚhái", "像:xiàng", "公主:gōngzhǔ"),
        correctAnswer = "小女孩,穿着,粉色,裙子,像,童话,公主",
        illustrationRes = 0,
        audioToSpeak = "小女孩穿着粉色裙子像童话公主。"
    ),
    Exercise(
        id = "u251_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Suara petir mendadak mengagetkan anak kucing itu.",
        targetHanzi = "突然 响起 的 雷声 吓 了 小猫 一跳",
        targetPinyin = "Tūrán xiǎngqǐ de léishēng xià le xiǎomāo yítiào",
        wordChips = listOf("一跳:yítiào", "突然:Tūrán", "小猫:xiǎomāo", "响起:xiǎngqǐ", "的:de", "吓:xià", "雷声:léishēng", "了:le"),
        correctAnswer = "突然,响起,的,雷声,吓,了,小猫,一跳",
        audioToSpeak = "突然响起的雷声吓了小猫一跳。"
    )
)

val bab251Stage7Part2Exercises = listOf(
    Exercise(
        id = "u251_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公主",
        targetPinyin = "gōngzhǔ",
        targetTranslation = "putri raja",
        correctAnswer = "putri raja",
        audioToSpeak = "公主",
        pictureOptions = listOf(
            PictureOption("u251_s7_p2_p1_1", "putri raja", "", R.drawable.art_person_king, true),
            PictureOption("u251_s7_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u251_s7_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u251_s7_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u251_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吓",
        targetPinyin = "xià",
        targetTranslation = "mengagetkan / menakuti",
        correctAnswer = "mengagetkan / menakuti",
        audioToSpeak = "吓",
        pictureOptions = listOf(
            PictureOption("u251_s7_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u251_s7_p2_p2_1", "mengagetkan / menakuti", "", R.drawable.art_action_eat, true),
            PictureOption("u251_s7_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u251_s7_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u251_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公民",
        targetPinyin = "gōngmín",
        targetTranslation = "warga negara",
        correctAnswer = "warga negara",
        audioToSpeak = "公民",
        pictureOptions = listOf(
            PictureOption("u251_s7_p2_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u251_s7_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u251_s7_p2_q3_pc1_opt3", "warga negara", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u251_s7_p2_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u251_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        targetTranslation = "demokrasi",
        correctAnswer = "demokrasi",
        audioToSpeak = "民主",
        pictureOptions = listOf(
            PictureOption("u251_s7_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u251_s7_p2_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u251_s7_p2_q3_pc2_opt4", "demokrasi", "", R.drawable.art_law_court, true),
            PictureOption("u251_s7_p2_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u251_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s7_p2_q3_1", "公主", "gōngzhǔ", "putri raja"),
            MatchPairItem("u251_s7_p2_q3_2", "吓", "xià", "mengagetkan / menakuti"),
            MatchPairItem("u251_s7_p2_q3_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s7_p2_q3_4", "民主", "mínzhǔ", "demokrasi")
        )
    ),
    Exercise(
        id = "u251_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "putri raja",
        sentenceWithBlank = "公主 (________)",
        targetHanzi = "公主",
        targetPinyin = "gōngzhǔ",
        correctAnswer = "gongzhu",
        keyboardKeys = listOf("g", "o", "n", "z", "h", "u", "a", "e", "i", "b", "d", "j"),
        audioToSpeak = "公主"
    ),
    Exercise(
        id = "u251_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengagetkan / menakuti",
        sentenceWithBlank = "吓 (________)",
        targetHanzi = "吓",
        targetPinyin = "xià",
        correctAnswer = "xia",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "吓"
    ),
    Exercise(
        id = "u251_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 从 背后 突然 拍我 真是 吓 一跳",
        targetPinyin = "Bié cóng bèihòu tūrán pāiwǒ zhēnshì xià yítiào",
        targetTranslation = "Jangan tiba-tiba menepukku dari belakang, sungguh mengagetkan.",
        options = listOf(
            "Jangan tiba-tiba menepukku dari belakang, sungguh mengagetkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan tiba-tiba menepukku dari belakang, sungguh mengagetkan.",
        audioToSpeak = "别从背后突然拍我真是吓一跳。"
    ),
    Exercise(
        id = "u251_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "女儿 睡前 最 喜欢 听 公主 故事",
        targetPinyin = "Nǚ'ér shuìqián zuì xǐhuan tīng gōngzhǔ gùshi",
        targetTranslation = "Sebelum tidur, putri saya paling suka mendengar cerita putri raja.",
        options = listOf(
            "Sebelum tidur, putri saya paling suka mendengar cerita putri raja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum tidur, putri saya paling suka mendengar cerita putri raja.",
        audioToSpeak = "女儿睡前最喜欢听公主故事。"
    ),
    Exercise(
        id = "u251_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "别 从 背后 突然 拍我 真是 吓 一跳",
        targetPinyin = "Bié cóng bèihòu tūrán pāiwǒ zhēnshì xià yítiào",
        targetTranslation = "Jangan tiba-tiba menepukku dari belakang, sungguh mengagetkan.",
        sentenceWithBlank = "Arti dari 「公主」 adalah ________.",
        options = listOf("putri raja", "setara", "demokrasi", "warga negara"),
        correctAnswer = "putri raja",
        audioToSpeak = "别从背后突然拍我真是吓一跳。"
    ),
    Exercise(
        id = "u251_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan tiba-tiba menepukku dari belakang, sungguh mengagetkan.",
        targetHanzi = "别 从 背后 突然 拍我 真是 吓 一跳",
        targetPinyin = "Bié cóng bèihòu tūrán pāiwǒ zhēnshì xià yítiào",
        wordChips = listOf("背后:bèihòu", "突然:tūrán", "从:cóng", "一跳:yítiào", "真是:zhēnshì", "拍我:pāiwǒ", "别:Bié", "吓:xià"),
        correctAnswer = "别,从,背后,突然,拍我,真是,吓,一跳",
        illustrationRes = 0,
        audioToSpeak = "别从背后突然拍我真是吓一跳。"
    ),
    Exercise(
        id = "u251_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum tidur, putri saya paling suka mendengar cerita putri raja.",
        targetHanzi = "女儿 睡前 最 喜欢 听 公主 故事",
        targetPinyin = "Nǚ'ér shuìqián zuì xǐhuan tīng gōngzhǔ gùshi",
        wordChips = listOf("故事:gùshi", "喜欢:xǐhuan", "女儿:Nǚ'ér", "公主:gōngzhǔ", "睡前:shuìqián", "最:zuì", "听:tīng"),
        correctAnswer = "女儿,睡前,最,喜欢,听,公主,故事",
        audioToSpeak = "女儿睡前最喜欢听公主故事。"
    )
)
