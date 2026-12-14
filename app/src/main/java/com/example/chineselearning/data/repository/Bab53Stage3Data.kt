package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab53Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (如果 -> jika seandainya)
    Exercise(
        id = "u53_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如果",
        targetPinyin = "rúguǒ",
        targetTranslation = "jika",
        correctAnswer = "jika",
        audioToSpeak = "如果",
        pictureOptions = listOf(
            PictureOption("u53_s3_p1_opt1", "jika", "", R.drawable.ic_weather_rain, true),
            PictureOption("u53_s3_p1_opt2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u53_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Jika besok hujan lomba ditunda.)
    Exercise(
        id = "u53_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika besok turun hujan, lomba akan diundur pelaksanaannya.",
        targetHanzi = "如果 明天 下雨 ， 比赛 就 顺延 举行 。",
        targetPinyin = "Rúguǒ míngtiān xiàyǔ , bǐsài jiù shùnyán jǔxíng .",
        wordChips = listOf("如果:Rúguǒ", "明天:míngtiān", "下雨:xiàyǔ", "，:,", "比赛:bǐsài", "就:jiù", "顺延:shùnyán", "举行:jǔxíng", "。:."),
        correctAnswer = "如果,明天,下雨,，,比赛,就,顺延,举行,。",
        audioToSpeak = "如果明天下大暴雨，原本定在露天体育场举行的运动会就推迟。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jika & Pengandaian)
    Exercise(
        id = "u53_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s3_p1_m1", "如果", "rúguǒ", "jika / seandainya"),
            MatchPairItem("u53_s3_p1_m2", "的话", "dehuà", "bila (kondisional)"),
            MatchPairItem("u53_s3_p1_m3", "顺延", "shùnyán", "diundur jadwal"),
            MatchPairItem("u53_s3_p1_m4", "允许", "yǔnxǔ", "mengizinkan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (jika -> rúguǒ)
    Exercise(
        id = "u53_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jika / seandainya",
        sentenceWithBlank = "如果 (________)",
        targetHanzi = "如果",
        targetPinyin = "rúguǒ",
        correctAnswer = "ruguo",
        keyboardKeys = listOf("r", "u", "g", "o", "a", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "如果"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bila waktu izinkan kita singgah tengok galeri pameran.",
        targetHanzi = "时间 允许 的话 ， 我们 去 参观 展馆 。",
        targetPinyin = "Shíjiān yǔnxǔ dehuà , wǒmen qù cānguān zhǎnguǎn .",
        wordChips = listOf("时间:Shíjiān", "允许:yǔnxǔ", "的话:dehuà", "，:,", "我们:wǒmen", "去:qù", "参观:cānguān", "展馆:zhǎnguǎn", "。:."),
        correctAnswer = "时间,允许,的话,，,我们,去,参观,展馆,。",
        illustrationRes = 0,
        audioToSpeak = "要是时间允许的话，咱们顺道去参观一下城市规划展览馆。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 需要 帮助 ， 请 随时 告诉 我 。",
        targetPinyin = "Rúguǒ xūyào bāngzhù , qǐng suíshí gàosu wǒ .",
        targetTranslation = "Jika butuh pertolongan, kabari saya kapan pun.",
        correctAnswer = "Rúguǒ xūyào bāngzhù , qǐng suíshí gàosu wǒ .\n如果 需要 帮助 ， 请 随时 告诉 我 。",
        options = listOf(
            "Rúguǒ xūyào bāngzhù , qǐng suíshí gàosu wǒ .\n如果 需要 帮助 ， 请 随时 告诉 我 。",
            "Tǎngshǐ quēfá zījīn , wàng jǐnzǎo gàozhī zán .\n倘使 缺乏 资金 ， 望 尽早 告知 咱 。",
            "Yàoshi cúnyǒu yílǜ , fán jíkè tíshì wú .\n要是 存有 疑虑 ， 烦 即刻 提示 吾 。"
        ),
        audioToSpeak = "如果需要帮助，请随时告诉我。"
    ),

    // 7. Soal 7: Pilihan Gambar (的话 -> jika kondisional)
    Exercise(
        id = "u53_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "的话",
        targetPinyin = "dehuà",
        targetTranslation = "jika",
        correctAnswer = "jika",
        audioToSpeak = "的话",
        pictureOptions = listOf(
            PictureOption("u53_s3_p1_opt7_1", "jika", "", R.drawable.ic_calendar_clock, true),
            PictureOption("u53_s3_p1_opt7_2", "salju", "", R.drawable.ic_weather_snow, false),
            PictureOption("u53_s3_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u53_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (jika -> dehuà)
    Exercise(
        id = "u53_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jika (penanda klausul)",
        sentenceWithBlank = "的话 (________)",
        targetHanzi = "的话",
        targetPinyin = "dehuà",
        correctAnswer = "dehua",
        keyboardKeys = listOf("d", "e", "h", "u", "a", "i", "o", "b", "g", "j", "l", "m"),
        audioToSpeak = "的话"
    ),

    // 9. Soal 9: Susun Kalimat (Bila cuaca cerah kita bersepeda bareng.)
    Exercise(
        id = "u53_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bila cuaca cerah, kita pergi bersepeda bersama.",
        targetHanzi = "天气 晴朗 的话 ， 我们 一起 去 骑车 。",
        targetPinyin = "Tiānqì qínglǎng dehuà , wǒmen yìqǐ qù qíchē .",
        wordChips = listOf("天气:Tiānqì", "晴朗:qínglǎng", "的话:dehuà", "，:,", "我们:wǒmen", "一起:yìqǐ", "去:qù", "骑车:qíchē", "。:."),
        correctAnswer = "天气,晴朗,的话,，,我们,一起,去,骑车,。",
        audioToSpeak = "天气晴朗的话，我们一起去骑车。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jika & Pengandaian)
    Exercise(
        id = "u53_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s3_p1_m10_1", "如果", "rúguǒ", "seandainya"),
            MatchPairItem("u53_s3_p1_m10_2", "的话", "dehuà", "jika pengandaian"),
            MatchPairItem("u53_s3_p1_m3", "晴朗", "qínglǎng", "cerah"),
            MatchPairItem("u53_s3_p1_m4", "随时", "suíshí", "sewaktu-waktu")
        )
    )
)

val bab53Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (可是 -> tetapi / namun)
    Exercise(
        id = "u53_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可是",
        targetPinyin = "kěshì",
        targetTranslation = "tetapi",
        correctAnswer = "tetapi",
        audioToSpeak = "可是",
        pictureOptions = listOf(
            PictureOption("u53_s3_p2_opt1", "tetapi", "", R.drawable.ic_edu_study, true),
            PictureOption("u53_s3_p2_opt2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u53_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Raga lelah tapi tetap memeriksa berkas.)
    Exercise(
        id = "u53_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meski merasa letih, tetapi tetap memeriksa berkas teliti.",
        targetHanzi = "虽然 感觉 疲劳 ， 可是 依然 坚持 审查 。",
        targetPinyin = "Suīrán gǎnjué píláo , kěshì yīrán jiānchí shěnchá .",
        wordChips = listOf("虽然:Suīrán", "感觉:gǎnjué", "疲劳:píláo", "，:,", "可是:kěshì", "依然:yīrán", "坚持:jiānchí", "审查:shěnchá", "。:."),
        correctAnswer = "虽然,感觉,疲劳,，,可是,依然,坚持,审查,。",
        audioToSpeak = "虽然他身体感觉有些疲劳，可是依然坚持把手头的报表审阅完毕。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tetapi & Namun Penegas)
    Exercise(
        id = "u53_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s3_p2_m1", "可是", "kěshì", "tetapi / namun"),
            MatchPairItem("u53_s2_p2_m2", "可", "kě", "namun sungguh"),
            MatchPairItem("u53_s3_p2_m3_1", "疲劳", "píláo", "letih lesu"),
            MatchPairItem("u53_s3_p2_m4", "审查", "shěnchá", "memeriksa")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tetapi -> kěshì)
    Exercise(
        id = "u53_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetapi / namun",
        sentenceWithBlank = "可是 (________)",
        targetHanzi = "可是",
        targetPinyin = "kěshì",
        correctAnswer = "keshi",
        keyboardKeys = listOf("k", "e", "s", "h", "i", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "可是"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Soal matematika kuno ini sungguh tak mudah.",
        targetHanzi = "这 道 古代 算题 可 不 简单 呢 。",
        targetPinyin = "Zhè dào gǔdài suàntí kě bù jiǎndān ne .",
        wordChips = listOf("这:Zhè", "道:dào", "古代:gǔdài", "算题:suàntí", "可:kě", "不:bù", "简单:jiǎndān", "呢:ne", "。:."),
        correctAnswer = "这,道,古代,算题,可,不,简单,呢,。",
        illustrationRes = 0,
        audioToSpeak = "这道古代算术名题可不简单，耗费了大家整整一个晚上的心血。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 很 想 来 ， 可是 今天 实在 太 忙 。",
        targetPinyin = "Tā hěn xiǎng lái , kěshì jīntiān shízài tài máng .",
        targetTranslation = "Dia sangat ingin datang, tapi hari ini amat sibuk.",
        correctAnswer = "Tā hěn xiǎng lái , kěshì jīntiān shízài tài máng .\n他 很 想 来 ， 可是 今天 实在 太 忙 。",
        options = listOf(
            "Tā hěn xiǎng lái , kěshì jīntiān shízài tài máng .\n他 很 想 来 ， 可是 今天 实在 太 忙 。",
            "Tā jí yù fǎng , wúnài cǐjì dāngzhēn shèn jǐn .\n她 极 欲 访 ， 无奈 此际 当真 甚 紧 。",
            "Jūn pō pàn wù , piānshēng xiànxià quèshí jí jù .\n君 颇 盼 晤 ， 偏生 现下 确实 极 遽 。"
        ),
        audioToSpeak = "他很想来，可是今天实在太忙。"
    ),

    // 7. Soal 7: Pilihan Gambar (可 -> sungguh penegas)
    Exercise(
        id = "u53_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可",
        targetPinyin = "kě",
        targetTranslation = "sungguh",
        correctAnswer = "sungguh",
        audioToSpeak = "可",
        pictureOptions = listOf(
            PictureOption("u53_s3_p2_opt7_1", "sungguh", "", R.drawable.art_edu_notebook, true),
            PictureOption("u53_s3_p2_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u53_s3_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u53_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (sungguh -> kě)
    Exercise(
        id = "u53_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "namun / sungguh sangat",
        sentenceWithBlank = "可 (________)",
        targetHanzi = "可",
        targetPinyin = "kě",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "可"
    ),

    // 9. Soal 9: Susun Kalimat (Pemandangan tempat ini sungguh indah memesona.)
    Exercise(
        id = "u53_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Panorama tempat ini sungguh amat cantik sekali.",
        targetHanzi = "这个 地方 的 景色 可 漂亮 极 了 。",
        targetPinyin = "Zhège dìfang de jǐngsè kě piàoliang jí le .",
        wordChips = listOf("这个:Zhège", "地方:dìfang", "的:de", "景色:jǐngsè", "可:kě", "漂亮:piàoliang", "极:jí", "了:le", "。:."),
        correctAnswer = "这个,地方,的,景色,可,漂亮,极,了,。",
        audioToSpeak = "这个地方的景色可漂亮极了。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Namun & Sungguh)
    Exercise(
        id = "u53_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s3_p2_m10_1", "可是", "kěshì", "akan tetapi"),
            MatchPairItem("u53_s3_p2_m10_2", "可", "kě", "sungguh penegas"),
            MatchPairItem("u53_s3_p2_m3", "简单", "jiǎndān", "sederhana"),
            MatchPairItem("u53_s3_p2_m4", "漂亮", "piàoliang", "rupawan molek")
        )
    )
)
