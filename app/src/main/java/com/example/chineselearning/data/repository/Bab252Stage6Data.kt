package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 252 - Stage 6: Kalah, Mengalahkan & Bersih Murni
 * Kosakata: 败 (bài), 击败 (jībài), 净 (jìng)
 */

val bab252Stage6Part1Exercises = listOf(
    Exercise(
        id = "u252_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "败",
        targetPinyin = "bài",
        targetTranslation = "kalah / gagal",
        correctAnswer = "kalah / gagal",
        audioToSpeak = "败",
        pictureOptions = listOf(
            PictureOption("u252_s6_p1_p1_1", "kalah / gagal", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u252_s6_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u252_s6_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u252_s6_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u252_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "击败",
        targetPinyin = "jībài",
        targetTranslation = "mengalahkan",
        correctAnswer = "mengalahkan",
        audioToSpeak = "击败",
        pictureOptions = listOf(
            PictureOption("u252_s6_p1_p2_1", "mengalahkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u252_s6_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u252_s6_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u252_s6_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u252_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s6_p1_q3_1", "败", "bài", "kalah / gagal"),
            MatchPairItem("u252_s6_p1_q3_2", "击败", "jībài", "mengalahkan"),
            MatchPairItem("u252_s6_p1_q3_3", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s6_p1_q3_4", "监督", "jiāndū", "mengawasi")
        )
    ),
    Exercise(
        id = "u252_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalah / gagal",
        sentenceWithBlank = "败 (________)",
        targetHanzi = "败",
        targetPinyin = "bài",
        correctAnswer = "bai",
        keyboardKeys = listOf("b", "a", "i", "e", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "败"
    ),
    Exercise(
        id = "u252_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalahkan",
        sentenceWithBlank = "击败 (________)",
        targetHanzi = "击败",
        targetPinyin = "jībài",
        correctAnswer = "jibai",
        keyboardKeys = listOf("j", "i", "b", "a", "e", "o", "u", "d", "g", "h", "l", "m"),
        audioToSpeak = "击败"
    ),
    Exercise(
        id = "u252_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 队在 决赛 中 击败 了 卫冕 冠军",
        targetPinyin = "Wǒmen duìzài juésài zhōng jībài le wèimiǎn guànjūn",
        targetTranslation = "Tim kami mengalahkan juara bertahan di babak final.",
        options = listOf(
            "Tim kami mengalahkan juara bertahan di babak final.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tim kami mengalahkan juara bertahan di babak final.",
        audioToSpeak = "我们队在决赛中击败了卫冕冠军。"
    ),
    Exercise(
        id = "u252_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这包 饼干 的 净 含量 是 两百 克",
        targetPinyin = "Zhèbāo bǐnggān de jìng hánliàng shì liǎngbǎi kè",
        targetTranslation = "Berat bersih sebungkus biskuit ini adalah dua ratus gram.",
        options = listOf(
            "Berat bersih sebungkus biskuit ini adalah dua ratus gram.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berat bersih sebungkus biskuit ini adalah dua ratus gram.",
        audioToSpeak = "这包饼干的净含量是两百克。"
    ),
    Exercise(
        id = "u252_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 队在 决赛 中 击败 了 卫冕 冠军",
        targetPinyin = "Wǒmen duìzài juésài zhōng jībài le wèimiǎn guànjūn",
        targetTranslation = "Tim kami mengalahkan juara bertahan di babak final.",
        sentenceWithBlank = "Tim kami mengalahkan juara bertahan di babak final. (arti 败 = ________)",
        options = listOf("kalah", "memantau", "mengawasi", "transparan"),
        correctAnswer = "kalah",
        audioToSpeak = "我们队在决赛中击败了卫冕冠军。"
    ),
    Exercise(
        id = "u252_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim kami mengalahkan juara bertahan di babak final.",
        targetHanzi = "我们 队在 决赛 中 击败 了 卫冕 冠军",
        targetPinyin = "Wǒmen duìzài juésài zhōng jībài le wèimiǎn guànjūn",
        wordChips = listOf("我们:Wǒmen", "队在:duìzài", "决赛:juésài", "中:zhōng", "击败:jībài", "了:le", "卫冕:wèimiǎn", "冠军:guànjūn"),
        correctAnswer = "我们,队在,决赛,中,击败,了,卫冕,冠军",
        illustrationRes = 0,
        audioToSpeak = "我们队在决赛中击败了卫冕冠军。"
    ),
    Exercise(
        id = "u252_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Berat bersih sebungkus biskuit ini adalah dua ratus gram.",
        targetHanzi = "这包 饼干 的 净 含量 是 两百 克",
        targetPinyin = "Zhèbāo bǐnggān de jìng hánliàng shì liǎngbǎi kè",
        wordChips = listOf("这包:Zhèbāo", "饼干:bǐnggān", "的:de", "净:jìng", "含量:hánliàng", "是:shì", "两百:liǎngbǎi", "克:kè"),
        correctAnswer = "这包,饼干,的,净,含量,是,两百,克",
        audioToSpeak = "这包饼干的净含量是两百克。"
    )
)

val bab252Stage6Part2Exercises = listOf(
    Exercise(
        id = "u252_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "击败",
        targetPinyin = "jībài",
        targetTranslation = "mengalahkan",
        correctAnswer = "mengalahkan",
        audioToSpeak = "击败",
        pictureOptions = listOf(
            PictureOption("u252_s6_p2_p1_1", "mengalahkan", "", R.drawable.art_edu_study, true),
            PictureOption("u252_s6_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u252_s6_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u252_s6_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u252_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "净",
        targetPinyin = "jìng",
        targetTranslation = "bersih / neto / hanya",
        correctAnswer = "bersih / neto / hanya",
        audioToSpeak = "净",
        pictureOptions = listOf(
            PictureOption("u252_s6_p2_p2_1", "bersih / neto / hanya", "", R.drawable.art_tour_travel, true),
            PictureOption("u252_s6_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u252_s6_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u252_s6_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u252_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s6_p2_q3_1", "击败", "jībài", "mengalahkan"),
            MatchPairItem("u252_s6_p2_q3_2", "净", "jìng", "bersih / neto / hanya"),
            MatchPairItem("u252_s6_p2_q3_3", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s6_p2_q3_4", "监督", "jiāndū", "mengawasi")
        )
    ),
    Exercise(
        id = "u252_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalahkan",
        sentenceWithBlank = "击败 (________)",
        targetHanzi = "击败",
        targetPinyin = "jībài",
        correctAnswer = "jibai",
        keyboardKeys = listOf("j", "i", "b", "a", "e", "o", "u", "d", "g", "h", "l", "m"),
        audioToSpeak = "击败"
    ),
    Exercise(
        id = "u252_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersih / neto / hanya",
        sentenceWithBlank = "净 (________)",
        targetHanzi = "净",
        targetPinyin = "jìng",
        correctAnswer = "jing",
        keyboardKeys = listOf("j", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "净"
    ),
    Exercise(
        id = "u252_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "胜败 乃 兵家 常事 别 气馁 继续 加油",
        targetPinyin = "Shèngbài nǎi bīngjiā chángshì bié qìněi jìxù jiāyóu",
        targetTranslation = "Menang kalah hal biasa, jangan berkecil hati terus semangat.",
        options = listOf(
            "Menang kalah hal biasa, jangan berkecil hati terus semangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menang kalah hal biasa, jangan berkecil hati terus semangat.",
        audioToSpeak = "胜败乃兵家常事别气馁继续加油。"
    ),
    Exercise(
        id = "u252_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 凭借 稳定 发挥 成功 击败 了 对手",
        targetPinyin = "Tā píngjiè wěndìng fāhuī chénggōng jībài le duìshǒu",
        targetTranslation = "Berkat performa stabil, dia berhasil mengalahkan lawannya.",
        options = listOf(
            "Berkat performa stabil, dia berhasil mengalahkan lawannya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berkat performa stabil, dia berhasil mengalahkan lawannya.",
        audioToSpeak = "她凭借稳定发挥成功击败了对手。"
    ),
    Exercise(
        id = "u252_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "胜败 乃 兵家 常事 别 气馁 继续 加油",
        targetPinyin = "Shèngbài nǎi bīngjiā chángshì bié qìněi jìxù jiāyóu",
        targetTranslation = "Menang kalah hal biasa, jangan berkecil hati terus semangat.",
        sentenceWithBlank = "Menang kalah hal biasa, jangan berkecil hati terus semangat. (arti 击败 = ________)",
        options = listOf("mengalahkan", "memantau", "mengawasi", "transparan"),
        correctAnswer = "mengalahkan",
        audioToSpeak = "胜败乃兵家常事别气馁继续加油。"
    ),
    Exercise(
        id = "u252_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menang kalah hal biasa, jangan berkecil hati terus semangat.",
        targetHanzi = "胜败 乃 兵家 常事 别 气馁 继续 加油",
        targetPinyin = "Shèngbài nǎi bīngjiā chángshì bié qìněi jìxù jiāyóu",
        wordChips = listOf("胜败:Shèngbài", "乃:nǎi", "兵家:bīngjiā", "常事:chángshì", "别:bié", "气馁:qìněi", "继续:jìxù", "加油:jiāyóu"),
        correctAnswer = "胜败,乃,兵家,常事,别,气馁,继续,加油",
        illustrationRes = 0,
        audioToSpeak = "胜败乃兵家常事别气馁继续加油。"
    ),
    Exercise(
        id = "u252_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Berkat performa stabil, dia berhasil mengalahkan lawannya.",
        targetHanzi = "她 凭借 稳定 发挥 成功 击败 了 对手",
        targetPinyin = "Tā píngjiè wěndìng fāhuī chénggōng jībài le duìshǒu",
        wordChips = listOf("她:Tā", "凭借:píngjiè", "稳定:wěndìng", "发挥:fāhuī", "成功:chénggōng", "击败:jībài", "了:le", "对手:duìshǒu"),
        correctAnswer = "她,凭借,稳定,发挥,成功,击败,了,对手",
        audioToSpeak = "她凭借稳定发挥成功击败了对手。"
    )
)
