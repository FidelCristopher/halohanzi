package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 274 - Stage 5: Makmur, Generasi Penerus & Orang Banyak
 * Kosakata: 富裕 (fùyù), 后人 (hòurén), 众人 (zhòngrén)
 */

val bab274Stage5Part1Exercises = listOf(
    Exercise(
        id = "u274_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "经过多年发展这个小村庄变得越来越富裕",
        targetPinyin = "Jīngguò duōnián fāzhǎn zhège xiǎocūnzhuāng biànde yuèláiyuè fùyù",
        targetTranslation = "Setelah berkembang bertahun-tahun, desa kecil ini menjadi makin makmur.",
        dialogueSpeakerText = "保护好绿水青山是留给后人最美的礼物",
        dialogueSpeakerPinyin = "Bǎohù hǎo lǜshuǐqīngshān shì liúgěi hòurén zuìměide lǐwù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("多年:duōnián", "小村庄:xiǎocūnzhuāng", "发展:fāzhǎn", "这个:zhège", "经过:Jīngguò", "富裕:fùyù", "变得:biànde", "越来越:yuèláiyuè"),
        correctAnswer = "经过,多年,发展,这个,小村庄,变得,越来越,富裕",
        audioToSpeak = "经过多年发展这个小村庄变得越来越富裕。"
    ),
    Exercise(
        id = "u274_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "保护好绿水青山是留给后人最美的礼物",
        targetPinyin = "Bǎohù hǎo lǜshuǐqīngshān shì liúgěi hòurén zuìměide lǐwù",
        targetTranslation = "Menjaga alam hijau adalah hadiah terindah bagi generasi penerus.",
        dialogueSpeakerText = "经过多年发展这个小村庄变得越来越富裕",
        dialogueSpeakerPinyin = "Jīngguò duōnián fāzhǎn zhège xiǎocūnzhuāng biànde yuèláiyuè fùyù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("绿水青山:lǜshuǐqīngshān", "后人:hòurén", "最美的:zuìměide", "礼物:lǐwù", "保护:Bǎohù", "好:hǎo", "是:shì", "留给:liúgěi"),
        correctAnswer = "保护,好,绿水青山,是,留给,后人,最美的,礼物",
        audioToSpeak = "保护好绿水青山是留给后人最美的礼物。"
    ),
    Exercise(
        id = "u274_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "经过多年发展这个小村庄变得越来越富裕",
        targetPinyin = "Jīngguò duōnián fāzhǎn zhège xiǎocūnzhuāng biànde yuèláiyuè fùyù",
        targetTranslation = "Setelah berkembang bertahun-tahun, desa kecil ini menjadi makin makmur.",
        sentenceWithBlank = "____ 多年 发展 这个 小村庄 变得 越来越 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("经过:Jīngguò", "富裕:fùyù", "多年:duōnián", "小村庄:xiǎocūnzhuāng"),
        correctAnswer = "经过,富裕",
        audioToSpeak = "经过多年发展这个小村庄变得越来越富裕。"
    ),
    Exercise(
        id = "u274_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "保护好绿水青山是留给后人最美的礼物",
        targetPinyin = "Bǎohù hǎo lǜshuǐqīngshān shì liúgěi hòurén zuìměide lǐwù",
        targetTranslation = "Menjaga alam hijau adalah hadiah terindah bagi generasi penerus.",
        sentenceWithBlank = "____ 好 绿水青山 是 留给 后人 最美的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("保护:Bǎohù", "礼物:lǐwù", "绿水青山:lǜshuǐqīngshān", "后人:hòurén"),
        correctAnswer = "保护,礼物",
        audioToSpeak = "保护好绿水青山是留给后人最美的礼物。"
    ),
    Exercise(
        id = "u274_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "富裕",
        targetPinyin = "fùyù",
        targetTranslation = "makmur / sejahtera",
        correctAnswer = "makmur / sejahtera",
        audioToSpeak = "富裕",
        pictureOptions = listOf(
            PictureOption("u274_s5_p1_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u274_s5_p1_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u274_s5_p1_p1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u274_s5_p1_p1_1", "makmur / sejahtera", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u274_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后人",
        targetPinyin = "hòurén",
        targetTranslation = "generasi penerus",
        correctAnswer = "generasi penerus",
        audioToSpeak = "后人",
        pictureOptions = listOf(
            PictureOption("u274_s5_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u274_s5_p1_p2_1", "generasi penerus", "", R.drawable.art_pos_back, true),
            PictureOption("u274_s5_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u274_s5_p1_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u274_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s5_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u274_s5_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u274_s5_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u274_s5_p1_q3_pc1_opt1", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u274_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s5_p1_q3_pc2_opt2", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u274_s5_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u274_s5_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u274_s5_p1_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u274_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s5_p1_q3_1", "富裕", "fùyù", "makmur / sejahtera"),
            MatchPairItem("u274_s5_p1_q3_2", "后人", "hòurén", "generasi penerus"),
            MatchPairItem("u274_s5_p1_q3_3", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s5_p1_q3_4", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum")
        )
    ),
    Exercise(
        id = "u274_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makmur / sejahtera",
        sentenceWithBlank = "富裕 (________)",
        targetHanzi = "富裕",
        targetPinyin = "fùyù",
        correctAnswer = "fuyu",
        keyboardKeys = listOf("f", "u", "y", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "富裕"
    ),
    Exercise(
        id = "u274_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "generasi penerus",
        sentenceWithBlank = "后人 (________)",
        targetHanzi = "后人",
        targetPinyin = "hòurén",
        correctAnswer = "houren",
        keyboardKeys = listOf("h", "o", "u", "r", "e", "n", "a", "i", "b", "d", "g", "j"),
        audioToSpeak = "后人"
    ),
    Exercise(
        id = "u274_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 多年 发展 这个 小村庄 变得 越来越 富裕",
        targetPinyin = "Jīngguò duōnián fāzhǎn zhège xiǎocūnzhuāng biànde yuèláiyuè fùyù",
        targetTranslation = "Setelah berkembang bertahun-tahun, desa kecil ini menjadi makin makmur.",
        options = listOf(
            "Setelah berkembang bertahun-tahun, desa kecil ini menjadi makin makmur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah berkembang bertahun-tahun, desa kecil ini menjadi makin makmur.",
        audioToSpeak = "经过多年发展这个小村庄变得越来越富裕。"
    ),
    Exercise(
        id = "u274_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保护 好 绿水青山 是 留给 后人 最美的 礼物",
        targetPinyin = "Bǎohù hǎo lǜshuǐqīngshān shì liúgěi hòurén zuìměide lǐwù",
        targetTranslation = "Menjaga alam hijau adalah hadiah terindah bagi generasi penerus.",
        options = listOf(
            "Menjaga alam hijau adalah hadiah terindah bagi generasi penerus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjaga alam hijau adalah hadiah terindah bagi generasi penerus.",
        audioToSpeak = "保护好绿水青山是留给后人最美的礼物。"
    ),
    Exercise(
        id = "u274_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过 多年 发展 这个 小村庄 变得 越来越 富裕",
        targetPinyin = "Jīngguò duōnián fāzhǎn zhège xiǎocūnzhuāng biànde yuèláiyuè fùyù",
        targetTranslation = "Setelah berkembang bertahun-tahun, desa kecil ini menjadi makin makmur.",
        sentenceWithBlank = "Setelah berkembang bertahun-tahun, desa kecil ini menjadi makin ________.",
        options = listOf("makmur", "segala aspek", "sangat krusial", "sebagaimana diketahui umum"),
        correctAnswer = "makmur",
        audioToSpeak = "经过多年发展这个小村庄变得越来越富裕。"
    ),
    Exercise(
        id = "u274_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah berkembang bertahun-tahun, desa kecil ini menjadi makin makmur.",
        targetHanzi = "经过 多年 发展 这个 小村庄 变得 越来越 富裕",
        targetPinyin = "Jīngguò duōnián fāzhǎn zhège xiǎocūnzhuāng biànde yuèláiyuè fùyù",
        wordChips = listOf("多年:duōnián", "小村庄:xiǎocūnzhuāng", "发展:fāzhǎn", "这个:zhège", "经过:Jīngguò", "富裕:fùyù", "变得:biànde", "越来越:yuèláiyuè"),
        correctAnswer = "经过,多年,发展,这个,小村庄,变得,越来越,富裕",
        illustrationRes = 0,
        audioToSpeak = "经过多年发展这个小村庄变得越来越富裕。"
    ),
    Exercise(
        id = "u274_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menjaga alam hijau adalah hadiah terindah bagi generasi penerus.",
        targetHanzi = "保护 好 绿水青山 是 留给 后人 最美的 礼物",
        targetPinyin = "Bǎohù hǎo lǜshuǐqīngshān shì liúgěi hòurén zuìměide lǐwù",
        wordChips = listOf("绿水青山:lǜshuǐqīngshān", "后人:hòurén", "最美的:zuìměide", "礼物:lǐwù", "保护:Bǎohù", "好:hǎo", "是:shì", "留给:liúgěi"),
        correctAnswer = "保护,好,绿水青山,是,留给,后人,最美的,礼物",
        audioToSpeak = "保护好绿水青山是留给后人最美的礼物。"
    )
)

val bab274Stage5Part2Exercises = listOf(
    Exercise(
        id = "u274_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后人",
        targetPinyin = "hòurén",
        targetTranslation = "generasi penerus",
        correctAnswer = "generasi penerus",
        audioToSpeak = "后人",
        pictureOptions = listOf(
            PictureOption("u274_s5_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u274_s5_p2_p1_1", "generasi penerus", "", R.drawable.art_pos_back, true),
            PictureOption("u274_s5_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u274_s5_p2_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u274_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众人",
        targetPinyin = "zhòngrén",
        targetTranslation = "orang banyak / semua orang",
        correctAnswer = "orang banyak / semua orang",
        audioToSpeak = "众人",
        pictureOptions = listOf(
            PictureOption("u274_s5_p2_p2_1", "orang banyak / semua orang", "", R.drawable.art_person_single, true),
            PictureOption("u274_s5_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u274_s5_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u274_s5_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u274_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s5_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u274_s5_p2_q3_pc1_opt1", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u274_s5_p2_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u274_s5_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u274_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s5_p2_q3_pc2_opt4", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u274_s5_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u274_s5_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u274_s5_p2_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u274_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s5_p2_q3_1", "后人", "hòurén", "generasi penerus"),
            MatchPairItem("u274_s5_p2_q3_2", "众人", "zhòngrén", "orang banyak / semua orang"),
            MatchPairItem("u274_s5_p2_q3_3", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s5_p2_q3_4", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum")
        )
    ),
    Exercise(
        id = "u274_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "generasi penerus",
        sentenceWithBlank = "后人 (________)",
        targetHanzi = "后人",
        targetPinyin = "hòurén",
        correctAnswer = "houren",
        keyboardKeys = listOf("h", "o", "u", "r", "e", "n", "a", "i", "b", "d", "g", "j"),
        audioToSpeak = "后人"
    ),
    Exercise(
        id = "u274_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang banyak / semua orang",
        sentenceWithBlank = "众人 (________)",
        targetHanzi = "众人",
        targetPinyin = "zhòngrén",
        correctAnswer = "zhongren",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "r", "e", "a", "i", "u", "b", "d"),
        audioToSpeak = "众人"
    ),
    Exercise(
        id = "u274_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "魔术师 精彩的 表演 赢得了 众人 的 阵阵 掌声",
        targetPinyin = "Móshùshī jīngcǎide biǎoyǎn yíngdéle zhòngrén de zhènzhèn zhǎngshēng",
        targetTranslation = "Aksi pesulap yang memukau disambut tepuk tangan meriah semua orang.",
        options = listOf(
            "Aksi pesulap yang memukau disambut tepuk tangan meriah semua orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Aksi pesulap yang memukau disambut tepuk tangan meriah semua orang.",
        audioToSpeak = "魔术师精彩的表演赢得了众人的阵阵掌声。"
    ),
    Exercise(
        id = "u274_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "俗话说 众人 拾柴 火焰高 团结 力量 大",
        targetPinyin = "Súhuàshuō zhòngrén shíchái huǒyàngāo tuánjié lìliàng dà",
        targetTranslation = "Pepatah berkata, bersatu kita teguh, tenaga bersama sangat besar.",
        options = listOf(
            "Pepatah berkata, bersatu kita teguh, tenaga bersama sangat besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pepatah berkata, bersatu kita teguh, tenaga bersama sangat besar.",
        audioToSpeak = "俗话说众人拾柴火焰高团结力量大。"
    ),
    Exercise(
        id = "u274_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "魔术师 精彩的 表演 赢得了 众人 的 阵阵 掌声",
        targetPinyin = "Móshùshī jīngcǎide biǎoyǎn yíngdéle zhòngrén de zhènzhèn zhǎngshēng",
        targetTranslation = "Aksi pesulap yang memukau disambut tepuk tangan meriah semua orang.",
        sentenceWithBlank = "Arti dari 「后人」 adalah ________.",
        options = listOf("sangat krusial", "segala aspek", "generasi penerus", "sebagaimana diketahui umum"),
        correctAnswer = "generasi penerus",
        audioToSpeak = "魔术师精彩的表演赢得了众人的阵阵掌声。"
    ),
    Exercise(
        id = "u274_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aksi pesulap yang memukau disambut tepuk tangan meriah semua orang.",
        targetHanzi = "魔术师 精彩的 表演 赢得了 众人 的 阵阵 掌声",
        targetPinyin = "Móshùshī jīngcǎide biǎoyǎn yíngdéle zhòngrén de zhènzhèn zhǎngshēng",
        wordChips = listOf("表演:biǎoyǎn", "精彩的:jīngcǎide", "阵阵:zhènzhèn", "的:de", "众人:zhòngrén", "魔术师:Móshùshī", "掌声:zhǎngshēng", "赢得了:yíngdéle"),
        correctAnswer = "魔术师,精彩的,表演,赢得了,众人,的,阵阵,掌声",
        illustrationRes = 0,
        audioToSpeak = "魔术师精彩的表演赢得了众人的阵阵掌声。"
    ),
    Exercise(
        id = "u274_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pepatah berkata, bersatu kita teguh, tenaga bersama sangat besar.",
        targetHanzi = "俗话说 众人 拾柴 火焰高 团结 力量 大",
        targetPinyin = "Súhuàshuō zhòngrén shíchái huǒyàngāo tuánjié lìliàng dà",
        wordChips = listOf("火焰高:huǒyàngāo", "团结:tuánjié", "俗话说:Súhuàshuō", "力量:lìliàng", "大:dà", "拾柴:shíchái", "众人:zhòngrén"),
        correctAnswer = "俗话说,众人,拾柴,火焰高,团结,力量,大",
        audioToSpeak = "俗话说众人拾柴火焰高团结力量大。"
    )
)
