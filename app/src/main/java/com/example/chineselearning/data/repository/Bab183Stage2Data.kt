package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab183Stage2Part1Exercises = listOf(
    Exercise(
        id = "u183_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动手",
        targetPinyin = "dòngshǒu",
        targetTranslation = "mulai mengerjakan sendiri",
        correctAnswer = "mulai mengerjakan sendiri",
        audioToSpeak = "动手",
        pictureOptions = listOf(
            PictureOption("u183_s2_p1_opt1_1", "mulai mengerjakan sendiri", "", R.drawable.art_hobby_painting, true),
            PictureOption("u183_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u183_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u183_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u183_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对待",
        targetPinyin = "duìdài",
        targetTranslation = "memperlakukan / menyikapi",
        correctAnswer = "memperlakukan / menyikapi",
        audioToSpeak = "对待",
        pictureOptions = listOf(
            PictureOption("u183_s2_p1_opt2_1", "memperlakukan / menyikapi", "", R.drawable.art_etq_bow, true),
            PictureOption("u183_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u183_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u183_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u183_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s2_p1_m3_1", "动手", "dòngshǒu", "mulai mengerjakan sendiri"),
            MatchPairItem("u183_s2_p1_m3_2", "对待", "duìdài", "memperlakukan / menyikapi"),
            MatchPairItem("u183_s2_p1_m3_3", "分配", "fēnpèi", "membagikan / mengalokasikan"),
            MatchPairItem("u183_s2_p1_m3_4", "合理", "hélǐ", "wajar / masuk akal")
        )
    ),

    Exercise(
        id = "u183_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulai mengerjakan sendiri",
        sentenceWithBlank = "动手 (________)",
        targetHanzi = "动手",
        targetPinyin = "dòngshǒu",
        correctAnswer = "dongshou",
        keyboardKeys = listOf("d", "o", "n", "g", "s", "h", "u", "a", "e", "i", "t", "l"),
        audioToSpeak = "动手"
    ),

    Exercise(
        id = "u183_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperlakukan / menyikapi",
        sentenceWithBlank = "对待 (________)",
        targetHanzi = "对待",
        targetPinyin = "duìdài",
        correctAnswer = "duidai",
        keyboardKeys = listOf("d", "u", "i", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "对待"
    ),

    Exercise(
        id = "u183_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 喜欢 自己 动手 做 几 道 家常菜 。",
        targetPinyin = "Zhōumò wǒ xǐhuan zìjǐ dòngshǒu zuò jǐ dào jiāchángcài .",
        targetTranslation = "Akhir pekan saya suka turun tangan sendiri memasak beberapa masakan rumahan.",
        correctAnswer = "Akhir pekan saya suka turun tangan sendiri memasak beberapa masakan rumahan.",
        audioToSpeak = "周末我喜欢自己动手做几道家常菜。",
        options = listOf(
            "Akhir pekan saya suka turun tangan sendiri memasak beberapa masakan rumahan.",
            "Ia selalu memperlakukan setiap tamu dengan ramah dan tulus.",
            "Ketua tim membagikan tugas kepada masing-masing anggota.",
            "Harga makanan di kantin kampus ini sangat wajar."
        )
    ),

    Exercise(
        id = "u183_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 对待 工作 一直 非常 认真 和 细致 。",
        targetPinyin = "Tā duìdài gōngzuò yìzhí fēicháng rènzhēn hé xìzhì .",
        targetTranslation = "Ia selalu menyikapi pekerjaan dengan sangat serius dan teliti.",
        correctAnswer = "Ia selalu menyikapi pekerjaan dengan sangat serius dan teliti.",
        illustrationRes = 0,
        audioToSpeak = "她对待工作一直非常认真和细致。",
        options = listOf(
            "Ia selalu menyikapi pekerjaan dengan sangat serius dan teliti.",
            "Mari kita mulai kerjakan proyek ini dari sekarang.",
            "Pembagian waktu belajar dan istirahat harus seimbang.",
            "Saran yang ia ajukan sangat masuk akal."
        )
    ),

    Exercise(
        id = "u183_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan cuma bicara tanpa berbuat, cepat mulai coba kerjakan!",
        targetHanzi = "别 光 说 不 做 ， 赶紧 动手 试试 吧 ！",
        targetPinyin = "Bié guāng shuō bú zuò , gǎnjǐn dòngshǒu shìshi ba !",
        wordChips = listOf("别:Bié", "光:guāng", "说:shuō", "不:bú", "做:zuò", "，:,", "赶紧:gǎnjǐn", "动手:dòngshǒu", "试试:shìshi", "吧:ba", "！:!"),
        correctAnswer = "别,光,说,不,做,，,赶紧,动手,试试,吧,！",
        illustrationRes = 0,
        audioToSpeak = "别光说不做，赶紧动手试试吧！"
    ),

    Exercise(
        id = "u183_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita seharusnya memperlakukan setiap orang secara setara dan ramah.",
        targetHanzi = "我们 应该 平等 、 友善 地 对待 每一个 人 。",
        targetPinyin = "Wǒmen yīnggāi píngděng , yǒushàn de duìdài měiyígè rén .",
        wordChips = listOf("我们:Wǒmen", "应该:yīnggāi", "平等:píngděng", "、:,", "友善:yǒushàn", "地:de", "对待:duìdài", "每一个:měiyígè", "人:rén", "。:."),
        correctAnswer = "我们,应该,平等,、,友善,地,对待,每一个,人,。",
        audioToSpeak = "我们应该平等、友善地对待每一个人。"
    ),

    Exercise(
        id = "u183_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rak buku ini saya rakit sendiri dengan tangan saya.",
        targetHanzi = "这 个 书架 是 我 自己 动手 组装 的 。",
        targetPinyin = "Zhè ge shūjià shì wǒ zìjǐ dòngshǒu zǔzhuāng de .",
        wordChips = listOf("这:Zhè", "个:ge", "书架:shūjià", "是:shì", "我:wǒ", "自己:zìjǐ", "动手:dòngshǒu", "组装:zǔzhuāng", "的:de", "。:."),
        correctAnswer = "这,个,书架,是,我,自己,动手,组装,的,。",
        audioToSpeak = "这个书架是我自己动手组装的。"
    )
)

val bab183Stage2Part2Exercises = listOf(
    Exercise(
        id = "u183_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分配",
        targetPinyin = "fēnpèi",
        targetTranslation = "membagikan / mengalokasikan",
        correctAnswer = "membagikan / mengalokasikan",
        audioToSpeak = "分配",
        pictureOptions = listOf(
            PictureOption("u183_s2_p2_opt1_1", "membagikan / mengalokasikan", "", R.drawable.art_etq_gift, true),
            PictureOption("u183_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u183_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u183_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u183_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合理",
        targetPinyin = "hélǐ",
        targetTranslation = "wajar / masuk akal",
        correctAnswer = "wajar / masuk akal",
        audioToSpeak = "合理",
        pictureOptions = listOf(
            PictureOption("u183_s2_p2_opt2_1", "wajar / masuk akal", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u183_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u183_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u183_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u183_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s2_p2_m3_1", "动手", "dòngshǒu", "mulai mengerjakan sendiri"),
            MatchPairItem("u183_s2_p2_m3_2", "对待", "duìdài", "memperlakukan / menyikapi"),
            MatchPairItem("u183_s2_p2_m3_3", "分配", "fēnpèi", "membagikan / mengalokasikan"),
            MatchPairItem("u183_s2_p2_m3_4", "合理", "hélǐ", "wajar / masuk akal")
        )
    ),

    Exercise(
        id = "u183_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membagikan / mengalokasikan",
        sentenceWithBlank = "分配 (________)",
        targetHanzi = "分配",
        targetPinyin = "fēnpèi",
        correctAnswer = "fenpei",
        keyboardKeys = listOf("f", "e", "n", "p", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分配"
    ),

    Exercise(
        id = "u183_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wajar / masuk akal",
        sentenceWithBlank = "合理 (________)",
        targetHanzi = "合理",
        targetPinyin = "hélǐ",
        correctAnswer = "heli",
        keyboardKeys = listOf("h", "e", "l", "i", "a", "o", "u", "n", "g", "s", "t", "m"),
        audioToSpeak = "合理"
    ),

    Exercise(
        id = "u183_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "组长 合理 地 分配 了 每 位 成员 的 任务 。",
        targetPinyin = "Zǔzhǎng hélǐ de fēnpèi le měi wèi chéngyuán de rènwu .",
        targetTranslation = "Ketua kelompok membagikan tugas setiap anggota secara wajar.",
        correctAnswer = "Ketua kelompok membagikan tugas setiap anggota secara wajar.",
        audioToSpeak = "组长合理地分配了每位成员的任务。",
        options = listOf(
            "Ketua kelompok membagikan tugas setiap anggota secara wajar.",
            "Mengatur jadwal tidur secara wajar membuat tubuh lebih segar.",
            "Anak-anak senang membuat kerajinan tangan sendiri.",
            "Kita harus menyikapi kritik dengan pikiran terbuka."
        )
    ),

    Exercise(
        id = "u183_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 提 的 这个 建议 非常 合理 ， 我 完全 赞成 。",
        targetPinyin = "Nǐ tí de zhège jiànyì fēicháng hélǐ , wǒ wánquán zànchéng .",
        targetTranslation = "Saran yang kamu ajukan ini sangat masuk akal, saya sepenuhnya setuju.",
        correctAnswer = "Saran yang kamu ajukan ini sangat masuk akal, saya sepenuhnya setuju.",
        illustrationRes = 0,
        audioToSpeak = "你提的这个建议非常合理，我完全赞成。",
        options = listOf(
            "Saran yang kamu ajukan ini sangat masuk akal, saya sepenuhnya setuju.",
            "Dana bantuan dibagikan kepada keluarga yang membutuhkan.",
            "Lebih baik mulai dikerjakan sekarang daripada menunda.",
            "Ia memperlakukan hewan peliharaannya seperti keluarga."
        )
    ),

    Exercise(
        id = "u183_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harus belajar membagi waktu belajar dan istirahat sendiri dengan tepat.",
        targetHanzi = "要 学会 科学 分配 自己 的 学习 和 休息 时间 。",
        targetPinyin = "Yào xuéhuì kēxué fēnpèi zìjǐ de xuéxí hé xiūxi shíjiān .",
        wordChips = listOf("要:Yào", "学会:xuéhuì", "科学:kēxué", "分配:fēnpèi", "自己:zìjǐ", "的:de", "学习:xuéxí", "和:hé", "休息:xiūxi", "时间:shíjiān", "。:."),
        correctAnswer = "要,学会,科学,分配,自己,的,学习,和,休息,时间,。",
        illustrationRes = 0,
        audioToSpeak = "要学会科学分配自己的学习和休息时间。"
    ),

    Exercise(
        id = "u183_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Standar tarif toko ini transparan dan wajar.",
        targetHanzi = "这 家 店 的 收费 标准 透明 又 合理 。",
        targetPinyin = "Zhè jiā diàn de shōufèi biāozhǔn tòumíng yòu hélǐ .",
        wordChips = listOf("这:Zhè", "家:jiā", "店:diàn", "的:de", "收费:shōufèi", "标准:biāozhǔn", "透明:tòumíng", "又:yòu", "合理:hélǐ", "。:."),
        correctAnswer = "这,家,店,的,收费,标准,透明,又,合理,。",
        audioToSpeak = "这家店的收费标准透明又合理。"
    ),

    Exercise(
        id = "u183_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus memanfaatkan sumber daya secara bijak dan menghindari pemborosan.",
        targetHanzi = "我们 要 合理 利用 资源 ， 避免 浪费 。",
        targetPinyin = "Wǒmen yào hélǐ lìyòng zīyuán , bìmiǎn làngfèi .",
        wordChips = listOf("我们:Wǒmen", "要:yào", "合理:hélǐ", "利用:lìyòng", "资源:zīyuán", "，:,", "避免:bìmiǎn", "浪费:làngfèi", "。:."),
        correctAnswer = "我们,要,合理,利用,资源,，,避免,浪费,。",
        audioToSpeak = "我们要合理利用资源，避免浪费。"
    )
)
