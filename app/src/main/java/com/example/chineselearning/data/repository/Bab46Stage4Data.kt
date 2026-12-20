package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab46Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (参加 -> berpartisipasi)
    Exercise(
        id = "u46_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参加",
        targetPinyin = "cānjiā",
        targetTranslation = "mengikuti",
        correctAnswer = "mengikuti",
        audioToSpeak = "参加",
        pictureOptions = listOf(
            PictureOption("u46_s4_p1_opt1", "mengikuti", "", R.drawable.art_sport_running, true),
            PictureOption("u46_s4_p1_opt2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u46_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Murid kelas kami ikut lomba maraton.)
    Exercise(
        id = "u46_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Murid kelas kami aktif berpartisipasi lomba maraton.",
        targetHanzi = "我们 班 学生 积极 参加 马拉松 赛 。",
        targetPinyin = "Wǒmen bān xuésheng jījí cānjiā mǎlāsōng sài .",
        wordChips = listOf("我们:Wǒmen", "班:bān", "学生:xuésheng", "积极:jījí", "参加:cānjiā", "马拉松:mǎlāsōng", "赛:sài", "。:."),
        correctAnswer = "我们,班,学生,积极,参加,马拉松,赛,。",
        audioToSpeak = "我们班有八名同学积极报名参加了马拉松长跑赛。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Ikut Serta & Bertahan Gigih)
    Exercise(
        id = "u46_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s4_p1_m1", "参加", "cānjiā", "mengikuti / ikut serta"),
            MatchPairItem("u46_s4_p1_m2", "坚持", "jiānchí", "bertahan / gigih"),
            MatchPairItem("u46_s4_p1_m3", "困难", "kùnnan", "kesulitan"),
            MatchPairItem("u46_s4_p1_m4", "成功", "chénggōng", "berhasil")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (berpartisipasi -> cānjiā)
    Exercise(
        id = "u46_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengikuti / ikut serta",
        sentenceWithBlank = "参加 (________)",
        targetHanzi = "参加",
        targetPinyin = "cānjiā",
        correctAnswer = "canjia",
        keyboardKeys = listOf("c", "a", "n", "j", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "参加"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ada kesulitan asalkan gigih bertahan pasti berhasil.",
        targetHanzi = "遇到 困难 只要 坚持 就 能 成功 。",
        targetPinyin = "Yùdào kùnnan zhǐyào jiānchí jiù néng chénggōng .",
        wordChips = listOf("遇到:Yùdào", "困难:kùnnan", "只要:zhǐyào", "坚持:jiānchí", "就:jiù", "能:néng", "成功:chénggōng", "。:."),
        correctAnswer = "遇到,困难,只要,坚持,就,能,成功,。",
        illustrationRes = 0,
        audioToSpeak = "不管遇到多大的困难，只要咬牙坚持到底就能成功。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 每天 坚持 跑步 ， 身体 很 强壮 。",
        targetPinyin = "Tā měitiān jiānchí pǎobù , shēntǐ hěn qiángzhuàng .",
        targetTranslation = "Dia tiap hari gigih berlari, badannya sangat kuat.",
        correctAnswer = "Tā měitiān jiānchí pǎobù , shēntǐ hěn qiángzhuàng .\n他 每天 坚持 跑步 ， 身体 很 强壮 。",
        options = listOf(
            "Tā měitiān jiānchí pǎobù , shēntǐ hěn qiángzhuàng .\n他 每天 坚持 跑步 ， 身体 很 强壮 。",
            "Tā měitiān jiānchí yóuyǒng , xīnfèi hěn qiángdà .\n他 每天 坚持 游泳 ， 心肺 很 强大 。",
            "Tā měitiān jiānchí liànxí , jìqiǎo hěn chúnshú .\n他 每天 坚持 练习 ， 技巧 很 纯熟 。"
        ),
        audioToSpeak = "他每天坚持跑步，身体很强壮。"
    ),

    // 7. Soal 7: Pilihan Gambar (坚持 -> konsisten gigih)
    Exercise(
        id = "u46_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚持",
        targetPinyin = "jiānchí",
        targetTranslation = "konsisten gigih",
        correctAnswer = "konsisten gigih",
        audioToSpeak = "坚持",
        pictureOptions = listOf(
            PictureOption("u46_s4_p1_opt7_1", "konsisten gigih", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s4_p1_opt7_2", "lari", "", R.drawable.art_sport_running, false),
            PictureOption("u46_s4_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u46_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (konsisten gigih -> jiānchí)
    Exercise(
        id = "u46_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertahan gigih",
        sentenceWithBlank = "坚持 (________)",
        targetHanzi = "坚持",
        targetPinyin = "jiānchí",
        correctAnswer = "jianchi",
        keyboardKeys = listOf("j", "i", "a", "n", "c", "h", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "坚持"
    ),

    // 9. Soal 9: Susun Kalimat (Berapa orang ikut pertandingan kali ini?)
    Exercise(
        id = "u46_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertandingan kali ini ada berapa orang ikut serta?",
        targetHanzi = "这 次 比赛 有 多少 人 参加 ？",
        targetPinyin = "Zhè cì bǐsài yǒu duōshao rén cānjiā ?",
        wordChips = listOf("这:Zhè", "次:cì", "比赛:bǐsài", "有:yǒu", "多少:duōshao", "人:rén", "参加:cānjiā", "？:?"),
        correctAnswer = "这,次,比赛,有,多少,人,参加,？",
        audioToSpeak = "这次比赛有多少人参加？"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Ikut & Gigih)
    Exercise(
        id = "u46_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s4_p1_m10_1", "参加", "cānjiā", "berpartisipasi"),
            MatchPairItem("u46_s4_p1_m10_2", "坚持", "jiānchí", "gigih bertahan"),
            MatchPairItem("u46_s4_p1_m3", "强壮", "qiángzhuàng", "kuat bugar"),
            MatchPairItem("u46_s4_p1_m4", "比赛", "bǐsài", "kompetisi")
        )
    )
)

val bab46Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (机会 -> peluang)
    Exercise(
        id = "u46_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机会",
        targetPinyin = "jīhuì",
        targetTranslation = "peluang",
        correctAnswer = "peluang",
        audioToSpeak = "机会",
        pictureOptions = listOf(
            PictureOption("u46_s4_p2_opt1", "peluang", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u46_s4_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pelatih semangati pemain tambah kecepatan.)
    Exercise(
        id = "u46_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelatih menyemangati pemain agar menambah kecepatan.",
        targetHanzi = "教练 鼓励 队员 们 加 大 速度 。",
        targetPinyin = "Jiàoliàn gǔlì duìyuán men jiā dà sùdù .",
        wordChips = listOf("教练:Jiàoliàn", "鼓励:gǔlì", "队员:duìyuán", "们:men", "加:jiā", "大:dà", "速度:sùdù", "。:."),
        correctAnswer = "教练,鼓励,队员,们,加,大,速度,。",
        audioToSpeak = "教练在场边大声鼓励队员们加大跑动防守力度。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menambah & Peluang)
    Exercise(
        id = "u46_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s4_p2_m1", "加", "jiā", "menambah / tingkatkan"),
            MatchPairItem("u46_s4_p2_m2", "机会", "jīhuì", "peluang / kesempatan"),
            MatchPairItem("u46_s4_p2_m3", "速度", "sùdù", "kecepatan"),
            MatchPairItem("u46_s4_p2_m4", "把握", "bǎwò", "meraih / genggam")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (menambah -> jiā)
    Exercise(
        id = "u46_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menambah / tingkatkan",
        sentenceWithBlank = "加 (________)",
        targetHanzi = "加",
        targetPinyin = "jiā",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "加"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadapi peluang langka, kita harus berani meraih.",
        targetHanzi = "面对 难得 机会 ， 我们 要 勇敢 把握 。",
        targetPinyin = "Miànduì nándé jīhuì , wǒmen yào yǒnggǎn bǎwò .",
        wordChips = listOf("面对:Miànduì", "难得:nándé", "机会:jīhuì", "，:,", "我们:wǒmen", "要:yào", "勇敢:yǒnggǎn", "把握:bǎwò", "。:."),
        correctAnswer = "面对,难得,机会,，,我们,要,勇敢,把握,。",
        illustrationRes = 0,
        audioToSpeak = "面对难得的出国交流机会，青年学子要勇于把握。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 再 加 把 劲 ， 一定 能 赢 ！",
        targetPinyin = "Dàjiā zài jiā bǎ jìn , yídìng néng yíng !",
        targetTranslation = "Ayo tambah tenaga sedikit lagi, pasti bisa menang!",
        correctAnswer = "Dàjiā zài jiā bǎ jìn , yídìng néng yíng !\n大家 再 加 把 劲 ， 一定 能 赢 ！",
        options = listOf(
            "Dàjiā zài jiā bǎ jìn , yídìng néng yíng !\n大家 再 加 把 劲 ， 一定 能 赢 ！",
            "Dàjiā zài nǔ bǎ lì , yídìng néng chéng !\n大家 再 努 把 力 ， 一定 能 成 ！",
            "Duìyuán zài pīn yì chǎng , yídìng néng shèng !\n队员 再 拼 一 场 ， 一定 能 胜 ！"
        ),
        audioToSpeak = "大家再加把劲，一定能赢！"
    ),

    // 7. Soal 7: Pilihan Gambar (加 -> menambah tenaga)
    Exercise(
        id = "u46_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加",
        targetPinyin = "jiā",
        targetTranslation = "menambah",
        correctAnswer = "menambah",
        audioToSpeak = "加",
        pictureOptions = listOf(
            PictureOption("u46_s4_p2_opt7_1", "menambah", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s4_p2_opt7_2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u46_s4_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u46_s4_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (peluang -> jīhuì)
    Exercise(
        id = "u46_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peluang / kesempatan",
        sentenceWithBlank = "机会 (________)",
        targetHanzi = "机会",
        targetPinyin = "jīhuì",
        correctAnswer = "jihui",
        keyboardKeys = listOf("j", "i", "h", "u", "a", "e", "o", "b", "d", "g", "l", "m"),
        audioToSpeak = "机会"
    ),

    // 9. Soal 9: Susun Kalimat (Ini peluang berharga membuktikan diri.)
    Exercise(
        id = "u46_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah sebuah peluang berharga membuktikan diri.",
        targetHanzi = "这是 一 个 证明 自己 的 宝贵 机会 。",
        targetPinyin = "Zhèshì yí gè zhèngmíng zìjǐ de bǎoguì jīhuì .",
        wordChips = listOf("这是:Zhèshì", "一:yí", "个:gè", "证明:zhèngmíng", "自己:zìjǐ", "的:de", "宝贵:bǎoguì", "机会:jīhuì", "。:."),
        correctAnswer = "这是,一,个,证明,自己,的,宝贵,机会,。",
        audioToSpeak = "这是一个证明自己的宝贵机会。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tambah & Peluang)
    Exercise(
        id = "u46_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s4_p2_m10_1", "加", "jiā", "menambah"),
            MatchPairItem("u46_s4_p2_m10_2", "机会", "jīhuì", "kesempatan"),
            MatchPairItem("u46_s4_p2_m3", "宝贵", "bǎoguì", "sangat berharga"),
            MatchPairItem("u46_s4_p2_m4", "勇敢", "yǒnggǎn", "berani")
        )
    )
)
