package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 263 - Stage 6: Lorong Gedung, Harta Benda & Mendayung
 * Kosakata: 楼道 (lóudào), 财物 (cáiwù), 划 (huá)
 */

val bab263Stage6Part1Exercises = listOf(
    Exercise(
        id = "u263_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请保持公共楼道畅通不要堆放杂物",
        targetPinyin = "Qǐng bǎochí gōnggòng lóudào chàngtōng búyào duīfàng záwù",
        targetTranslation = "Mohon jaga lorong gedung tetap lancar, jangan menumpuk barang.",
        dialogueSpeakerText = "人多拥挤时请看管好随身贵重财物",
        dialogueSpeakerPinyin = "Rénduō yōngjǐ shí qǐng kānguǎnhǎo suíshēn guìzhòng cáiwù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("楼道:lóudào", "保持:bǎochí", "不要:búyào", "杂物:záwù", "公共:gōnggòng", "堆放:duīfàng", "畅通:chàngtōng", "请:Qǐng"),
        correctAnswer = "请,保持,公共,楼道,畅通,不要,堆放,杂物",
        audioToSpeak = "请保持公共楼道畅通不要堆放杂物。"
    ),
    Exercise(
        id = "u263_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "人多拥挤时请看管好随身贵重财物",
        targetPinyin = "Rénduō yōngjǐ shí qǐng kānguǎnhǎo suíshēn guìzhòng cáiwù",
        targetTranslation = "Saat berada di keramaian, jaga baik-baik barang berharga Anda.",
        dialogueSpeakerText = "请保持公共楼道畅通不要堆放杂物",
        dialogueSpeakerPinyin = "Qǐng bǎochí gōnggòng lóudào chàngtōng búyào duīfàng záwù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("拥挤:yōngjǐ", "随身:suíshēn", "财物:cáiwù", "人多:Rénduō", "时:shí", "贵重:guìzhòng", "看管好:kānguǎnhǎo", "请:qǐng"),
        correctAnswer = "人多,拥挤,时,请,看管好,随身,贵重,财物",
        audioToSpeak = "人多拥挤时请看管好随身贵重财物。"
    ),
    Exercise(
        id = "u263_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请保持公共楼道畅通不要堆放杂物",
        targetPinyin = "Qǐng bǎochí gōnggòng lóudào chàngtōng búyào duīfàng záwù",
        targetTranslation = "Mohon jaga lorong gedung tetap lancar, jangan menumpuk barang.",
        sentenceWithBlank = "____ 保持 公共 楼道 畅通 不要 堆放 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "杂物:záwù", "楼道:lóudào", "保持:bǎochí"),
        correctAnswer = "请,杂物",
        audioToSpeak = "请保持公共楼道畅通不要堆放杂物。"
    ),
    Exercise(
        id = "u263_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "人多拥挤时请看管好随身贵重财物",
        targetPinyin = "Rénduō yōngjǐ shí qǐng kānguǎnhǎo suíshēn guìzhòng cáiwù",
        targetTranslation = "Saat berada di keramaian, jaga baik-baik barang berharga Anda.",
        sentenceWithBlank = "____ 拥挤 时 请 看管好 随身 贵重 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("人多:Rénduō", "财物:cáiwù", "拥挤:yōngjǐ", "随身:suíshēn"),
        correctAnswer = "人多,财物",
        audioToSpeak = "人多拥挤时请看管好随身贵重财物。"
    ),
    Exercise(
        id = "u263_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "楼道",
        targetPinyin = "lóudào",
        targetTranslation = "lorong tangga gedung",
        correctAnswer = "lorong tangga gedung",
        audioToSpeak = "楼道",
        pictureOptions = listOf(
            PictureOption("u263_s6_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u263_s6_p1_p1_1", "lorong tangga gedung", "", R.drawable.art_fam_room, true),
            PictureOption("u263_s6_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u263_s6_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u263_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财物",
        targetPinyin = "cáiwù",
        targetTranslation = "barang berharga / harta",
        correctAnswer = "barang berharga / harta",
        audioToSpeak = "财物",
        pictureOptions = listOf(
            PictureOption("u263_s6_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u263_s6_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u263_s6_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u263_s6_p1_p2_1", "barang berharga / harta", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u263_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s6_p1_q3_pc1_opt2", "klasik", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u263_s6_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u263_s6_p1_q3_pc1_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u263_s6_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u263_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s6_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u263_s6_p1_q3_pc2_opt2", "istana", "", R.drawable.art_person_king, true),
            PictureOption("u263_s6_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u263_s6_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u263_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s6_p1_q3_1", "楼道", "lóudào", "lorong tangga gedung"),
            MatchPairItem("u263_s6_p1_q3_2", "财物", "cáiwù", "barang berharga / harta"),
            MatchPairItem("u263_s6_p1_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s6_p1_q3_4", "宫", "gōng", "istana")
        )
    ),
    Exercise(
        id = "u263_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lorong tangga gedung",
        sentenceWithBlank = "楼道 (________)",
        targetHanzi = "楼道",
        targetPinyin = "lóudào",
        correctAnswer = "loudao",
        keyboardKeys = listOf("l", "o", "u", "d", "a", "e", "i", "b", "g", "h", "j", "m"),
        audioToSpeak = "楼道"
    ),
    Exercise(
        id = "u263_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barang berharga / harta",
        sentenceWithBlank = "财物 (________)",
        targetHanzi = "财物",
        targetPinyin = "cáiwù",
        correctAnswer = "caiwu",
        keyboardKeys = listOf("c", "a", "i", "w", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "财物"
    ),
    Exercise(
        id = "u263_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 保持 公共 楼道 畅通 不要 堆放 杂物",
        targetPinyin = "Qǐng bǎochí gōnggòng lóudào chàngtōng búyào duīfàng záwù",
        targetTranslation = "Mohon jaga lorong gedung tetap lancar, jangan menumpuk barang.",
        options = listOf(
            "Mohon jaga lorong gedung tetap lancar, jangan menumpuk barang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mohon jaga lorong gedung tetap lancar, jangan menumpuk barang.",
        audioToSpeak = "请保持公共楼道畅通不要堆放杂物。"
    ),
    Exercise(
        id = "u263_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人多 拥挤 时 请 看管好 随身 贵重 财物",
        targetPinyin = "Rénduō yōngjǐ shí qǐng kānguǎnhǎo suíshēn guìzhòng cáiwù",
        targetTranslation = "Saat berada di keramaian, jaga baik-baik barang berharga Anda.",
        options = listOf(
            "Saat berada di keramaian, jaga baik-baik barang berharga Anda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat berada di keramaian, jaga baik-baik barang berharga Anda.",
        audioToSpeak = "人多拥挤时请看管好随身贵重财物。"
    ),
    Exercise(
        id = "u263_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 保持 公共 楼道 畅通 不要 堆放 杂物",
        targetPinyin = "Qǐng bǎochí gōnggòng lóudào chàngtōng búyào duīfàng záwù",
        targetTranslation = "Mohon jaga lorong gedung tetap lancar, jangan menumpuk barang.",
        sentenceWithBlank = "Arti dari 「楼道」 adalah ________.",
        options = listOf("istana", "lorong tangga gedung", "warisan budaya", "klasik"),
        correctAnswer = "lorong tangga gedung",
        audioToSpeak = "请保持公共楼道畅通不要堆放杂物。"
    ),
    Exercise(
        id = "u263_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mohon jaga lorong gedung tetap lancar, jangan menumpuk barang.",
        targetHanzi = "请 保持 公共 楼道 畅通 不要 堆放 杂物",
        targetPinyin = "Qǐng bǎochí gōnggòng lóudào chàngtōng búyào duīfàng záwù",
        wordChips = listOf("楼道:lóudào", "保持:bǎochí", "不要:búyào", "杂物:záwù", "公共:gōnggòng", "堆放:duīfàng", "畅通:chàngtōng", "请:Qǐng"),
        correctAnswer = "请,保持,公共,楼道,畅通,不要,堆放,杂物",
        illustrationRes = 0,
        audioToSpeak = "请保持公共楼道畅通不要堆放杂物。"
    ),
    Exercise(
        id = "u263_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat berada di keramaian, jaga baik-baik barang berharga Anda.",
        targetHanzi = "人多 拥挤 时 请 看管好 随身 贵重 财物",
        targetPinyin = "Rénduō yōngjǐ shí qǐng kānguǎnhǎo suíshēn guìzhòng cáiwù",
        wordChips = listOf("拥挤:yōngjǐ", "随身:suíshēn", "财物:cáiwù", "人多:Rénduō", "时:shí", "贵重:guìzhòng", "看管好:kānguǎnhǎo", "请:qǐng"),
        correctAnswer = "人多,拥挤,时,请,看管好,随身,贵重,财物",
        audioToSpeak = "人多拥挤时请看管好随身贵重财物。"
    )
)

val bab263Stage6Part2Exercises = listOf(
    Exercise(
        id = "u263_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财物",
        targetPinyin = "cáiwù",
        targetTranslation = "barang berharga / harta",
        correctAnswer = "barang berharga / harta",
        audioToSpeak = "财物",
        pictureOptions = listOf(
            PictureOption("u263_s6_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u263_s6_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u263_s6_p2_p1_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u263_s6_p2_p1_1", "barang berharga / harta", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u263_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "划",
        targetPinyin = "huá",
        targetTranslation = "mendayung / menggesek",
        correctAnswer = "mendayung / menggesek",
        audioToSpeak = "划",
        pictureOptions = listOf(
            PictureOption("u263_s6_p2_p2_1", "mendayung / menggesek", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u263_s6_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u263_s6_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u263_s6_p2_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u263_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s6_p2_q3_pc1_opt3", "klasik", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u263_s6_p2_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u263_s6_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u263_s6_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u263_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s6_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u263_s6_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u263_s6_p2_q3_pc2_opt4", "istana", "", R.drawable.art_person_king, true),
            PictureOption("u263_s6_p2_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u263_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s6_p2_q3_1", "财物", "cáiwù", "barang berharga / harta"),
            MatchPairItem("u263_s6_p2_q3_2", "划", "huá", "mendayung / menggesek"),
            MatchPairItem("u263_s6_p2_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s6_p2_q3_4", "宫", "gōng", "istana")
        )
    ),
    Exercise(
        id = "u263_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barang berharga / harta",
        sentenceWithBlank = "财物 (________)",
        targetHanzi = "财物",
        targetPinyin = "cáiwù",
        correctAnswer = "caiwu",
        keyboardKeys = listOf("c", "a", "i", "w", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "财物"
    ),
    Exercise(
        id = "u263_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendayung / menggesek",
        sentenceWithBlank = "划 (________)",
        targetHanzi = "划",
        targetPinyin = "huá",
        correctAnswer = "hua",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "划"
    ),
    Exercise(
        id = "u263_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我们 去 北海 公园 租条 小船 划船",
        targetPinyin = "Zhōumò wǒmen qù Běihǎi gōngyuán zūtiáo xiǎochuán huáchuán",
        targetTranslation = "Akhir pekan kami menyewa perahu kecil untuk mendayung di Taman Beihai.",
        options = listOf(
            "Akhir pekan kami menyewa perahu kecil untuk mendayung di Taman Beihai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan kami menyewa perahu kecil untuk mendayung di Taman Beihai.",
        audioToSpeak = "周末我们去北海公园租条小船划船。"
    ),
    Exercise(
        id = "u263_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "离开 房间 前请 确认 个人 财物 无 遗漏",
        targetPinyin = "Líkāi fángjiān qiánqǐng quèrèn gèrén cáiwù wú yílòu",
        targetTranslation = "Sebelum meninggalkan kamar, pastikan tidak ada barang berharga tertinggal.",
        options = listOf(
            "Sebelum meninggalkan kamar, pastikan tidak ada barang berharga tertinggal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum meninggalkan kamar, pastikan tidak ada barang berharga tertinggal.",
        audioToSpeak = "离开房间前请确认个人财物无遗漏。"
    ),
    Exercise(
        id = "u263_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我们 去 北海 公园 租条 小船 划船",
        targetPinyin = "Zhōumò wǒmen qù Běihǎi gōngyuán zūtiáo xiǎochuán huáchuán",
        targetTranslation = "Akhir pekan kami menyewa perahu kecil untuk mendayung di Taman Beihai.",
        sentenceWithBlank = "Arti dari 「财物」 adalah ________.",
        options = listOf("klasik", "barang berharga", "istana", "warisan budaya"),
        correctAnswer = "barang berharga",
        audioToSpeak = "周末我们去北海公园租条小船划船。"
    ),
    Exercise(
        id = "u263_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan kami menyewa perahu kecil untuk mendayung di Taman Beihai.",
        targetHanzi = "周末 我们 去 北海 公园 租条 小船 划船",
        targetPinyin = "Zhōumò wǒmen qù Běihǎi gōngyuán zūtiáo xiǎochuán huáchuán",
        wordChips = listOf("租条:zūtiáo", "周末:Zhōumò", "去:qù", "公园:gōngyuán", "小船:xiǎochuán", "我们:wǒmen", "划船:huáchuán", "北海:Běihǎi"),
        correctAnswer = "周末,我们,去,北海,公园,租条,小船,划船",
        illustrationRes = 0,
        audioToSpeak = "周末我们去北海公园租条小船划船。"
    ),
    Exercise(
        id = "u263_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum meninggalkan kamar, pastikan tidak ada barang berharga tertinggal.",
        targetHanzi = "离开 房间 前请 确认 个人 财物 无 遗漏",
        targetPinyin = "Líkāi fángjiān qiánqǐng quèrèn gèrén cáiwù wú yílòu",
        wordChips = listOf("个人:gèrén", "房间:fángjiān", "财物:cáiwù", "离开:Líkāi", "前请:qiánqǐng", "遗漏:yílòu", "无:wú", "确认:quèrèn"),
        correctAnswer = "离开,房间,前请,确认,个人,财物,无,遗漏",
        audioToSpeak = "离开房间前请确认个人财物无遗漏。"
    )
)
