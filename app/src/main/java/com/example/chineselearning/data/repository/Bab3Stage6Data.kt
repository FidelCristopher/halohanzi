package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 6: Berapa (Kecil & Besar)
 * Kosakata: 几 (jǐ), 多少 (duōshao)
 */

val bab3Stage6Part1Exercises = listOf(
    Exercise(
        id = "u3_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "几",
        targetPinyin = "jǐ",
        targetTranslation = "berapa (jumlah kecil)",
        correctAnswer = "berapa (jumlah kecil)",
        audioToSpeak = "几",
        pictureOptions = listOf(
            PictureOption("u3_s6_p1_p1_1", "berapa (jumlah kecil)", "", R.drawable.art_log_question, true),
            PictureOption("u3_s6_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u3_s6_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u3_s6_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u3_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多少",
        targetPinyin = "duōshao",
        targetTranslation = "berapa banyak / berapa harga",
        correctAnswer = "berapa banyak / berapa harga",
        audioToSpeak = "多少",
        pictureOptions = listOf(
            PictureOption("u3_s6_p1_p2_1", "berapa banyak / berapa harga", "", R.drawable.art_log_question, true),
            PictureOption("u3_s6_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u3_s6_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u3_s6_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u3_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s6_p1_q3_1", "几", "jǐ", "berapa (jumlah kecil)"),
            MatchPairItem("u3_s6_p1_q3_2", "多少", "duōshao", "berapa banyak / berapa harga"),
            MatchPairItem("u3_s6_p1_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s6_p1_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berapa (jumlah kecil)",
        sentenceWithBlank = "几 (________)",
        targetHanzi = "几",
        targetPinyin = "jǐ",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "几"
    ),
    Exercise(
        id = "u3_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berapa banyak / berapa harga",
        sentenceWithBlank = "多少 (________)",
        targetHanzi = "多少",
        targetPinyin = "duōshao",
        correctAnswer = "duoshao",
        keyboardKeys = listOf("d", "u", "o", "s", "h", "a", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "多少"
    ),
    Exercise(
        id = "u3_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 家 有 几 口人",
        targetPinyin = "Nǐ jiā yǒu jǐ kǒurén",
        targetTranslation = "Di keluargamu ada berapa orang?",
        options = listOf(
            "Di keluargamu ada berapa orang?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di keluargamu ada berapa orang?",
        audioToSpeak = "你家有几口人。"
    ),
    Exercise(
        id = "u3_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 多少 钱",
        targetPinyin = "Zhè gè duōshao qián",
        targetTranslation = "Ini harganya berapa?",
        options = listOf(
            "Ini harganya berapa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ini harganya berapa?",
        audioToSpeak = "这个多少钱。"
    ),
    Exercise(
        id = "u3_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 家 有 几 口人",
        targetPinyin = "Nǐ jiā yǒu jǐ kǒurén",
        targetTranslation = "Di keluargamu ada berapa orang?",
        sentenceWithBlank = "Di keluargamu ada berapa orang? (arti 几 = ________)",
        options = listOf("berapa (jumlah kecil)", "satu", "dua", "tiga"),
        correctAnswer = "berapa (jumlah kecil)",
        audioToSpeak = "你家有几口人。"
    ),
    Exercise(
        id = "u3_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di keluargamu ada berapa orang?",
        targetHanzi = "你 家 有 几 口人",
        targetPinyin = "Nǐ jiā yǒu jǐ kǒurén",
        wordChips = listOf("你:Nǐ", "家:jiā", "有:yǒu", "几:jǐ", "口人:kǒurén"),
        correctAnswer = "你,家,有,几,口人",
        illustrationRes = 0,
        audioToSpeak = "你家有几口人。"
    ),
    Exercise(
        id = "u3_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ini harganya berapa?",
        targetHanzi = "这 个 多少 钱",
        targetPinyin = "Zhè gè duōshao qián",
        wordChips = listOf("这:Zhè", "个:gè", "多少:duōshao", "钱:qián"),
        correctAnswer = "这,个,多少,钱",
        audioToSpeak = "这个多少钱。"
    )
)

val bab3Stage6Part2Exercises = listOf(
    Exercise(
        id = "u3_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "几",
        targetPinyin = "jǐ",
        targetTranslation = "berapa (jumlah kecil)",
        correctAnswer = "berapa (jumlah kecil)",
        audioToSpeak = "几",
        pictureOptions = listOf(
            PictureOption("u3_s6_p2_p1_1", "berapa (jumlah kecil)", "", R.drawable.art_log_question, true),
            PictureOption("u3_s6_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u3_s6_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u3_s6_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u3_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多少",
        targetPinyin = "duōshao",
        targetTranslation = "berapa banyak / berapa harga",
        correctAnswer = "berapa banyak / berapa harga",
        audioToSpeak = "多少",
        pictureOptions = listOf(
            PictureOption("u3_s6_p2_p2_1", "berapa banyak / berapa harga", "", R.drawable.art_log_question, true),
            PictureOption("u3_s6_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u3_s6_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u3_s6_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u3_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s6_p2_q3_1", "几", "jǐ", "berapa (jumlah kecil)"),
            MatchPairItem("u3_s6_p2_q3_2", "多少", "duōshao", "berapa banyak / berapa harga"),
            MatchPairItem("u3_s6_p2_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s6_p2_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berapa (jumlah kecil)",
        sentenceWithBlank = "几 (________)",
        targetHanzi = "几",
        targetPinyin = "jǐ",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "几"
    ),
    Exercise(
        id = "u3_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berapa banyak / berapa harga",
        sentenceWithBlank = "多少 (________)",
        targetHanzi = "多少",
        targetPinyin = "duōshao",
        correctAnswer = "duoshao",
        keyboardKeys = listOf("d", "u", "o", "s", "h", "a", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "多少"
    ),
    Exercise(
        id = "u3_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 这 斤 苹果 多少 钱",
        targetPinyin = "Qǐngwèn zhè jīn píngguǒ duōshao qián",
        targetTranslation = "Permisi, satu kati apel ini harganya berapa?",
        options = listOf(
            "Permisi, satu kati apel ini harganya berapa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, satu kati apel ini harganya berapa?",
        audioToSpeak = "请问这斤苹果多少钱。"
    ),
    Exercise(
        id = "u3_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你想 买 几 个 面包 吃",
        targetPinyin = "Nǐxiǎng mǎi jǐ gè miànbāo chī",
        targetTranslation = "Kamu mau beli berapa buah roti untuk dimakan?",
        options = listOf(
            "Kamu mau beli berapa buah roti untuk dimakan?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu mau beli berapa buah roti untuk dimakan?",
        audioToSpeak = "你想买几个面包吃。"
    ),
    Exercise(
        id = "u3_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请问 这 斤 苹果 多少 钱",
        targetPinyin = "Qǐngwèn zhè jīn píngguǒ duōshao qián",
        targetTranslation = "Permisi, satu kati apel ini harganya berapa?",
        sentenceWithBlank = "Permisi, satu kati apel ini harganya berapa? (arti 几 = ________)",
        options = listOf("berapa (jumlah kecil)", "satu", "dua", "tiga"),
        correctAnswer = "berapa (jumlah kecil)",
        audioToSpeak = "请问这斤苹果多少钱。"
    ),
    Exercise(
        id = "u3_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, satu kati apel ini harganya berapa?",
        targetHanzi = "请问 这 斤 苹果 多少 钱",
        targetPinyin = "Qǐngwèn zhè jīn píngguǒ duōshao qián",
        wordChips = listOf("请问:Qǐngwèn", "这:zhè", "斤:jīn", "苹果:píngguǒ", "多少:duōshao", "钱:qián"),
        correctAnswer = "请问,这,斤,苹果,多少,钱",
        illustrationRes = 0,
        audioToSpeak = "请问这斤苹果多少钱。"
    ),
    Exercise(
        id = "u3_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kamu mau beli berapa buah roti untuk dimakan?",
        targetHanzi = "你想 买 几 个 面包 吃",
        targetPinyin = "Nǐxiǎng mǎi jǐ gè miànbāo chī",
        wordChips = listOf("你想:Nǐxiǎng", "买:mǎi", "几:jǐ", "个:gè", "面包:miànbāo", "吃:chī"),
        correctAnswer = "你想,买,几,个,面包,吃",
        audioToSpeak = "你想买几个面包吃。"
    )
)
