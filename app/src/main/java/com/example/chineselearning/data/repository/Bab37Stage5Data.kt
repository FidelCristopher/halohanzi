package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 37 - Stage 5: Tengah, Di Tengah & Kota
 * Kosakata: 中 (zhōng), 中间 (zhōngjiān), 城市 (chéngshì)
 */

val bab37Stage5Part1Exercises = listOf(
    Exercise(
        id = "u37_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "桌子中间放着花瓶",
        targetPinyin = "Zhuōzi zhōngjiān fàngzhe huāpíng",
        targetTranslation = "Di tengah meja diletakkan vas bunga.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("桌子:Zhuōzi", "中间:zhōngjiān", "花瓶:huāpíng", "放着:fàngzhe"),
        correctAnswer = "桌子,中间,放着,花瓶",
        audioToSpeak = "桌子中间放着花瓶。"
    ),
    Exercise(
        id = "u37_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座城市很现代",
        targetPinyin = "Zhèzuò chéngshì hěn xiàndài",
        targetTranslation = "Kota ini sangat modern.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "这座:Zhèzuò", "城市:chéngshì", "现代:xiàndài"),
        correctAnswer = "这座,城市,很,现代",
        audioToSpeak = "这座城市很现代。"
    ),
    Exercise(
        id = "u37_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "桌子中间放着花瓶",
        targetPinyin = "Zhuōzi zhōngjiān fàngzhe huāpíng",
        targetTranslation = "Di tengah meja diletakkan vas bunga.",
        sentenceWithBlank = "____ 中间 放着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("桌子:Zhuōzi", "花瓶:huāpíng", "中间:zhōngjiān", "放着:fàngzhe"),
        correctAnswer = "桌子,花瓶",
        audioToSpeak = "桌子中间放着花瓶。"
    ),
    Exercise(
        id = "u37_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座城市很现代",
        targetPinyin = "Zhèzuò chéngshì hěn xiàndài",
        targetTranslation = "Kota ini sangat modern.",
        sentenceWithBlank = "____ 城市 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "现代:xiàndài", "很:hěn", "城市:chéngshì"),
        correctAnswer = "这座,现代",
        audioToSpeak = "这座城市很现代。"
    ),
    Exercise(
        id = "u37_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中",
        targetPinyin = "zhōng",
        targetTranslation = "tengah / dalam",
        correctAnswer = "tengah / dalam",
        audioToSpeak = "中",
        pictureOptions = listOf(
            PictureOption("u37_s5_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u37_s5_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s5_p1_p1_1", "tengah / dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u37_s5_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u37_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中间",
        targetPinyin = "zhōngjiān",
        targetTranslation = "di tengah",
        correctAnswer = "di tengah",
        audioToSpeak = "中间",
        pictureOptions = listOf(
            PictureOption("u37_s5_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u37_s5_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u37_s5_p1_p2_1", "di tengah", "", R.drawable.art_pos_in, true),
            PictureOption("u37_s5_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u37_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s5_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u37_s5_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u37_s5_p1_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u37_s5_p1_q3_pc1_opt1", "timur", "", R.drawable.art_pos_right, true)
        )
    ),
    Exercise(
        id = "u37_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s5_p1_q3_pc2_opt3", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s5_p1_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u37_s5_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u37_s5_p1_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u37_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s5_p1_q3_1", "中", "zhōng", "tengah / dalam"),
            MatchPairItem("u37_s5_p1_q3_2", "中间", "zhōngjiān", "di tengah"),
            MatchPairItem("u37_s5_p1_q3_3", "东", "dōng", "timur"),
            MatchPairItem("u37_s5_p1_q3_4", "东方", "dōngfāng", "arah timur")
        )
    ),
    Exercise(
        id = "u37_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tengah / dalam",
        sentenceWithBlank = "中 (________)",
        targetHanzi = "中",
        targetPinyin = "zhōng",
        correctAnswer = "zhong",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "中"
    ),
    Exercise(
        id = "u37_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di tengah",
        sentenceWithBlank = "中间 (________)",
        targetHanzi = "中间",
        targetPinyin = "zhōngjiān",
        correctAnswer = "zhongjian",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "j", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "中间"
    ),
    Exercise(
        id = "u37_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子 中间 放着 花瓶",
        targetPinyin = "Zhuōzi zhōngjiān fàngzhe huāpíng",
        targetTranslation = "Di tengah meja diletakkan vas bunga.",
        options = listOf(
            "Di tengah meja diletakkan vas bunga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di tengah meja diletakkan vas bunga.",
        audioToSpeak = "桌子中间放着花瓶。"
    ),
    Exercise(
        id = "u37_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 城市 很 现代",
        targetPinyin = "Zhèzuò chéngshì hěn xiàndài",
        targetTranslation = "Kota ini sangat modern.",
        options = listOf(
            "Kota ini sangat modern.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kota ini sangat modern.",
        audioToSpeak = "这座城市很现代。"
    ),
    Exercise(
        id = "u37_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "桌子 中间 放着 花瓶",
        targetPinyin = "Zhuōzi zhōngjiān fàngzhe huāpíng",
        targetTranslation = "Di tengah meja diletakkan vas bunga.",
        sentenceWithBlank = "Di ________ meja diletakkan vas bunga.",
        options = listOf("barat", "tengah", "arah timur", "timur"),
        correctAnswer = "tengah",
        audioToSpeak = "桌子中间放着花瓶。"
    ),
    Exercise(
        id = "u37_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di tengah meja diletakkan vas bunga.",
        targetHanzi = "桌子 中间 放着 花瓶",
        targetPinyin = "Zhuōzi zhōngjiān fàngzhe huāpíng",
        wordChips = listOf("桌子:Zhuōzi", "中间:zhōngjiān", "花瓶:huāpíng", "放着:fàngzhe"),
        correctAnswer = "桌子,中间,放着,花瓶",
        illustrationRes = 0,
        audioToSpeak = "桌子中间放着花瓶。"
    ),
    Exercise(
        id = "u37_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kota ini sangat modern.",
        targetHanzi = "这座 城市 很 现代",
        targetPinyin = "Zhèzuò chéngshì hěn xiàndài",
        wordChips = listOf("很:hěn", "这座:Zhèzuò", "城市:chéngshì", "现代:xiàndài"),
        correctAnswer = "这座,城市,很,现代",
        audioToSpeak = "这座城市很现代。"
    )
)

val bab37Stage5Part2Exercises = listOf(
    Exercise(
        id = "u37_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中间",
        targetPinyin = "zhōngjiān",
        targetTranslation = "di tengah",
        correctAnswer = "di tengah",
        audioToSpeak = "中间",
        pictureOptions = listOf(
            PictureOption("u37_s5_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u37_s5_p2_p1_1", "di tengah", "", R.drawable.art_pos_in, true),
            PictureOption("u37_s5_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u37_s5_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u37_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "城市",
        targetPinyin = "chéngshì",
        targetTranslation = "kota",
        correctAnswer = "kota",
        audioToSpeak = "城市",
        pictureOptions = listOf(
            PictureOption("u37_s5_p2_p2_1", "kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u37_s5_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u37_s5_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u37_s5_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u37_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s5_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u37_s5_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u37_s5_p2_q3_pc1_opt2", "timur", "", R.drawable.art_pos_right, true),
            PictureOption("u37_s5_p2_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u37_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s5_p2_q3_pc2_opt3", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s5_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s5_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u37_s5_p2_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u37_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s5_p2_q3_1", "中间", "zhōngjiān", "di tengah"),
            MatchPairItem("u37_s5_p2_q3_2", "城市", "chéngshì", "kota"),
            MatchPairItem("u37_s5_p2_q3_3", "东", "dōng", "timur"),
            MatchPairItem("u37_s5_p2_q3_4", "东方", "dōngfāng", "arah timur")
        )
    ),
    Exercise(
        id = "u37_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di tengah",
        sentenceWithBlank = "中间 (________)",
        targetHanzi = "中间",
        targetPinyin = "zhōngjiān",
        correctAnswer = "zhongjian",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "j", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "中间"
    ),
    Exercise(
        id = "u37_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kota",
        sentenceWithBlank = "城市 (________)",
        targetHanzi = "城市",
        targetPinyin = "chéngshì",
        correctAnswer = "chengshi",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "s", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "城市"
    ),
    Exercise(
        id = "u37_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请站在 队伍中间 方便 大家 一起拍 合照",
        targetPinyin = "Qǐngzhànzài duìwuzhōngjiān fāngbiàn dàjiā yìqǐpāi hézhào",
        targetTranslation = "Silakan berdiri di tengah barisan agar mudah berfoto bersama.",
        options = listOf(
            "Silakan berdiri di tengah barisan agar mudah berfoto bersama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan berdiri di tengah barisan agar mudah berfoto bersama.",
        audioToSpeak = "请站在队伍中间方便大家一起拍合照。"
    ),
    Exercise(
        id = "u37_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座海滨 城市交通 便利 环境也 非常 干净",
        targetPinyin = "Zhèzuòhǎibīn chéngshìjiāotōng biànlì huánjìngyě fēicháng gānjìng",
        targetTranslation = "Kota pesisir ini transportasinya praktis dan lingkungannya sangat bersih.",
        options = listOf(
            "Kota pesisir ini transportasinya praktis dan lingkungannya sangat bersih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kota pesisir ini transportasinya praktis dan lingkungannya sangat bersih.",
        audioToSpeak = "这座海滨城市交通便利环境也非常干净。"
    ),
    Exercise(
        id = "u37_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请站在 队伍中间 方便 大家 一起拍 合照",
        targetPinyin = "Qǐngzhànzài duìwuzhōngjiān fāngbiàn dàjiā yìqǐpāi hézhào",
        targetTranslation = "Silakan berdiri di tengah barisan agar mudah berfoto bersama.",
        sentenceWithBlank = "Silakan berdiri ________ barisan agar mudah berfoto bersama.",
        options = listOf("timur", "di tengah", "barat", "arah timur"),
        correctAnswer = "di tengah",
        audioToSpeak = "请站在队伍中间方便大家一起拍合照。"
    ),
    Exercise(
        id = "u37_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan berdiri di tengah barisan agar mudah berfoto bersama.",
        targetHanzi = "请站在 队伍中间 方便 大家 一起拍 合照",
        targetPinyin = "Qǐngzhànzài duìwuzhōngjiān fāngbiàn dàjiā yìqǐpāi hézhào",
        wordChips = listOf("请站在:Qǐngzhànzài", "队伍中间:duìwuzhōngjiān", "一起拍:yìqǐpāi", "合照:hézhào", "大家:dàjiā", "方便:fāngbiàn"),
        correctAnswer = "请站在,队伍中间,方便,大家,一起拍,合照",
        illustrationRes = 0,
        audioToSpeak = "请站在队伍中间方便大家一起拍合照。"
    ),
    Exercise(
        id = "u37_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kota pesisir ini transportasinya praktis dan lingkungannya sangat bersih.",
        targetHanzi = "这座海滨 城市交通 便利 环境也 非常 干净",
        targetPinyin = "Zhèzuòhǎibīn chéngshìjiāotōng biànlì huánjìngyě fēicháng gānjìng",
        wordChips = listOf("城市交通:chéngshìjiāotōng", "干净:gānjìng", "这座海滨:Zhèzuòhǎibīn", "环境也:huánjìngyě", "便利:biànlì", "非常:fēicháng"),
        correctAnswer = "这座海滨,城市交通,便利,环境也,非常,干净",
        audioToSpeak = "这座海滨城市交通便利环境也非常干净。"
    )
)
