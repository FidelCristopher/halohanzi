package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab86Stage4Part1Exercises = listOf(
    Exercise(
        id = "u86_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受伤",
        targetPinyin = "shòushāng",
        targetTranslation = "terluka",
        correctAnswer = "terluka",
        audioToSpeak = "受伤",
        pictureOptions = listOf(
            PictureOption("u86_s4_p1_opt1_1", "terluka", "", R.drawable.art_person_dokter, true),
            PictureOption("u86_s4_p1_opt1_2", "naik ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u86_s4_p1_opt1_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u86_s4_p1_opt1_4", "buku mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u86_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum berolahraga lakukan pemanasan agar tidak mudah terluka.",
        targetHanzi = "运动 前 做 好 热身 ， 才 不 容易 受伤 。",
        targetPinyin = "Yùndòng qián zuò hǎo rèshēn , cái bù róngyì shòushāng .",
        wordChips = listOf("运动:Yùndòng", "前:qián", "做:zuò", "好:hǎo", "热身:rèshēn", "，:,", "才:cái", "不:bù", "容易:róngyì", "受伤:shòushāng", "。:."),
        correctAnswer = "运动,前,做,好,热身,，,才,不,容易,受伤,。",
        audioToSpeak = "运动前做好热身，才不容易受伤。"
    ),

    Exercise(
        id = "u86_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s4_p1_m3_1", "受伤", "shòushāng", "terluka / cedera"),
            MatchPairItem("u86_s4_p1_m3_2", "体检", "tǐjiǎn", "pemeriksaan medis"),
            MatchPairItem("u86_s4_p1_m3_3", "热身", "rèshēn", "pemanasan"),
            MatchPairItem("u86_s4_p1_m3_4", "定期", "dìngqī", "secara berkala")
        )
    ),

    Exercise(
        id = "u86_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terluka",
        sentenceWithBlank = "受伤 (________)",
        targetHanzi = "受伤",
        targetPinyin = "shòushāng",
        correctAnswer = "shoushang",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "n", "g", "e", "i", "b", "c", "d"),
        audioToSpeak = "受伤"
    ),

    Exercise(
        id = "u86_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan kami mengatur pemeriksaan kesehatan rutin bagi karyawan setiap tahun.",
        targetHanzi = "我们 公司 每年 都 安排 员工 定期 体检 。",
        targetPinyin = "Wǒmen gōngsī měinián dōu ānpái yuángōng dìngqī tǐjiǎn .",
        wordChips = listOf("我们:Wǒmen", "公司:gōngsī", "每年:měinián", "都:dōu", "安排:ānpái", "员工:yuángōng", "定期:dìngqī", "体检:tǐjiǎn", "。:."),
        correctAnswer = "我们,公司,每年,都,安排,员工,定期,体检,。",
        illustrationRes = 0,
        audioToSpeak = "我们公司每年都安排员工定期体检。"
    ),

    Exercise(
        id = "u86_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "定期 去 医院 体检 有助于 预防 各种 疾病 。",
        targetPinyin = "Dìngqī qù yīyuàn tǐjiǎn yǒuzhùyú yùfáng gèzhǒng jíbìng .",
        targetTranslation = "Rutin menjalani pemeriksaan medis di rumah sakit membantu mencegah berbagai penyakit.",
        correctAnswer = "Dìngqī qù yīyuàn tǐjiǎn yǒuzhùyú yùfáng gèzhǒng jíbìng .\n定期 去 医院 体检 有助于 预防 各种 疾病 。",
        options = listOf(
            "Dìngqī qù yīyuàn tǐjiǎn yǒuzhùyú yùfáng gèzhǒng jíbìng .\n定期 去 医院 体检 有助于 预防 各种 疾病 。",
            "Tā měi gè zhōumò dōu qù línjū jiā xué zuò miànbāo .\n他 每 个 周末 都 去 邻居 家 学 做 面包 。",
            "Xuéxiào de túshūguǎn jīntiān wǎnshang bādiǎn zhǔnshí guānmén .\n学校 的 图书馆 今天 晚上 八点 准时 关门 。"
        ),
        audioToSpeak = "定期去医院体检有助于预防各种疾病。"
    ),

    Exercise(
        id = "u86_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体检",
        targetPinyin = "tǐjiǎn",
        targetTranslation = "pemeriksaan medis",
        correctAnswer = "pemeriksaan medis",
        audioToSpeak = "体检",
        pictureOptions = listOf(
            PictureOption("u86_s4_p1_opt7_1", "pemeriksaan medis", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s4_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u86_s4_p1_opt7_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u86_s4_p1_opt7_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u86_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemeriksaan medis",
        sentenceWithBlank = "体检 (________)",
        targetHanzi = "体检",
        targetPinyin = "tǐjiǎn",
        correctAnswer = "tijian",
        keyboardKeys = listOf("t", "i", "j", "a", "n", "e", "o", "u", "g", "b", "c", "h"),
        audioToSpeak = "体检"
    ),

    Exercise(
        id = "u86_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat kaki terluka, jangan sekali-kali memaksakan diri untuk berlari.",
        targetHanzi = "脚 受伤 时 ， 千万别 勉强 自己 去 跑步 。",
        targetPinyin = "Jiǎo shòushāng shí , qiānwànbié miǎnqiǎng zìjǐ qù pǎobù .",
        wordChips = listOf("脚:Jiǎo", "受伤:shòushāng", "时:shí", "，:,", "千万别:qiānwànbié", "勉强:miǎnqiǎng", "自己:zìjǐ", "去:qù", "跑步:pǎobù", "。:."),
        correctAnswer = "脚,受伤,时,，,千万别,勉强,自己,去,跑步,。",
        audioToSpeak = "脚受伤时，千万别勉强自己去跑步。"
    ),

    Exercise(
        id = "u86_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s4_p1_m10_1", "受伤", "shòushāng", "cedera"),
            MatchPairItem("u86_s4_p1_m10_2", "体检", "tǐjiǎn", "cek kesehatan"),
            MatchPairItem("u86_s4_p1_m10_3", "疾病", "jíbìng", "penyakit"),
            MatchPairItem("u86_s4_p1_m10_4", "报告", "bàogào", "laporan hasil")
        )
    )
)

val bab86Stage4Part2Exercises = listOf(
    Exercise(
        id = "u86_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体温",
        targetPinyin = "tǐwēn",
        targetTranslation = "suhu tubuh",
        correctAnswer = "suhu tubuh",
        audioToSpeak = "体温",
        pictureOptions = listOf(
            PictureOption("u86_s4_p2_opt1_1", "suhu tubuh", "", R.drawable.art_weather_hot, true),
            PictureOption("u86_s4_p2_opt1_2", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u86_s4_p2_opt1_3", "keluar", "", R.drawable.art_pos_out, false),
            PictureOption("u86_s4_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u86_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perawat baru saja mengukur suhu tubuh saya, hasilnya sepenuhnya normal.",
        targetHanzi = "护士 刚 帮 我 量 了 体温 ， 一切 正常 。",
        targetPinyin = "Hùshi gāng bāng wǒ liáng le tǐwēn , yíqiè zhèngcháng .",
        wordChips = listOf("护士:Hùshi", "刚:gāng", "帮:bāng", "我:wǒ", "量:liáng", "了:le", "体温:tǐwēn", "，:,", "一切:yíqiè", "正常:zhèngcháng", "。:."),
        correctAnswer = "护士,刚,帮,我,量,了,体温,，,一切,正常,。",
        audioToSpeak = "护士刚帮我量了体温，一切正常。"
    ),

    Exercise(
        id = "u86_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s4_p2_m3_1", "体温", "tǐwēn", "suhu tubuh"),
            MatchPairItem("u86_s4_p2_m3_2", "体重", "tǐzhòng", "berat badan"),
            MatchPairItem("u86_s4_p2_m3_3", "量", "liáng", "mengukur"),
            MatchPairItem("u86_s4_p2_m3_4", "饮食", "yǐnshí", "pola makan")
        )
    ),

    Exercise(
        id = "u86_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suhu tubuh",
        sentenceWithBlank = "体温 (________)",
        targetHanzi = "体温",
        targetPinyin = "tǐwēn",
        correctAnswer = "tiwen",
        keyboardKeys = listOf("t", "i", "w", "e", "n", "a", "o", "u", "g", "b", "c", "h"),
        audioToSpeak = "体温"
    ),

    Exercise(
        id = "u86_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengatur pola makan seimbang dan berolahraga membantu menjaga berat badan ideal.",
        targetHanzi = "合理 饮食 和 运动 有助于 保持 健康 体重 。",
        targetPinyin = "Hélǐ yǐnshí hé yùndòng yǒuzhùyú bǎochí jiànkāng tǐzhòng .",
        wordChips = listOf("合理:Hélǐ", "饮食:yǐnshí", "和:hé", "运动:yùndòng", "有助于:yǒuzhùyú", "保持:bǎochí", "健康:jiànkāng", "体重:tǐzhòng", "。:."),
        correctAnswer = "合理,饮食,和,运动,有助于,保持,健康,体重,。",
        illustrationRes = 0,
        audioToSpeak = "合理饮食和运动有助于保持健康体重。"
    ),

    Exercise(
        id = "u86_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 体温 持续 升高 ， 必须 马上 去 看 医生 。",
        targetPinyin = "Rúguǒ tǐwēn chíxù shēnggāo , bìxū mǎshàng qù kàn yīshēng .",
        targetTranslation = "Jika suhu tubuh terus meningkat, harus segera pergi menemui dokter.",
        correctAnswer = "Rúguǒ tǐwēn chíxù shēnggāo , bìxū mǎshàng qù kàn yīshēng .\n如果 体温 持续 升高 ， 必须 马上 去 看 医生 。",
        options = listOf(
            "Rúguǒ tǐwēn chíxù shēnggāo , bìxū mǎshàng qù kàn yīshēng .\n如果 体温 持续 升高 ， 必须 马上 去 看 医生 。",
            "Jīntiān zǎoshang lǎoshī gěi wǒmen jiǎng le xīn yǔfǎ .\n今天 早上 老师 给 我们 讲 了 新 语法 。",
            "Zhè gè gōngyuán de qiūtiān fēngjǐng tèbié yōuměi mírén .\n这 个 公园 的 秋天 风景 特别 优美 迷人 。"
        ),
        audioToSpeak = "如果体温持续升高，必须马上去看医生。"
    ),

    Exercise(
        id = "u86_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体重",
        targetPinyin = "tǐzhòng",
        targetTranslation = "berat badan",
        correctAnswer = "berat badan",
        audioToSpeak = "体重",
        pictureOptions = listOf(
            PictureOption("u86_s4_p2_opt7_1", "berat badan", "", R.drawable.art_body_height, true),
            PictureOption("u86_s4_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u86_s4_p2_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u86_s4_p2_opt7_4", "wajah", "", R.drawable.art_body_face, false)
        )
    ),

    Exercise(
        id = "u86_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat badan",
        sentenceWithBlank = "体重 (________)",
        targetHanzi = "体重",
        targetPinyin = "tǐzhòng",
        correctAnswer = "tizhong",
        keyboardKeys = listOf("t", "i", "z", "h", "o", "n", "g", "a", "e", "u", "b", "d"),
        audioToSpeak = "体重"
    ),

    Exercise(
        id = "u86_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah rutin berlari tiga bulan, berat badan saya turun tiga kilogram.",
        targetHanzi = "坚持 跑步 三 个 月 后 ， 我 体重 轻 了 三 公斤 。",
        targetPinyin = "Jiānchí pǎobù sān gè yuè hòu , wǒ tǐzhòng qīng le sān gōngjīn .",
        wordChips = listOf("坚持:Jiānchí", "跑步:pǎobù", "三:sān", "个:gè", "月:yuè", "后:hòu", "，:,", "我:wǒ", "体重:tǐzhòng", "轻:qīng", "了:le", "三:sān", "公斤:gōngjīn", "。:."),
        correctAnswer = "坚持,跑步,三,个,月,后,，,我,体重,轻,了,三,公斤,。",
        audioToSpeak = "坚持跑步三个月后，我体重轻了三公斤。"
    ),

    Exercise(
        id = "u86_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s4_p2_m10_1", "体温", "tǐwēn", "temperatur badan"),
            MatchPairItem("u86_s4_p2_m10_2", "体重", "tǐzhòng", "bobot tubuh"),
            MatchPairItem("u86_s4_p2_m10_3", "持续", "chíxù", "terus berlanjut"),
            MatchPairItem("u86_s4_p2_m10_4", "公斤", "gōngjīn", "kilogram")
        )
    )
)
