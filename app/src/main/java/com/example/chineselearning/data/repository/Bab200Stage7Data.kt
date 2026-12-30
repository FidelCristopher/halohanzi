package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab200Stage7Part1Exercises = listOf(
    Exercise(
        id = "u200_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公园入口处修了方便轮椅通行的坡道",
        targetPinyin = "Gōngyuán rùkǒu chù xiū le fāngbiàn lúnyǐ tōngxíng de pōdào",
        targetTranslation = "Di pintu masuk taman dibangun jalur landai untuk kursi roda.",
        dialogueSpeakerText = "医护人员正在紧张地救治伤员",
        dialogueSpeakerPinyin = "Yīhù rényuán zhèngzài jǐnzhāng de jiùzhì shāngyuán",
        dialogueBlankIsFirst = true,
        wordChips = listOf("处:chù", "通行:tōngxíng", "坡道:pōdào", "方便:fāngbiàn", "修:xiū", "入口:rùkǒu", "的:de", "了:le", "轮椅:lúnyǐ", "公园:Gōngyuán"),
        correctAnswer = "公园,入口,处,修,了,方便,轮椅,通行,的,坡道",
        audioToSpeak = "公园入口处修了方便轮椅通行的坡道"
    ),
    Exercise(
        id = "u200_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "医护人员正在紧张地救治伤员",
        targetPinyin = "Yīhù rényuán zhèngzài jǐnzhāng de jiùzhì shāngyuán",
        targetTranslation = "Tenaga medis sedang sibuk merawat korban luka.",
        dialogueSpeakerText = "公园入口处修了方便轮椅通行的坡道",
        dialogueSpeakerPinyin = "Gōngyuán rùkǒu chù xiū le fāngbiàn lúnyǐ tōngxíng de pōdào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("伤员:shāngyuán", "紧张:jǐnzhāng", "人员:rényuán", "正在:zhèngzài", "救治:jiùzhì", "地:de", "医护:Yīhù"),
        correctAnswer = "医护,人员,正在,紧张,地,救治,伤员",
        audioToSpeak = "医护人员正在紧张地救治伤员"
    ),
    Exercise(
        id = "u200_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公园入口处修了方便轮椅通行的坡道",
        targetPinyin = "Gōngyuán rùkǒu chù xiū le fāngbiàn lúnyǐ tōngxíng de pōdào",
        targetTranslation = "Di pintu masuk taman dibangun jalur landai untuk kursi roda.",
        sentenceWithBlank = "____ 入口 处 修 了 方便 轮椅 通行 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公园:Gōngyuán", "坡道:pōdào", "处:chù", "通行:tōngxíng"),
        correctAnswer = "公园,坡道",
        audioToSpeak = "公园入口处修了方便轮椅通行的坡道"
    ),
    Exercise(
        id = "u200_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "医护人员正在紧张地救治伤员",
        targetPinyin = "Yīhù rényuán zhèngzài jǐnzhāng de jiùzhì shāngyuán",
        targetTranslation = "Tenaga medis sedang sibuk merawat korban luka.",
        sentenceWithBlank = "____ 人员 正在 紧张 地 救治 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("医护:Yīhù", "伤员:shāngyuán", "紧张:jǐnzhāng", "人员:rényuán"),
        correctAnswer = "医护,伤员",
        audioToSpeak = "医护人员正在紧张地救治伤员"
    ),
    Exercise(
        id = "u200_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轮椅",
        targetPinyin = "lúnyǐ",
        targetTranslation = "kursi roda",
        correctAnswer = "kursi roda",
        audioToSpeak = "轮椅",
        pictureOptions = listOf(
            PictureOption("u200_s7_p1_opt1_1", "kursi roda", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u200_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u200_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u200_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u200_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤员",
        targetPinyin = "shāngyuán",
        targetTranslation = "korban luka",
        correctAnswer = "korban luka",
        audioToSpeak = "伤员",
        pictureOptions = listOf(
            PictureOption("u200_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u200_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u200_s7_p1_opt2_1", "korban luka", "", R.drawable.art_med_headache, true),
            PictureOption("u200_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u200_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s7_p1_m3_1", "轮椅", "lúnyǐ", "kursi roda"),
            MatchPairItem("u200_s7_p1_m3_2", "伤员", "shāngyuán", "korban luka")
        )
    ),

    Exercise(
        id = "u200_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kursi roda",
        sentenceWithBlank = "轮椅 (________)",
        targetHanzi = "轮椅",
        targetPinyin = "lúnyǐ",
        correctAnswer = "lunyi",
        keyboardKeys = listOf("l", "u", "n", "y", "i", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "轮椅"
    ),

    Exercise(
        id = "u200_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "korban luka",
        sentenceWithBlank = "伤员 (________)",
        targetHanzi = "伤员",
        targetPinyin = "shāngyuán",
        correctAnswer = "shangyuan",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "y", "u", "e", "i", "o", "t", "l"),
        audioToSpeak = "伤员"
    ),

    Exercise(
        id = "u200_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园 入口 处 修 了 方便 轮椅 通行 的 坡道",
        targetPinyin = "Gōngyuán rùkǒu chù xiū le fāngbiàn lúnyǐ tōngxíng de pōdào",
        targetTranslation = "Di pintu masuk taman dibangun jalur landai untuk kursi roda.",
        correctAnswer = "Di pintu masuk taman dibangun jalur landai untuk kursi roda.",
        audioToSpeak = "公园入口处修了方便轮椅通行的坡道",
        options = listOf(
            "Di pintu masuk taman dibangun jalur landai untuk kursi roda.",
            "Dia sangat aktif berbicara di kelas.",
            "Dia membaca buku sambil sesekali mengangguk tanda setuju.",
            "Jangan membuat keputusan yang disesali karena emosi sesaat."
        )
    ),

    Exercise(
        id = "u200_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "医护 人员 正在 紧张 地 救治 伤员",
        targetPinyin = "Yīhù rényuán zhèngzài jǐnzhāng de jiùzhì shāngyuán",
        targetTranslation = "Tenaga medis sedang sibuk merawat korban luka.",
        correctAnswer = "Tenaga medis sedang sibuk merawat korban luka.",
        illustrationRes = 0,
        audioToSpeak = "医护人员正在紧张地救治伤员",
        options = listOf(
            "Tenaga medis sedang sibuk merawat korban luka.",
            "Waktu kecil saya sangat nakal sering memanjat pohon.",
            "Di pintu masuk taman dibangun jalur landai untuk kursi roda.",
            "Dia setiap hari mendorong kakek di kursi roda untuk berjemur."
        )
    ),

    Exercise(
        id = "u200_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di pintu masuk taman dibangun jalur landai untuk kursi roda.",
        targetHanzi = "公园 入口 处 修 了 方便 轮椅 通行 的 坡道",
        targetPinyin = "Gōngyuán rùkǒu chù xiū le fāngbiàn lúnyǐ tōngxíng de pōdào",
        wordChips = listOf("处:chù", "通行:tōngxíng", "坡道:pōdào", "方便:fāngbiàn", "修:xiū", "入口:rùkǒu", "的:de", "了:le", "轮椅:lúnyǐ", "公园:Gōngyuán"),
        correctAnswer = "公园,入口,处,修,了,方便,轮椅,通行,的,坡道",
        illustrationRes = 0,
        audioToSpeak = "公园入口处修了方便轮椅通行的坡道"
    ),

    Exercise(
        id = "u200_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tenaga medis sedang sibuk merawat korban luka.",
        targetHanzi = "医护 人员 正在 紧张 地 救治 伤员",
        targetPinyin = "Yīhù rényuán zhèngzài jǐnzhāng de jiùzhì shāngyuán",
        wordChips = listOf("伤员:shāngyuán", "紧张:jǐnzhāng", "人员:rényuán", "正在:zhèngzài", "救治:jiùzhì", "地:de", "医护:Yīhù"),
        correctAnswer = "医护,人员,正在,紧张,地,救治,伤员",
        audioToSpeak = "医护人员正在紧张地救治伤员"
    )
)

val bab200Stage7Part2Exercises = listOf(
    Exercise(
        id = "u200_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤员",
        targetPinyin = "shāngyuán",
        targetTranslation = "korban luka",
        correctAnswer = "korban luka",
        audioToSpeak = "伤员",
        pictureOptions = listOf(
            PictureOption("u200_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u200_s7_p2_opt1_1", "korban luka", "", R.drawable.art_med_headache, true),
            PictureOption("u200_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u200_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u200_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轮椅",
        targetPinyin = "lúnyǐ",
        targetTranslation = "kursi roda",
        correctAnswer = "kursi roda",
        audioToSpeak = "轮椅",
        pictureOptions = listOf(
            PictureOption("u200_s7_p2_q2_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u200_s7_p2_q2_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u200_s7_p2_q2_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u200_s7_p2_q2_pc1_opt4", "kursi roda", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u200_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s7_p2_m2_1", "轮椅", "lúnyǐ", "kursi roda"),
            MatchPairItem("u200_s7_p2_m2_2", "伤员", "shāngyuán", "korban luka")
        )
    ),

    Exercise(
        id = "u200_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "korban luka",
        sentenceWithBlank = "伤员 (________)",
        targetHanzi = "伤员",
        targetPinyin = "shāngyuán",
        correctAnswer = "shangyuan",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "y", "u", "e", "i", "o", "t", "l"),
        audioToSpeak = "伤员"
    ),

    Exercise(
        id = "u200_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 每天 推 着 爷爷 坐 轮椅 去 晒太阳",
        targetPinyin = "Tā měitiān tuī zhe yéye zuò lúnyǐ qù shàitàiyáng",
        targetTranslation = "Dia setiap hari mendorong kakek di kursi roda untuk berjemur.",
        correctAnswer = "Dia setiap hari mendorong kakek di kursi roda untuk berjemur.",
        audioToSpeak = "他每天推着爷爷坐轮椅去晒太阳",
        options = listOf(
            "Dia setiap hari mendorong kakek di kursi roda untuk berjemur.",
            "Dia membaca buku sambil sesekali mengangguk tanda setuju.",
            "Jangan membuat keputusan yang disesali karena emosi sesaat.",
            "Kakak setelah lulus bekerja di kantor surat kabar sebagai jurnalis."
        )
    ),

    Exercise(
        id = "u200_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "所有 伤员 都 已经 送往 医院 治疗",
        targetPinyin = "Suǒyǒu shāngyuán dōu yǐjīng sòngwǎng yīyuàn zhìliáo",
        targetTranslation = "Semua korban luka sudah dibawa ke rumah sakit untuk dirawat.",
        correctAnswer = "Semua korban luka sudah dibawa ke rumah sakit untuk dirawat.",
        illustrationRes = 0,
        audioToSpeak = "所有伤员都已经送往医院治疗",
        options = listOf(
            "Semua korban luka sudah dibawa ke rumah sakit untuk dirawat.",
            "Di pintu masuk taman dibangun jalur landai untuk kursi roda.",
            "Tenaga medis sedang sibuk merawat korban luka.",
            "Dia setiap hari mendorong kakek di kursi roda untuk berjemur."
        )
    ),

    Exercise(
        id = "u200_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia setiap hari mendorong kakek di kursi roda untuk berjemur.",
        targetHanzi = "他 每天 推 着 爷爷 坐 轮椅 去 晒太阳",
        targetPinyin = "Tā měitiān tuī zhe yéye zuò lúnyǐ qù shàitàiyáng",
        wordChips = listOf("着:zhe", "每天:měitiān", "推:tuī", "坐:zuò", "晒太阳:shàitàiyáng", "去:qù", "轮椅:lúnyǐ", "他:Tā", "爷爷:yéye"),
        correctAnswer = "他,每天,推,着,爷爷,坐,轮椅,去,晒太阳",
        illustrationRes = 0,
        audioToSpeak = "他每天推着爷爷坐轮椅去晒太阳"
    ),

    Exercise(
        id = "u200_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua korban luka sudah dibawa ke rumah sakit untuk dirawat.",
        targetHanzi = "所有 伤员 都 已经 送往 医院 治疗",
        targetPinyin = "Suǒyǒu shāngyuán dōu yǐjīng sòngwǎng yīyuàn zhìliáo",
        wordChips = listOf("送往:sòngwǎng", "治疗:zhìliáo", "所有:Suǒyǒu", "都:dōu", "伤员:shāngyuán", "医院:yīyuàn", "已经:yǐjīng"),
        correctAnswer = "所有,伤员,都,已经,送往,医院,治疗",
        audioToSpeak = "所有伤员都已经送往医院治疗"
    )
)
