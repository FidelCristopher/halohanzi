package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 6: Berapa (Kecil & Besar)
 * Kosakata: 几 (jǐ), 多少 (duōshao)
 */

val bab3Stage6Part1Exercises = listOf(
    Exercise(
        id = "u3_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你家有几口人",
        targetPinyin = "Nǐ jiā yǒu jǐ kǒurén",
        targetTranslation = "Di keluargamu ada berapa orang?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("几:jǐ", "你:Nǐ", "家:jiā", "口人:kǒurén", "有:yǒu"),
        correctAnswer = "你,家,有,几,口人",
        audioToSpeak = "你家有几口人。"
    ),
    Exercise(
        id = "u3_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个多少钱",
        targetPinyin = "Zhè gè duōshao qián",
        targetTranslation = "Ini harganya berapa?",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("个:gè", "多少:duōshao", "钱:qián", "这:Zhè"),
        correctAnswer = "这,个,多少,钱",
        audioToSpeak = "这个多少钱。"
    ),
    Exercise(
        id = "u3_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你家有几口人",
        targetPinyin = "Nǐ jiā yǒu jǐ kǒurén",
        targetTranslation = "Di keluargamu ada berapa orang?",
        sentenceWithBlank = "____ 家 有 几 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "口人:kǒurén", "几:jǐ", "家:jiā"),
        correctAnswer = "你,口人",
        audioToSpeak = "你家有几口人。"
    ),
    Exercise(
        id = "u3_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个多少钱",
        targetPinyin = "Zhè gè duōshao qián",
        targetTranslation = "Ini harganya berapa?",
        sentenceWithBlank = "____ 个 多少 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "钱:qián", "个:gè", "多少:duōshao"),
        correctAnswer = "这,钱",
        audioToSpeak = "这个多少钱。"
    ),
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
            PictureOption("u3_s6_p1_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u3_s6_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u3_s6_p1_p1_1", "berapa (jumlah kecil)", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s6_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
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
            PictureOption("u3_s6_p1_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u3_s6_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u3_s6_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u3_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s6_p1_q3_pc1_opt1", "satu", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s6_p1_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u3_s6_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u3_s6_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u3_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s6_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u3_s6_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u3_s6_p1_q3_pc2_opt3", "dua", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s6_p1_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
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
        sentenceWithBlank = "Di keluargamu ada ________ orang?",
        options = listOf("satu", "dua", "berapa (jumlah kecil)", "tiga"),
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
        wordChips = listOf("几:jǐ", "你:Nǐ", "家:jiā", "口人:kǒurén", "有:yǒu"),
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
        wordChips = listOf("个:gè", "多少:duōshao", "钱:qián", "这:Zhè"),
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
            PictureOption("u3_s6_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u3_s6_p2_p1_1", "berapa (jumlah kecil)", "", R.drawable.art_num_digits, true),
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
            PictureOption("u3_s6_p2_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u3_s6_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u3_s6_p2_p2_1", "berapa banyak / berapa harga", "", R.drawable.art_log_question, true),
            PictureOption("u3_s6_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u3_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s6_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u3_s6_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u3_s6_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u3_s6_p2_q3_pc1_opt3", "satu", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u3_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s6_p2_q3_pc2_opt4", "dua", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s6_p2_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u3_s6_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u3_s6_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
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
        sentenceWithBlank = "Permisi, satu kati apel ini harganya ________?",
        options = listOf("berapa (jumlah kecil)", "tiga", "dua", "satu"),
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
        wordChips = listOf("这:zhè", "请问:Qǐngwèn", "苹果:píngguǒ", "斤:jīn", "钱:qián", "多少:duōshao"),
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
        wordChips = listOf("几:jǐ", "个:gè", "你想:Nǐxiǎng", "面包:miànbāo", "吃:chī", "买:mǎi"),
        correctAnswer = "你想,买,几,个,面包,吃",
        audioToSpeak = "你想买几个面包吃。"
    )
)
