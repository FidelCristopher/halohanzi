package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 7: Kamar & Meja
 * Kosakata: 房间 (fángjiān), 桌子 (zhuōzi)
 */

val bab6Stage7Part1Exercises = listOf(
    Exercise(
        id = "u6_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我房间很干净",
        targetPinyin = "Wǒ fángjiān hěn gānjìng",
        targetTranslation = "Kamar saya sangat bersih.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "我:Wǒ", "干净:gānjìng", "房间:fángjiān"),
        correctAnswer = "我,房间,很,干净",
        audioToSpeak = "我房间很干净。"
    ),
    Exercise(
        id = "u6_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "桌子上有水杯",
        targetPinyin = "Zhuōzi shàng yǒu shuǐbēi",
        targetTranslation = "Di atas meja ada gelas air.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "桌子:Zhuōzi", "水杯:shuǐbēi", "上:shàng"),
        correctAnswer = "桌子,上,有,水杯",
        audioToSpeak = "桌子上有水杯。"
    ),
    Exercise(
        id = "u6_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我房间很干净",
        targetPinyin = "Wǒ fángjiān hěn gānjìng",
        targetTranslation = "Kamar saya sangat bersih.",
        sentenceWithBlank = "____ 房间 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "干净:gānjìng", "很:hěn", "房间:fángjiān"),
        correctAnswer = "我,干净",
        audioToSpeak = "我房间很干净。"
    ),
    Exercise(
        id = "u6_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "桌子上有水杯",
        targetPinyin = "Zhuōzi shàng yǒu shuǐbēi",
        targetTranslation = "Di atas meja ada gelas air.",
        sentenceWithBlank = "____ 上 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("桌子:Zhuōzi", "水杯:shuǐbēi", "有:yǒu", "上:shàng"),
        correctAnswer = "桌子,水杯",
        audioToSpeak = "桌子上有水杯。"
    ),
    Exercise(
        id = "u6_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房间",
        targetPinyin = "fángjiān",
        targetTranslation = "kamar",
        correctAnswer = "kamar",
        audioToSpeak = "房间",
        pictureOptions = listOf(
            PictureOption("u6_s7_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u6_s7_p1_p1_1", "kamar", "", R.drawable.art_fam_room, true),
            PictureOption("u6_s7_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u6_s7_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u6_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "桌子",
        targetPinyin = "zhuōzi",
        targetTranslation = "meja",
        correctAnswer = "meja",
        audioToSpeak = "桌子",
        pictureOptions = listOf(
            PictureOption("u6_s7_p1_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u6_s7_p1_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u6_s7_p1_p2_1", "meja", "", R.drawable.art_fam_table, true),
            PictureOption("u6_s7_p1_p2_3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u6_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s7_p1_q3_pc1_opt1", "ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u6_s7_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u6_s7_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u6_s7_p1_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u6_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s7_p1_q3_pc2_opt2", "ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u6_s7_p1_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u6_s7_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u6_s7_p1_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u6_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s7_p1_q3_1", "房间", "fángjiān", "kamar"),
            MatchPairItem("u6_s7_p1_q3_2", "桌子", "zhuōzi", "meja"),
            MatchPairItem("u6_s7_p1_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s7_p1_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamar",
        sentenceWithBlank = "房间 (________)",
        targetHanzi = "房间",
        targetPinyin = "fángjiān",
        correctAnswer = "fangjian",
        keyboardKeys = listOf("f", "a", "n", "g", "j", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "房间"
    ),
    Exercise(
        id = "u6_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meja",
        sentenceWithBlank = "桌子 (________)",
        targetHanzi = "桌子",
        targetPinyin = "zhuōzi",
        correctAnswer = "zhuozi",
        keyboardKeys = listOf("z", "h", "u", "o", "i", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "桌子"
    ),
    Exercise(
        id = "u6_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 房间 很 干净",
        targetPinyin = "Wǒ fángjiān hěn gānjìng",
        targetTranslation = "Kamar saya sangat bersih.",
        options = listOf(
            "Kamar saya sangat bersih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamar saya sangat bersih.",
        audioToSpeak = "我房间很干净。"
    ),
    Exercise(
        id = "u6_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子 上 有 水杯",
        targetPinyin = "Zhuōzi shàng yǒu shuǐbēi",
        targetTranslation = "Di atas meja ada gelas air.",
        options = listOf(
            "Di atas meja ada gelas air.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di atas meja ada gelas air.",
        audioToSpeak = "桌子上有水杯。"
    ),
    Exercise(
        id = "u6_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 房间 很 干净",
        targetPinyin = "Wǒ fángjiān hěn gānjìng",
        targetTranslation = "Kamar saya sangat bersih.",
        sentenceWithBlank = "________ saya sangat bersih.",
        options = listOf("kakak laki-laki", "ayah", "ibu", "kamar"),
        correctAnswer = "kamar",
        audioToSpeak = "我房间很干净。"
    ),
    Exercise(
        id = "u6_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamar saya sangat bersih.",
        targetHanzi = "我 房间 很 干净",
        targetPinyin = "Wǒ fángjiān hěn gānjìng",
        wordChips = listOf("很:hěn", "我:Wǒ", "干净:gānjìng", "房间:fángjiān"),
        correctAnswer = "我,房间,很,干净",
        illustrationRes = 0,
        audioToSpeak = "我房间很干净。"
    ),
    Exercise(
        id = "u6_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di atas meja ada gelas air.",
        targetHanzi = "桌子 上 有 水杯",
        targetPinyin = "Zhuōzi shàng yǒu shuǐbēi",
        wordChips = listOf("有:yǒu", "桌子:Zhuōzi", "水杯:shuǐbēi", "上:shàng"),
        correctAnswer = "桌子,上,有,水杯",
        audioToSpeak = "桌子上有水杯。"
    )
)

val bab6Stage7Part2Exercises = listOf(
    Exercise(
        id = "u6_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房间",
        targetPinyin = "fángjiān",
        targetTranslation = "kamar",
        correctAnswer = "kamar",
        audioToSpeak = "房间",
        pictureOptions = listOf(
            PictureOption("u6_s7_p2_p1_1", "kamar", "", R.drawable.art_fam_room, true),
            PictureOption("u6_s7_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u6_s7_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u6_s7_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u6_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "桌子",
        targetPinyin = "zhuōzi",
        targetTranslation = "meja",
        correctAnswer = "meja",
        audioToSpeak = "桌子",
        pictureOptions = listOf(
            PictureOption("u6_s7_p2_p2_1", "meja", "", R.drawable.art_fam_table, true),
            PictureOption("u6_s7_p2_p2_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u6_s7_p2_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u6_s7_p2_p2_3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u6_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s7_p2_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u6_s7_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u6_s7_p2_q3_pc1_opt1", "ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u6_s7_p2_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u6_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s7_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u6_s7_p2_q3_pc2_opt4", "ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u6_s7_p2_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u6_s7_p2_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u6_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s7_p2_q3_1", "房间", "fángjiān", "kamar"),
            MatchPairItem("u6_s7_p2_q3_2", "桌子", "zhuōzi", "meja"),
            MatchPairItem("u6_s7_p2_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s7_p2_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamar",
        sentenceWithBlank = "房间 (________)",
        targetHanzi = "房间",
        targetPinyin = "fángjiān",
        correctAnswer = "fangjian",
        keyboardKeys = listOf("f", "a", "n", "g", "j", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "房间"
    ),
    Exercise(
        id = "u6_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meja",
        sentenceWithBlank = "桌子 (________)",
        targetHanzi = "桌子",
        targetPinyin = "zhuōzi",
        correctAnswer = "zhuozi",
        keyboardKeys = listOf("z", "h", "u", "o", "i", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "桌子"
    ),
    Exercise(
        id = "u6_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 房间 里有 一张 大 桌子",
        targetPinyin = "Wǒ fángjiān lǐyǒu yìzhāng dà zhuōzi",
        targetTranslation = "Di kamar saya ada sebuah meja besar.",
        options = listOf(
            "Di kamar saya ada sebuah meja besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di kamar saya ada sebuah meja besar.",
        audioToSpeak = "我房间里有一张大桌子。"
    ),
    Exercise(
        id = "u6_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请把 书 放 在 桌子 上",
        targetPinyin = "Qǐngbǎ shū fàng zài zhuōzi shàng",
        targetTranslation = "Tolong letakkan buku di atas meja.",
        options = listOf(
            "Tolong letakkan buku di atas meja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong letakkan buku di atas meja.",
        audioToSpeak = "请把书放在桌子上。"
    ),
    Exercise(
        id = "u6_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 房间 里有 一张 大 桌子",
        targetPinyin = "Wǒ fángjiān lǐyǒu yìzhāng dà zhuōzi",
        targetTranslation = "Di kamar saya ada sebuah meja besar.",
        sentenceWithBlank = "Di ________ saya ada sebuah meja besar.",
        options = listOf("kamar", "ibu", "kakak laki-laki", "ayah"),
        correctAnswer = "kamar",
        audioToSpeak = "我房间里有一张大桌子。"
    ),
    Exercise(
        id = "u6_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kamar saya ada sebuah meja besar.",
        targetHanzi = "我 房间 里有 一张 大 桌子",
        targetPinyin = "Wǒ fángjiān lǐyǒu yìzhāng dà zhuōzi",
        wordChips = listOf("里有:lǐyǒu", "我:Wǒ", "一张:yìzhāng", "大:dà", "桌子:zhuōzi", "房间:fángjiān"),
        correctAnswer = "我,房间,里有,一张,大,桌子",
        illustrationRes = 0,
        audioToSpeak = "我房间里有一张大桌子。"
    ),
    Exercise(
        id = "u6_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong letakkan buku di atas meja.",
        targetHanzi = "请把 书 放 在 桌子 上",
        targetPinyin = "Qǐngbǎ shū fàng zài zhuōzi shàng",
        wordChips = listOf("在:zài", "上:shàng", "书:shū", "放:fàng", "请把:Qǐngbǎ", "桌子:zhuōzi"),
        correctAnswer = "请把,书,放,在,桌子,上",
        audioToSpeak = "请把书放在桌子上。"
    )
)
