package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 237 - Stage 3: Berkarier, Peluang & Momen Tepat
 * Kosakata: 从业 (cóngyè), 机遇 (jīyù), 时机 (shíjī)
 */

val bab237Stage3Part1Exercises = listOf(
    Exercise(
        id = "u237_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她在教育行业从业已经十年了",
        targetPinyin = "Tā zài jiàoyù hángyè cóngyè yǐjīng shínián le",
        targetTranslation = "Dia sudah berkarier di bidang pendidikan selama sepuluh tahun.",
        dialogueSpeakerText = "这次出差给他带来了新机遇",
        dialogueSpeakerPinyin = "Zhècì chūchāi gěi tā dàilái le xīn jīyù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("已经:yǐjīng", "了:le", "十年:shínián", "从业:cóngyè", "行业:hángyè", "教育:jiàoyù", "她:Tā", "在:zài"),
        correctAnswer = "她,在,教育,行业,从业,已经,十年,了",
        audioToSpeak = "她在教育行业从业已经十年了。"
    ),
    Exercise(
        id = "u237_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次出差给他带来了新机遇",
        targetPinyin = "Zhècì chūchāi gěi tā dàilái le xīn jīyù",
        targetTranslation = "Perjalanan dinas kali ini memberinya peluang baru.",
        dialogueSpeakerText = "她在教育行业从业已经十年了",
        dialogueSpeakerPinyin = "Tā zài jiàoyù hángyè cóngyè yǐjīng shínián le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("机遇:jīyù", "他:tā", "了:le", "出差:chūchāi", "这次:Zhècì", "新:xīn", "给:gěi", "带来:dàilái"),
        correctAnswer = "这次,出差,给,他,带来,了,新,机遇",
        audioToSpeak = "这次出差给他带来了新机遇。"
    ),
    Exercise(
        id = "u237_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她在教育行业从业已经十年了",
        targetPinyin = "Tā zài jiàoyù hángyè cóngyè yǐjīng shínián le",
        targetTranslation = "Dia sudah berkarier di bidang pendidikan selama sepuluh tahun.",
        sentenceWithBlank = "____ 在 教育 行业 从业 已经 十年 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "了:le", "已经:yǐjīng", "十年:shínián"),
        correctAnswer = "她,了",
        audioToSpeak = "她在教育行业从业已经十年了。"
    ),
    Exercise(
        id = "u237_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次出差给他带来了新机遇",
        targetPinyin = "Zhècì chūchāi gěi tā dàilái le xīn jīyù",
        targetTranslation = "Perjalanan dinas kali ini memberinya peluang baru.",
        sentenceWithBlank = "____ 出差 给 他 带来 了 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这次:Zhècì", "机遇:jīyù", "他:tā", "了:le"),
        correctAnswer = "这次,机遇",
        audioToSpeak = "这次出差给他带来了新机遇。"
    ),
    Exercise(
        id = "u237_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从业",
        targetPinyin = "cóngyè",
        targetTranslation = "bekerja di bidang profesi",
        correctAnswer = "bekerja di bidang profesi",
        audioToSpeak = "从业",
        pictureOptions = listOf(
            PictureOption("u237_s3_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u237_s3_p1_p1_1", "bekerja di bidang profesi", "", R.drawable.art_work_office, true),
            PictureOption("u237_s3_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u237_s3_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u237_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机遇",
        targetPinyin = "jīyù",
        targetTranslation = "peluang emas",
        correctAnswer = "peluang emas",
        audioToSpeak = "机遇",
        pictureOptions = listOf(
            PictureOption("u237_s3_p1_p2_1", "peluang emas", "", R.drawable.art_yuan_currency, true),
            PictureOption("u237_s3_p1_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u237_s3_p1_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u237_s3_p1_p2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u237_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        targetTranslation = "grup perusahaan / korporasi",
        correctAnswer = "grup perusahaan / korporasi",
        audioToSpeak = "集团",
        pictureOptions = listOf(
            PictureOption("u237_s3_p1_q3_pc1_opt3", "grup perusahaan / korporasi", "", R.drawable.art_work_office, true),
            PictureOption("u237_s3_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u237_s3_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u237_s3_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u237_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s3_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u237_s3_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u237_s3_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u237_s3_p1_q3_pc2_opt4", "menggabungkan / merger", "", R.drawable.art_biz_merger, true)
        )
    ),
    Exercise(
        id = "u237_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s3_p1_q3_1", "从业", "cóngyè", "bekerja di bidang profesi"),
            MatchPairItem("u237_s3_p1_q3_2", "机遇", "jīyù", "peluang emas"),
            MatchPairItem("u237_s3_p1_q3_3", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s3_p1_q3_4", "合并", "hébìng", "menggabungkan / merger")
        )
    ),
    Exercise(
        id = "u237_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bekerja di bidang profesi",
        sentenceWithBlank = "从业 (________)",
        targetHanzi = "从业",
        targetPinyin = "cóngyè",
        correctAnswer = "congye",
        keyboardKeys = listOf("c", "o", "n", "g", "y", "e", "a", "i", "u", "b", "d", "h"),
        audioToSpeak = "从业"
    ),
    Exercise(
        id = "u237_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peluang emas",
        sentenceWithBlank = "机遇 (________)",
        targetHanzi = "机遇",
        targetPinyin = "jīyù",
        correctAnswer = "jiyu",
        keyboardKeys = listOf("j", "i", "y", "u", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "机遇"
    ),
    Exercise(
        id = "u237_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 在 教育 行业 从业 已经 十年 了",
        targetPinyin = "Tā zài jiàoyù hángyè cóngyè yǐjīng shínián le",
        targetTranslation = "Dia sudah berkarier di bidang pendidikan selama sepuluh tahun.",
        options = listOf(
            "Dia sudah berkarier di bidang pendidikan selama sepuluh tahun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia sudah berkarier di bidang pendidikan selama sepuluh tahun.",
        audioToSpeak = "她在教育行业从业已经十年了。"
    ),
    Exercise(
        id = "u237_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 出差 给 他 带来 了 新 机遇",
        targetPinyin = "Zhècì chūchāi gěi tā dàilái le xīn jīyù",
        targetTranslation = "Perjalanan dinas kali ini memberinya peluang baru.",
        options = listOf(
            "Perjalanan dinas kali ini memberinya peluang baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perjalanan dinas kali ini memberinya peluang baru.",
        audioToSpeak = "这次出差给他带来了新机遇。"
    ),
    Exercise(
        id = "u237_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 在 教育 行业 从业 已经 十年 了",
        targetPinyin = "Tā zài jiàoyù hángyè cóngyè yǐjīng shínián le",
        targetTranslation = "Dia sudah berkarier di bidang pendidikan selama sepuluh tahun.",
        sentenceWithBlank = "Arti dari 「从业」 adalah ________.",
        options = listOf("grup perusahaan", "bekerja di bidang profesi", "menggabungkan", "mengelola"),
        correctAnswer = "bekerja di bidang profesi",
        audioToSpeak = "她在教育行业从业已经十年了。"
    ),
    Exercise(
        id = "u237_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sudah berkarier di bidang pendidikan selama sepuluh tahun.",
        targetHanzi = "她 在 教育 行业 从业 已经 十年 了",
        targetPinyin = "Tā zài jiàoyù hángyè cóngyè yǐjīng shínián le",
        wordChips = listOf("已经:yǐjīng", "了:le", "十年:shínián", "从业:cóngyè", "行业:hángyè", "教育:jiàoyù", "她:Tā", "在:zài"),
        correctAnswer = "她,在,教育,行业,从业,已经,十年,了",
        illustrationRes = 0,
        audioToSpeak = "她在教育行业从业已经十年了。"
    ),
    Exercise(
        id = "u237_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Perjalanan dinas kali ini memberinya peluang baru.",
        targetHanzi = "这次 出差 给 他 带来 了 新 机遇",
        targetPinyin = "Zhècì chūchāi gěi tā dàilái le xīn jīyù",
        wordChips = listOf("机遇:jīyù", "他:tā", "了:le", "出差:chūchāi", "这次:Zhècì", "新:xīn", "给:gěi", "带来:dàilái"),
        correctAnswer = "这次,出差,给,他,带来,了,新,机遇",
        audioToSpeak = "这次出差给他带来了新机遇。"
    )
)

val bab237Stage3Part2Exercises = listOf(
    Exercise(
        id = "u237_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机遇",
        targetPinyin = "jīyù",
        targetTranslation = "peluang emas",
        correctAnswer = "peluang emas",
        audioToSpeak = "机遇",
        pictureOptions = listOf(
            PictureOption("u237_s3_p2_p1_1", "peluang emas", "", R.drawable.art_yuan_currency, true),
            PictureOption("u237_s3_p2_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u237_s3_p2_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u237_s3_p2_p1_3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u237_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时机",
        targetPinyin = "shíjī",
        targetTranslation = "momen yang tepat",
        correctAnswer = "momen yang tepat",
        audioToSpeak = "时机",
        pictureOptions = listOf(
            PictureOption("u237_s3_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u237_s3_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u237_s3_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u237_s3_p2_p2_1", "momen yang tepat", "", R.drawable.art_eval_check_correct, true)
        )
    ),
    Exercise(
        id = "u237_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        targetTranslation = "grup perusahaan / korporasi",
        correctAnswer = "grup perusahaan / korporasi",
        audioToSpeak = "集团",
        pictureOptions = listOf(
            PictureOption("u237_s3_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u237_s3_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u237_s3_p2_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u237_s3_p2_q3_pc1_opt2", "grup perusahaan / korporasi", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u237_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s3_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u237_s3_p2_q3_pc2_opt1", "menggabungkan / merger", "", R.drawable.art_biz_merger, true),
            PictureOption("u237_s3_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u237_s3_p2_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u237_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s3_p2_q3_1", "机遇", "jīyù", "peluang emas"),
            MatchPairItem("u237_s3_p2_q3_2", "时机", "shíjī", "momen yang tepat"),
            MatchPairItem("u237_s3_p2_q3_3", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s3_p2_q3_4", "合并", "hébìng", "menggabungkan / merger")
        )
    ),
    Exercise(
        id = "u237_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peluang emas",
        sentenceWithBlank = "机遇 (________)",
        targetHanzi = "机遇",
        targetPinyin = "jīyù",
        correctAnswer = "jiyu",
        keyboardKeys = listOf("j", "i", "y", "u", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "机遇"
    ),
    Exercise(
        id = "u237_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "momen yang tepat",
        sentenceWithBlank = "时机 (________)",
        targetHanzi = "时机",
        targetPinyin = "shíjī",
        correctAnswer = "shiji",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "e", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "时机"
    ),
    Exercise(
        id = "u237_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 是 推出 新 产品 的 最佳 时机",
        targetPinyin = "Xiànzài shì tuīchū xīn chǎnpǐn de zuìjiā shíjī",
        targetTranslation = "Sekarang adalah momen terbaik untuk meluncurkan produk baru.",
        options = listOf(
            "Sekarang adalah momen terbaik untuk meluncurkan produk baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang adalah momen terbaik untuk meluncurkan produk baru.",
        audioToSpeak = "现在是推出新产品的最佳时机。"
    ),
    Exercise(
        id = "u237_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "机会 总是 留给 抓住 机遇 的 人",
        targetPinyin = "Jīhuì zǒngshì liúgěi zhuāzhù jīyù de rén",
        targetTranslation = "Kesempatan selalu berpihak pada orang yang menangkap peluang.",
        options = listOf(
            "Kesempatan selalu berpihak pada orang yang menangkap peluang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kesempatan selalu berpihak pada orang yang menangkap peluang.",
        audioToSpeak = "机会总是留给抓住机遇的人。"
    ),
    Exercise(
        id = "u237_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "现在 是 推出 新 产品 的 最佳 时机",
        targetPinyin = "Xiànzài shì tuīchū xīn chǎnpǐn de zuìjiā shíjī",
        targetTranslation = "Sekarang adalah momen terbaik untuk meluncurkan produk baru.",
        sentenceWithBlank = "Arti dari 「机遇」 adalah ________.",
        options = listOf("peluang emas", "mengelola", "grup perusahaan", "menggabungkan"),
        correctAnswer = "peluang emas",
        audioToSpeak = "现在是推出新产品的最佳时机。"
    ),
    Exercise(
        id = "u237_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang adalah momen terbaik untuk meluncurkan produk baru.",
        targetHanzi = "现在 是 推出 新 产品 的 最佳 时机",
        targetPinyin = "Xiànzài shì tuīchū xīn chǎnpǐn de zuìjiā shíjī",
        wordChips = listOf("产品:chǎnpǐn", "的:de", "新:xīn", "推出:tuīchū", "是:shì", "最佳:zuìjiā", "时机:shíjī", "现在:Xiànzài"),
        correctAnswer = "现在,是,推出,新,产品,的,最佳,时机",
        illustrationRes = 0,
        audioToSpeak = "现在是推出新产品的最佳时机。"
    ),
    Exercise(
        id = "u237_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kesempatan selalu berpihak pada orang yang menangkap peluang.",
        targetHanzi = "机会 总是 留给 抓住 机遇 的 人",
        targetPinyin = "Jīhuì zǒngshì liúgěi zhuāzhù jīyù de rén",
        wordChips = listOf("总是:zǒngshì", "留给:liúgěi", "的:de", "人:rén", "机会:Jīhuì", "机遇:jīyù", "抓住:zhuāzhù"),
        correctAnswer = "机会,总是,留给,抓住,机遇,的,人",
        audioToSpeak = "机会总是留给抓住机遇的人。"
    )
)
