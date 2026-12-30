package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 238 - Stage 5: Nominal, Uang & Kupon
 * Kosakata: 金额 (jīn'é), 金钱 (jīnqián), 券 (quàn)
 */

val bab238Stage5Part1Exercises = listOf(
    Exercise(
        id = "u238_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "付款前请核对一下账单金额",
        targetPinyin = "Fùkuǎn qián qǐng héduì yíxià zhàngdān jīn'é",
        targetTranslation = "Sebelum membayar, harap periksa nominal tagihan terlebih dahulu.",
        dialogueSpeakerText = "有些东西是金钱买不到的",
        dialogueSpeakerPinyin = "Yǒuxiē dōngxi shì jīnqián mǎi bú dào de",
        dialogueBlankIsFirst = true,
        wordChips = listOf("账单:zhàngdān", "一下:yíxià", "付款:Fùkuǎn", "请:qǐng", "金额:jīn'é", "核对:héduì", "前:qián"),
        correctAnswer = "付款,前,请,核对,一下,账单,金额",
        audioToSpeak = "付款前请核对一下账单金额。"
    ),
    Exercise(
        id = "u238_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "有些东西是金钱买不到的",
        targetPinyin = "Yǒuxiē dōngxi shì jīnqián mǎi bú dào de",
        targetTranslation = "Ada beberapa hal yang tidak dapat dibeli dengan uang.",
        dialogueSpeakerText = "付款前请核对一下账单金额",
        dialogueSpeakerPinyin = "Fùkuǎn qián qǐng héduì yíxià zhàngdān jīn'é",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有些:Yǒuxiē", "买:mǎi", "不:bú", "是:shì", "金钱:jīnqián", "到:dào", "的:de", "东西:dōngxi"),
        correctAnswer = "有些,东西,是,金钱,买,不,到,的",
        audioToSpeak = "有些东西是金钱买不到的。"
    ),
    Exercise(
        id = "u238_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "付款前请核对一下账单金额",
        targetPinyin = "Fùkuǎn qián qǐng héduì yíxià zhàngdān jīn'é",
        targetTranslation = "Sebelum membayar, harap periksa nominal tagihan terlebih dahulu.",
        sentenceWithBlank = "____ 前 请 核对 一下 账单 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("付款:Fùkuǎn", "金额:jīn'é", "账单:zhàngdān", "一下:yíxià"),
        correctAnswer = "付款,金额",
        audioToSpeak = "付款前请核对一下账单金额。"
    ),
    Exercise(
        id = "u238_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "有些东西是金钱买不到的",
        targetPinyin = "Yǒuxiē dōngxi shì jīnqián mǎi bú dào de",
        targetTranslation = "Ada beberapa hal yang tidak dapat dibeli dengan uang.",
        sentenceWithBlank = "____ 东西 是 金钱 买 不 到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("有些:Yǒuxiē", "的:de", "买:mǎi", "不:bú"),
        correctAnswer = "有些,的",
        audioToSpeak = "有些东西是金钱买不到的。"
    ),
    Exercise(
        id = "u238_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金额",
        targetPinyin = "jīn'é",
        targetTranslation = "jumlah nominal uang",
        correctAnswer = "jumlah nominal uang",
        audioToSpeak = "金额",
        pictureOptions = listOf(
            PictureOption("u238_s5_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u238_s5_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u238_s5_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u238_s5_p1_p1_1", "jumlah nominal uang", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u238_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金钱",
        targetPinyin = "jīnqián",
        targetTranslation = "uang",
        correctAnswer = "uang",
        audioToSpeak = "金钱",
        pictureOptions = listOf(
            PictureOption("u238_s5_p1_p2_1", "uang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s5_p1_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u238_s5_p1_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u238_s5_p1_p2_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u238_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s5_p1_q3_pc1_opt2", "keuangan / finansial", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s5_p1_q3_pc1_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u238_s5_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u238_s5_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u238_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s5_p1_q3_pc2_opt3", "harta / properti", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s5_p1_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u238_s5_p1_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u238_s5_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u238_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s5_p1_q3_1", "金额", "jīn'é", "jumlah nominal uang"),
            MatchPairItem("u238_s5_p1_q3_2", "金钱", "jīnqián", "uang"),
            MatchPairItem("u238_s5_p1_q3_3", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s5_p1_q3_4", "财产", "cáichǎn", "harta / properti")
        )
    ),
    Exercise(
        id = "u238_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah nominal uang",
        sentenceWithBlank = "金额 (________)",
        targetHanzi = "金额",
        targetPinyin = "jīn'é",
        correctAnswer = "jine",
        keyboardKeys = listOf("j", "i", "n", "e", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "金额"
    ),
    Exercise(
        id = "u238_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uang",
        sentenceWithBlank = "金钱 (________)",
        targetHanzi = "金钱",
        targetPinyin = "jīnqián",
        correctAnswer = "jinqian",
        keyboardKeys = listOf("j", "i", "n", "q", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "金钱"
    ),
    Exercise(
        id = "u238_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "付款 前 请 核对 一下 账单 金额",
        targetPinyin = "Fùkuǎn qián qǐng héduì yíxià zhàngdān jīn'é",
        targetTranslation = "Sebelum membayar, harap periksa nominal tagihan terlebih dahulu.",
        options = listOf(
            "Sebelum membayar, harap periksa nominal tagihan terlebih dahulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum membayar, harap periksa nominal tagihan terlebih dahulu.",
        audioToSpeak = "付款前请核对一下账单金额。"
    ),
    Exercise(
        id = "u238_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有些 东西 是 金钱 买 不 到 的",
        targetPinyin = "Yǒuxiē dōngxi shì jīnqián mǎi bú dào de",
        targetTranslation = "Ada beberapa hal yang tidak dapat dibeli dengan uang.",
        options = listOf(
            "Ada beberapa hal yang tidak dapat dibeli dengan uang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ada beberapa hal yang tidak dapat dibeli dengan uang.",
        audioToSpeak = "有些东西是金钱买不到的。"
    ),
    Exercise(
        id = "u238_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "付款 前 请 核对 一下 账单 金额",
        targetPinyin = "Fùkuǎn qián qǐng héduì yíxià zhàngdān jīn'é",
        targetTranslation = "Sebelum membayar, harap periksa nominal tagihan terlebih dahulu.",
        sentenceWithBlank = "Arti dari 「金额」 adalah ________.",
        options = listOf("harta", "keuangan", "kekayaan", "jumlah nominal uang"),
        correctAnswer = "jumlah nominal uang",
        audioToSpeak = "付款前请核对一下账单金额。"
    ),
    Exercise(
        id = "u238_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum membayar, harap periksa nominal tagihan terlebih dahulu.",
        targetHanzi = "付款 前 请 核对 一下 账单 金额",
        targetPinyin = "Fùkuǎn qián qǐng héduì yíxià zhàngdān jīn'é",
        wordChips = listOf("账单:zhàngdān", "一下:yíxià", "付款:Fùkuǎn", "请:qǐng", "金额:jīn'é", "核对:héduì", "前:qián"),
        correctAnswer = "付款,前,请,核对,一下,账单,金额",
        illustrationRes = 0,
        audioToSpeak = "付款前请核对一下账单金额。"
    ),
    Exercise(
        id = "u238_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ada beberapa hal yang tidak dapat dibeli dengan uang.",
        targetHanzi = "有些 东西 是 金钱 买 不 到 的",
        targetPinyin = "Yǒuxiē dōngxi shì jīnqián mǎi bú dào de",
        wordChips = listOf("有些:Yǒuxiē", "买:mǎi", "不:bú", "是:shì", "金钱:jīnqián", "到:dào", "的:de", "东西:dōngxi"),
        correctAnswer = "有些,东西,是,金钱,买,不,到,的",
        audioToSpeak = "有些东西是金钱买不到的。"
    )
)

val bab238Stage5Part2Exercises = listOf(
    Exercise(
        id = "u238_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金钱",
        targetPinyin = "jīnqián",
        targetTranslation = "uang",
        correctAnswer = "uang",
        audioToSpeak = "金钱",
        pictureOptions = listOf(
            PictureOption("u238_s5_p2_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u238_s5_p2_p1_1", "uang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s5_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u238_s5_p2_p1_3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u238_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "券",
        targetPinyin = "quàn",
        targetTranslation = "kupon / voucher",
        correctAnswer = "kupon / voucher",
        audioToSpeak = "券",
        pictureOptions = listOf(
            PictureOption("u238_s5_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u238_s5_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u238_s5_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u238_s5_p2_p2_1", "kupon / voucher", "", R.drawable.art_tour_flight_ticket, true)
        )
    ),
    Exercise(
        id = "u238_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s5_p2_q3_pc1_opt2", "keuangan / finansial", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s5_p2_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u238_s5_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u238_s5_p2_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u238_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s5_p2_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u238_s5_p2_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u238_s5_p2_q3_pc2_opt3", "harta / properti", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s5_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u238_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s5_p2_q3_1", "金钱", "jīnqián", "uang"),
            MatchPairItem("u238_s5_p2_q3_2", "券", "quàn", "kupon / voucher"),
            MatchPairItem("u238_s5_p2_q3_3", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s5_p2_q3_4", "财产", "cáichǎn", "harta / properti")
        )
    ),
    Exercise(
        id = "u238_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uang",
        sentenceWithBlank = "金钱 (________)",
        targetHanzi = "金钱",
        targetPinyin = "jīnqián",
        correctAnswer = "jinqian",
        keyboardKeys = listOf("j", "i", "n", "q", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "金钱"
    ),
    Exercise(
        id = "u238_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kupon / voucher",
        sentenceWithBlank = "券 (________)",
        targetHanzi = "券",
        targetPinyin = "quàn",
        correctAnswer = "quan",
        keyboardKeys = listOf("q", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "券"
    ),
    Exercise(
        id = "u238_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 领了 一张 咖啡店 的 优惠 券",
        targetPinyin = "Wǒ lǐngle yìzhāng kāfēidiàn de yōuhuì quàn",
        targetTranslation = "Saya mendapatkan selembar kupon diskon kedai kopi.",
        options = listOf(
            "Saya mendapatkan selembar kupon diskon kedai kopi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya mendapatkan selembar kupon diskon kedai kopi.",
        audioToSpeak = "我领了一张咖啡店的优惠券。"
    ),
    Exercise(
        id = "u238_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "转账 时 千万 别 输错 金额",
        targetPinyin = "Zhuǎnzhàng shí qiānwàn bié shūcuò jīn'é",
        targetTranslation = "Saat mentransfer, jangan sampai salah memasukkan nominal uang.",
        options = listOf(
            "Saat mentransfer, jangan sampai salah memasukkan nominal uang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat mentransfer, jangan sampai salah memasukkan nominal uang.",
        audioToSpeak = "转账时千万别输错金额。"
    ),
    Exercise(
        id = "u238_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 领了 一张 咖啡店 的 优惠 券",
        targetPinyin = "Wǒ lǐngle yìzhāng kāfēidiàn de yōuhuì quàn",
        targetTranslation = "Saya mendapatkan selembar kupon diskon kedai kopi.",
        sentenceWithBlank = "Arti dari 「金钱」 adalah ________.",
        options = listOf("keuangan", "harta", "kekayaan", "uang"),
        correctAnswer = "uang",
        audioToSpeak = "我领了一张咖啡店的优惠券。"
    ),
    Exercise(
        id = "u238_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mendapatkan selembar kupon diskon kedai kopi.",
        targetHanzi = "我 领了 一张 咖啡店 的 优惠 券",
        targetPinyin = "Wǒ lǐngle yìzhāng kāfēidiàn de yōuhuì quàn",
        wordChips = listOf("券:quàn", "优惠:yōuhuì", "领了:lǐngle", "咖啡店:kāfēidiàn", "的:de", "一张:yìzhāng", "我:Wǒ"),
        correctAnswer = "我,领了,一张,咖啡店,的,优惠,券",
        illustrationRes = 0,
        audioToSpeak = "我领了一张咖啡店的优惠券。"
    ),
    Exercise(
        id = "u238_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat mentransfer, jangan sampai salah memasukkan nominal uang.",
        targetHanzi = "转账 时 千万 别 输错 金额",
        targetPinyin = "Zhuǎnzhàng shí qiānwàn bié shūcuò jīn'é",
        wordChips = listOf("金额:jīn'é", "千万:qiānwàn", "时:shí", "转账:Zhuǎnzhàng", "输错:shūcuò", "别:bié"),
        correctAnswer = "转账,时,千万,别,输错,金额",
        audioToSpeak = "转账时千万别输错金额。"
    )
)
