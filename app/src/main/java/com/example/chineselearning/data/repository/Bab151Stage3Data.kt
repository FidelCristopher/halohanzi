package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab151Stage3Part1Exercises = listOf(
    Exercise(
        id = "u151_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家都很自觉。",
        targetPinyin = "Dàjiā dōu hěn zìjué.",
        targetTranslation = "Semua orang sangat sadar diri.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("自觉。:zìjué.", "很:hěn", "大家:Dàjiā", "都:dōu"),
        correctAnswer = "大家,都,很,自觉。",
        audioToSpeak = "大家都很自觉。"
    ),
    Exercise(
        id = "u151_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请确认一下时间。",
        targetPinyin = "Qǐng quèrèn yíxià shíjiān.",
        targetTranslation = "Tolong konfirmasi waktunya sebentar.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("时间。:shíjiān.", "确认:quèrèn", "一下:yíxià", "请:Qǐng"),
        correctAnswer = "请,确认,一下,时间。",
        audioToSpeak = "请确认一下时间。"
    ),
    Exercise(
        id = "u151_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家都很自觉。",
        targetPinyin = "Dàjiā dōu hěn zìjué.",
        targetTranslation = "Semua orang sangat sadar diri.",
        sentenceWithBlank = "____ 都 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "自觉。:zìjué.", "很:hěn", "都:dōu"),
        correctAnswer = "大家,自觉。",
        audioToSpeak = "大家都很自觉。"
    ),
    Exercise(
        id = "u151_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请确认一下时间。",
        targetPinyin = "Qǐng quèrèn yíxià shíjiān.",
        targetTranslation = "Tolong konfirmasi waktunya sebentar.",
        sentenceWithBlank = "____ 确认 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "时间。:shíjiān.", "确认:quèrèn", "一下:yíxià"),
        correctAnswer = "请,时间。",
        audioToSpeak = "请确认一下时间。"
    ),
    Exercise(
        id = "u151_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自觉",
        targetPinyin = "zìjué",
        targetTranslation = "Sadar diri / berinisiatif",
        correctAnswer = "Sadar diri / berinisiatif",
        audioToSpeak = "自觉",
        pictureOptions = listOf(
            PictureOption("u151_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u151_s3_p1_opt1_1", "Sadar diri / berinisiatif", "", R.drawable.art_person_single, true),
            PictureOption("u151_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u151_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u151_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认",
        targetPinyin = "rèn",
        targetTranslation = "Mengenali",
        correctAnswer = "Mengenali",
        audioToSpeak = "认",
        pictureOptions = listOf(
            PictureOption("u151_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u151_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u151_s3_p1_opt2_1", "Mengenali", "", R.drawable.art_pos_right, true),
            PictureOption("u151_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u151_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确认",
        targetPinyin = "quèrèn",
        targetTranslation = "Mengonfirmasi",
        correctAnswer = "Mengonfirmasi",
        audioToSpeak = "确认",
        pictureOptions = listOf(
            PictureOption("u151_s3_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u151_s3_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u151_s3_p1_q3_pc1_opt4", "Mengonfirmasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u151_s3_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u151_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s3_p1_m3_1", "自觉", "zìjué", "Sadar diri / berinisiatif"),
            MatchPairItem("u151_s3_p1_m3_2", "认", "rèn", "Mengenali"),
            MatchPairItem("u151_s3_p1_m3_3", "确认", "quèrèn", "Mengonfirmasi")
        )
    ),

    Exercise(
        id = "u151_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sadar diri / berinisiatif",
        sentenceWithBlank = "自觉 (________)",
        targetHanzi = "自觉",
        targetPinyin = "zìjué",
        correctAnswer = "zijue",
        keyboardKeys = listOf("z", "i", "j", "u", "e", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "自觉"
    ),

    Exercise(
        id = "u151_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengenali",
        sentenceWithBlank = "认 (________)",
        targetHanzi = "认",
        targetPinyin = "rèn",
        correctAnswer = "ren",
        keyboardKeys = listOf("r", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "认"
    ),

    Exercise(
        id = "u151_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 都 很 自觉。",
        targetPinyin = "Dàjiā dōu hěn zìjué.",
        targetTranslation = "Semua orang sangat sadar diri.",
        correctAnswer = "Semua orang sangat sadar diri.",
        audioToSpeak = "大家都很自觉。",
        options = listOf(
            "Semua orang sangat sadar diri.",
            "Kenangan masa kecil membuat hati hangat.",
            "Tolong konfirmasi waktunya sebentar.",
            "Saya hampir tidak mengenalinya."
        )
    ),

    Exercise(
        id = "u151_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 确认 一下 时间。",
        targetPinyin = "Qǐng quèrèn yíxià shíjiān.",
        targetTranslation = "Tolong konfirmasi waktunya sebentar.",
        correctAnswer = "Tolong konfirmasi waktunya sebentar.",
        illustrationRes = 0,
        audioToSpeak = "请确认一下时间。",
        options = listOf(
            "Tolong konfirmasi waktunya sebentar.",
            "Tolong daftarkan informasi dulu.",
            "Saya sudah mendaftar akun baru.",
            "Buku sejarah mencatat peristiwa ini."
        )
    ),

    Exercise(
        id = "u151_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang sangat sadar diri.",
        targetHanzi = "大家 都 很 自觉。",
        targetPinyin = "Dàjiā dōu hěn zìjué.",
        wordChips = listOf("自觉。:zìjué.", "很:hěn", "大家:Dàjiā", "都:dōu"),
        correctAnswer = "大家,都,很,自觉。",
        illustrationRes = 0,
        audioToSpeak = "大家都很自觉。"
    ),

    Exercise(
        id = "u151_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong konfirmasi waktunya sebentar.",
        targetHanzi = "请 确认 一下 时间。",
        targetPinyin = "Qǐng quèrèn yíxià shíjiān.",
        wordChips = listOf("时间。:shíjiān.", "确认:quèrèn", "一下:yíxià", "请:Qǐng"),
        correctAnswer = "请,确认,一下,时间。",
        audioToSpeak = "请确认一下时间。"
    )
)

val bab151Stage3Part2Exercises = listOf(
    Exercise(
        id = "u151_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认",
        targetPinyin = "rèn",
        targetTranslation = "Mengenali",
        correctAnswer = "Mengenali",
        audioToSpeak = "认",
        pictureOptions = listOf(
            PictureOption("u151_s3_p2_opt1_1", "Mengenali", "", R.drawable.art_pos_right, true),
            PictureOption("u151_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u151_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u151_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u151_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确认",
        targetPinyin = "quèrèn",
        targetTranslation = "Mengonfirmasi",
        correctAnswer = "Mengonfirmasi",
        audioToSpeak = "确认",
        pictureOptions = listOf(
            PictureOption("u151_s3_p2_opt2_1", "Mengonfirmasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u151_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u151_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u151_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u151_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自觉",
        targetPinyin = "zìjué",
        targetTranslation = "Sadar diri / berinisiatif",
        correctAnswer = "Sadar diri / berinisiatif",
        audioToSpeak = "自觉",
        pictureOptions = listOf(
            PictureOption("u151_s3_p2_q3_pc1_opt4", "Sadar diri / berinisiatif", "", R.drawable.art_person_single, true),
            PictureOption("u151_s3_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u151_s3_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u151_s3_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u151_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s3_p2_m3_1", "自觉", "zìjué", "Sadar diri / berinisiatif"),
            MatchPairItem("u151_s3_p2_m3_2", "认", "rèn", "Mengenali"),
            MatchPairItem("u151_s3_p2_m3_3", "确认", "quèrèn", "Mengonfirmasi")
        )
    ),

    Exercise(
        id = "u151_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengenali",
        sentenceWithBlank = "认 (________)",
        targetHanzi = "认",
        targetPinyin = "rèn",
        correctAnswer = "ren",
        keyboardKeys = listOf("r", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "认"
    ),

    Exercise(
        id = "u151_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengonfirmasi",
        sentenceWithBlank = "确认 (________)",
        targetHanzi = "确认",
        targetPinyin = "quèrèn",
        correctAnswer = "queren",
        keyboardKeys = listOf("q", "u", "e", "r", "n", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "确认"
    ),

    Exercise(
        id = "u151_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 差点 没 认 出 他来。",
        targetPinyin = "Wǒ chàdiǎn méi rèn chū tālái.",
        targetTranslation = "Saya hampir tidak mengenalinya.",
        correctAnswer = "Saya hampir tidak mengenalinya.",
        audioToSpeak = "我差点没认出他来。",
        options = listOf(
            "Saya hampir tidak mengenalinya.",
            "Semua orang sangat sadar diri.",
            "Tolong konfirmasi waktunya sebentar.",
            "Kita harus sadar diri mematuhi aturan lalu lintas."
        )
    ),

    Exercise(
        id = "u151_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 自觉 遵守 交通 规则。",
        targetPinyin = "Wǒmen yào zìjué zūnshǒu jiāotōng guīzé.",
        targetTranslation = "Kita harus sadar diri mematuhi aturan lalu lintas.",
        correctAnswer = "Kita harus sadar diri mematuhi aturan lalu lintas.",
        illustrationRes = 0,
        audioToSpeak = "我们要自觉遵守交通规则。",
        options = listOf(
            "Kita harus sadar diri mematuhi aturan lalu lintas.",
            "Saya sudah mendaftar akun baru.",
            "Buku sejarah mencatat peristiwa ini.",
            "Masuk gedung perlu mendaftar di resepsionis."
        )
    ),

    Exercise(
        id = "u151_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya hampir tidak mengenalinya.",
        targetHanzi = "我 差点 没 认 出 他来。",
        targetPinyin = "Wǒ chàdiǎn méi rèn chū tālái.",
        wordChips = listOf("出:chū", "差点:chàdiǎn", "我:Wǒ", "没:méi", "认:rèn", "他来。:tālái."),
        correctAnswer = "我,差点,没,认,出,他来。",
        illustrationRes = 0,
        audioToSpeak = "我差点没认出他来。"
    ),

    Exercise(
        id = "u151_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus sadar diri mematuhi aturan lalu lintas.",
        targetHanzi = "我们 要 自觉 遵守 交通 规则。",
        targetPinyin = "Wǒmen yào zìjué zūnshǒu jiāotōng guīzé.",
        wordChips = listOf("交通:jiāotōng", "自觉:zìjué", "我们:Wǒmen", "要:yào", "规则。:guīzé.", "遵守:zūnshǒu"),
        correctAnswer = "我们,要,自觉,遵守,交通,规则。",
        audioToSpeak = "我们要自觉遵守交通规则。"
    )
)
