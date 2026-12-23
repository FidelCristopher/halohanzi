package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 112 (NEW HSK 5) - STAGE 4: Etika Pergaulan, Sopan Santun & Penghormatan
// =========================================================================

val bab112Stage4Part1Exercises = listOf(
    Exercise(
        id = "u112_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "太太",
        targetPinyin = "tàitai",
        targetTranslation = "nyonya / istri (hormat)",
        correctAnswer = "nyonya / istri (hormat)",
        audioToSpeak = "太太",
        pictureOptions = listOf(
            PictureOption("u112_s4_p1_o1_1", "nyonya / istri (hormat)", "", R.drawable.art_rel_aunt, true),
            PictureOption("u112_s4_p1_o1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u112_s4_p1_o1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u112_s4_p1_o1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u112_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bapak dan Nyonya Wang mengundang kami makan malam di rumah mereka.",
        targetHanzi = "王 先生 和 王 太太 邀请 我们 去 做客",
        targetPinyin = "Wáng xiānsheng hé Wáng tàitai yāoqǐng wǒmen qù zuòkè",
        wordChips = listOf("王:Wáng", "先生:xiānsheng", "和:hé", "王:Wáng", "太太:tàitai", "邀请:yāoqǐng", "我们:wǒmen", "去:qù", "做客:zuòkè"),
        correctAnswer = "王,先生,和,王,太太,邀请,我们,去,做客",
        audioToSpeak = "王先生和王太太邀请我们去做客。"
    ),

    Exercise(
        id = "u112_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s4_p1_m1_1", "太太", "tàitai", "nyonya / istri"),
            MatchPairItem("u112_s4_p1_m1_2", "退", "tuì", "mundur / kembalikan"),
            MatchPairItem("u112_s4_p1_m1_3", "做客", "zuòkè", "bertamu"),
            MatchPairItem("u112_s4_p1_m1_4", "车票", "chēpiào", "tiket kereta")
        )
    ),

    Exercise(
        id = "u112_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nyonya / istri",
        sentenceWithBlank = "太太 (________)",
        targetHanzi = "太太",
        targetPinyin = "tàitai",
        correctAnswer = "taitai",
        keyboardKeys = listOf("t", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "太太"
    ),

    Exercise(
        id = "u112_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena jadwal berubah, saya harus mengembalikan tiket kereta itu.",
        targetHanzi = "因为 行程 改变 我 只好 把 车票 退 了",
        targetPinyin = "Yīnwèi xíngchéng gǎibiàn wǒ zhǐhǎo bǎ chēpiào tuì le",
        wordChips = listOf("因为:Yīnwèi", "行程:xíngchéng", "改变:gǎibiàn", "我:wǒ", "只好:zhǐhǎo", "把:bǎ", "车票:chēpiào", "退:tuì", "了:le"),
        correctAnswer = "因为,行程,改变,我,只好,把,车票,退,了",
        illustrationRes = 0,
        audioToSpeak = "因为行程改变，我只好把车票退了。"
    ),

    Exercise(
        id = "u112_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 安全 请 大家 往 黄线 后 退 一步",
        targetPinyin = "Wèile ānquán qǐng dàjiā wǎng huángxiàn hòu tuì yíbù",
        targetTranslation = "Silakan mundur satu langkah di belakang garis kuning demi keselamatan.",
        correctAnswer = "Wèile ānquán qǐng dàjiā wǎng huángxiàn hòu tuì yíbù\n为了 安全 请 大家 往 黄线 后 退 一步",
        options = listOf(
            "Wèile ānquán qǐng dàjiā wǎng huángxiàn hòu tuì yíbù\n为了 安全 请 大家 往 黄线 后 退 一步",
            "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān\n因为 天气 非常 晴朗 大家 决定 去 爬山",
            "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí\n每天 早上 爷爷 都 在 公园 里 练 太极"
        ),
        audioToSpeak = "为了安全，请大家往黄线后退一步。"
    ),

    Exercise(
        id = "u112_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退",
        targetPinyin = "tuì",
        targetTranslation = "mundur / kembali",
        correctAnswer = "mundur / kembali",
        audioToSpeak = "退",
        pictureOptions = listOf(
            PictureOption("u112_s4_p1_o7_1", "mundur / kembali", "", R.drawable.art_pos_left, true),
            PictureOption("u112_s4_p1_o7_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u112_s4_p1_o7_3", "cuaca panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u112_s4_p1_o7_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),

    Exercise(
        id = "u112_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mundur / kembalikan",
        sentenceWithBlank = "退 (________)",
        targetHanzi = "退",
        targetPinyin = "tuì",
        correctAnswer = "tui",
        keyboardKeys = listOf("t", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "退"
    ),

    Exercise(
        id = "u112_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demam adik akhirnya sudah turun setelah minum obat dan istirahat.",
        targetHanzi = "休息 一晚 后 弟弟 的 高烧 终于 退 了",
        targetPinyin = "Xiūxi yìwǎn hòu dìdi de gāoshāo zhōngyú tuì le",
        wordChips = listOf("休息:Xiūxi", "一晚:yìwǎn", "后:hòu", "弟弟:dìdi", "的:de", "高烧:gāoshāo", "终于:zhōngyú", "退:tuì", "了:le"),
        correctAnswer = "休息,一晚,后,弟弟,的,高烧,终于,退,了",
        audioToSpeak = "休息一晚后，弟弟的高烧终于退了。"
    ),

    Exercise(
        id = "u112_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s4_p1_m2_1", "太太", "tàitai", "nyonya / istri"),
            MatchPairItem("u112_s4_p1_m2_2", "退票", "tuìpiào", "batal tiket"),
            MatchPairItem("u112_s4_p1_m2_3", "高烧", "gāoshāo", "demam tinggi"),
            MatchPairItem("u112_s4_p1_m2_4", "行程", "xíngchéng", "jadwal perjalanan")
        )
    )
)

val bab112Stage4Part2Exercises = listOf(
    Exercise(
        id = "u112_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迎",
        targetPinyin = "yíng",
        targetTranslation = "menyambut",
        correctAnswer = "menyambut",
        audioToSpeak = "迎",
        pictureOptions = listOf(
            PictureOption("u112_s4_p2_o1_1", "menyambut", "", R.drawable.art_sun_morning, true),
            PictureOption("u112_s4_p2_o1_2", "tas jinjing", "", R.drawable.art_cloth_bag, false),
            PictureOption("u112_s4_p2_o1_3", "kalender", "", R.drawable.art_calendar_clock, false),
            PictureOption("u112_s4_p2_o1_4", "hujan deras", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u112_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sambil menghadap sinar matahari pagi, kami mulai berlari dengan semangat.",
        targetHanzi = "迎 着 清晨 的 阳光 我们 快乐 地 奔跑",
        targetPinyin = "Yíng zhe qīngchén de yángguāng wǒmen kuàilè de bēnpǎo",
        wordChips = listOf("迎:Yíng", "着:zhe", "清晨:qīngchén", "的:de", "阳光:yángguāng", "我们:wǒmen", "快乐:kuàilè", "地:de", "奔跑:bēnpǎo"),
        correctAnswer = "迎,着,清晨,的,阳光,我们,快乐,地,奔跑",
        audioToSpeak = "迎着清晨的阳光，我们快乐地奔跑。"
    ),

    Exercise(
        id = "u112_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s4_p2_m1_1", "迎", "yíng", "menyambut / menghadap"),
            MatchPairItem("u112_s4_p2_m1_2", "迎接", "yíngjiē", "menyongsong"),
            MatchPairItem("u112_s4_p2_m1_3", "新年", "xīnnián", "tahun baru"),
            MatchPairItem("u112_s4_p2_m1_4", "挑战", "tiǎozhàn", "tantangan")
        )
    ),

    Exercise(
        id = "u112_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyambut",
        sentenceWithBlank = "迎 (________)",
        targetHanzi = "迎",
        targetPinyin = "yíng",
        correctAnswer = "ying",
        keyboardKeys = listOf("y", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "迎"
    ),

    Exercise(
        id = "u112_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua warga menyalakan lampion untuk menyambut datangnya Tahun Baru.",
        targetHanzi = "大家 挂 起 红 灯笼 迎接 新年 到来",
        targetPinyin = "Dàjiā guà qǐ hóng dēnglong yíngjiē xīnnián dàolái",
        wordChips = listOf("大家:Dàjiā", "挂:guà", "起:qǐ", "红:hóng", "灯笼:dēnglong", "迎接:yíngjiē", "新年:xīnnián", "到来:dàolái"),
        correctAnswer = "大家,挂,起,红,灯笼,迎接,新年,到来",
        illustrationRes = 0,
        audioToSpeak = "大家挂起红灯笼，迎接新年到来。"
    ),

    Exercise(
        id = "u112_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "让 我们 满怀 信心 迎接 新 的 挑战",
        targetPinyin = "Ràng wǒmen mǎnhuái xìnxīn yíngjiē xīn de tiǎozhàn",
        targetTranslation = "Mari kita sambut tantangan baru dengan penuh percaya diri!",
        correctAnswer = "Ràng wǒmen mǎnhuái xìnxīn yíngjiē xīn de tiǎozhàn\n让 我们 满怀 信心 迎接 新 的 挑战",
        options = listOf(
            "Ràng wǒmen mǎnhuái xìnxīn yíngjiē xīn de tiǎozhàn\n让 我们 满怀 信心 迎接 新 的 挑战",
            "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú\n今天 下午 同学们 在 操场 打 篮球",
            "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià\n这个 周末 全家 人 打算 去 海边 度假"
        ),
        audioToSpeak = "让我们满怀信心迎接新的挑战！"
    ),

    Exercise(
        id = "u112_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迎接",
        targetPinyin = "yíngjiē",
        targetTranslation = "menyambut / menyongsong",
        correctAnswer = "menyambut / menyongsong",
        audioToSpeak = "迎接",
        pictureOptions = listOf(
            PictureOption("u112_s4_p2_o7_1", "menyambut / menyongsong", "", R.drawable.art_tour_airport, true),
            PictureOption("u112_s4_p2_o7_2", "ujian sekolah", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u112_s4_p2_o7_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u112_s4_p2_o7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u112_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyambut",
        sentenceWithBlank = "迎接 (________)",
        targetHanzi = "迎接",
        targetPinyin = "yíngjiē",
        correctAnswer = "yingjie",
        keyboardKeys = listOf("y", "i", "n", "g", "j", "e", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "迎接"
    ),

    Exercise(
        id = "u112_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami datang ke bandara lebih awal untuk menyambut tamu dari jauh.",
        targetHanzi = "我们 提前 到 机场 迎接 远道而来 的 客人",
        targetPinyin = "Wǒmen tíqián dào jīchǎng yíngjiē yuǎndào'érlái de kèrén",
        wordChips = listOf("我们:Wǒmen", "提前:tíqián", "到:dào", "机场:jīchǎng", "迎接:yíngjiē", "远道而来:yuǎndào'érlái", "的:de", "客人:kèrén"),
        correctAnswer = "我们,提前,到,机场,迎接,远道而来,的,客人",
        audioToSpeak = "我们提前到机场迎接远道而来的客人。"
    ),

    Exercise(
        id = "u112_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s4_p2_m2_1", "太太", "tàitai", "nyonya / istri"),
            MatchPairItem("u112_s4_p2_m2_2", "退", "tuì", "mundur"),
            MatchPairItem("u112_s4_p2_m2_3", "迎", "yíng", "menyambut"),
            MatchPairItem("u112_s4_p2_m2_4", "迎接", "yíngjiē", "menyongsong")
        )
    )
)
