package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 2: Toko & Supermarket
 * Kosakata: 商店 (shāngdiàn), 超市 (chāoshì)
 */

val bab8Stage2Part1Exercises = listOf(
    Exercise(
        id = "u8_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面有家商店",
        targetPinyin = "Qiánmiàn yǒu jiā shāngdiàn",
        targetTranslation = "Di depan ada sebuah toko.",
        dialogueSpeakerText = "下班后我去超市",
        dialogueSpeakerPinyin = "Xiàbān hòu wǒ qù chāoshì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("商店:shāngdiàn", "前面:Qiánmiàn", "有:yǒu", "家:jiā"),
        correctAnswer = "前面,有,家,商店",
        audioToSpeak = "前面有家商店。"
    ),
    Exercise(
        id = "u8_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下班后我去超市",
        targetPinyin = "Xiàbān hòu wǒ qù chāoshì",
        targetTranslation = "Sepulang kerja saya pergi ke supermarket.",
        dialogueSpeakerText = "前面有家商店",
        dialogueSpeakerPinyin = "Qiánmiàn yǒu jiā shāngdiàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:wǒ", "去:qù", "后:hòu", "超市:chāoshì", "下班:Xiàbān"),
        correctAnswer = "下班,后,我,去,超市",
        audioToSpeak = "下班后我去超市。"
    ),
    Exercise(
        id = "u8_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面有家商店",
        targetPinyin = "Qiánmiàn yǒu jiā shāngdiàn",
        targetTranslation = "Di depan ada sebuah toko.",
        sentenceWithBlank = "____ 有 家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "商店:shāngdiàn", "有:yǒu", "家:jiā"),
        correctAnswer = "前面,商店",
        audioToSpeak = "前面有家商店。"
    ),
    Exercise(
        id = "u8_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下班后我去超市",
        targetPinyin = "Xiàbān hòu wǒ qù chāoshì",
        targetTranslation = "Sepulang kerja saya pergi ke supermarket.",
        sentenceWithBlank = "____ 后 我 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下班:Xiàbān", "超市:chāoshì", "我:wǒ", "去:qù"),
        correctAnswer = "下班,超市",
        audioToSpeak = "下班后我去超市。"
    ),
    Exercise(
        id = "u8_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商店",
        targetPinyin = "shāngdiàn",
        targetTranslation = "toko",
        correctAnswer = "toko",
        audioToSpeak = "商店",
        pictureOptions = listOf(
            PictureOption("u8_s2_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u8_s2_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u8_s2_p1_p1_1", "toko", "", R.drawable.art_shop_store, true),
            PictureOption("u8_s2_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u8_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超市",
        targetPinyin = "chāoshì",
        targetTranslation = "supermarket",
        correctAnswer = "supermarket",
        audioToSpeak = "超市",
        pictureOptions = listOf(
            PictureOption("u8_s2_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u8_s2_p1_p2_1", "supermarket", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s2_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u8_s2_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u8_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s2_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u8_s2_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u8_s2_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u8_s2_p1_q3_pc1_opt4", "membeli", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u8_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s2_p1_q3_pc2_opt2", "menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s2_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u8_s2_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u8_s2_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u8_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s2_p1_q3_1", "商店", "shāngdiàn", "toko"),
            MatchPairItem("u8_s2_p1_q3_2", "超市", "chāoshì", "supermarket"),
            MatchPairItem("u8_s2_p1_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s2_p1_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "toko",
        sentenceWithBlank = "商店 (________)",
        targetHanzi = "商店",
        targetPinyin = "shāngdiàn",
        correctAnswer = "shangdian",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "d", "i", "e", "o", "u", "b", "j"),
        audioToSpeak = "商店"
    ),
    Exercise(
        id = "u8_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "supermarket",
        sentenceWithBlank = "超市 (________)",
        targetHanzi = "超市",
        targetPinyin = "chāoshì",
        correctAnswer = "chaoshi",
        keyboardKeys = listOf("c", "h", "a", "o", "s", "i", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "超市"
    ),
    Exercise(
        id = "u8_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 有 家 商店",
        targetPinyin = "Qiánmiàn yǒu jiā shāngdiàn",
        targetTranslation = "Di depan ada sebuah toko.",
        options = listOf(
            "Di depan ada sebuah toko.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di depan ada sebuah toko.",
        audioToSpeak = "前面有家商店。"
    ),
    Exercise(
        id = "u8_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下班 后 我 去 超市",
        targetPinyin = "Xiàbān hòu wǒ qù chāoshì",
        targetTranslation = "Sepulang kerja saya pergi ke supermarket.",
        options = listOf(
            "Sepulang kerja saya pergi ke supermarket.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepulang kerja saya pergi ke supermarket.",
        audioToSpeak = "下班后我去超市。"
    ),
    Exercise(
        id = "u8_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "前面 有 家 商店",
        targetPinyin = "Qiánmiàn yǒu jiā shāngdiàn",
        targetTranslation = "Di depan ada sebuah toko.",
        sentenceWithBlank = "Di depan ada sebuah ________.",
        options = listOf("menjual", "barang", "toko", "membeli"),
        correctAnswer = "toko",
        audioToSpeak = "前面有家商店。"
    ),
    Exercise(
        id = "u8_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan ada sebuah toko.",
        targetHanzi = "前面 有 家 商店",
        targetPinyin = "Qiánmiàn yǒu jiā shāngdiàn",
        wordChips = listOf("商店:shāngdiàn", "前面:Qiánmiàn", "有:yǒu", "家:jiā"),
        correctAnswer = "前面,有,家,商店",
        illustrationRes = 0,
        audioToSpeak = "前面有家商店。"
    ),
    Exercise(
        id = "u8_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sepulang kerja saya pergi ke supermarket.",
        targetHanzi = "下班 后 我 去 超市",
        targetPinyin = "Xiàbān hòu wǒ qù chāoshì",
        wordChips = listOf("我:wǒ", "去:qù", "后:hòu", "超市:chāoshì", "下班:Xiàbān"),
        correctAnswer = "下班,后,我,去,超市",
        audioToSpeak = "下班后我去超市。"
    )
)

val bab8Stage2Part2Exercises = listOf(
    Exercise(
        id = "u8_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商店",
        targetPinyin = "shāngdiàn",
        targetTranslation = "toko",
        correctAnswer = "toko",
        audioToSpeak = "商店",
        pictureOptions = listOf(
            PictureOption("u8_s2_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u8_s2_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u8_s2_p2_p1_1", "toko", "", R.drawable.art_shop_store, true),
            PictureOption("u8_s2_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u8_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超市",
        targetPinyin = "chāoshì",
        targetTranslation = "supermarket",
        correctAnswer = "supermarket",
        audioToSpeak = "超市",
        pictureOptions = listOf(
            PictureOption("u8_s2_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u8_s2_p2_p2_1", "supermarket", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s2_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u8_s2_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u8_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s2_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u8_s2_p2_q3_pc1_opt4", "membeli", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s2_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u8_s2_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u8_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s2_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u8_s2_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u8_s2_p2_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u8_s2_p2_q3_pc2_opt2", "menjual", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u8_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s2_p2_q3_1", "商店", "shāngdiàn", "toko"),
            MatchPairItem("u8_s2_p2_q3_2", "超市", "chāoshì", "supermarket"),
            MatchPairItem("u8_s2_p2_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s2_p2_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "toko",
        sentenceWithBlank = "商店 (________)",
        targetHanzi = "商店",
        targetPinyin = "shāngdiàn",
        correctAnswer = "shangdian",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "d", "i", "e", "o", "u", "b", "j"),
        audioToSpeak = "商店"
    ),
    Exercise(
        id = "u8_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "supermarket",
        sentenceWithBlank = "超市 (________)",
        targetHanzi = "超市",
        targetPinyin = "chāoshì",
        correctAnswer = "chaoshi",
        keyboardKeys = listOf("c", "h", "a", "o", "s", "i", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "超市"
    ),
    Exercise(
        id = "u8_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我家 楼下 有一 家 大 超市",
        targetPinyin = "Wǒjiā lóuxià yǒuyì jiā dà chāoshì",
        targetTranslation = "Di lantai bawah gedung rumah saya ada supermarket besar.",
        options = listOf(
            "Di lantai bawah gedung rumah saya ada supermarket besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di lantai bawah gedung rumah saya ada supermarket besar.",
        audioToSpeak = "我家楼下有一家大超市。"
    ),
    Exercise(
        id = "u8_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 商店 每天 晚上 九点 关门",
        targetPinyin = "Zhèjiā shāngdiàn měitiān wǎnshang jiǔdiǎn guānmén",
        targetTranslation = "Toko ini setiap malam tutup pukul sembilan.",
        options = listOf(
            "Toko ini setiap malam tutup pukul sembilan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Toko ini setiap malam tutup pukul sembilan.",
        audioToSpeak = "这家商店每天晚上九点关门。"
    ),
    Exercise(
        id = "u8_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我家 楼下 有一 家 大 超市",
        targetPinyin = "Wǒjiā lóuxià yǒuyì jiā dà chāoshì",
        targetTranslation = "Di lantai bawah gedung rumah saya ada supermarket besar.",
        sentenceWithBlank = "Arti dari 「商店」 adalah ________.",
        options = listOf("toko", "barang", "menjual", "membeli"),
        correctAnswer = "toko",
        audioToSpeak = "我家楼下有一家大超市。"
    ),
    Exercise(
        id = "u8_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di lantai bawah gedung rumah saya ada supermarket besar.",
        targetHanzi = "我家 楼下 有一 家 大 超市",
        targetPinyin = "Wǒjiā lóuxià yǒuyì jiā dà chāoshì",
        wordChips = listOf("我家:Wǒjiā", "超市:chāoshì", "家:jiā", "有一:yǒuyì", "楼下:lóuxià", "大:dà"),
        correctAnswer = "我家,楼下,有一,家,大,超市",
        illustrationRes = 0,
        audioToSpeak = "我家楼下有一家大超市。"
    ),
    Exercise(
        id = "u8_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Toko ini setiap malam tutup pukul sembilan.",
        targetHanzi = "这家 商店 每天 晚上 九点 关门",
        targetPinyin = "Zhèjiā shāngdiàn měitiān wǎnshang jiǔdiǎn guānmén",
        wordChips = listOf("关门:guānmén", "商店:shāngdiàn", "每天:měitiān", "九点:jiǔdiǎn", "晚上:wǎnshang", "这家:Zhèjiā"),
        correctAnswer = "这家,商店,每天,晚上,九点,关门",
        audioToSpeak = "这家商店每天晚上九点关门。"
    )
)
