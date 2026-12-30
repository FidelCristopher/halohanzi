package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab229Stage2Part1Exercises = listOf(
    Exercise(
        id = "u229_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "发送邮件前请再编辑检查一遍文字",
        targetPinyin = "Fāsòng yóujiàn qián qǐng zài biānjí jiǎnchá yí biàn wénzì",
        targetTranslation = "Sebelum kirim email tolong edit dan cek teks sekali lagi.",
        dialogueSpeakerText = "他正在用电脑编写一个实用的小程序",
        dialogueSpeakerPinyin = "Tā zhèngzài yòng diànnǎo biānxiě yí gè shíyòng de xiǎo chéngxù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("编辑:biānjí", "请:qǐng", "一:yí", "再:zài", "检查:jiǎnchá", "发送:Fāsòng", "邮件:yóujiàn", "遍:biàn", "文字:wénzì", "前:qián"),
        correctAnswer = "发送,邮件,前,请,再,编辑,检查,一,遍,文字",
        audioToSpeak = "发送邮件前请再编辑检查一遍文字"
    ),
    Exercise(
        id = "u229_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他正在用电脑编写一个实用的小程序",
        targetPinyin = "Tā zhèngzài yòng diànnǎo biānxiě yí gè shíyòng de xiǎo chéngxù",
        targetTranslation = "Dia sedang menulis program kecil yang praktis di komputer.",
        dialogueSpeakerText = "发送邮件前请再编辑检查一遍文字",
        dialogueSpeakerPinyin = "Fāsòng yóujiàn qián qǐng zài biānjí jiǎnchá yí biàn wénzì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("个:gè", "用:yòng", "的:de", "电脑:diànnǎo", "程序:chéngxù", "他:Tā", "编写:biānxiě", "正在:zhèngzài", "一:yí", "小:xiǎo", "实用:shíyòng"),
        correctAnswer = "他,正在,用,电脑,编写,一,个,实用,的,小,程序",
        audioToSpeak = "他正在用电脑编写一个实用的小程序"
    ),
    Exercise(
        id = "u229_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "发送邮件前请再编辑检查一遍文字",
        targetPinyin = "Fāsòng yóujiàn qián qǐng zài biānjí jiǎnchá yí biàn wénzì",
        targetTranslation = "Sebelum kirim email tolong edit dan cek teks sekali lagi.",
        sentenceWithBlank = "____ 邮件 前 请 再 编辑 检查 一 遍 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("发送:Fāsòng", "文字:wénzì", "编辑:biānjí", "请:qǐng"),
        correctAnswer = "发送,文字",
        audioToSpeak = "发送邮件前请再编辑检查一遍文字"
    ),
    Exercise(
        id = "u229_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他正在用电脑编写一个实用的小程序",
        targetPinyin = "Tā zhèngzài yòng diànnǎo biānxiě yí gè shíyòng de xiǎo chéngxù",
        targetTranslation = "Dia sedang menulis program kecil yang praktis di komputer.",
        sentenceWithBlank = "____ 正在 用 电脑 编写 一 个 实用 的 小 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "程序:chéngxù", "个:gè", "用:yòng"),
        correctAnswer = "他,程序",
        audioToSpeak = "他正在用电脑编写一个实用的小程序"
    ),
    Exercise(
        id = "u229_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "编辑",
        targetPinyin = "biānjí",
        targetTranslation = "mengedit / editor",
        correctAnswer = "mengedit / editor",
        audioToSpeak = "编辑",
        pictureOptions = listOf(
            PictureOption("u229_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u229_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u229_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u229_s2_p1_opt1_1", "mengedit / editor", "", R.drawable.art_edu_author, true)
        )
    ),

    Exercise(
        id = "u229_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "编写",
        targetPinyin = "biānxiě",
        targetTranslation = "menyusun",
        correctAnswer = "menyusun",
        audioToSpeak = "编写",
        pictureOptions = listOf(
            PictureOption("u229_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u229_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u229_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u229_s2_p1_opt2_1", "menyusun", "", R.drawable.art_edu_author, true)
        )
    ),

    Exercise(
        id = "u229_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "编",
        targetPinyin = "biān",
        targetTranslation = "menyusun",
        correctAnswer = "menyusun",
        audioToSpeak = "编",
        pictureOptions = listOf(
            PictureOption("u229_s2_p1_q3_pc1_opt1", "menyusun", "", R.drawable.art_edu_author, true),
            PictureOption("u229_s2_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u229_s2_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u229_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u229_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s2_p1_m3_1", "编辑", "biānjí", "mengedit / editor"),
            MatchPairItem("u229_s2_p1_m3_2", "编写", "biānxiě", "menyusun"),
            MatchPairItem("u229_s2_p1_m3_3", "编", "biān", "menyusun")
        )
    ),

    Exercise(
        id = "u229_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengedit / editor",
        sentenceWithBlank = "编辑 (________)",
        targetHanzi = "编辑",
        targetPinyin = "biānjí",
        correctAnswer = "bianji",
        keyboardKeys = listOf("b", "i", "a", "n", "j", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "编辑"
    ),

    Exercise(
        id = "u229_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyusun",
        sentenceWithBlank = "编写 (________)",
        targetHanzi = "编写",
        targetPinyin = "biānxiě",
        correctAnswer = "bianxie",
        keyboardKeys = listOf("b", "i", "a", "n", "x", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "编写"
    ),

    Exercise(
        id = "u229_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "发送 邮件 前 请 再 编辑 检查 一 遍 文字",
        targetPinyin = "Fāsòng yóujiàn qián qǐng zài biānjí jiǎnchá yí biàn wénzì",
        targetTranslation = "Sebelum kirim email tolong edit dan cek teks sekali lagi.",
        correctAnswer = "Sebelum kirim email tolong edit dan cek teks sekali lagi.",
        audioToSpeak = "发送邮件前请再编辑检查一遍文字",
        options = listOf(
            "Sebelum kirim email tolong edit dan cek teks sekali lagi.",
            "Ibu pagi ini mengepang dua kepangan cantik untuk adik.",
            "Buku ajar ini disusun bersama oleh para guru berpengalaman.",
            "Materi rapat sudah dilampirkan di dalam lampiran email."
        )
    ),

    Exercise(
        id = "u229_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 正在 用 电脑 编写 一 个 实用 的 小 程序",
        targetPinyin = "Tā zhèngzài yòng diànnǎo biānxiě yí gè shíyòng de xiǎo chéngxù",
        targetTranslation = "Dia sedang menulis program kecil yang praktis di komputer.",
        correctAnswer = "Dia sedang menulis program kecil yang praktis di komputer.",
        illustrationRes = 0,
        audioToSpeak = "他正在用电脑编写一个实用的小程序",
        options = listOf(
            "Dia sedang menulis program kecil yang praktis di komputer.",
            "Menonton film asing sambil menyalakan subtitle dwibahasa sangat membantu.",
            "Video HD di ponsel memakan ruang penyimpanan yang besar.",
            "Mohon periksa daftar harga terbaru di lampiran email."
        )
    ),

    Exercise(
        id = "u229_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum kirim email tolong edit dan cek teks sekali lagi.",
        targetHanzi = "发送 邮件 前 请 再 编辑 检查 一 遍 文字",
        targetPinyin = "Fāsòng yóujiàn qián qǐng zài biānjí jiǎnchá yí biàn wénzì",
        wordChips = listOf("编辑:biānjí", "请:qǐng", "一:yí", "再:zài", "检查:jiǎnchá", "发送:Fāsòng", "邮件:yóujiàn", "遍:biàn", "文字:wénzì", "前:qián"),
        correctAnswer = "发送,邮件,前,请,再,编辑,检查,一,遍,文字",
        illustrationRes = 0,
        audioToSpeak = "发送邮件前请再编辑检查一遍文字"
    ),

    Exercise(
        id = "u229_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sedang menulis program kecil yang praktis di komputer.",
        targetHanzi = "他 正在 用 电脑 编写 一 个 实用 的 小 程序",
        targetPinyin = "Tā zhèngzài yòng diànnǎo biānxiě yí gè shíyòng de xiǎo chéngxù",
        wordChips = listOf("个:gè", "用:yòng", "的:de", "电脑:diànnǎo", "程序:chéngxù", "他:Tā", "编写:biānxiě", "正在:zhèngzài", "一:yí", "小:xiǎo", "实用:shíyòng"),
        correctAnswer = "他,正在,用,电脑,编写,一,个,实用,的,小,程序",
        audioToSpeak = "他正在用电脑编写一个实用的小程序"
    )
)

val bab229Stage2Part2Exercises = listOf(
    Exercise(
        id = "u229_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "编写",
        targetPinyin = "biānxiě",
        targetTranslation = "menyusun",
        correctAnswer = "menyusun",
        audioToSpeak = "编写",
        pictureOptions = listOf(
            PictureOption("u229_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u229_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u229_s2_p2_opt1_1", "menyusun", "", R.drawable.art_edu_author, true),
            PictureOption("u229_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u229_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "编",
        targetPinyin = "biān",
        targetTranslation = "menyusun",
        correctAnswer = "menyusun",
        audioToSpeak = "编",
        pictureOptions = listOf(
            PictureOption("u229_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u229_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u229_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u229_s2_p2_opt2_1", "menyusun", "", R.drawable.art_edu_author, true)
        )
    ),

    Exercise(
        id = "u229_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "编辑",
        targetPinyin = "biānjí",
        targetTranslation = "mengedit / editor",
        correctAnswer = "mengedit / editor",
        audioToSpeak = "编辑",
        pictureOptions = listOf(
            PictureOption("u229_s2_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u229_s2_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u229_s2_p2_q3_pc1_opt1", "mengedit / editor", "", R.drawable.art_edu_author, true),
            PictureOption("u229_s2_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u229_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s2_p2_m3_1", "编辑", "biānjí", "mengedit / editor"),
            MatchPairItem("u229_s2_p2_m3_2", "编写", "biānxiě", "menyusun"),
            MatchPairItem("u229_s2_p2_m3_3", "编", "biān", "menyusun")
        )
    ),

    Exercise(
        id = "u229_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyusun",
        sentenceWithBlank = "编写 (________)",
        targetHanzi = "编写",
        targetPinyin = "biānxiě",
        correctAnswer = "bianxie",
        keyboardKeys = listOf("b", "i", "a", "n", "x", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "编写"
    ),

    Exercise(
        id = "u229_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyusun",
        sentenceWithBlank = "编 (________)",
        targetHanzi = "编",
        targetPinyin = "biān",
        correctAnswer = "bian",
        keyboardKeys = listOf("b", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "编"
    ),

    Exercise(
        id = "u229_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 早上 给 妹妹 编 了 两 条 漂亮 的 辫子",
        targetPinyin = "Māma zǎoshang gěi mèimei biān le liǎng tiáo piàoliang de biànzi",
        targetTranslation = "Ibu pagi ini mengepang dua kepangan cantik untuk adik.",
        correctAnswer = "Ibu pagi ini mengepang dua kepangan cantik untuk adik.",
        audioToSpeak = "妈妈早上给妹妹编了两条漂亮的辫子",
        options = listOf(
            "Ibu pagi ini mengepang dua kepangan cantik untuk adik.",
            "Buku ajar ini disusun bersama oleh para guru berpengalaman.",
            "Materi rapat sudah dilampirkan di dalam lampiran email.",
            "Menonton film asing sambil menyalakan subtitle dwibahasa sangat membantu."
        )
    ),

    Exercise(
        id = "u229_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 套 教材 是 由 经验 丰富 的 老师 们 共同 编写 的",
        targetPinyin = "Zhè tào jiàocái shì yóu jīngyàn fēngfù de lǎoshī men gòngtóng biānxiě de",
        targetTranslation = "Buku ajar ini disusun bersama oleh para guru berpengalaman.",
        correctAnswer = "Buku ajar ini disusun bersama oleh para guru berpengalaman.",
        illustrationRes = 0,
        audioToSpeak = "这套教材是由经验丰富的老师们共同编写的",
        options = listOf(
            "Buku ajar ini disusun bersama oleh para guru berpengalaman.",
            "Video HD di ponsel memakan ruang penyimpanan yang besar.",
            "Mohon periksa daftar harga terbaru di lampiran email.",
            "Dari rumah ke bandara jarak tempuhnya sekitar empat puluh menit."
        )
    ),

    Exercise(
        id = "u229_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu pagi ini mengepang dua kepangan cantik untuk adik.",
        targetHanzi = "妈妈 早上 给 妹妹 编 了 两 条 漂亮 的 辫子",
        targetPinyin = "Māma zǎoshang gěi mèimei biān le liǎng tiáo piàoliang de biànzi",
        wordChips = listOf("编:biān", "妹妹:mèimei", "了:le", "漂亮:piàoliang", "的:de", "早上:zǎoshang", "给:gěi", "条:tiáo", "两:liǎng", "妈妈:Māma", "辫子:biànzi"),
        correctAnswer = "妈妈,早上,给,妹妹,编,了,两,条,漂亮,的,辫子",
        illustrationRes = 0,
        audioToSpeak = "妈妈早上给妹妹编了两条漂亮的辫子"
    ),

    Exercise(
        id = "u229_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku ajar ini disusun bersama oleh para guru berpengalaman.",
        targetHanzi = "这 套 教材 是 由 经验 丰富 的 老师 们 共同 编写 的",
        targetPinyin = "Zhè tào jiàocái shì yóu jīngyàn fēngfù de lǎoshī men gòngtóng biānxiě de",
        wordChips = listOf("的:de", "由:yóu", "是:shì", "丰富:fēngfù", "的:de", "教材:jiàocái", "套:tào", "编写:biānxiě", "共同:gòngtóng", "们:men", "经验:jīngyàn", "老师:lǎoshī", "这:Zhè"),
        correctAnswer = "这,套,教材,是,由,经验,丰富,的,老师,们,共同,编写,的",
        audioToSpeak = "这套教材是由经验丰富的老师们共同编写的"
    )
)
