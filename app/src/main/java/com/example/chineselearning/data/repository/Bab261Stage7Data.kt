package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 261 - Stage 7: Bahu & Bubur
 * Kosakata: 肩膀 (jiānbǎng), 粥 (zhōu)
 */

val bab261Stage7Part1Exercises = listOf(
    Exercise(
        id = "u261_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "在电脑前坐久了站起来活动一下肩膀",
        targetPinyin = "Zài diànnǎo qián zuòjiǔle zhànqǐlái huódòng yíxià jiānbǎng",
        targetTranslation = "Duduk lama di depan komputer, berdirilah gerakkan bahu sebentar.",
        dialogueSpeakerText = "早上喝一碗热乎乎的小米粥很养胃",
        dialogueSpeakerPinyin = "Zǎoshang hē yìwǎn rèhūhū de xiǎomǐ zhōuhěn yǎngwèi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一下:yíxià", "站起来:zhànqǐlái", "前:qián", "在:Zài", "坐久了:zuòjiǔle", "活动:huódòng", "肩膀:jiānbǎng", "电脑:diànnǎo"),
        correctAnswer = "在,电脑,前,坐久了,站起来,活动,一下,肩膀",
        audioToSpeak = "在电脑前坐久了站起来活动一下肩膀。"
    ),
    Exercise(
        id = "u261_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早上喝一碗热乎乎的小米粥很养胃",
        targetPinyin = "Zǎoshang hē yìwǎn rèhūhū de xiǎomǐ zhōuhěn yǎngwèi",
        targetTranslation = "Pagi hari minum semangkuk bubur hangat sangat baik bagi lambung.",
        dialogueSpeakerText = "在电脑前坐久了站起来活动一下肩膀",
        dialogueSpeakerPinyin = "Zài diànnǎo qián zuòjiǔle zhànqǐlái huódòng yíxià jiānbǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喝:hē", "粥很:zhōuhěn", "早上:Zǎoshang", "养胃:yǎngwèi", "的:de", "热乎乎:rèhūhū", "小米:xiǎomǐ", "一碗:yìwǎn"),
        correctAnswer = "早上,喝,一碗,热乎乎,的,小米,粥很,养胃",
        audioToSpeak = "早上喝一碗热乎乎的小米粥很养胃。"
    ),
    Exercise(
        id = "u261_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "在电脑前坐久了站起来活动一下肩膀",
        targetPinyin = "Zài diànnǎo qián zuòjiǔle zhànqǐlái huódòng yíxià jiānbǎng",
        targetTranslation = "Duduk lama di depan komputer, berdirilah gerakkan bahu sebentar.",
        sentenceWithBlank = "____ 电脑 前 坐久了 站起来 活动 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("在:Zài", "肩膀:jiānbǎng", "一下:yíxià", "站起来:zhànqǐlái"),
        correctAnswer = "在,肩膀",
        audioToSpeak = "在电脑前坐久了站起来活动一下肩膀。"
    ),
    Exercise(
        id = "u261_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早上喝一碗热乎乎的小米粥很养胃",
        targetPinyin = "Zǎoshang hē yìwǎn rèhūhū de xiǎomǐ zhōuhěn yǎngwèi",
        targetTranslation = "Pagi hari minum semangkuk bubur hangat sangat baik bagi lambung.",
        sentenceWithBlank = "____ 喝 一碗 热乎乎 的 小米 粥很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早上:Zǎoshang", "养胃:yǎngwèi", "喝:hē", "粥很:zhōuhěn"),
        correctAnswer = "早上,养胃",
        audioToSpeak = "早上喝一碗热乎乎的小米粥很养胃。"
    ),
    Exercise(
        id = "u261_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肩膀",
        targetPinyin = "jiānbǎng",
        targetTranslation = "bahu / pundak",
        correctAnswer = "bahu / pundak",
        audioToSpeak = "肩膀",
        pictureOptions = listOf(
            PictureOption("u261_s7_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u261_s7_p1_p1_1", "bahu / pundak", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u261_s7_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u261_s7_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u261_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粥",
        targetPinyin = "zhōu",
        targetTranslation = "bubur",
        correctAnswer = "bubur",
        audioToSpeak = "粥",
        pictureOptions = listOf(
            PictureOption("u261_s7_p1_p2_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u261_s7_p1_p2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u261_s7_p1_p2_1", "bubur", "", R.drawable.art_food_rice, true),
            PictureOption("u261_s7_p1_p2_2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u261_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理念",
        targetPinyin = "lǐniàn",
        targetTranslation = "konsep / prinsip",
        correctAnswer = "konsep / prinsip",
        audioToSpeak = "理念",
        pictureOptions = listOf(
            PictureOption("u261_s7_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u261_s7_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u261_s7_p1_q3_pc1_opt2", "konsep / prinsip", "", R.drawable.art_action_think, true),
            PictureOption("u261_s7_p1_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u261_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        targetTranslation = "alur pemikiran",
        correctAnswer = "alur pemikiran",
        audioToSpeak = "思路",
        pictureOptions = listOf(
            PictureOption("u261_s7_p1_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u261_s7_p1_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u261_s7_p1_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u261_s7_p1_q3_pc2_opt1", "alur pemikiran", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u261_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s7_p1_q3_1", "肩膀", "jiānbǎng", "bahu / pundak"),
            MatchPairItem("u261_s7_p1_q3_2", "粥", "zhōu", "bubur"),
            MatchPairItem("u261_s7_p1_q3_3", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s7_p1_q3_4", "思路", "sīlù", "alur pemikiran")
        )
    ),
    Exercise(
        id = "u261_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahu / pundak",
        sentenceWithBlank = "肩膀 (________)",
        targetHanzi = "肩膀",
        targetPinyin = "jiānbǎng",
        correctAnswer = "jianbang",
        keyboardKeys = listOf("j", "i", "a", "n", "b", "g", "e", "o", "u", "d", "h", "l"),
        audioToSpeak = "肩膀"
    ),
    Exercise(
        id = "u261_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bubur",
        sentenceWithBlank = "粥 (________)",
        targetHanzi = "粥",
        targetPinyin = "zhōu",
        correctAnswer = "zhou",
        keyboardKeys = listOf("z", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "粥"
    ),
    Exercise(
        id = "u261_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 电脑 前 坐久了 站起来 活动 一下 肩膀",
        targetPinyin = "Zài diànnǎo qián zuòjiǔle zhànqǐlái huódòng yíxià jiānbǎng",
        targetTranslation = "Duduk lama di depan komputer, berdirilah gerakkan bahu sebentar.",
        options = listOf(
            "Duduk lama di depan komputer, berdirilah gerakkan bahu sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Duduk lama di depan komputer, berdirilah gerakkan bahu sebentar.",
        audioToSpeak = "在电脑前坐久了站起来活动一下肩膀。"
    ),
    Exercise(
        id = "u261_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 喝 一碗 热乎乎 的 小米 粥很 养胃",
        targetPinyin = "Zǎoshang hē yìwǎn rèhūhū de xiǎomǐ zhōuhěn yǎngwèi",
        targetTranslation = "Pagi hari minum semangkuk bubur hangat sangat baik bagi lambung.",
        options = listOf(
            "Pagi hari minum semangkuk bubur hangat sangat baik bagi lambung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi hari minum semangkuk bubur hangat sangat baik bagi lambung.",
        audioToSpeak = "早上喝一碗热乎乎的小米粥很养胃。"
    ),
    Exercise(
        id = "u261_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "在 电脑 前 坐久了 站起来 活动 一下 肩膀",
        targetPinyin = "Zài diànnǎo qián zuòjiǔle zhànqǐlái huódòng yíxià jiānbǎng",
        targetTranslation = "Duduk lama di depan komputer, berdirilah gerakkan bahu sebentar.",
        sentenceWithBlank = "Duduk lama di depan komputer, berdirilah gerakkan ________ sebentar.",
        options = listOf("membayangkan", "alur pemikiran", "bahu", "konsep"),
        correctAnswer = "bahu",
        audioToSpeak = "在电脑前坐久了站起来活动一下肩膀。"
    ),
    Exercise(
        id = "u261_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Duduk lama di depan komputer, berdirilah gerakkan bahu sebentar.",
        targetHanzi = "在 电脑 前 坐久了 站起来 活动 一下 肩膀",
        targetPinyin = "Zài diànnǎo qián zuòjiǔle zhànqǐlái huódòng yíxià jiānbǎng",
        wordChips = listOf("一下:yíxià", "站起来:zhànqǐlái", "前:qián", "在:Zài", "坐久了:zuòjiǔle", "活动:huódòng", "肩膀:jiānbǎng", "电脑:diànnǎo"),
        correctAnswer = "在,电脑,前,坐久了,站起来,活动,一下,肩膀",
        illustrationRes = 0,
        audioToSpeak = "在电脑前坐久了站起来活动一下肩膀。"
    ),
    Exercise(
        id = "u261_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pagi hari minum semangkuk bubur hangat sangat baik bagi lambung.",
        targetHanzi = "早上 喝 一碗 热乎乎 的 小米 粥很 养胃",
        targetPinyin = "Zǎoshang hē yìwǎn rèhūhū de xiǎomǐ zhōuhěn yǎngwèi",
        wordChips = listOf("喝:hē", "粥很:zhōuhěn", "早上:Zǎoshang", "养胃:yǎngwèi", "的:de", "热乎乎:rèhūhū", "小米:xiǎomǐ", "一碗:yìwǎn"),
        correctAnswer = "早上,喝,一碗,热乎乎,的,小米,粥很,养胃",
        audioToSpeak = "早上喝一碗热乎乎的小米粥很养胃。"
    )
)

val bab261Stage7Part2Exercises = listOf(
    Exercise(
        id = "u261_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肩膀",
        targetPinyin = "jiānbǎng",
        targetTranslation = "bahu / pundak",
        correctAnswer = "bahu / pundak",
        audioToSpeak = "肩膀",
        pictureOptions = listOf(
            PictureOption("u261_s7_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u261_s7_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u261_s7_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u261_s7_p2_p1_1", "bahu / pundak", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u261_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粥",
        targetPinyin = "zhōu",
        targetTranslation = "bubur",
        correctAnswer = "bubur",
        audioToSpeak = "粥",
        pictureOptions = listOf(
            PictureOption("u261_s7_p2_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u261_s7_p2_p2_1", "bubur", "", R.drawable.art_food_rice, true),
            PictureOption("u261_s7_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u261_s7_p2_p2_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u261_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理念",
        targetPinyin = "lǐniàn",
        targetTranslation = "konsep / prinsip",
        correctAnswer = "konsep / prinsip",
        audioToSpeak = "理念",
        pictureOptions = listOf(
            PictureOption("u261_s7_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u261_s7_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u261_s7_p2_q3_pc1_opt1", "konsep / prinsip", "", R.drawable.art_action_think, true),
            PictureOption("u261_s7_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u261_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        targetTranslation = "alur pemikiran",
        correctAnswer = "alur pemikiran",
        audioToSpeak = "思路",
        pictureOptions = listOf(
            PictureOption("u261_s7_p2_q3_pc2_opt2", "alur pemikiran", "", R.drawable.art_edu_study, true),
            PictureOption("u261_s7_p2_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u261_s7_p2_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u261_s7_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u261_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s7_p2_q3_1", "肩膀", "jiānbǎng", "bahu / pundak"),
            MatchPairItem("u261_s7_p2_q3_2", "粥", "zhōu", "bubur"),
            MatchPairItem("u261_s7_p2_q3_3", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s7_p2_q3_4", "思路", "sīlù", "alur pemikiran")
        )
    ),
    Exercise(
        id = "u261_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahu / pundak",
        sentenceWithBlank = "肩膀 (________)",
        targetHanzi = "肩膀",
        targetPinyin = "jiānbǎng",
        correctAnswer = "jianbang",
        keyboardKeys = listOf("j", "i", "a", "n", "b", "g", "e", "o", "u", "d", "h", "l"),
        audioToSpeak = "肩膀"
    ),
    Exercise(
        id = "u261_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bubur",
        sentenceWithBlank = "粥 (________)",
        targetHanzi = "粥",
        targetPinyin = "zhōu",
        correctAnswer = "zhou",
        keyboardKeys = listOf("z", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "粥"
    ),
    Exercise(
        id = "u261_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 熬的 红豆 粥 香甜 软糯 特别 好喝",
        targetPinyin = "Māma áode hóngdòu zhōu xiāngtián ruǎnnuò tèbié hǎohē",
        targetTranslation = "Bubur kacang merah buatan Ibu harum, lembut, dan sangat lezat.",
        options = listOf(
            "Bubur kacang merah buatan Ibu harum, lembut, dan sangat lezat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bubur kacang merah buatan Ibu harum, lembut, dan sangat lezat.",
        audioToSpeak = "妈妈熬的红豆粥香甜软糯特别好喝。"
    ),
    Exercise(
        id = "u261_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 拍了拍 我的 肩膀 鼓励 我 别 放弃",
        targetPinyin = "Péngyou pāilepāi wǒde jiānbǎng gǔlì wǒ bié fàngqì",
        targetTranslation = "Teman menepuk bahu saya dan menyemangati agar tidak menyerah.",
        options = listOf(
            "Teman menepuk bahu saya dan menyemangati agar tidak menyerah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teman menepuk bahu saya dan menyemangati agar tidak menyerah.",
        audioToSpeak = "朋友拍了拍我的肩膀鼓励我别放弃。"
    ),
    Exercise(
        id = "u261_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 熬的 红豆 粥 香甜 软糯 特别 好喝",
        targetPinyin = "Māma áode hóngdòu zhōu xiāngtián ruǎnnuò tèbié hǎohē",
        targetTranslation = "Bubur kacang merah buatan Ibu harum, lembut, dan sangat lezat.",
        sentenceWithBlank = "Arti dari 「肩膀」 adalah ________.",
        options = listOf("bahu", "alur pemikiran", "konsep", "membayangkan"),
        correctAnswer = "bahu",
        audioToSpeak = "妈妈熬的红豆粥香甜软糯特别好喝。"
    ),
    Exercise(
        id = "u261_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bubur kacang merah buatan Ibu harum, lembut, dan sangat lezat.",
        targetHanzi = "妈妈 熬的 红豆 粥 香甜 软糯 特别 好喝",
        targetPinyin = "Māma áode hóngdòu zhōu xiāngtián ruǎnnuò tèbié hǎohē",
        wordChips = listOf("粥:zhōu", "红豆:hóngdòu", "妈妈:Māma", "熬的:áode", "好喝:hǎohē", "香甜:xiāngtián", "特别:tèbié", "软糯:ruǎnnuò"),
        correctAnswer = "妈妈,熬的,红豆,粥,香甜,软糯,特别,好喝",
        illustrationRes = 0,
        audioToSpeak = "妈妈熬的红豆粥香甜软糯特别好喝。"
    ),
    Exercise(
        id = "u261_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Teman menepuk bahu saya dan menyemangati agar tidak menyerah.",
        targetHanzi = "朋友 拍了拍 我的 肩膀 鼓励 我 别 放弃",
        targetPinyin = "Péngyou pāilepāi wǒde jiānbǎng gǔlì wǒ bié fàngqì",
        wordChips = listOf("拍了拍:pāilepāi", "朋友:Péngyou", "别:bié", "肩膀:jiānbǎng", "我:wǒ", "我的:wǒde", "放弃:fàngqì", "鼓励:gǔlì"),
        correctAnswer = "朋友,拍了拍,我的,肩膀,鼓励,我,别,放弃",
        audioToSpeak = "朋友拍了拍我的肩膀鼓励我别放弃。"
    )
)
