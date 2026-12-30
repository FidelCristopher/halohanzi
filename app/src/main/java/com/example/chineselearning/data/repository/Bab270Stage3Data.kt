package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 270 - Stage 3: Berputar, Memutar & Berbalik Badan
 * Kosakata: 旋转 (xuánzhuǎn), 转动 (zhuàndòng), 转身 (zhuǎnshēn)
 */

val bab270Stage3Part1Exercises = listOf(
    Exercise(
        id = "u270_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "游乐园的旋转木马亮起了温暖的灯光",
        targetPinyin = "Yóulèyuán de xuánzhuǎn mùmǎ liàngqǐle wēnnuǎnde dēngguāng",
        targetTranslation = "Komidi putar di taman hiburan menyalakan lampu-lampu hangat.",
        dialogueSpeakerText = "风吹过山坡巨大的风车缓缓转动起来",
        dialogueSpeakerPinyin = "Fēng chuīguò shānpō jùdàde fēngchē huǎnhuǎn zhuàndòng qǐlái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("游乐园:Yóulèyuán", "旋转:xuánzhuǎn", "灯光:dēngguāng", "温暖的:wēnnuǎnde", "亮起了:liàngqǐle", "木马:mùmǎ", "的:de"),
        correctAnswer = "游乐园,的,旋转,木马,亮起了,温暖的,灯光",
        audioToSpeak = "游乐园的旋转木马亮起了温暖的灯光。"
    ),
    Exercise(
        id = "u270_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "风吹过山坡巨大的风车缓缓转动起来",
        targetPinyin = "Fēng chuīguò shānpō jùdàde fēngchē huǎnhuǎn zhuàndòng qǐlái",
        targetTranslation = "Angin bertiup melewati bukit, kincir angin raksasa berputar pelan.",
        dialogueSpeakerText = "游乐园的旋转木马亮起了温暖的灯光",
        dialogueSpeakerPinyin = "Yóulèyuán de xuánzhuǎn mùmǎ liàngqǐle wēnnuǎnde dēngguāng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("起来:qǐlái", "风车:fēngchē", "转动:zhuàndòng", "巨大的:jùdàde", "山坡:shānpō", "吹过:chuīguò", "风:Fēng", "缓缓:huǎnhuǎn"),
        correctAnswer = "风,吹过,山坡,巨大的,风车,缓缓,转动,起来",
        audioToSpeak = "风吹过山坡巨大的风车缓缓转动起来。"
    ),
    Exercise(
        id = "u270_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "游乐园的旋转木马亮起了温暖的灯光",
        targetPinyin = "Yóulèyuán de xuánzhuǎn mùmǎ liàngqǐle wēnnuǎnde dēngguāng",
        targetTranslation = "Komidi putar di taman hiburan menyalakan lampu-lampu hangat.",
        sentenceWithBlank = "____ 的 旋转 木马 亮起了 温暖的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("游乐园:Yóulèyuán", "灯光:dēngguāng", "旋转:xuánzhuǎn", "温暖的:wēnnuǎnde"),
        correctAnswer = "游乐园,灯光",
        audioToSpeak = "游乐园的旋转木马亮起了温暖的灯光。"
    ),
    Exercise(
        id = "u270_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "风吹过山坡巨大的风车缓缓转动起来",
        targetPinyin = "Fēng chuīguò shānpō jùdàde fēngchē huǎnhuǎn zhuàndòng qǐlái",
        targetTranslation = "Angin bertiup melewati bukit, kincir angin raksasa berputar pelan.",
        sentenceWithBlank = "____ 吹过 山坡 巨大的 风车 缓缓 转动 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("风:Fēng", "起来:qǐlái", "风车:fēngchē", "转动:zhuàndòng"),
        correctAnswer = "风,起来",
        audioToSpeak = "风吹过山坡巨大的风车缓缓转动起来。"
    ),
    Exercise(
        id = "u270_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旋转",
        targetPinyin = "xuánzhuǎn",
        targetTranslation = "berputar melingkar",
        correctAnswer = "berputar melingkar",
        audioToSpeak = "旋转",
        pictureOptions = listOf(
            PictureOption("u270_s3_p1_p1_1", "berputar melingkar", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u270_s3_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u270_s3_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u270_s3_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u270_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转动",
        targetPinyin = "zhuàndòng",
        targetTranslation = "memutar / berputar",
        correctAnswer = "memutar / berputar",
        audioToSpeak = "转动",
        pictureOptions = listOf(
            PictureOption("u270_s3_p1_p2_1", "memutar / berputar", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s3_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u270_s3_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u270_s3_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u270_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s3_p1_q3_pc1_opt1", "mengoptimalkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s3_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u270_s3_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u270_s3_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u270_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s3_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u270_s3_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u270_s3_p1_q3_pc2_opt4", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true),
            PictureOption("u270_s3_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u270_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s3_p1_q3_1", "旋转", "xuánzhuǎn", "berputar melingkar"),
            MatchPairItem("u270_s3_p1_q3_2", "转动", "zhuàndòng", "memutar / berputar"),
            MatchPairItem("u270_s3_p1_q3_3", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s3_p1_q3_4", "进化", "jìnhuà", "evolusi / berkembang maju")
        )
    ),
    Exercise(
        id = "u270_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berputar melingkar",
        sentenceWithBlank = "旋转 (________)",
        targetHanzi = "旋转",
        targetPinyin = "xuánzhuǎn",
        correctAnswer = "xuanzhuan",
        keyboardKeys = listOf("x", "u", "a", "n", "z", "h", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "旋转"
    ),
    Exercise(
        id = "u270_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memutar / berputar",
        sentenceWithBlank = "转动 (________)",
        targetHanzi = "转动",
        targetPinyin = "zhuàndòng",
        correctAnswer = "zhuandong",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "d", "o", "g", "e", "i", "b", "j"),
        audioToSpeak = "转动"
    ),
    Exercise(
        id = "u270_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "游乐园 的 旋转 木马 亮起了 温暖的 灯光",
        targetPinyin = "Yóulèyuán de xuánzhuǎn mùmǎ liàngqǐle wēnnuǎnde dēngguāng",
        targetTranslation = "Komidi putar di taman hiburan menyalakan lampu-lampu hangat.",
        options = listOf(
            "Komidi putar di taman hiburan menyalakan lampu-lampu hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Komidi putar di taman hiburan menyalakan lampu-lampu hangat.",
        audioToSpeak = "游乐园的旋转木马亮起了温暖的灯光。"
    ),
    Exercise(
        id = "u270_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "风 吹过 山坡 巨大的 风车 缓缓 转动 起来",
        targetPinyin = "Fēng chuīguò shānpō jùdàde fēngchē huǎnhuǎn zhuàndòng qǐlái",
        targetTranslation = "Angin bertiup melewati bukit, kincir angin raksasa berputar pelan.",
        options = listOf(
            "Angin bertiup melewati bukit, kincir angin raksasa berputar pelan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Angin bertiup melewati bukit, kincir angin raksasa berputar pelan.",
        audioToSpeak = "风吹过山坡巨大的风车缓缓转动起来。"
    ),
    Exercise(
        id = "u270_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "游乐园 的 旋转 木马 亮起了 温暖的 灯光",
        targetPinyin = "Yóulèyuán de xuánzhuǎn mùmǎ liàngqǐle wēnnuǎnde dēngguāng",
        targetTranslation = "Komidi putar di taman hiburan menyalakan lampu-lampu hangat.",
        sentenceWithBlank = "Arti dari 「旋转」 adalah ________.",
        options = listOf("sangat besar", "evolusi", "berputar melingkar", "mengoptimalkan"),
        correctAnswer = "berputar melingkar",
        audioToSpeak = "游乐园的旋转木马亮起了温暖的灯光。"
    ),
    Exercise(
        id = "u270_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komidi putar di taman hiburan menyalakan lampu-lampu hangat.",
        targetHanzi = "游乐园 的 旋转 木马 亮起了 温暖的 灯光",
        targetPinyin = "Yóulèyuán de xuánzhuǎn mùmǎ liàngqǐle wēnnuǎnde dēngguāng",
        wordChips = listOf("游乐园:Yóulèyuán", "旋转:xuánzhuǎn", "灯光:dēngguāng", "温暖的:wēnnuǎnde", "亮起了:liàngqǐle", "木马:mùmǎ", "的:de"),
        correctAnswer = "游乐园,的,旋转,木马,亮起了,温暖的,灯光",
        illustrationRes = 0,
        audioToSpeak = "游乐园的旋转木马亮起了温暖的灯光。"
    ),
    Exercise(
        id = "u270_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Angin bertiup melewati bukit, kincir angin raksasa berputar pelan.",
        targetHanzi = "风 吹过 山坡 巨大的 风车 缓缓 转动 起来",
        targetPinyin = "Fēng chuīguò shānpō jùdàde fēngchē huǎnhuǎn zhuàndòng qǐlái",
        wordChips = listOf("起来:qǐlái", "风车:fēngchē", "转动:zhuàndòng", "巨大的:jùdàde", "山坡:shānpō", "吹过:chuīguò", "风:Fēng", "缓缓:huǎnhuǎn"),
        correctAnswer = "风,吹过,山坡,巨大的,风车,缓缓,转动,起来",
        audioToSpeak = "风吹过山坡巨大的风车缓缓转动起来。"
    )
)

val bab270Stage3Part2Exercises = listOf(
    Exercise(
        id = "u270_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转动",
        targetPinyin = "zhuàndòng",
        targetTranslation = "memutar / berputar",
        correctAnswer = "memutar / berputar",
        audioToSpeak = "转动",
        pictureOptions = listOf(
            PictureOption("u270_s3_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u270_s3_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u270_s3_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u270_s3_p2_p1_1", "memutar / berputar", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u270_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转身",
        targetPinyin = "zhuǎnshēn",
        targetTranslation = "berbalik badan",
        correctAnswer = "berbalik badan",
        audioToSpeak = "转身",
        pictureOptions = listOf(
            PictureOption("u270_s3_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u270_s3_p2_p2_1", "berbalik badan", "", R.drawable.art_person_single, true),
            PictureOption("u270_s3_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u270_s3_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u270_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s3_p2_q3_pc1_opt1", "mengoptimalkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s3_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u270_s3_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u270_s3_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u270_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s3_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u270_s3_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u270_s3_p2_q3_pc2_opt4", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true),
            PictureOption("u270_s3_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u270_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s3_p2_q3_1", "转动", "zhuàndòng", "memutar / berputar"),
            MatchPairItem("u270_s3_p2_q3_2", "转身", "zhuǎnshēn", "berbalik badan"),
            MatchPairItem("u270_s3_p2_q3_3", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s3_p2_q3_4", "进化", "jìnhuà", "evolusi / berkembang maju")
        )
    ),
    Exercise(
        id = "u270_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memutar / berputar",
        sentenceWithBlank = "转动 (________)",
        targetHanzi = "转动",
        targetPinyin = "zhuàndòng",
        correctAnswer = "zhuandong",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "d", "o", "g", "e", "i", "b", "j"),
        audioToSpeak = "转动"
    ),
    Exercise(
        id = "u270_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbalik badan",
        sentenceWithBlank = "转身 (________)",
        targetHanzi = "转身",
        targetPinyin = "zhuǎnshēn",
        correctAnswer = "zhuanshen",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "s", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "转身"
    ),
    Exercise(
        id = "u270_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听到 有人叫 自己 名字 他 立刻 转身 微笑",
        targetPinyin = "Tīngdào yǒurénjiào zìjǐ míngzi tā lìkè zhuǎnshēn wēixiào",
        targetTranslation = "Mendengar ada yang memanggil namanya, dia langsung berbalik tersenyum.",
        options = listOf(
            "Mendengar ada yang memanggil namanya, dia langsung berbalik tersenyum.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mendengar ada yang memanggil namanya, dia langsung berbalik tersenyum.",
        audioToSpeak = "听到有人叫自己名字他立刻转身微笑。"
    ),
    Exercise(
        id = "u270_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "轻轻 转动 门把手 门 就 顺利 打开 了",
        targetPinyin = "Qīngqīng zhuàndòng ménbǎshǒu mén jiù shùnlì dǎkāi le",
        targetTranslation = "Putar pegangan pintu pelan-pelan, pintu langsung terbuka lancar.",
        options = listOf(
            "Putar pegangan pintu pelan-pelan, pintu langsung terbuka lancar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Putar pegangan pintu pelan-pelan, pintu langsung terbuka lancar.",
        audioToSpeak = "轻轻转动门把手门就顺利打开了。"
    ),
    Exercise(
        id = "u270_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "听到 有人叫 自己 名字 他 立刻 转身 微笑",
        targetPinyin = "Tīngdào yǒurénjiào zìjǐ míngzi tā lìkè zhuǎnshēn wēixiào",
        targetTranslation = "Mendengar ada yang memanggil namanya, dia langsung berbalik tersenyum.",
        sentenceWithBlank = "Arti dari 「转动」 adalah ________.",
        options = listOf("sangat besar", "mengoptimalkan", "evolusi", "memutar"),
        correctAnswer = "memutar",
        audioToSpeak = "听到有人叫自己名字他立刻转身微笑。"
    ),
    Exercise(
        id = "u270_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar ada yang memanggil namanya, dia langsung berbalik tersenyum.",
        targetHanzi = "听到 有人叫 自己 名字 他 立刻 转身 微笑",
        targetPinyin = "Tīngdào yǒurénjiào zìjǐ míngzi tā lìkè zhuǎnshēn wēixiào",
        wordChips = listOf("听到:Tīngdào", "名字:míngzi", "转身:zhuǎnshēn", "他:tā", "自己:zìjǐ", "有人叫:yǒurénjiào", "立刻:lìkè", "微笑:wēixiào"),
        correctAnswer = "听到,有人叫,自己,名字,他,立刻,转身,微笑",
        illustrationRes = 0,
        audioToSpeak = "听到有人叫自己名字他立刻转身微笑。"
    ),
    Exercise(
        id = "u270_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Putar pegangan pintu pelan-pelan, pintu langsung terbuka lancar.",
        targetHanzi = "轻轻 转动 门把手 门 就 顺利 打开 了",
        targetPinyin = "Qīngqīng zhuàndòng ménbǎshǒu mén jiù shùnlì dǎkāi le",
        wordChips = listOf("了:le", "转动:zhuàndòng", "顺利:shùnlì", "门:mén", "打开:dǎkāi", "门把手:ménbǎshǒu", "轻轻:Qīngqīng", "就:jiù"),
        correctAnswer = "轻轻,转动,门把手,门,就,顺利,打开,了",
        audioToSpeak = "轻轻转动门把手门就顺利打开了。"
    )
)
