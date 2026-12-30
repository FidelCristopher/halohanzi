package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 27 - Stage 2: Bunga & Burung
 * Kosakata: 花 (huā), 鸟 (niǎo)
 */

val bab27Stage2Part1Exercises = listOf(
    Exercise(
        id = "u27_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "阳台上的花开了",
        targetPinyin = "Yángtái shàngde huā kāi le",
        targetTranslation = "Bunga di balkon sudah mekar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("开:kāi", "上的:shàngde", "了:le", "花:huā", "阳台:Yángtái"),
        correctAnswer = "阳台,上的,花,开,了",
        audioToSpeak = "阳台上的花开了。"
    ),
    Exercise(
        id = "u27_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "树枝上停着两只鸟",
        targetPinyin = "Shùzhī shàng tíngzhe liǎngzhī niǎo",
        targetTranslation = "Di dahan pohon hinggap dua ekor burung.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("鸟:niǎo", "树枝:Shùzhī", "上:shàng", "停着:tíngzhe", "两只:liǎngzhī"),
        correctAnswer = "树枝,上,停着,两只,鸟",
        audioToSpeak = "树枝上停着两只鸟。"
    ),
    Exercise(
        id = "u27_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "阳台上的花开了",
        targetPinyin = "Yángtái shàngde huā kāi le",
        targetTranslation = "Bunga di balkon sudah mekar.",
        sentenceWithBlank = "____ 上的 花 开 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("阳台:Yángtái", "了:le", "开:kāi", "上的:shàngde"),
        correctAnswer = "阳台,了",
        audioToSpeak = "阳台上的花开了。"
    ),
    Exercise(
        id = "u27_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "树枝上停着两只鸟",
        targetPinyin = "Shùzhī shàng tíngzhe liǎngzhī niǎo",
        targetTranslation = "Di dahan pohon hinggap dua ekor burung.",
        sentenceWithBlank = "____ 上 停着 两只 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("树枝:Shùzhī", "鸟:niǎo", "上:shàng", "停着:tíngzhe"),
        correctAnswer = "树枝,鸟",
        audioToSpeak = "树枝上停着两只鸟。"
    ),
    Exercise(
        id = "u27_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花",
        targetPinyin = "huā",
        targetTranslation = "bunga",
        correctAnswer = "bunga",
        audioToSpeak = "花",
        pictureOptions = listOf(
            PictureOption("u27_s2_p1_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u27_s2_p1_p1_1", "bunga", "", R.drawable.art_nature_flower, true),
            PictureOption("u27_s2_p1_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u27_s2_p1_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u27_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鸟",
        targetPinyin = "niǎo",
        targetTranslation = "burung",
        correctAnswer = "burung",
        audioToSpeak = "鸟",
        pictureOptions = listOf(
            PictureOption("u27_s2_p1_p2_1", "burung", "", R.drawable.art_nature_bird, true),
            PictureOption("u27_s2_p1_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u27_s2_p1_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u27_s2_p1_p2_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u27_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        targetTranslation = "hobi",
        correctAnswer = "hobi",
        audioToSpeak = "爱好",
        pictureOptions = listOf(
            PictureOption("u27_s2_p1_q3_pc1_opt3", "hobi", "", R.drawable.art_emotion_like, true),
            PictureOption("u27_s2_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u27_s2_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u27_s2_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u27_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画",
        targetPinyin = "huà",
        targetTranslation = "melukis / lukisan",
        correctAnswer = "melukis / lukisan",
        audioToSpeak = "画",
        pictureOptions = listOf(
            PictureOption("u27_s2_p1_q3_pc2_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u27_s2_p1_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u27_s2_p1_q3_pc2_opt4", "melukis / lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u27_s2_p1_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u27_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u27_s2_p1_q3_1", "花", "huā", "bunga"),
            MatchPairItem("u27_s2_p1_q3_2", "鸟", "niǎo", "burung"),
            MatchPairItem("u27_s2_p1_q3_3", "爱好", "àihào", "hobi"),
            MatchPairItem("u27_s2_p1_q3_4", "画", "huà", "melukis / lukisan")
        )
    ),
    Exercise(
        id = "u27_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunga",
        sentenceWithBlank = "花 (________)",
        targetHanzi = "花",
        targetPinyin = "huā",
        correctAnswer = "hua",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "花"
    ),
    Exercise(
        id = "u27_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "burung",
        sentenceWithBlank = "鸟 (________)",
        targetHanzi = "鸟",
        targetPinyin = "niǎo",
        correctAnswer = "niao",
        keyboardKeys = listOf("n", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "鸟"
    ),
    Exercise(
        id = "u27_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "阳台 上的 花 开 了",
        targetPinyin = "Yángtái shàngde huā kāi le",
        targetTranslation = "Bunga di balkon sudah mekar.",
        options = listOf(
            "Bunga di balkon sudah mekar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bunga di balkon sudah mekar.",
        audioToSpeak = "阳台上的花开了。"
    ),
    Exercise(
        id = "u27_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "树枝 上 停着 两只 鸟",
        targetPinyin = "Shùzhī shàng tíngzhe liǎngzhī niǎo",
        targetTranslation = "Di dahan pohon hinggap dua ekor burung.",
        options = listOf(
            "Di dahan pohon hinggap dua ekor burung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dahan pohon hinggap dua ekor burung.",
        audioToSpeak = "树枝上停着两只鸟。"
    ),
    Exercise(
        id = "u27_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "阳台 上的 花 开 了",
        targetPinyin = "Yángtái shàngde huā kāi le",
        targetTranslation = "Bunga di balkon sudah mekar.",
        sentenceWithBlank = "________ di balkon sudah mekar.",
        options = listOf("hobi", "burung", "melukis", "bunga"),
        correctAnswer = "bunga",
        audioToSpeak = "阳台上的花开了。"
    ),
    Exercise(
        id = "u27_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bunga di balkon sudah mekar.",
        targetHanzi = "阳台 上的 花 开 了",
        targetPinyin = "Yángtái shàngde huā kāi le",
        wordChips = listOf("开:kāi", "上的:shàngde", "了:le", "花:huā", "阳台:Yángtái"),
        correctAnswer = "阳台,上的,花,开,了",
        illustrationRes = 0,
        audioToSpeak = "阳台上的花开了。"
    ),
    Exercise(
        id = "u27_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di dahan pohon hinggap dua ekor burung.",
        targetHanzi = "树枝 上 停着 两只 鸟",
        targetPinyin = "Shùzhī shàng tíngzhe liǎngzhī niǎo",
        wordChips = listOf("鸟:niǎo", "树枝:Shùzhī", "上:shàng", "停着:tíngzhe", "两只:liǎngzhī"),
        correctAnswer = "树枝,上,停着,两只,鸟",
        audioToSpeak = "树枝上停着两只鸟。"
    )
)

val bab27Stage2Part2Exercises = listOf(
    Exercise(
        id = "u27_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花",
        targetPinyin = "huā",
        targetTranslation = "bunga",
        correctAnswer = "bunga",
        audioToSpeak = "花",
        pictureOptions = listOf(
            PictureOption("u27_s2_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u27_s2_p2_p1_1", "bunga", "", R.drawable.art_nature_flower, true),
            PictureOption("u27_s2_p2_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u27_s2_p2_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u27_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鸟",
        targetPinyin = "niǎo",
        targetTranslation = "burung",
        correctAnswer = "burung",
        audioToSpeak = "鸟",
        pictureOptions = listOf(
            PictureOption("u27_s2_p2_p2_1", "burung", "", R.drawable.art_nature_bird, true),
            PictureOption("u27_s2_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u27_s2_p2_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u27_s2_p2_p2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u27_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        targetTranslation = "hobi",
        correctAnswer = "hobi",
        audioToSpeak = "爱好",
        pictureOptions = listOf(
            PictureOption("u27_s2_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u27_s2_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u27_s2_p2_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u27_s2_p2_q3_pc1_opt3", "hobi", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u27_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画",
        targetPinyin = "huà",
        targetTranslation = "melukis / lukisan",
        correctAnswer = "melukis / lukisan",
        audioToSpeak = "画",
        pictureOptions = listOf(
            PictureOption("u27_s2_p2_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u27_s2_p2_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u27_s2_p2_q3_pc2_opt1", "melukis / lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u27_s2_p2_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u27_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u27_s2_p2_q3_1", "花", "huā", "bunga"),
            MatchPairItem("u27_s2_p2_q3_2", "鸟", "niǎo", "burung"),
            MatchPairItem("u27_s2_p2_q3_3", "爱好", "àihào", "hobi"),
            MatchPairItem("u27_s2_p2_q3_4", "画", "huà", "melukis / lukisan")
        )
    ),
    Exercise(
        id = "u27_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunga",
        sentenceWithBlank = "花 (________)",
        targetHanzi = "花",
        targetPinyin = "huā",
        correctAnswer = "hua",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "花"
    ),
    Exercise(
        id = "u27_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "burung",
        sentenceWithBlank = "鸟 (________)",
        targetHanzi = "鸟",
        targetPinyin = "niǎo",
        correctAnswer = "niao",
        keyboardKeys = listOf("n", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "鸟"
    ),
    Exercise(
        id = "u27_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 到了 公园里 到处是 鲜艳 的花",
        targetPinyin = "Chūntiān dàole gōngyuánlǐ dàochùshì xiānyàn dehuā",
        targetTranslation = "Musim semi tiba, di taman penuh bunga berwarna cerah.",
        options = listOf(
            "Musim semi tiba, di taman penuh bunga berwarna cerah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim semi tiba, di taman penuh bunga berwarna cerah.",
        audioToSpeak = "春天到了公园里到处是鲜艳的花。"
    ),
    Exercise(
        id = "u27_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 窗外 小鸟的 叫声 特别 动听",
        targetPinyin = "Qīngchén chuāngwài xiǎoniǎode jiàoshēng tèbié dòngtīng",
        targetTranslation = "Pagi hari kicau burung kecil di luar jendela sangat merdu.",
        options = listOf(
            "Pagi hari kicau burung kecil di luar jendela sangat merdu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi hari kicau burung kecil di luar jendela sangat merdu.",
        audioToSpeak = "清晨窗外小鸟的叫声特别动听。"
    ),
    Exercise(
        id = "u27_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春天 到了 公园里 到处是 鲜艳 的花",
        targetPinyin = "Chūntiān dàole gōngyuánlǐ dàochùshì xiānyàn dehuā",
        targetTranslation = "Musim semi tiba, di taman penuh bunga berwarna cerah.",
        sentenceWithBlank = "Musim semi tiba, di taman penuh ________ berwarna cerah.",
        options = listOf("hobi", "burung", "bunga", "melukis"),
        correctAnswer = "bunga",
        audioToSpeak = "春天到了公园里到处是鲜艳的花。"
    ),
    Exercise(
        id = "u27_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi tiba, di taman penuh bunga berwarna cerah.",
        targetHanzi = "春天 到了 公园里 到处是 鲜艳 的花",
        targetPinyin = "Chūntiān dàole gōngyuánlǐ dàochùshì xiānyàn dehuā",
        wordChips = listOf("鲜艳:xiānyàn", "到处是:dàochùshì", "春天:Chūntiān", "公园里:gōngyuánlǐ", "的花:dehuā", "到了:dàole"),
        correctAnswer = "春天,到了,公园里,到处是,鲜艳,的花",
        illustrationRes = 0,
        audioToSpeak = "春天到了公园里到处是鲜艳的花。"
    ),
    Exercise(
        id = "u27_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pagi hari kicau burung kecil di luar jendela sangat merdu.",
        targetHanzi = "清晨 窗外 小鸟的 叫声 特别 动听",
        targetPinyin = "Qīngchén chuāngwài xiǎoniǎode jiàoshēng tèbié dòngtīng",
        wordChips = listOf("窗外:chuāngwài", "叫声:jiàoshēng", "特别:tèbié", "清晨:Qīngchén", "小鸟的:xiǎoniǎode", "动听:dòngtīng"),
        correctAnswer = "清晨,窗外,小鸟的,叫声,特别,动听",
        audioToSpeak = "清晨窗外小鸟的叫声特别动听。"
    )
)
