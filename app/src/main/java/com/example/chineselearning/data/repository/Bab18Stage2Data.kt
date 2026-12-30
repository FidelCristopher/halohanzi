package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 18 - Stage 2: Putih & Hitam
 * Kosakata: 白色 (báisè), 黑色 (hēisè)
 */

val bab18Stage2Part1Exercises = listOf(
    Exercise(
        id = "u18_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "白色衬衫很干净",
        targetPinyin = "Báisè chènshān hěn gānjìng",
        targetTranslation = "Kemeja putih sangat rapi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("干净:gānjìng", "衬衫:chènshān", "很:hěn", "白色:Báisè"),
        correctAnswer = "白色,衬衫,很,干净",
        audioToSpeak = "白色衬衫很干净。"
    ),
    Exercise(
        id = "u18_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "黑色背包很百搭",
        targetPinyin = "Hēisè bēibāo hěn bǎidā",
        targetTranslation = "Tas ransel hitam mudah dipadukan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("黑色:Hēisè", "背包:bēibāo", "很:hěn", "百搭:bǎidā"),
        correctAnswer = "黑色,背包,很,百搭",
        audioToSpeak = "黑色背包很百搭。"
    ),
    Exercise(
        id = "u18_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "白色衬衫很干净",
        targetPinyin = "Báisè chènshān hěn gānjìng",
        targetTranslation = "Kemeja putih sangat rapi.",
        sentenceWithBlank = "____ 衬衫 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("白色:Báisè", "干净:gānjìng", "衬衫:chènshān", "很:hěn"),
        correctAnswer = "白色,干净",
        audioToSpeak = "白色衬衫很干净。"
    ),
    Exercise(
        id = "u18_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "黑色背包很百搭",
        targetPinyin = "Hēisè bēibāo hěn bǎidā",
        targetTranslation = "Tas ransel hitam mudah dipadukan.",
        sentenceWithBlank = "____ 背包 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("黑色:Hēisè", "百搭:bǎidā", "背包:bēibāo", "很:hěn"),
        correctAnswer = "黑色,百搭",
        audioToSpeak = "黑色背包很百搭。"
    ),
    Exercise(
        id = "u18_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白色",
        targetPinyin = "báisè",
        targetTranslation = "warna putih",
        correctAnswer = "warna putih",
        audioToSpeak = "白色",
        pictureOptions = listOf(
            PictureOption("u18_s2_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u18_s2_p1_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u18_s2_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u18_s2_p1_p1_1", "warna putih", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u18_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黑色",
        targetPinyin = "hēisè",
        targetTranslation = "warna hitam",
        correctAnswer = "warna hitam",
        audioToSpeak = "黑色",
        pictureOptions = listOf(
            PictureOption("u18_s2_p1_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u18_s2_p1_p2_1", "warna hitam", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s2_p1_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u18_s2_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u18_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s2_p1_q3_pc1_opt2", "warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s2_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u18_s2_p1_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u18_s2_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u18_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s2_p1_q3_pc2_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u18_s2_p1_q3_pc2_opt1", "warna merah", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s2_p1_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u18_s2_p1_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u18_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s2_p1_q3_1", "白色", "báisè", "warna putih"),
            MatchPairItem("u18_s2_p1_q3_2", "黑色", "hēisè", "warna hitam"),
            MatchPairItem("u18_s2_p1_q3_3", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s2_p1_q3_4", "红色", "hóngsè", "warna merah")
        )
    ),
    Exercise(
        id = "u18_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna putih",
        sentenceWithBlank = "白色 (________)",
        targetHanzi = "白色",
        targetPinyin = "báisè",
        correctAnswer = "baise",
        keyboardKeys = listOf("b", "a", "i", "s", "e", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "白色"
    ),
    Exercise(
        id = "u18_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna hitam",
        sentenceWithBlank = "黑色 (________)",
        targetHanzi = "黑色",
        targetPinyin = "hēisè",
        correctAnswer = "heise",
        keyboardKeys = listOf("h", "e", "i", "s", "a", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "黑色"
    ),
    Exercise(
        id = "u18_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "白色 衬衫 很 干净",
        targetPinyin = "Báisè chènshān hěn gānjìng",
        targetTranslation = "Kemeja putih sangat rapi.",
        options = listOf(
            "Kemeja putih sangat rapi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kemeja putih sangat rapi.",
        audioToSpeak = "白色衬衫很干净。"
    ),
    Exercise(
        id = "u18_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "黑色 背包 很 百搭",
        targetPinyin = "Hēisè bēibāo hěn bǎidā",
        targetTranslation = "Tas ransel hitam mudah dipadukan.",
        options = listOf(
            "Tas ransel hitam mudah dipadukan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tas ransel hitam mudah dipadukan.",
        audioToSpeak = "黑色背包很百搭。"
    ),
    Exercise(
        id = "u18_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "白色 衬衫 很 干净",
        targetPinyin = "Báisè chènshān hěn gānjìng",
        targetTranslation = "Kemeja putih sangat rapi.",
        sentenceWithBlank = "Arti dari 「白色」 adalah ________.",
        options = listOf("warna hitam", "warna putih", "warna", "warna merah"),
        correctAnswer = "warna putih",
        audioToSpeak = "白色衬衫很干净。"
    ),
    Exercise(
        id = "u18_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemeja putih sangat rapi.",
        targetHanzi = "白色 衬衫 很 干净",
        targetPinyin = "Báisè chènshān hěn gānjìng",
        wordChips = listOf("干净:gānjìng", "衬衫:chènshān", "很:hěn", "白色:Báisè"),
        correctAnswer = "白色,衬衫,很,干净",
        illustrationRes = 0,
        audioToSpeak = "白色衬衫很干净。"
    ),
    Exercise(
        id = "u18_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tas ransel hitam mudah dipadukan.",
        targetHanzi = "黑色 背包 很 百搭",
        targetPinyin = "Hēisè bēibāo hěn bǎidā",
        wordChips = listOf("黑色:Hēisè", "背包:bēibāo", "很:hěn", "百搭:bǎidā"),
        correctAnswer = "黑色,背包,很,百搭",
        audioToSpeak = "黑色背包很百搭。"
    )
)

val bab18Stage2Part2Exercises = listOf(
    Exercise(
        id = "u18_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白色",
        targetPinyin = "báisè",
        targetTranslation = "warna putih",
        correctAnswer = "warna putih",
        audioToSpeak = "白色",
        pictureOptions = listOf(
            PictureOption("u18_s2_p2_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u18_s2_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u18_s2_p2_p1_1", "warna putih", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s2_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u18_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黑色",
        targetPinyin = "hēisè",
        targetTranslation = "warna hitam",
        correctAnswer = "warna hitam",
        audioToSpeak = "黑色",
        pictureOptions = listOf(
            PictureOption("u18_s2_p2_p2_1", "warna hitam", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s2_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u18_s2_p2_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u18_s2_p2_p2_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u18_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s2_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u18_s2_p2_q3_pc1_opt4", "warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s2_p2_q3_pc1_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u18_s2_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u18_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s2_p2_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u18_s2_p2_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u18_s2_p2_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u18_s2_p2_q3_pc2_opt3", "warna merah", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u18_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s2_p2_q3_1", "白色", "báisè", "warna putih"),
            MatchPairItem("u18_s2_p2_q3_2", "黑色", "hēisè", "warna hitam"),
            MatchPairItem("u18_s2_p2_q3_3", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s2_p2_q3_4", "红色", "hóngsè", "warna merah")
        )
    ),
    Exercise(
        id = "u18_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna putih",
        sentenceWithBlank = "白色 (________)",
        targetHanzi = "白色",
        targetPinyin = "báisè",
        correctAnswer = "baise",
        keyboardKeys = listOf("b", "a", "i", "s", "e", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "白色"
    ),
    Exercise(
        id = "u18_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna hitam",
        sentenceWithBlank = "黑色 (________)",
        targetHanzi = "黑色",
        targetPinyin = "hēisè",
        correctAnswer = "heise",
        keyboardKeys = listOf("h", "e", "i", "s", "a", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "黑色"
    ),
    Exercise(
        id = "u18_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子 上 放着 一只 白色 咖啡杯",
        targetPinyin = "Zhuōzi shàng fàngzhe yìzhī báisè kāfēibēi",
        targetTranslation = "Di atas meja ada sebuah cangkir kopi putih.",
        options = listOf(
            "Di atas meja ada sebuah cangkir kopi putih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di atas meja ada sebuah cangkir kopi putih.",
        audioToSpeak = "桌子上放着一只白色咖啡杯。"
    ),
    Exercise(
        id = "u18_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 买了 一 双 黑色 皮鞋",
        targetPinyin = "Bàba mǎile yì shuāng hēisè píxié",
        targetTranslation = "Ayah membeli sepasang sepatu kulit warna hitam.",
        options = listOf(
            "Ayah membeli sepasang sepatu kulit warna hitam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayah membeli sepasang sepatu kulit warna hitam.",
        audioToSpeak = "爸爸买了一双黑色皮鞋。"
    ),
    Exercise(
        id = "u18_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "桌子 上 放着 一只 白色 咖啡杯",
        targetPinyin = "Zhuōzi shàng fàngzhe yìzhī báisè kāfēibēi",
        targetTranslation = "Di atas meja ada sebuah cangkir kopi putih.",
        sentenceWithBlank = "Arti dari 「白色」 adalah ________.",
        options = listOf("warna hitam", "warna putih", "warna merah", "warna"),
        correctAnswer = "warna putih",
        audioToSpeak = "桌子上放着一只白色咖啡杯。"
    ),
    Exercise(
        id = "u18_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas meja ada sebuah cangkir kopi putih.",
        targetHanzi = "桌子 上 放着 一只 白色 咖啡杯",
        targetPinyin = "Zhuōzi shàng fàngzhe yìzhī báisè kāfēibēi",
        wordChips = listOf("白色:báisè", "咖啡杯:kāfēibēi", "桌子:Zhuōzi", "放着:fàngzhe", "一只:yìzhī", "上:shàng"),
        correctAnswer = "桌子,上,放着,一只,白色,咖啡杯",
        illustrationRes = 0,
        audioToSpeak = "桌子上放着一只白色咖啡杯。"
    ),
    Exercise(
        id = "u18_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ayah membeli sepasang sepatu kulit warna hitam.",
        targetHanzi = "爸爸 买了 一 双 黑色 皮鞋",
        targetPinyin = "Bàba mǎile yì shuāng hēisè píxié",
        wordChips = listOf("爸爸:Bàba", "双:shuāng", "皮鞋:píxié", "黑色:hēisè", "一:yì", "买了:mǎile"),
        correctAnswer = "爸爸,买了,一,双,黑色,皮鞋",
        audioToSpeak = "爸爸买了一双黑色皮鞋。"
    )
)
