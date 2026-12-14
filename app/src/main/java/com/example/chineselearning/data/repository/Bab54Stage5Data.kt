package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab54Stage5Part1Exercises = listOf(
    Exercise(
        id = "u54_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "根据",
        targetPinyin = "gēnjù",
        targetTranslation = "berdasarkan",
        correctAnswer = "berdasarkan",
        audioToSpeak = "根据",
        pictureOptions = listOf(
            PictureOption("u54_s5_p1_opt1_1", "berdasarkan", "", R.drawable.ic_story_search, true),
            PictureOption("u54_s5_p1_opt1_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u54_s5_p1_opt1_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u54_s5_p1_opt1_4", "cerah", "", R.drawable.ic_weather_sunny_clear, false)
        )
    ),

    Exercise(
        id = "u54_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan jawab pertanyaan berikut berdasarkan konteks bacaan teks.",
        targetHanzi = "请 根据 课文 内容 回答 以下 问题 。",
        targetPinyin = "Qǐng gēnjù kèwén nèiróng huídá yǐxià wèntí .",
        wordChips = listOf("请:Qǐng", "根据:gēnjù", "课文:kèwén", "内容:nèiróng", "回答:huídá", "以下:yǐxià", "问题:wèntí", "。:."),
        correctAnswer = "请,根据,课文,内容,回答,以下,问题,。",
        audioToSpeak = "请各位同学校准字音，根据课文上下文严密语境回答以下思考题。"
    ),

    Exercise(
        id = "u54_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s5_p1_m3_1", "根据", "gēnjù", "berdasarkan pada"),
            MatchPairItem("u54_s5_p1_m3_2", "比如", "bǐrú", "misalnya / contohnya"),
            MatchPairItem("u54_s5_p1_m3_3", "美食", "měishí", "kuliner lezat"),
            MatchPairItem("u54_s5_p1_m3_4", "烤鸭", "kǎoyā", "bebek panggang")
        )
    ),

    Exercise(
        id = "u54_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdasarkan pada / landasan",
        sentenceWithBlank = "根据 (________)",
        targetHanzi = "根据",
        targetPinyin = "gēnjù",
        correctAnswer = "genju",
        keyboardKeys = listOf("g", "e", "n", "j", "u", "a", "i", "o", "b", "d", "h", "l"),
        audioToSpeak = "根据"
    ),

    Exercise(
        id = "u54_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak kuliner tradisional sangat disukai, misalnya bebek panggang Beijing.",
        targetHanzi = "很多 传统 美食 很 受欢迎 ， 比如 北京 烤鸭 。",
        targetPinyin = "Hěnduō chuántǒng měishí hěn shòuhuānyíng , bǐrú Běijīng kǎoyā .",
        wordChips = listOf("很多:Hěnduō", "传统:chuántǒng", "美食:měishí", "很:hěn", "受欢迎:shòuhuānyíng", "，:,", "比如:bǐrú", "北京:Běijīng", "烤鸭:kǎoyā", "。:."),
        correctAnswer = "很多,传统,美食,很,受欢迎,，,比如,北京,烤鸭,。",
        illustrationRes = 0,
        audioToSpeak = "很多传统东方美食深受外国朋友青睐，比如北京烤鸭和天津包子。"
    ),

    Exercise(
        id = "u54_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 有 很多 爱好 ， 比如 看书 和 爬山 。",
        targetPinyin = "Tā yǒu hěnduō àihào , bǐrú kànshū hé páshān .",
        targetTranslation = "Dia punya banyak hobi, misalnya membaca buku dan mendaki gunung.",
        correctAnswer = "Tā yǒu hěnduō àihào , bǐrú kànshū hé páshān .\n他 有 很多 爱好 ， 比如 看书 和 爬山 。",
        options = listOf(
            "Tā yǒu hěnduō àihào , bǐrú kànshū hé páshān .\n他 有 很多 爱好 ， 比如 看书 和 爬山 。",
            "Wǒ měitiān qíchē shàngbān , dàgài xūyào èrshí fēnzhōng .\n我 每天 骑车 上班 ， 大概 需要 二十 分钟 。",
            "Dàjiā yīnggāi zhēnxī shíjiān , rènzhēn fùxí gōngkè .\n大家 应该 珍惜 时间 ， 认真 复习 功课 。"
        ),
        audioToSpeak = "他有很多爱好，比如看书和爬山。"
    ),

    Exercise(
        id = "u54_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比如",
        targetPinyin = "bǐrú",
        targetTranslation = "misalnya",
        correctAnswer = "misalnya",
        audioToSpeak = "比如",
        pictureOptions = listOf(
            PictureOption("u54_s5_p1_opt7_1", "misalnya", "", R.drawable.ic_food_chinese_cuisine, true),
            PictureOption("u54_s5_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u54_s5_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u54_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u54_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "misalnya / contohnya",
        sentenceWithBlank = "比如 (________)",
        targetHanzi = "比如",
        targetPinyin = "bǐrú",
        correctAnswer = "biru",
        keyboardKeys = listOf("b", "i", "r", "u", "a", "e", "o", "d", "g", "h", "j", "l"),
        audioToSpeak = "比如"
    ),

    Exercise(
        id = "u54_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berdasarkan prakiraan cuaca, suhu besok akan menurun drastis.",
        targetHanzi = "根据 天气 预报 ， 明天 气温 会 下降 。",
        targetPinyin = "Gēnjù tiānqì yùbào , míngtiān qìwēn huì xiàjiàng .",
        wordChips = listOf("根据:Gēnjù", "天气:tiānqì", "预报:yùbào", "，:,", "明天:míngtiān", "气温:qìwēn", "会:huì", "下降:xiàjiàng", "。:."),
        correctAnswer = "根据,天气,预报,，,明天,气温,会,下降,。",
        audioToSpeak = "根据天气预报，明天气温会下降。"
    ),

    Exercise(
        id = "u54_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s5_p1_m10_1", "根据", "gēnjù", "berdasarkan"),
            MatchPairItem("u54_s5_p1_m10_2", "比如", "bǐrú", "contohnya"),
            MatchPairItem("u54_s5_p1_m10_3", "预报", "yùbào", "prakiraan"),
            MatchPairItem("u54_s5_p1_m10_4", "内容", "nèiróng", "isi konten")
        )
    )
)

val bab54Stage5Part2Exercises = listOf(
    Exercise(
        id = "u54_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遍",
        targetPinyin = "biàn",
        targetTranslation = "kali tuntas",
        correctAnswer = "kali tuntas",
        audioToSpeak = "遍",
        pictureOptions = listOf(
            PictureOption("u54_s5_p2_opt1_1", "kali tuntas", "", R.drawable.ic_edu_read_aloud, true),
            PictureOption("u54_s5_p2_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u54_s5_p2_opt1_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u54_s5_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u54_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Esai klasik ini sudah saya baca nyaring berulang sepuluh kali.",
        targetHanzi = "这篇 经典 散文 ， 我 认真 朗读 了 十遍 。",
        targetPinyin = "Zhèpiān jīngdiǎn sǎnwén , wǒ rènzhēn lǎngdú le shíbiàn .",
        wordChips = listOf("这篇:Zhèpiān", "经典:jīngdiǎn", "散文:sǎnwén", "，:,", "我:wǒ", "认真:rènzhēn", "朗读:lǎngdú", "了:le", "十遍:shíbiàn", "。:."),
        correctAnswer = "这篇,经典,散文,，,我,认真,朗读,了,十遍,。",
        audioToSpeak = "这篇思想深刻的经典散文名作，我反反复复认真朗读了不下十遍。"
    ),

    Exercise(
        id = "u54_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s5_p2_m3_1", "遍", "biàn", "kali (awal-akhir)"),
            MatchPairItem("u54_s5_p2_m3_2", "以上", "yǐshàng", "ke atas / lebih dari"),
            MatchPairItem("u54_s5_p2_m3_3", "成绩", "chéngjì", "nilai prestasi"),
            MatchPairItem("u54_s5_p2_m3_4", "朗读", "lǎngdú", "membaca nyaring")
        )
    ),

    Exercise(
        id = "u54_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kali (seluruh proses tuntas)",
        sentenceWithBlank = "遍 (________)",
        targetHanzi = "遍",
        targetPinyin = "biàn",
        correctAnswer = "bian",
        keyboardKeys = listOf("b", "i", "a", "n", "e", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "遍"
    ),

    Exercise(
        id = "u54_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siswa dengan nilai akhir sembilan puluh lima ke atas mendapat penghargaan.",
        targetHanzi = "成绩 在 九十五分 以上 的 学员 可 获得 嘉奖 。",
        targetPinyin = "Chéngjì zài jiǔshíwǔfēn yǐshàng de xuéyuán kě huòdé jiājiǎng .",
        wordChips = listOf("成绩:Chéngjì", "在:zài", "九十五分:jiǔshíwǔfēn", "以上:yǐshàng", "的:de", "学员:xuéyuán", "可:kě", "获得:huòdé", "嘉奖:jiājiǎng", "。:."),
        correctAnswer = "成绩,在,九十五分,以上,的,学员,可,获得,嘉奖,。",
        illustrationRes = 0,
        audioToSpeak = "凡是期末综合成绩在九十五分以上的优秀学员，均可获得荣誉嘉奖。"
    ),

    Exercise(
        id = "u54_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 电影 适合 八岁 以上 的 孩子 观看 。",
        targetPinyin = "Zhèbù diànyǐng shìhé bāsuì yǐshàng de háizi guānkàn .",
        targetTranslation = "Film ini sangat cocok ditonton anak usia delapan tahun ke atas.",
        correctAnswer = "Zhèbù diànyǐng shìhé bāsuì yǐshàng de háizi guānkàn .\n这部 电影 适合 八岁 以上 的 孩子 观看 。",
        options = listOf(
            "Zhèbù diànyǐng shìhé bāsuì yǐshàng de háizi guānkàn .\n这部 电影 适合 八岁 以上 的 孩子 观看 。",
            "Zhèběn xiǎoshuō jiǎngshù gǔdài sīchóu zhīlù de lìshǐ .\n这本 小说 讲述 古代 丝绸 之路 的 历史 。",
            "Nàzuò qiáoliáng liánjiē chéngshì dōngxī liǎngàn de jiāotōng .\n那座 桥梁 连接 城市 东西 两岸 的 交通 。"
        ),
        audioToSpeak = "这部电影适合八岁以上的孩子观看。"
    ),

    Exercise(
        id = "u54_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以上",
        targetPinyin = "yǐshàng",
        targetTranslation = "ke atas",
        correctAnswer = "ke atas",
        audioToSpeak = "以上",
        pictureOptions = listOf(
            PictureOption("u54_s5_p2_opt7_1", "ke atas", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u54_s5_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u54_s5_p2_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u54_s5_p2_opt7_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u54_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ke atas / lebih dari ambang",
        sentenceWithBlank = "以上 (________)",
        targetHanzi = "以上",
        targetPinyin = "yǐshàng",
        correctAnswer = "yishang",
        keyboardKeys = listOf("y", "i", "s", "h", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "以上"
    ),

    Exercise(
        id = "u54_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong jelaskan aturan penting ini sekali lagi kepada semua orang.",
        targetHanzi = "请 把 这条 重要 规定 再 讲 一遍 。",
        targetPinyin = "Qǐng bǎ zhètiáo zhòngyào guīdìng zài jiǎng yíbiàn .",
        wordChips = listOf("请:Qǐng", "把:bǎ", "这条:zhètiáo", "重要:zhòngyào", "规定:guīdìng", "再:zài", "讲:jiǎng", "一遍:yíbiàn", "。:."),
        correctAnswer = "请,把,这条,重要,规定,再,讲,一遍,。",
        audioToSpeak = "请把这条重要规定再讲一遍。"
    ),

    Exercise(
        id = "u54_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s5_p2_m10_1", "必须", "bìxū", "wajib mutlak"),
            MatchPairItem("u54_s5_p2_m10_2", "一定", "yídìng", "pasti tentu"),
            MatchPairItem("u54_s5_p2_m10_3", "遍", "biàn", "kali tuntas"),
            MatchPairItem("u54_s5_p2_m10_4", "以上", "yǐshàng", "ke atas")
        )
    )
)
