package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 270 - Stage 7: Sudut Ruangan & Penuaan
 * Kosakata: 角落 (jiǎoluò), 衰老 (shuāilǎo)
 */

val bab270Stage7Part1Exercises = listOf(
    Exercise(
        id = "u270_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "咖啡馆安静的角落很适合看书和写字",
        targetPinyin = "Kāfēiguǎn ānjìngde jiǎoluò hěn shìhé kànshū hé xiězì",
        targetTranslation = "Sudut kafe yang tenang sangat cocok untuk membaca dan menulis.",
        dialogueSpeakerText = "规律运动和乐观心态能有效延缓衰老",
        dialogueSpeakerPinyin = "Guīlǜ yùndònghé lèguān xīntài néng yǒuxiào yánhuǎn shuāilǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "和:hé", "看书:kànshū", "安静的:ānjìngde", "角落:jiǎoluò", "适合:shìhé", "咖啡馆:Kāfēiguǎn", "写字:xiězì"),
        correctAnswer = "咖啡馆,安静的,角落,很,适合,看书,和,写字",
        audioToSpeak = "咖啡馆安静的角落很适合看书和写字。"
    ),
    Exercise(
        id = "u270_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "规律运动和乐观心态能有效延缓衰老",
        targetPinyin = "Guīlǜ yùndònghé lèguān xīntài néng yǒuxiào yánhuǎn shuāilǎo",
        targetTranslation = "Olahraga teratur dan pikiran optimis efektif memperlambat penuaan.",
        dialogueSpeakerText = "咖啡馆安静的角落很适合看书和写字",
        dialogueSpeakerPinyin = "Kāfēiguǎn ānjìngde jiǎoluò hěn shìhé kànshū hé xiězì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("规律:Guīlǜ", "乐观:lèguān", "运动和:yùndònghé", "心态:xīntài", "延缓:yánhuǎn", "能:néng", "有效:yǒuxiào", "衰老:shuāilǎo"),
        correctAnswer = "规律,运动和,乐观,心态,能,有效,延缓,衰老",
        audioToSpeak = "规律运动和乐观心态能有效延缓衰老。"
    ),
    Exercise(
        id = "u270_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "咖啡馆安静的角落很适合看书和写字",
        targetPinyin = "Kāfēiguǎn ānjìngde jiǎoluò hěn shìhé kànshū hé xiězì",
        targetTranslation = "Sudut kafe yang tenang sangat cocok untuk membaca dan menulis.",
        sentenceWithBlank = "____ 安静的 角落 很 适合 看书 和 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("咖啡馆:Kāfēiguǎn", "写字:xiězì", "很:hěn", "和:hé"),
        correctAnswer = "咖啡馆,写字",
        audioToSpeak = "咖啡馆安静的角落很适合看书和写字。"
    ),
    Exercise(
        id = "u270_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "规律运动和乐观心态能有效延缓衰老",
        targetPinyin = "Guīlǜ yùndònghé lèguān xīntài néng yǒuxiào yánhuǎn shuāilǎo",
        targetTranslation = "Olahraga teratur dan pikiran optimis efektif memperlambat penuaan.",
        sentenceWithBlank = "____ 运动和 乐观 心态 能 有效 延缓 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("规律:Guīlǜ", "衰老:shuāilǎo", "乐观:lèguān", "运动和:yùndònghé"),
        correctAnswer = "规律,衰老",
        audioToSpeak = "规律运动和乐观心态能有效延缓衰老。"
    ),
    Exercise(
        id = "u270_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "角落",
        targetPinyin = "jiǎoluò",
        targetTranslation = "sudut / pojok",
        correctAnswer = "sudut / pojok",
        audioToSpeak = "角落",
        pictureOptions = listOf(
            PictureOption("u270_s7_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u270_s7_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u270_s7_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u270_s7_p1_p1_1", "sudut / pojok", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u270_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衰老",
        targetPinyin = "shuāilǎo",
        targetTranslation = "menua / penuaan",
        correctAnswer = "menua / penuaan",
        audioToSpeak = "衰老",
        pictureOptions = listOf(
            PictureOption("u270_s7_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u270_s7_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u270_s7_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u270_s7_p1_p2_1", "menua / penuaan", "", R.drawable.art_food_restaurant, true)
        )
    ),
    Exercise(
        id = "u270_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s7_p1_q3_pc1_opt2", "mengoptimalkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s7_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u270_s7_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u270_s7_p1_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u270_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s7_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u270_s7_p1_q3_pc2_opt4", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true),
            PictureOption("u270_s7_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u270_s7_p1_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u270_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s7_p1_q3_1", "角落", "jiǎoluò", "sudut / pojok"),
            MatchPairItem("u270_s7_p1_q3_2", "衰老", "shuāilǎo", "menua / penuaan"),
            MatchPairItem("u270_s7_p1_q3_3", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s7_p1_q3_4", "进化", "jìnhuà", "evolusi / berkembang maju")
        )
    ),
    Exercise(
        id = "u270_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudut / pojok",
        sentenceWithBlank = "角落 (________)",
        targetHanzi = "角落",
        targetPinyin = "jiǎoluò",
        correctAnswer = "jiaoluo",
        keyboardKeys = listOf("j", "i", "a", "o", "l", "u", "e", "b", "d", "g", "h", "m"),
        audioToSpeak = "角落"
    ),
    Exercise(
        id = "u270_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menua / penuaan",
        sentenceWithBlank = "衰老 (________)",
        targetHanzi = "衰老",
        targetPinyin = "shuāilǎo",
        correctAnswer = "shuailao",
        keyboardKeys = listOf("s", "h", "u", "a", "i", "l", "o", "e", "b", "d", "g", "j"),
        audioToSpeak = "衰老"
    ),
    Exercise(
        id = "u270_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "咖啡馆 安静的 角落 很 适合 看书 和 写字",
        targetPinyin = "Kāfēiguǎn ānjìngde jiǎoluò hěn shìhé kànshū hé xiězì",
        targetTranslation = "Sudut kafe yang tenang sangat cocok untuk membaca dan menulis.",
        options = listOf(
            "Sudut kafe yang tenang sangat cocok untuk membaca dan menulis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sudut kafe yang tenang sangat cocok untuk membaca dan menulis.",
        audioToSpeak = "咖啡馆安静的角落很适合看书和写字。"
    ),
    Exercise(
        id = "u270_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "规律 运动和 乐观 心态 能 有效 延缓 衰老",
        targetPinyin = "Guīlǜ yùndònghé lèguān xīntài néng yǒuxiào yánhuǎn shuāilǎo",
        targetTranslation = "Olahraga teratur dan pikiran optimis efektif memperlambat penuaan.",
        options = listOf(
            "Olahraga teratur dan pikiran optimis efektif memperlambat penuaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Olahraga teratur dan pikiran optimis efektif memperlambat penuaan.",
        audioToSpeak = "规律运动和乐观心态能有效延缓衰老。"
    ),
    Exercise(
        id = "u270_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "咖啡馆 安静的 角落 很 适合 看书 和 写字",
        targetPinyin = "Kāfēiguǎn ānjìngde jiǎoluò hěn shìhé kànshū hé xiězì",
        targetTranslation = "Sudut kafe yang tenang sangat cocok untuk membaca dan menulis.",
        sentenceWithBlank = "________ kafe yang tenang sangat cocok untuk membaca dan menulis.",
        options = listOf("mengoptimalkan", "evolusi", "sangat besar", "sudut"),
        correctAnswer = "sudut",
        audioToSpeak = "咖啡馆安静的角落很适合看书和写字。"
    ),
    Exercise(
        id = "u270_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sudut kafe yang tenang sangat cocok untuk membaca dan menulis.",
        targetHanzi = "咖啡馆 安静的 角落 很 适合 看书 和 写字",
        targetPinyin = "Kāfēiguǎn ānjìngde jiǎoluò hěn shìhé kànshū hé xiězì",
        wordChips = listOf("很:hěn", "和:hé", "看书:kànshū", "安静的:ānjìngde", "角落:jiǎoluò", "适合:shìhé", "咖啡馆:Kāfēiguǎn", "写字:xiězì"),
        correctAnswer = "咖啡馆,安静的,角落,很,适合,看书,和,写字",
        illustrationRes = 0,
        audioToSpeak = "咖啡馆安静的角落很适合看书和写字。"
    ),
    Exercise(
        id = "u270_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Olahraga teratur dan pikiran optimis efektif memperlambat penuaan.",
        targetHanzi = "规律 运动和 乐观 心态 能 有效 延缓 衰老",
        targetPinyin = "Guīlǜ yùndònghé lèguān xīntài néng yǒuxiào yánhuǎn shuāilǎo",
        wordChips = listOf("规律:Guīlǜ", "乐观:lèguān", "运动和:yùndònghé", "心态:xīntài", "延缓:yánhuǎn", "能:néng", "有效:yǒuxiào", "衰老:shuāilǎo"),
        correctAnswer = "规律,运动和,乐观,心态,能,有效,延缓,衰老",
        audioToSpeak = "规律运动和乐观心态能有效延缓衰老。"
    )
)

val bab270Stage7Part2Exercises = listOf(
    Exercise(
        id = "u270_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "角落",
        targetPinyin = "jiǎoluò",
        targetTranslation = "sudut / pojok",
        correctAnswer = "sudut / pojok",
        audioToSpeak = "角落",
        pictureOptions = listOf(
            PictureOption("u270_s7_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u270_s7_p2_p1_1", "sudut / pojok", "", R.drawable.art_pos_down, true),
            PictureOption("u270_s7_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u270_s7_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u270_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衰老",
        targetPinyin = "shuāilǎo",
        targetTranslation = "menua / penuaan",
        correctAnswer = "menua / penuaan",
        audioToSpeak = "衰老",
        pictureOptions = listOf(
            PictureOption("u270_s7_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u270_s7_p2_p2_1", "menua / penuaan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u270_s7_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u270_s7_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u270_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s7_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u270_s7_p2_q3_pc1_opt4", "mengoptimalkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s7_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u270_s7_p2_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u270_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s7_p2_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u270_s7_p2_q3_pc2_opt1", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true),
            PictureOption("u270_s7_p2_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u270_s7_p2_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u270_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s7_p2_q3_1", "角落", "jiǎoluò", "sudut / pojok"),
            MatchPairItem("u270_s7_p2_q3_2", "衰老", "shuāilǎo", "menua / penuaan"),
            MatchPairItem("u270_s7_p2_q3_3", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s7_p2_q3_4", "进化", "jìnhuà", "evolusi / berkembang maju")
        )
    ),
    Exercise(
        id = "u270_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudut / pojok",
        sentenceWithBlank = "角落 (________)",
        targetHanzi = "角落",
        targetPinyin = "jiǎoluò",
        correctAnswer = "jiaoluo",
        keyboardKeys = listOf("j", "i", "a", "o", "l", "u", "e", "b", "d", "g", "h", "m"),
        audioToSpeak = "角落"
    ),
    Exercise(
        id = "u270_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menua / penuaan",
        sentenceWithBlank = "衰老 (________)",
        targetHanzi = "衰老",
        targetPinyin = "shuāilǎo",
        correctAnswer = "shuailao",
        keyboardKeys = listOf("s", "h", "u", "a", "i", "l", "o", "e", "b", "d", "g", "j"),
        audioToSpeak = "衰老"
    ),
    Exercise(
        id = "u270_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客厅 角落 里 摆着 一盆 绿意盎然 的 琴叶榕",
        targetPinyin = "Kètīng jiǎoluò lǐ bǎizhe yìpén lǜyì'àngrán de qínyèróng",
        targetTranslation = "Di sudut ruang tamu diletakkan sepot tanaman hijau yang segar.",
        options = listOf(
            "Di sudut ruang tamu diletakkan sepot tanaman hijau yang segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di sudut ruang tamu diletakkan sepot tanaman hijau yang segar.",
        audioToSpeak = "客厅角落里摆着一盆绿意盎然的琴叶榕。"
    ),
    Exercise(
        id = "u270_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多吃 新鲜 蔬果对 皮肤 抗 衰老 很有 帮助",
        targetPinyin = "Duōchī xīnxiān shūguǒduì pífū kàng shuāilǎo hěnyǒu bāngzhù",
        targetTranslation = "Banyak makan sayur dan buah segar membantu kulit melawan penuaan.",
        options = listOf(
            "Banyak makan sayur dan buah segar membantu kulit melawan penuaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak makan sayur dan buah segar membantu kulit melawan penuaan.",
        audioToSpeak = "多吃新鲜蔬果对皮肤抗衰老很有帮助。"
    ),
    Exercise(
        id = "u270_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "客厅 角落 里 摆着 一盆 绿意盎然 的 琴叶榕",
        targetPinyin = "Kètīng jiǎoluò lǐ bǎizhe yìpén lǜyì'àngrán de qínyèróng",
        targetTranslation = "Di sudut ruang tamu diletakkan sepot tanaman hijau yang segar.",
        sentenceWithBlank = "Di ________ ruang tamu diletakkan sepot tanaman hijau yang segar.",
        options = listOf("evolusi", "sangat besar", "mengoptimalkan", "sudut"),
        correctAnswer = "sudut",
        audioToSpeak = "客厅角落里摆着一盆绿意盎然的琴叶榕。"
    ),
    Exercise(
        id = "u270_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sudut ruang tamu diletakkan sepot tanaman hijau yang segar.",
        targetHanzi = "客厅 角落 里 摆着 一盆 绿意盎然 的 琴叶榕",
        targetPinyin = "Kètīng jiǎoluò lǐ bǎizhe yìpén lǜyì'àngrán de qínyèróng",
        wordChips = listOf("绿意盎然:lǜyì'àngrán", "的:de", "里:lǐ", "摆着:bǎizhe", "角落:jiǎoluò", "客厅:Kètīng", "一盆:yìpén", "琴叶榕:qínyèróng"),
        correctAnswer = "客厅,角落,里,摆着,一盆,绿意盎然,的,琴叶榕",
        illustrationRes = 0,
        audioToSpeak = "客厅角落里摆着一盆绿意盎然的琴叶榕。"
    ),
    Exercise(
        id = "u270_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Banyak makan sayur dan buah segar membantu kulit melawan penuaan.",
        targetHanzi = "多吃 新鲜 蔬果对 皮肤 抗 衰老 很有 帮助",
        targetPinyin = "Duōchī xīnxiān shūguǒduì pífū kàng shuāilǎo hěnyǒu bāngzhù",
        wordChips = listOf("新鲜:xīnxiān", "帮助:bāngzhù", "抗:kàng", "衰老:shuāilǎo", "多吃:Duōchī", "很有:hěnyǒu", "皮肤:pífū", "蔬果对:shūguǒduì"),
        correctAnswer = "多吃,新鲜,蔬果对,皮肤,抗,衰老,很有,帮助",
        audioToSpeak = "多吃新鲜蔬果对皮肤抗衰老很有帮助。"
    )
)
