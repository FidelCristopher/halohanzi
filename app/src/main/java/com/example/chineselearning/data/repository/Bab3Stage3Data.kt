package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 3: Angka 5 & Kata Satuan
 * Kosakata: 五 (wǔ), 个 (gè)
 */

val bab3Stage3Part1Exercises = listOf(
    Exercise(
        id = "u3_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "五",
        targetPinyin = "wǔ",
        targetTranslation = "lima",
        correctAnswer = "lima",
        audioToSpeak = "五",
        pictureOptions = listOf(
            PictureOption("u3_s3_p1_p1_1", "lima", "", R.drawable.art_work_clipboard, true),
            PictureOption("u3_s3_p1_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u3_s3_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u3_s3_p1_p1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u3_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个",
        targetPinyin = "gè",
        targetTranslation = "buah / orang (kata satuan)",
        correctAnswer = "buah / orang (kata satuan)",
        audioToSpeak = "个",
        pictureOptions = listOf(
            PictureOption("u3_s3_p1_p2_1", "buah / orang (kata satuan)", "", R.drawable.art_food_tomato, true),
            PictureOption("u3_s3_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u3_s3_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u3_s3_p1_p2_4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u3_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s3_p1_q3_1", "五", "wǔ", "lima"),
            MatchPairItem("u3_s3_p1_q3_2", "个", "gè", "buah / orang (kata satuan)"),
            MatchPairItem("u3_s3_p1_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s3_p1_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lima",
        sentenceWithBlank = "五 (________)",
        targetHanzi = "五",
        targetPinyin = "wǔ",
        correctAnswer = "wu",
        keyboardKeys = listOf("w", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "五"
    ),
    Exercise(
        id = "u3_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buah / orang (kata satuan)",
        sentenceWithBlank = "个 (________)",
        targetHanzi = "个",
        targetPinyin = "gè",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "个"
    ),
    Exercise(
        id = "u3_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买 五 个",
        targetPinyin = "Wǒ mǎi wǔ gè",
        targetTranslation = "Saya beli lima buah.",
        options = listOf(
            "Saya beli lima buah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya beli lima buah.",
        audioToSpeak = "我买五个。"
    ),
    Exercise(
        id = "u3_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 一 个 好人",
        targetPinyin = "Tā shì yí gè hǎorén",
        targetTranslation = "Dia adalah orang yang baik.",
        options = listOf(
            "Dia adalah orang yang baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia adalah orang yang baik.",
        audioToSpeak = "他是一个好人。"
    ),
    Exercise(
        id = "u3_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 买 五 个",
        targetPinyin = "Wǒ mǎi wǔ gè",
        targetTranslation = "Saya beli lima buah.",
        sentenceWithBlank = "Saya beli lima buah. (arti 五 = ________)",
        options = listOf("lima", "satu", "dua", "tiga"),
        correctAnswer = "lima",
        audioToSpeak = "我买五个。"
    ),
    Exercise(
        id = "u3_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya beli lima buah.",
        targetHanzi = "我 买 五 个",
        targetPinyin = "Wǒ mǎi wǔ gè",
        wordChips = listOf("我:Wǒ", "买:mǎi", "五:wǔ", "个:gè"),
        correctAnswer = "我,买,五,个",
        illustrationRes = 0,
        audioToSpeak = "我买五个。"
    ),
    Exercise(
        id = "u3_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia adalah orang yang baik.",
        targetHanzi = "他 是 一 个 好人",
        targetPinyin = "Tā shì yí gè hǎorén",
        wordChips = listOf("他:Tā", "是:shì", "一:yí", "个:gè", "好人:hǎorén"),
        correctAnswer = "他,是,一,个,好人",
        audioToSpeak = "他是一个好人。"
    )
)

val bab3Stage3Part2Exercises = listOf(
    Exercise(
        id = "u3_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "五",
        targetPinyin = "wǔ",
        targetTranslation = "lima",
        correctAnswer = "lima",
        audioToSpeak = "五",
        pictureOptions = listOf(
            PictureOption("u3_s3_p2_p1_1", "lima", "", R.drawable.art_tour_travel, true),
            PictureOption("u3_s3_p2_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u3_s3_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u3_s3_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u3_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个",
        targetPinyin = "gè",
        targetTranslation = "buah / orang (kata satuan)",
        correctAnswer = "buah / orang (kata satuan)",
        audioToSpeak = "个",
        pictureOptions = listOf(
            PictureOption("u3_s3_p2_p2_1", "buah / orang (kata satuan)", "", R.drawable.art_food_tomato, true),
            PictureOption("u3_s3_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u3_s3_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u3_s3_p2_p2_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u3_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s3_p2_q3_1", "五", "wǔ", "lima"),
            MatchPairItem("u3_s3_p2_q3_2", "个", "gè", "buah / orang (kata satuan)"),
            MatchPairItem("u3_s3_p2_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s3_p2_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lima",
        sentenceWithBlank = "五 (________)",
        targetHanzi = "五",
        targetPinyin = "wǔ",
        correctAnswer = "wu",
        keyboardKeys = listOf("w", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "五"
    ),
    Exercise(
        id = "u3_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buah / orang (kata satuan)",
        sentenceWithBlank = "个 (________)",
        targetHanzi = "个",
        targetPinyin = "gè",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "个"
    ),
    Exercise(
        id = "u3_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请帮 我 拿 五 个 苹果",
        targetPinyin = "Qǐngbāng wǒ ná wǔ gè píngguǒ",
        targetTranslation = "Tolong ambilkan saya lima buah apel.",
        options = listOf(
            "Tolong ambilkan saya lima buah apel.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong ambilkan saya lima buah apel.",
        audioToSpeak = "请帮我拿五个苹果。"
    ),
    Exercise(
        id = "u3_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 宿舍 一共 住着 五个 人",
        targetPinyin = "Wǒmen sùshè yígòng zhùzhe wǔgè rén",
        targetTranslation = "Di asrama kami total tinggal lima orang.",
        options = listOf(
            "Di asrama kami total tinggal lima orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di asrama kami total tinggal lima orang.",
        audioToSpeak = "我们宿舍一共住着五个人。"
    ),
    Exercise(
        id = "u3_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请帮 我 拿 五 个 苹果",
        targetPinyin = "Qǐngbāng wǒ ná wǔ gè píngguǒ",
        targetTranslation = "Tolong ambilkan saya lima buah apel.",
        sentenceWithBlank = "Tolong ambilkan saya lima buah apel. (arti 五 = ________)",
        options = listOf("lima", "satu", "dua", "tiga"),
        correctAnswer = "lima",
        audioToSpeak = "请帮我拿五个苹果。"
    ),
    Exercise(
        id = "u3_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong ambilkan saya lima buah apel.",
        targetHanzi = "请帮 我 拿 五 个 苹果",
        targetPinyin = "Qǐngbāng wǒ ná wǔ gè píngguǒ",
        wordChips = listOf("请帮:Qǐngbāng", "我:wǒ", "拿:ná", "五:wǔ", "个:gè", "苹果:píngguǒ"),
        correctAnswer = "请帮,我,拿,五,个,苹果",
        illustrationRes = 0,
        audioToSpeak = "请帮我拿五个苹果。"
    ),
    Exercise(
        id = "u3_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di asrama kami total tinggal lima orang.",
        targetHanzi = "我们 宿舍 一共 住着 五个 人",
        targetPinyin = "Wǒmen sùshè yígòng zhùzhe wǔgè rén",
        wordChips = listOf("我们:Wǒmen", "宿舍:sùshè", "一共:yígòng", "住着:zhùzhe", "五个:wǔgè", "人:rén"),
        correctAnswer = "我们,宿舍,一共,住着,五个,人",
        audioToSpeak = "我们宿舍一共住着五个人。"
    )
)
