package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab51Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (开心 -> gembira / bahagia)
    Exercise(
        id = "u51_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira",
        correctAnswer = "gembira",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s1_p1_opt1", "gembira", "", R.drawable.ic_comm_happy, true),
            PictureOption("u51_s1_p1_opt2", "sedih", "", R.drawable.art_body_face, false),
            PictureOption("u51_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Lolos ke universitas impian sekeluarga gembira.)
    Exercise(
        id = "u51_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masuk universitas impian, seluruh keluarga merasa amat bahagia.",
        targetHanzi = "考上 理想 大学 ， 全家 感到 无比 开心 。",
        targetPinyin = "Kǎoshàng lǐxiǎng dàxué , quánjiā gǎndào wúbǐ kāixīn .",
        wordChips = listOf("考上:Kǎoshàng", "理想:lǐxiǎng", "大学:dàxué", "，:,", "全家:quánjiā", "感到:gǎndào", "无比:wúbǐ", "开心:kāixīn", "。:."),
        correctAnswer = "考上,理想,大学,，,全家,感到,无比,开心,。",
        audioToSpeak = "考取了理想的大学，全家人都为他感到无比开心。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Gembira & Bersedih)
    Exercise(
        id = "u51_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s1_p1_m1", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s1_p1_m2", "难过", "nánguò", "sedih berduka"),
            MatchPairItem("u51_s1_p1_m3", "理想", "lǐxiǎng", "impian cita-cita"),
            MatchPairItem("u51_s1_p1_m4", "消息", "xiāoxi", "kabar warta")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (gembira -> kāixīn)
    Exercise(
        id = "u51_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gembira / bahagia",
        sentenceWithBlank = "开心 (________)",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        correctAnswer = "kaixin",
        keyboardKeys = listOf("k", "a", "i", "x", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "开心"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar anjing sakit, hatinya amat sedih.",
        targetHanzi = "听见 小狗 生病 ， 她 心里 非常 难过 。",
        targetPinyin = "Tīngjiàn xiǎogǒu shēngbìng , tā xīnlǐ fēicháng nánguò .",
        wordChips = listOf("听见:Tīngjiàn", "小狗:xiǎogǒu", "生病:shēngbìng", "，:,", "她:tā", "心里:xīnlǐ", "非常:fēicháng", "难过:nánguò", "。:."),
        correctAnswer = "听见,小狗,生病,，,她,心里,非常,难过,。",
        illustrationRes = 0,
        audioToSpeak = "听到爱犬不幸生病的消息，小女孩儿心里非常难过。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 朋友 聚会 ， 大家 玩 得 挺 开心 。",
        targetPinyin = "Jīntiān péngyou jùhuì , dàjiā wán de tǐng kāixīn .",
        targetTranslation = "Hari ini kawan kumpul, semua main cukup gembira.",
        correctAnswer = "Jīntiān péngyou jùhuì , dàjiā wán de tǐng kāixīn .\n今天 朋友 聚会 ， 大家 玩 得 挺 开心 。",
        options = listOf(
            "Jīntiān péngyou jùhuì , dàjiā wán de tǐng kāixīn .\n今天 朋友 聚会 ， 大家 玩 得 挺 开心 。",
            "Zuówǎn gùyǒu xiāngjù , bǐcǐ liáo de shèn jìnxìng .\n昨晚 故友 相聚 ， 彼此 聊 得 甚 尽兴 。",
            "Gāngcái qīnpéng liánhuān , quányuán xiào de jí chàngkuài .\n刚才 亲朋 联欢 ， 全员 笑 得 极 畅快 。"
        ),
        audioToSpeak = "今天朋友聚会，大家玩得挺开心。"
    ),

    // 7. Soal 7: Pilihan Gambar (难过 -> sedih berduka)
    Exercise(
        id = "u51_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih",
        correctAnswer = "sedih",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s1_p1_opt7_1", "sedih", "", R.drawable.art_body_face, true),
            PictureOption("u51_s1_p1_opt7_2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u51_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u51_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (sedih -> nánguò)
    Exercise(
        id = "u51_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedih / berduka lara",
        sentenceWithBlank = "难过 (________)",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        correctAnswer = "nanguo",
        keyboardKeys = listOf("n", "a", "g", "u", "o", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "难过"
    ),

    // 9. Soal 9: Susun Kalimat (Jangan bersedih lagi kita hadapi bersama.)
    Exercise(
        id = "u51_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan bersedih lagi, mari kita hadapi bersama-sama.",
        targetHanzi = "不要 再 难过 了 ， 我们 共同 面对 。",
        targetPinyin = "Búyào zài nánguò le , wǒmen gòngtóng miànduì .",
        wordChips = listOf("不要:Búyào", "再:zài", "难过:nánguò", "了:le", "，:,", "我们:wǒmen", "共同:gòngtóng", "面对:miànduì", "。:."),
        correctAnswer = "不要,再,难过,了,，,我们,共同,面对,。",
        audioToSpeak = "不要再难过了，我们共同面对。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Gembira & Sedih)
    Exercise(
        id = "u51_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s1_p1_m10_1", "开心", "kāixīn", "bahagia riang"),
            MatchPairItem("u51_s1_p1_m10_2", "难过", "nánguò", "sedih berduka"),
            MatchPairItem("u51_s1_p1_m3", "聚会", "jùhuì", "berkumpul"),
            MatchPairItem("u51_s1_p1_m4", "面对", "miànduì", "menghadapi")
        )
    )
)

val bab51Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (生气 -> marah / gusar)
    Exercise(
        id = "u51_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生气",
        targetPinyin = "shēngqì",
        targetTranslation = "marah",
        correctAnswer = "marah",
        audioToSpeak = "生气",
        pictureOptions = listOf(
            PictureOption("u51_s1_p2_opt1", "marah", "", R.drawable.art_body_face, true),
            PictureOption("u51_s1_p2_opt2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u51_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Bicara tenang jangan gampang marah.)
    Exercise(
        id = "u51_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ada masalah bicarakan tenang, jangan mudah marah emosi.",
        targetHanzi = "有事 平心 沟通 ， 不要 轻易 发火 生气 。",
        targetPinyin = "Yǒushì píngxīn gōutōng , búyào qīngyì fāhuǒ shēngqì .",
        wordChips = listOf("有事:Yǒushì", "平心:píngxīn", "沟通:gōutōng", "，:,", "不要:búyào", "轻易:qīngyì", "发火:fāhuǒ", "生气:shēngqì", "。:."),
        correctAnswer = "有事,平心,沟通,，,不要,轻易,发火,生气,。",
        audioToSpeak = "遇事要学会平心静气地沟通，不要动不动就发脾气生气。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Marah & Cemas Panik)
    Exercise(
        id = "u51_s1_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s1_p2_m1", "生气", "shēngqì", "marah / gusar"),
            MatchPairItem("u51_s1_p2_m2", "着急", "zháojí", "cemas tergesa"),
            MatchPairItem("u51_s1_p2_m3_1", "沟通", "gōutōng", "berkomunikasi"),
            MatchPairItem("u51_s1_p2_m4", "发火", "fāhuǒ", "meledak marah")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (marah -> shēngqì)
    Exercise(
        id = "u51_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "marah / gusar",
        sentenceWithBlank = "生气 (________)",
        targetHanzi = "生气",
        targetPinyin = "shēngqì",
        correctAnswer = "shengqi",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "q", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "生气"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kereta segera berangkat, dia berdiri amat cemas.",
        targetHanzi = "车 快 开 了 ， 他 站着 十分 着急 。",
        targetPinyin = "Chē kuài kāi le , tā zhànzhe shífēn zháojí .",
        wordChips = listOf("车:Chē", "快:kuài", "开:kāi", "了:le", "，:,", "他:tā", "站着:zhànzhe", "十分:shífēn", "着急:zháojí", "。:."),
        correctAnswer = "车,快,开,了,，,他,站着,十分,着急,。",
        illustrationRes = 0,
        audioToSpeak = "眼看火车就要开走了，他站在候车室急得团团转着急。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 别 生气 了 ， 我 刚才 不 是 故意 的 。",
        targetPinyin = "Qǐng bié shēngqì le , wǒ gāngcái bú shì gùyì de .",
        targetTranslation = "Jangan marah lagi, tadi saya tidak sengaja.",
        correctAnswer = "Qǐng bié shēngqì le , wǒ gāngcái bú shì gùyì de .\n请 别 生气 了 ， 我 刚才 不 是 故意 的 。",
        options = listOf(
            "Qǐng bié shēngqì le , wǒ gāngcái bú shì gùyì de .\n请 别 生气 了 ， 我 刚才 不 是 故意 的 。",
            "Qǐng mò dòngnù ba , tā fāngcái bìng fēi yǒuxīn wéi .\n请 莫 动怒 罢 ， 他 方才 并 非 有心 为 。",
            "Qiè wù fánnǎo hē , zán gāngcái jué wú dàimàn yì .\n切 勿 烦恼 呵 ， 咱 刚才 绝 无 怠慢 意 。"
        ),
        audioToSpeak = "请别生气了，我刚才不是故意的。"
    ),

    // 7. Soal 7: Pilihan Gambar (着急 -> cemas tergesa)
    Exercise(
        id = "u51_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着急",
        targetPinyin = "zháojí",
        targetTranslation = "cemas",
        correctAnswer = "cemas",
        audioToSpeak = "着急",
        pictureOptions = listOf(
            PictureOption("u51_s1_p2_opt7_1", "cemas", "", R.drawable.ic_story_timer, true),
            PictureOption("u51_s1_p2_opt7_2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u51_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u51_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (cemas -> zháojí)
    Exercise(
        id = "u51_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cemas tergesa-gesa",
        sentenceWithBlank = "着急 (________)",
        targetHanzi = "着急",
        targetPinyin = "zháojí",
        correctAnswer = "zhaoji",
        keyboardKeys = listOf("z", "h", "a", "o", "j", "i", "e", "u", "b", "d", "g", "l"),
        audioToSpeak = "着急"
    ),

    // 9. Soal 9: Susun Kalimat (Bicara perlahan jangan terlalu cemas.)
    Exercise(
        id = "u51_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bicaralah perlahan, sama sekali jangan terlalu cemas.",
        targetHanzi = "你 慢 慢 说 ， 千万 不要 太 着急 。",
        targetPinyin = "Nǐ màn màn shuō , qiānwàn búyào tài zháojí .",
        wordChips = listOf("你:Nǐ", "慢:màn", "慢:màn", "说:shuō", "，:,", "千万:qiānwàn", "不要:búyào", "太:tài", "着急:zháojí", "。:."),
        correctAnswer = "你,慢,慢,说,，,千万,不要,太,着急,。",
        audioToSpeak = "你慢慢说，千万不要太着急。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Marah & Cemas)
    Exercise(
        id = "u51_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s1_p2_m10_1", "生气", "shēngqì", "marah"),
            MatchPairItem("u51_s1_p2_m10_2", "着急", "zháojí", "cemas tergesa"),
            MatchPairItem("u51_s1_p2_m3", "故意", "gùyì", "sengaja"),
            MatchPairItem("u51_s1_p2_m4", "千万", "qiānwàn", "sama sekali jangan")
        )
    )
)
