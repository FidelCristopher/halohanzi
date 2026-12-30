package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 41 - Stage 6: Tingkat Kemahiran, Melatih & Berlatih
 * Kosakata: 水平 (shuǐpíng), 练 (liàn), 练习 (liànxí)
 */

val bab41Stage6Part1Exercises = listOf(
    Exercise(
        id = "u41_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她的汉语水平很高",
        targetPinyin = "Tā de Hànyǔ shuǐpíng hěngāo",
        targetTranslation = "Tingkat kemahiran Mandarinnya sangat tinggi.",
        dialogueSpeakerText = "每天坚持练习写汉字",
        dialogueSpeakerPinyin = "Měitiān jiānchí liànxí xiě Hànzì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很高:hěngāo", "水平:shuǐpíng", "的:de", "她:Tā", "汉语:Hànyǔ"),
        correctAnswer = "她,的,汉语,水平,很高",
        audioToSpeak = "她的汉语水平很高。"
    ),
    Exercise(
        id = "u41_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每天坚持练习写汉字",
        targetPinyin = "Měitiān jiānchí liànxí xiě Hànzì",
        targetTranslation = "Setiap hari rutin berlatih menulis aksara Hanzi.",
        dialogueSpeakerText = "她的汉语水平很高",
        dialogueSpeakerPinyin = "Tā de Hànyǔ shuǐpíng hěngāo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("汉字:Hànzì", "写:xiě", "练习:liànxí", "坚持:jiānchí", "每天:Měitiān"),
        correctAnswer = "每天,坚持,练习,写,汉字",
        audioToSpeak = "每天坚持练习写汉字。"
    ),
    Exercise(
        id = "u41_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她的汉语水平很高",
        targetPinyin = "Tā de Hànyǔ shuǐpíng hěngāo",
        targetTranslation = "Tingkat kemahiran Mandarinnya sangat tinggi.",
        sentenceWithBlank = "____ 的 汉语 水平 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "很高:hěngāo", "水平:shuǐpíng", "的:de"),
        correctAnswer = "她,很高",
        audioToSpeak = "她的汉语水平很高。"
    ),
    Exercise(
        id = "u41_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每天坚持练习写汉字",
        targetPinyin = "Měitiān jiānchí liànxí xiě Hànzì",
        targetTranslation = "Setiap hari rutin berlatih menulis aksara Hanzi.",
        sentenceWithBlank = "____ 坚持 练习 写 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每天:Měitiān", "汉字:Hànzì", "写:xiě", "练习:liànxí"),
        correctAnswer = "每天,汉字",
        audioToSpeak = "每天坚持练习写汉字。"
    ),
    Exercise(
        id = "u41_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水平",
        targetPinyin = "shuǐpíng",
        targetTranslation = "tingkat kemahiran",
        correctAnswer = "tingkat kemahiran",
        audioToSpeak = "水平",
        pictureOptions = listOf(
            PictureOption("u41_s6_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u41_s6_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u41_s6_p1_p1_1", "tingkat kemahiran", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u41_s6_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u41_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "练",
        targetPinyin = "liàn",
        targetTranslation = "melatih",
        correctAnswer = "melatih",
        audioToSpeak = "练",
        pictureOptions = listOf(
            PictureOption("u41_s6_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u41_s6_p1_p2_1", "melatih", "", R.drawable.art_two_friends, true),
            PictureOption("u41_s6_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u41_s6_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u41_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s6_p1_q3_pc1_opt1", "bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s6_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u41_s6_p1_q3_pc1_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u41_s6_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u41_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s6_p1_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u41_s6_p1_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u41_s6_p1_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u41_s6_p1_q3_pc2_opt1", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u41_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s6_p1_q3_1", "水平", "shuǐpíng", "tingkat kemahiran"),
            MatchPairItem("u41_s6_p1_q3_2", "练", "liàn", "melatih"),
            MatchPairItem("u41_s6_p1_q3_3", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s6_p1_q3_4", "词典", "cídiǎn", "kamus bahasa")
        )
    ),
    Exercise(
        id = "u41_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat kemahiran",
        sentenceWithBlank = "水平 (________)",
        targetHanzi = "水平",
        targetPinyin = "shuǐpíng",
        correctAnswer = "shuiping",
        keyboardKeys = listOf("s", "h", "u", "i", "p", "n", "g", "a", "e", "o", "b", "d"),
        audioToSpeak = "水平"
    ),
    Exercise(
        id = "u41_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melatih",
        sentenceWithBlank = "练 (________)",
        targetHanzi = "练",
        targetPinyin = "liàn",
        correctAnswer = "lian",
        keyboardKeys = listOf("l", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "练"
    ),
    Exercise(
        id = "u41_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 汉语 水平 很高",
        targetPinyin = "Tā de Hànyǔ shuǐpíng hěngāo",
        targetTranslation = "Tingkat kemahiran Mandarinnya sangat tinggi.",
        options = listOf(
            "Tingkat kemahiran Mandarinnya sangat tinggi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tingkat kemahiran Mandarinnya sangat tinggi.",
        audioToSpeak = "她的汉语水平很高。"
    ),
    Exercise(
        id = "u41_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 坚持 练习 写 汉字",
        targetPinyin = "Měitiān jiānchí liànxí xiě Hànzì",
        targetTranslation = "Setiap hari rutin berlatih menulis aksara Hanzi.",
        options = listOf(
            "Setiap hari rutin berlatih menulis aksara Hanzi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap hari rutin berlatih menulis aksara Hanzi.",
        audioToSpeak = "每天坚持练习写汉字。"
    ),
    Exercise(
        id = "u41_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 的 汉语 水平 很高",
        targetPinyin = "Tā de Hànyǔ shuǐpíng hěngāo",
        targetTranslation = "Tingkat kemahiran Mandarinnya sangat tinggi.",
        sentenceWithBlank = "________ Mandarinnya sangat tinggi.",
        options = listOf("kamus bahasa", "bahasa", "tingkat kemahiran", "kalimat (satuan)"),
        correctAnswer = "tingkat kemahiran",
        audioToSpeak = "她的汉语水平很高。"
    ),
    Exercise(
        id = "u41_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tingkat kemahiran Mandarinnya sangat tinggi.",
        targetHanzi = "她 的 汉语 水平 很高",
        targetPinyin = "Tā de Hànyǔ shuǐpíng hěngāo",
        wordChips = listOf("很高:hěngāo", "水平:shuǐpíng", "的:de", "她:Tā", "汉语:Hànyǔ"),
        correctAnswer = "她,的,汉语,水平,很高",
        illustrationRes = 0,
        audioToSpeak = "她的汉语水平很高。"
    ),
    Exercise(
        id = "u41_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap hari rutin berlatih menulis aksara Hanzi.",
        targetHanzi = "每天 坚持 练习 写 汉字",
        targetPinyin = "Měitiān jiānchí liànxí xiě Hànzì",
        wordChips = listOf("汉字:Hànzì", "写:xiě", "练习:liànxí", "坚持:jiānchí", "每天:Měitiān"),
        correctAnswer = "每天,坚持,练习,写,汉字",
        audioToSpeak = "每天坚持练习写汉字。"
    )
)

val bab41Stage6Part2Exercises = listOf(
    Exercise(
        id = "u41_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "练",
        targetPinyin = "liàn",
        targetTranslation = "melatih",
        correctAnswer = "melatih",
        audioToSpeak = "练",
        pictureOptions = listOf(
            PictureOption("u41_s6_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u41_s6_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u41_s6_p2_p1_1", "melatih", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u41_s6_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u41_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "练习",
        targetPinyin = "liànxí",
        targetTranslation = "berlatih / latihan",
        correctAnswer = "berlatih / latihan",
        audioToSpeak = "练习",
        pictureOptions = listOf(
            PictureOption("u41_s6_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u41_s6_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u41_s6_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u41_s6_p2_p2_1", "berlatih / latihan", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u41_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s6_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u41_s6_p2_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u41_s6_p2_q3_pc1_opt3", "bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s6_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u41_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s6_p2_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u41_s6_p2_q3_pc2_opt4", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s6_p2_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u41_s6_p2_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u41_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s6_p2_q3_1", "练", "liàn", "melatih"),
            MatchPairItem("u41_s6_p2_q3_2", "练习", "liànxí", "berlatih / latihan"),
            MatchPairItem("u41_s6_p2_q3_3", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s6_p2_q3_4", "词典", "cídiǎn", "kamus bahasa")
        )
    ),
    Exercise(
        id = "u41_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melatih",
        sentenceWithBlank = "练 (________)",
        targetHanzi = "练",
        targetPinyin = "liàn",
        correctAnswer = "lian",
        keyboardKeys = listOf("l", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "练"
    ),
    Exercise(
        id = "u41_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlatih / latihan",
        sentenceWithBlank = "练习 (________)",
        targetHanzi = "练习",
        targetPinyin = "liànxí",
        correctAnswer = "lianxi",
        keyboardKeys = listOf("l", "i", "a", "n", "x", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "练习"
    ),
    Exercise(
        id = "u41_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "想练好 口语最 重要的 就是敢开口 不要怕 说错",
        targetPinyin = "Xiǎngliànhǎo kǒuyǔzuì zhòngyàode jiùshìgǎnkāikǒu búyàopà shuōcuò",
        targetTranslation = "Ingin melatih berbicara paling penting berani buka mulut jangan takut salah.",
        options = listOf(
            "Ingin melatih berbicara paling penting berani buka mulut jangan takut salah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ingin melatih berbicara paling penting berani buka mulut jangan takut salah.",
        audioToSpeak = "想练好口语最重要的就是敢开口不要怕说错。"
    ),
    Exercise(
        id = "u41_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多做真题 练习 能帮你 准确测出 目前的 水平",
        targetPinyin = "Duōzuòzhēntí liànxí néngbāngnǐ zhǔnquècèchū mùqiánde shuǐpíng",
        targetTranslation = "Banyak latihan soal asli membantu mengukur tingkat kemahiran saat ini.",
        options = listOf(
            "Banyak latihan soal asli membantu mengukur tingkat kemahiran saat ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak latihan soal asli membantu mengukur tingkat kemahiran saat ini.",
        audioToSpeak = "多做真题练习能帮你准确测出目前的水平。"
    ),
    Exercise(
        id = "u41_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "想练好 口语最 重要的 就是敢开口 不要怕 说错",
        targetPinyin = "Xiǎngliànhǎo kǒuyǔzuì zhòngyàode jiùshìgǎnkāikǒu búyàopà shuōcuò",
        targetTranslation = "Ingin melatih berbicara paling penting berani buka mulut jangan takut salah.",
        sentenceWithBlank = "Ingin ________ berbicara paling penting berani buka mulut jangan takut salah.",
        options = listOf("melatih", "kalimat (satuan)", "kamus bahasa", "bahasa"),
        correctAnswer = "melatih",
        audioToSpeak = "想练好口语最重要的就是敢开口不要怕说错。"
    ),
    Exercise(
        id = "u41_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ingin melatih berbicara paling penting berani buka mulut jangan takut salah.",
        targetHanzi = "想练好 口语最 重要的 就是敢开口 不要怕 说错",
        targetPinyin = "Xiǎngliànhǎo kǒuyǔzuì zhòngyàode jiùshìgǎnkāikǒu búyàopà shuōcuò",
        wordChips = listOf("口语最:kǒuyǔzuì", "就是敢开口:jiùshìgǎnkāikǒu", "不要怕:búyàopà", "想练好:Xiǎngliànhǎo", "重要的:zhòngyàode", "说错:shuōcuò"),
        correctAnswer = "想练好,口语最,重要的,就是敢开口,不要怕,说错",
        illustrationRes = 0,
        audioToSpeak = "想练好口语最重要的就是敢开口不要怕说错。"
    ),
    Exercise(
        id = "u41_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Banyak latihan soal asli membantu mengukur tingkat kemahiran saat ini.",
        targetHanzi = "多做真题 练习 能帮你 准确测出 目前的 水平",
        targetPinyin = "Duōzuòzhēntí liànxí néngbāngnǐ zhǔnquècèchū mùqiánde shuǐpíng",
        wordChips = listOf("目前的:mùqiánde", "能帮你:néngbāngnǐ", "练习:liànxí", "水平:shuǐpíng", "多做真题:Duōzuòzhēntí", "准确测出:zhǔnquècèchū"),
        correctAnswer = "多做真题,练习,能帮你,准确测出,目前的,水平",
        audioToSpeak = "多做真题练习能帮你准确测出目前的水平。"
    )
)
