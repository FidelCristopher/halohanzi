package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 233 - Stage 5: Kata Bantu: Untai, Tetes & Topi
 * Kosakata: 串 (chuàn), 滴 (dī), 顶 (dǐng)
 */

val bab233Stage5Part1Exercises = listOf(
    Exercise(
        id = "u233_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在夜市买了一串糖葫芦",
        targetPinyin = "Wǒ zài yèshì mǎi le yí chuàn tánghúlu",
        targetTranslation = "Saya membeli setusuk manisan buah di pasar malam.",
        dialogueSpeakerText = "窗户上落了几滴雨水",
        dialogueSpeakerPinyin = "Chuānghu shàng luò le jǐ dī yǔshuǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "一:yí", "在:zài", "夜市:yèshì", "了:le", "买:mǎi", "糖葫芦:tánghúlu", "串:chuàn"),
        correctAnswer = "我,在,夜市,买,了,一,串,糖葫芦",
        audioToSpeak = "我在夜市买了一串糖葫芦。"
    ),
    Exercise(
        id = "u233_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "窗户上落了几滴雨水",
        targetPinyin = "Chuānghu shàng luò le jǐ dī yǔshuǐ",
        targetTranslation = "Beberapa tetes air hujan jatuh di kaca jendela.",
        dialogueSpeakerText = "我在夜市买了一串糖葫芦",
        dialogueSpeakerPinyin = "Wǒ zài yèshì mǎi le yí chuàn tánghúlu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("几:jǐ", "雨水:yǔshuǐ", "上:shàng", "窗户:Chuānghu", "了:le", "落:luò", "滴:dī"),
        correctAnswer = "窗户,上,落,了,几,滴,雨水",
        audioToSpeak = "窗户上落了几滴雨水。"
    ),
    Exercise(
        id = "u233_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在夜市买了一串糖葫芦",
        targetPinyin = "Wǒ zài yèshì mǎi le yí chuàn tánghúlu",
        targetTranslation = "Saya membeli setusuk manisan buah di pasar malam.",
        sentenceWithBlank = "____ 在 夜市 买 了 一 串 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "糖葫芦:tánghúlu", "一:yí", "在:zài"),
        correctAnswer = "我,糖葫芦",
        audioToSpeak = "我在夜市买了一串糖葫芦。"
    ),
    Exercise(
        id = "u233_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "窗户上落了几滴雨水",
        targetPinyin = "Chuānghu shàng luò le jǐ dī yǔshuǐ",
        targetTranslation = "Beberapa tetes air hujan jatuh di kaca jendela.",
        sentenceWithBlank = "____ 上 落 了 几 滴 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("窗户:Chuānghu", "雨水:yǔshuǐ", "几:jǐ", "上:shàng"),
        correctAnswer = "窗户,雨水",
        audioToSpeak = "窗户上落了几滴雨水。"
    ),
    Exercise(
        id = "u233_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "串",
        targetPinyin = "chuàn",
        targetTranslation = "untai / tusuk",
        correctAnswer = "untai / tusuk",
        audioToSpeak = "串",
        pictureOptions = listOf(
            PictureOption("u233_s5_p1_p1_1", "untai / tusuk", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u233_s5_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u233_s5_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u233_s5_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u233_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滴",
        targetPinyin = "dī",
        targetTranslation = "tetes",
        correctAnswer = "tetes",
        audioToSpeak = "滴",
        pictureOptions = listOf(
            PictureOption("u233_s5_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u233_s5_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u233_s5_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u233_s5_p1_p2_1", "tetes", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u233_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s5_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u233_s5_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u233_s5_p1_q3_pc1_opt4", "mengukur", "", R.drawable.art_edu_study, true),
            PictureOption("u233_s5_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u233_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s5_p1_q3_pc2_opt2", "menguji / mendeteksi", "", R.drawable.art_tour_travel, true),
            PictureOption("u233_s5_p1_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u233_s5_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u233_s5_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u233_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s5_p1_q3_1", "串", "chuàn", "untai / tusuk"),
            MatchPairItem("u233_s5_p1_q3_2", "滴", "dī", "tetes"),
            MatchPairItem("u233_s5_p1_q3_3", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s5_p1_q3_4", "检测", "jiǎncè", "menguji / mendeteksi")
        )
    ),
    Exercise(
        id = "u233_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "untai / tusuk",
        sentenceWithBlank = "串 (________)",
        targetHanzi = "串",
        targetPinyin = "chuàn",
        correctAnswer = "chuan",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "串"
    ),
    Exercise(
        id = "u233_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetes",
        sentenceWithBlank = "滴 (________)",
        targetHanzi = "滴",
        targetPinyin = "dī",
        correctAnswer = "di",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "滴"
    ),
    Exercise(
        id = "u233_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 夜市 买 了 一 串 糖葫芦",
        targetPinyin = "Wǒ zài yèshì mǎi le yí chuàn tánghúlu",
        targetTranslation = "Saya membeli setusuk manisan buah di pasar malam.",
        options = listOf(
            "Saya membeli setusuk manisan buah di pasar malam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya membeli setusuk manisan buah di pasar malam.",
        audioToSpeak = "我在夜市买了一串糖葫芦。"
    ),
    Exercise(
        id = "u233_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "窗户 上 落 了 几 滴 雨水",
        targetPinyin = "Chuānghu shàng luò le jǐ dī yǔshuǐ",
        targetTranslation = "Beberapa tetes air hujan jatuh di kaca jendela.",
        options = listOf(
            "Beberapa tetes air hujan jatuh di kaca jendela.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Beberapa tetes air hujan jatuh di kaca jendela.",
        audioToSpeak = "窗户上落了几滴雨水。"
    ),
    Exercise(
        id = "u233_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 在 夜市 买 了 一 串 糖葫芦",
        targetPinyin = "Wǒ zài yèshì mǎi le yí chuàn tánghúlu",
        targetTranslation = "Saya membeli setusuk manisan buah di pasar malam.",
        sentenceWithBlank = "Arti dari 「串」 adalah ________.",
        options = listOf("mengukur", "menguji", "akurat dan tepat", "untai"),
        correctAnswer = "untai",
        audioToSpeak = "我在夜市买了一串糖葫芦。"
    ),
    Exercise(
        id = "u233_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya membeli setusuk manisan buah di pasar malam.",
        targetHanzi = "我 在 夜市 买 了 一 串 糖葫芦",
        targetPinyin = "Wǒ zài yèshì mǎi le yí chuàn tánghúlu",
        wordChips = listOf("我:Wǒ", "一:yí", "在:zài", "夜市:yèshì", "了:le", "买:mǎi", "糖葫芦:tánghúlu", "串:chuàn"),
        correctAnswer = "我,在,夜市,买,了,一,串,糖葫芦",
        illustrationRes = 0,
        audioToSpeak = "我在夜市买了一串糖葫芦。"
    ),
    Exercise(
        id = "u233_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Beberapa tetes air hujan jatuh di kaca jendela.",
        targetHanzi = "窗户 上 落 了 几 滴 雨水",
        targetPinyin = "Chuānghu shàng luò le jǐ dī yǔshuǐ",
        wordChips = listOf("几:jǐ", "雨水:yǔshuǐ", "上:shàng", "窗户:Chuānghu", "了:le", "落:luò", "滴:dī"),
        correctAnswer = "窗户,上,落,了,几,滴,雨水",
        audioToSpeak = "窗户上落了几滴雨水。"
    )
)

val bab233Stage5Part2Exercises = listOf(
    Exercise(
        id = "u233_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滴",
        targetPinyin = "dī",
        targetTranslation = "tetes",
        correctAnswer = "tetes",
        audioToSpeak = "滴",
        pictureOptions = listOf(
            PictureOption("u233_s5_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u233_s5_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u233_s5_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u233_s5_p2_p1_1", "tetes", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u233_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顶",
        targetPinyin = "dǐng",
        targetTranslation = "puncak / buah (topi)",
        correctAnswer = "puncak / buah (topi)",
        audioToSpeak = "顶",
        pictureOptions = listOf(
            PictureOption("u233_s5_p2_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u233_s5_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u233_s5_p2_p2_1", "puncak / buah (topi)", "", R.drawable.art_cloth_gloves, true),
            PictureOption("u233_s5_p2_p2_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u233_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s5_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u233_s5_p2_q3_pc1_opt1", "mengukur", "", R.drawable.art_edu_study, true),
            PictureOption("u233_s5_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u233_s5_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u233_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s5_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u233_s5_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u233_s5_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u233_s5_p2_q3_pc2_opt4", "menguji / mendeteksi", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u233_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s5_p2_q3_1", "滴", "dī", "tetes"),
            MatchPairItem("u233_s5_p2_q3_2", "顶", "dǐng", "puncak / buah (topi)"),
            MatchPairItem("u233_s5_p2_q3_3", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s5_p2_q3_4", "检测", "jiǎncè", "menguji / mendeteksi")
        )
    ),
    Exercise(
        id = "u233_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetes",
        sentenceWithBlank = "滴 (________)",
        targetHanzi = "滴",
        targetPinyin = "dī",
        correctAnswer = "di",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "滴"
    ),
    Exercise(
        id = "u233_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puncak / buah (topi)",
        sentenceWithBlank = "顶 (________)",
        targetHanzi = "顶",
        targetPinyin = "dǐng",
        correctAnswer = "ding",
        keyboardKeys = listOf("d", "i", "n", "g", "a", "e", "o", "u", "b", "h", "j", "l"),
        audioToSpeak = "顶"
    ),
    Exercise(
        id = "u233_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "太阳 很 晒 我 戴了 一顶 草帽",
        targetPinyin = "Tàiyáng hěn shài wǒ dàile yìdǐng cǎomào",
        targetTranslation = "Matahari sangat terik, saya memakai sebuah topi jerami.",
        options = listOf(
            "Matahari sangat terik, saya memakai sebuah topi jerami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Matahari sangat terik, saya memakai sebuah topi jerami.",
        audioToSpeak = "太阳很晒我戴了一顶草帽。"
    ),
    Exercise(
        id = "u233_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子上 放着 一 串 家门 钥匙",
        targetPinyin = "Zhuōzishàng fàngzhe yí chuàn jiāmén yàoshi",
        targetTranslation = "Di atas meja tergeletak serangkaian kunci pintu rumah.",
        options = listOf(
            "Di atas meja tergeletak serangkaian kunci pintu rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di atas meja tergeletak serangkaian kunci pintu rumah.",
        audioToSpeak = "桌子上放着一串家门钥匙。"
    ),
    Exercise(
        id = "u233_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "太阳 很 晒 我 戴了 一顶 草帽",
        targetPinyin = "Tàiyáng hěn shài wǒ dàile yìdǐng cǎomào",
        targetTranslation = "Matahari sangat terik, saya memakai sebuah topi jerami.",
        sentenceWithBlank = "Arti dari 「滴」 adalah ________.",
        options = listOf("akurat dan tepat", "menguji", "tetes", "mengukur"),
        correctAnswer = "tetes",
        audioToSpeak = "太阳很晒我戴了一顶草帽。"
    ),
    Exercise(
        id = "u233_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Matahari sangat terik, saya memakai sebuah topi jerami.",
        targetHanzi = "太阳 很 晒 我 戴了 一顶 草帽",
        targetPinyin = "Tàiyáng hěn shài wǒ dàile yìdǐng cǎomào",
        wordChips = listOf("很:hěn", "戴了:dàile", "草帽:cǎomào", "晒:shài", "一顶:yìdǐng", "我:wǒ", "太阳:Tàiyáng"),
        correctAnswer = "太阳,很,晒,我,戴了,一顶,草帽",
        illustrationRes = 0,
        audioToSpeak = "太阳很晒我戴了一顶草帽。"
    ),
    Exercise(
        id = "u233_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di atas meja tergeletak serangkaian kunci pintu rumah.",
        targetHanzi = "桌子上 放着 一 串 家门 钥匙",
        targetPinyin = "Zhuōzishàng fàngzhe yí chuàn jiāmén yàoshi",
        wordChips = listOf("一:yí", "串:chuàn", "桌子上:Zhuōzishàng", "放着:fàngzhe", "家门:jiāmén", "钥匙:yàoshi"),
        correctAnswer = "桌子上,放着,一,串,家门,钥匙",
        audioToSpeak = "桌子上放着一串家门钥匙。"
    )
)
