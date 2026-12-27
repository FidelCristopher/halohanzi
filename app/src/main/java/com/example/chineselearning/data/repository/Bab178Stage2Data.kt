package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab178Stage2Part1Exercises = listOf(
    Exercise(
        id = "u178_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理由",
        targetPinyin = "lǐyóu",
        targetTranslation = "alasan",
        correctAnswer = "alasan",
        audioToSpeak = "理由",
        pictureOptions = listOf(
            PictureOption("u178_s2_p1_opt1_1", "alasan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u178_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u178_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u178_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u178_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模糊",
        targetPinyin = "móhu",
        targetTranslation = "kabur / tidak jelas",
        correctAnswer = "kabur / tidak jelas",
        audioToSpeak = "模糊",
        pictureOptions = listOf(
            PictureOption("u178_s2_p1_opt2_1", "kabur / tidak jelas", "", R.drawable.art_body_face, true),
            PictureOption("u178_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u178_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u178_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u178_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s2_p1_m3_1", "理由", "lǐyóu", "alasan"),
            MatchPairItem("u178_s2_p1_m3_2", "模糊", "móhu", "kabur / tidak jelas"),
            MatchPairItem("u178_s2_p1_m3_3", "目光", "mùguāng", "tatapan / pandangan"),
            MatchPairItem("u178_s2_p1_m3_4", "劝", "quàn", "menasihati / membujuk")
        )
    ),

    Exercise(
        id = "u178_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alasan",
        sentenceWithBlank = "理由 (________)",
        targetHanzi = "理由",
        targetPinyin = "lǐyóu",
        correctAnswer = "liyou",
        keyboardKeys = listOf("l", "i", "y", "o", "u", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "理由"
    ),

    Exercise(
        id = "u178_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabur / tidak jelas",
        sentenceWithBlank = "模糊 (________)",
        targetHanzi = "模糊",
        targetPinyin = "móhu",
        correctAnswer = "mohu",
        keyboardKeys = listOf("m", "o", "h", "u", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "模糊"
    ),

    Exercise(
        id = "u178_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 给 出 的 理由 非常 充分 ， 大家 都 同意 了 。",
        targetPinyin = "Tā gěi chū de lǐyóu fēicháng chōngfèn , dàjiā dōu tóngyì le .",
        targetTranslation = "Alasan yang ia berikan sangat kuat, semua orang pun setuju.",
        correctAnswer = "Alasan yang ia berikan sangat kuat, semua orang pun setuju.",
        audioToSpeak = "她给出的理由非常充分，大家都同意了。",
        options = listOf(
            "Alasan yang ia berikan sangat kuat, semua orang pun setuju.",
            "Foto yang diambil saat berlari itu agak kabur.",
            "Tatapan semua penonton tertuju ke tengah panggung.",
            "Teman-teman membujuknya agar tidak terlalu memaksakan diri."
        )
    ),

    Exercise(
        id = "u178_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "时间 过 得 太 久 了 ， 我 对 那 件 事 印象 很 模糊 。",
        targetPinyin = "Shíjiān guò de tài jiǔ le , wǒ duì nà jiàn shì yìnxiàng hěn móhu .",
        targetTranslation = "Waktu sudah berlalu terlalu lama, ingatan saya tentang hal itu sangat kabur.",
        correctAnswer = "Waktu sudah berlalu terlalu lama, ingatan saya tentang hal itu sangat kabur.",
        illustrationRes = 0,
        audioToSpeak = "时间过得太久了，我对那件事印象很模糊。",
        options = listOf(
            "Waktu sudah berlalu terlalu lama, ingatan saya tentang hal itu sangat kabur.",
            "Ia tidak punya alasan yang jelas untuk menolak undangan itu.",
            "Tatapannya penuh semangat dan keyakinan.",
            "Dokter menasihati ayah agar mengurangi minum kopi."
        )
    ),

    Exercise(
        id = "u178_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau terlambat ya minta maaf, jangan mencari-cari alasan.",
        targetHanzi = "迟到 了 就 道歉 ， 不要 找 借口 和 理由 。",
        targetPinyin = "Chídào le jiù dàoqiàn , búyào zhǎo jièkǒu hé lǐyóu .",
        wordChips = listOf("迟到:Chídào", "了:le", "就:jiù", "道歉:dàoqiàn", "，:,", "不要:búyào", "找:zhǎo", "借口:jièkǒu", "和:hé", "理由:lǐyóu", "。:."),
        correctAnswer = "迟到,了,就,道歉,，,不要,找,借口,和,理由,。",
        illustrationRes = 0,
        audioToSpeak = "迟到了就道歉，不要找借口和理由。"
    ),

    Exercise(
        id = "u178_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar jendela hujan deras, pemandangan di kejauhan menjadi sangat kabur.",
        targetHanzi = "窗外 下 着 大雨 ， 远处 的 景色 变得 很 模糊 。",
        targetPinyin = "Chuāngwài xià zhe dàyǔ , yuǎnchù de jǐngsè biànde hěn móhu .",
        wordChips = listOf("窗外:Chuāngwài", "下:xià", "着:zhe", "大雨:dàyǔ", "，:,", "远处:yuǎnchù", "的:de", "景色:jǐngsè", "变得:biànde", "很:hěn", "模糊:móhu", "。:."),
        correctAnswer = "窗外,下,着,大雨,，,远处,的,景色,变得,很,模糊,。",
        audioToSpeak = "窗外下着大雨，远处的景色变得很模糊。"
    ),

    Exercise(
        id = "u178_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Foto ini hasilnya agak kabur, ayo kita foto ulang satu kali lagi.",
        targetHanzi = "这 张 照片 拍 得 有点 模糊 ， 我们 重 拍 一 张 吧 。",
        targetPinyin = "Zhè zhāng zhàopiàn pāi de yǒudiǎn móhu , wǒmen chóng pāi yì zhāng ba .",
        wordChips = listOf("这:Zhè", "张:zhāng", "照片:zhàopiàn", "拍:pāi", "得:de", "有点:yǒudiǎn", "模糊:móhu", "，:,", "我们:wǒmen", "重:chóng", "拍:pāi", "一:yì", "张:zhāng", "吧:ba", "。:."),
        correctAnswer = "这,张,照片,拍,得,有点,模糊,，,我们,重,拍,一,张,吧,。",
        audioToSpeak = "这张照片拍得有点模糊，我们重拍一张吧。"
    )
)

val bab178Stage2Part2Exercises = listOf(
    Exercise(
        id = "u178_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目光",
        targetPinyin = "mùguāng",
        targetTranslation = "tatapan / pandangan",
        correctAnswer = "tatapan / pandangan",
        audioToSpeak = "目光",
        pictureOptions = listOf(
            PictureOption("u178_s2_p2_opt1_1", "tatapan / pandangan", "", R.drawable.art_pos_front, true),
            PictureOption("u178_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u178_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u178_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u178_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "劝",
        targetPinyin = "quàn",
        targetTranslation = "menasihati / membujuk",
        correctAnswer = "menasihati / membujuk",
        audioToSpeak = "劝",
        pictureOptions = listOf(
            PictureOption("u178_s2_p2_opt2_1", "menasihati / membujuk", "", R.drawable.art_rel_care, true),
            PictureOption("u178_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u178_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u178_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u178_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s2_p2_m3_1", "理由", "lǐyóu", "alasan"),
            MatchPairItem("u178_s2_p2_m3_2", "模糊", "móhu", "kabur / tidak jelas"),
            MatchPairItem("u178_s2_p2_m3_3", "目光", "mùguāng", "tatapan / pandangan"),
            MatchPairItem("u178_s2_p2_m3_4", "劝", "quàn", "menasihati / membujuk")
        )
    ),

    Exercise(
        id = "u178_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tatapan / pandangan",
        sentenceWithBlank = "目光 (________)",
        targetHanzi = "目光",
        targetPinyin = "mùguāng",
        correctAnswer = "muguang",
        keyboardKeys = listOf("m", "u", "g", "a", "n", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "目光"
    ),

    Exercise(
        id = "u178_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menasihati / membujuk",
        sentenceWithBlank = "劝 (________)",
        targetHanzi = "劝",
        targetPinyin = "quàn",
        correctAnswer = "quan",
        keyboardKeys = listOf("q", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "劝"
    ),

    Exercise(
        id = "u178_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "演讲者 坚定 的 目光 让 台下 观众 印象 深刻 。",
        targetPinyin = "Yǎnjiǎngzhě jiāndìng de mùguāng ràng táixià guānzhòng yìnxiàng shēnkè .",
        targetTranslation = "Tatapan tegas pembicara itu meninggalkan kesan mendalam bagi penonton.",
        correctAnswer = "Tatapan tegas pembicara itu meninggalkan kesan mendalam bagi penonton.",
        audioToSpeak = "演讲者坚定的目光让台下观众印象深刻。",
        options = listOf(
            "Tatapan tegas pembicara itu meninggalkan kesan mendalam bagi penonton.",
            "Ibu menasihati saya agar tidur lebih awal sebelum ujian.",
            "Alasan keterlambatannya bisa dimaklumi.",
            "Tulisan di papan tulis itu terlihat kabur dari belakang."
        )
    ),

    Exercise(
        id = "u178_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "医生 劝 他 戒烟 并 每天 坚持 散步 。",
        targetPinyin = "Yīshēng quàn tā jièyān bìng měitiān jiānchí sànbù .",
        targetTranslation = "Dokter menasihatinya untuk berhenti merokok dan rutin berjalan kaki setiap hari.",
        correctAnswer = "Dokter menasihatinya untuk berhenti merokok dan rutin berjalan kaki setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "医生劝他戒烟并每天坚持散步。",
        options = listOf(
            "Dokter menasihatinya untuk berhenti merokok dan rutin berjalan kaki setiap hari.",
            "Pandangan kita harus jauh ke depan saat merencanakan karier.",
            "Kamu pasti punya alasan sendiri memilih jurusan ini.",
            "Instruksi di brosur itu terlalu kabur dan membingungkan."
        )
    ),

    Exercise(
        id = "u178_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karya seni ini menarik perhatian banyak wisatawan.",
        targetHanzi = "这 件 艺术品 吸引 了 许多 游客 的 目光 。",
        targetPinyin = "Zhè jiàn yìshùpǐn xīyǐn le xǔduō yóukè de mùguāng .",
        wordChips = listOf("这:Zhè", "件:jiàn", "艺术品:yìshùpǐn", "吸引:xīyǐn", "了:le", "许多:xǔduō", "游客:yóukè", "的:de", "目光:mùguāng", "。:."),
        correctAnswer = "这,件,艺术品,吸引,了,许多,游客,的,目光,。",
        illustrationRes = 0,
        audioToSpeak = "这件艺术品吸引了许多游客的目光。"
    ),

    Exercise(
        id = "u178_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang membujuknya agar tenang sebentar baru mengambil keputusan.",
        targetHanzi = "大家 都 劝 他 冷静 一下 再 做 决定 。",
        targetPinyin = "Dàjiā dōu quàn tā lěngjìng yíxià zài zuò juédìng .",
        wordChips = listOf("大家:Dàjiā", "都:dōu", "劝:quàn", "他:tā", "冷静:lěngjìng", "一下:yíxià", "再:zài", "做:zuò", "决定:juédìng", "。:."),
        correctAnswer = "大家,都,劝,他,冷静,一下,再,做,决定,。",
        audioToSpeak = "大家都劝他冷静一下再做决定。"
    ),

    Exercise(
        id = "u178_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat melihat masalah, kita harus memandang lebih jauh ke depan.",
        targetHanzi = "看 问题 时 ， 我们 要 把 目光 放 长远 一些 。",
        targetPinyin = "Kàn wèntí shí , wǒmen yào bǎ mùguāng fàng chángyuǎn yìxiē .",
        wordChips = listOf("看:Kàn", "问题:wèntí", "时:shí", "，:,", "我们:wǒmen", "要:yào", "把:bǎ", "目光:mùguāng", "放:fàng", "长远:chángyuǎn", "一些:yìxiē", "。:."),
        correctAnswer = "看,问题,时,，,我们,要,把,目光,放,长远,一些,。",
        audioToSpeak = "看问题时，我们要把目光放长远一些。"
    )
)
