package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab91Stage3Part1Exercises = listOf(
    Exercise(
        id = "u91_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剧院",
        targetPinyin = "jùyuàn",
        targetTranslation = "gedung teater",
        correctAnswer = "gedung teater",
        audioToSpeak = "剧院",
        pictureOptions = listOf(
            PictureOption("u91_s3_p1_opt1_1", "gedung teater", "", R.drawable.art_shop_mall, true),
            PictureOption("u91_s3_p1_opt1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u91_s3_p1_opt1_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u91_s3_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u91_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gedung teater agung ini dapat menampung ribuan penonton sekaligus.",
        targetHanzi = "这座 大 剧院 可以 容纳 数千 名 观众 。",
        targetPinyin = "Zhèzuò dà jùyuàn kěyǐ róngnà shùqiān míng guānzhòng .",
        wordChips = listOf("这座:Zhèzuò", "大:dà", "剧院:jùyuàn", "可以:kěyǐ", "容纳:róngnà", "数千:shùqiān", "名:míng", "观众:guānzhòng", "。:."),
        correctAnswer = "这座,大,剧院,可以,容纳,数千,名,观众,。",
        audioToSpeak = "这座大剧院可以容纳数千名观众。"
    ),

    Exercise(
        id = "u91_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s3_p1_m3_1", "剧院", "jùyuàn", "gedung teater"),
            MatchPairItem("u91_s3_p1_m3_2", "起到", "qǐdào", "memainkan peran"),
            MatchPairItem("u91_s3_p1_m3_3", "作用", "zuòyòng", "peran / fungsi"),
            MatchPairItem("u91_s3_p1_m3_4", "配乐", "pèiyuè", "musik latar")
        )
    ),

    Exercise(
        id = "u91_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gedung teater",
        sentenceWithBlank = "剧院 (________)",
        targetHanzi = "剧院",
        targetPinyin = "jùyuàn",
        correctAnswer = "juyuan",
        keyboardKeys = listOf("j", "u", "y", "a", "n", "e", "i", "o", "g", "b", "c", "h"),
        audioToSpeak = "剧院"
    ),

    Exercise(
        id = "u91_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musik latar memainkan peran yang sangat penting dalam meningkatkan suasana film.",
        targetHanzi = "配乐 在 电影 中 起到 了 非常 重要 的 作用 。",
        targetPinyin = "Pèiyuè zài diànyǐng zhōng qǐdào le fēicháng zhòngyào de zuòyòng .",
        wordChips = listOf("配乐:Pèiyuè", "在:zài", "电影:diànyǐng", "中:zhōng", "起到:qǐdào", "了:le", "非常:fēicháng", "重要:zhòngyào", "的:de", "作用:zuòyòng", "。:."),
        correctAnswer = "配乐,在,电影,中,起到,了,非常,重要,的,作用,。",
        illustrationRes = 0,
        audioToSpeak = "配乐在电影中起到了非常重要的作用。"
    ),

    Exercise(
        id = "u91_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "艺术 教育 对 培养 审美 起到 积极 的 推动 作用 。",
        targetPinyin = "Yìshù jiàoyù duì péiyǎng shěnměi qǐdào jījí de tuīdòng zuòyòng .",
        targetTranslation = "Pendidikan seni memainkan peran pendorong yang positif dalam menumbuhkan estetika.",
        correctAnswer = "Yìshù jiàoyù duì péiyǎng shěnměi qǐdào jījí de tuīdòng zuòyòng .\n艺术 教育 对 培养 审美 起到 积极 的 推动 作用 。",
        options = listOf(
            "Yìshù jiàoyù duì péiyǎng shěnměi qǐdào jījí de tuīdòng zuòyòng .\n艺术 教育 对 培养 审美 起到 积极 的 推动 作用 。",
            "Gēge měi gè xīngqītiān dōu qù túshūguǎn kàn shū .\n哥哥 每 个 星期天 都 去 图书馆 看 书 。",
            "Zhè jiàn chènshān de miànliào fēicháng shūfu tòuqì .\n这 件 衬衫 的 面料 非常 舒服 透气 。"
        ),
        audioToSpeak = "艺术教育对培养审美起到积极的推动作用。"
    ),

    Exercise(
        id = "u91_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起到",
        targetPinyin = "qǐdào",
        targetTranslation = "berperan sebagai",
        correctAnswer = "berperan sebagai",
        audioToSpeak = "起到",
        pictureOptions = listOf(
            PictureOption("u91_s3_p1_opt7_1", "berperan sebagai", "", R.drawable.art_eval_trophy, true),
            PictureOption("u91_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u91_s3_p1_opt7_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u91_s3_p1_opt7_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u91_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memainkan peran",
        sentenceWithBlank = "起到 (________)",
        targetHanzi = "起到",
        targetPinyin = "qǐdào",
        correctAnswer = "qidao",
        keyboardKeys = listOf("q", "i", "d", "a", "o", "e", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "起到"
    ),

    Exercise(
        id = "u91_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini di gedung teater nasional ada konser musik simfoni.",
        targetHanzi = "今晚 国家 大 剧院 有 一 场 交响乐 音乐会 。",
        targetPinyin = "Jīnwǎn guójiā dà jùyuàn yǒu yì chǎng jiāoxiǎngyuè yīnyuèhuì .",
        wordChips = listOf("今晚:Jīnwǎn", "国家:guójiā", "大:dà", "剧院:jùyuàn", "有:yǒu", "一:yì", "场:chǎng", "交响乐:jiāoxiǎngyuè", "音乐会:yīnyuèhuì", "。:."),
        correctAnswer = "今晚,国家,大,剧院,有,一,场,交响乐,音乐会,。",
        audioToSpeak = "今晚国家大剧院有一场交响乐音乐会。"
    ),

    Exercise(
        id = "u91_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s3_p1_m10_1", "剧院", "jùyuàn", "teater opera"),
            MatchPairItem("u91_s3_p1_m10_2", "起到", "qǐdào", "memberi dampak"),
            MatchPairItem("u91_s3_p1_m10_3", "容纳", "róngnà", "menampung"),
            MatchPairItem("u91_s3_p1_m10_4", "交响乐", "jiāoxiǎngyuè", "musik simfoni")
        )
    )
)

val bab91Stage3Part2Exercises = listOf(
    Exercise(
        id = "u91_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "琴",
        targetPinyin = "qín",
        targetTranslation = "alat musik petik/piano",
        correctAnswer = "alat musik petik/piano",
        audioToSpeak = "琴",
        pictureOptions = listOf(
            PictureOption("u91_s3_p2_opt1_1", "alat musik petik/piano", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u91_s3_p2_opt1_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u91_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u91_s3_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u91_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suara petikan alat musik tradisional yang dimainkannya sungguh lembut dan merdu.",
        targetHanzi = "她 弹奏 的 琴 声 清脆 悦耳 ， 令人 陶醉 。",
        targetPinyin = "Tā tánzòu de qín shēng qīngcuì yuè’ěr , lìngrén táozuì .",
        wordChips = listOf("她:Tā", "弹奏:tánzòu", "的:de", "琴:qín", "声:shēng", "清脆:qīngcuì", "悦耳:yuè’ěr", "，:,", "令人:lìngrén", "陶醉:táozuì", "。:."),
        correctAnswer = "她,弹奏,的,琴,声,清脆,悦耳,，,令人,陶醉,。",
        audioToSpeak = "她弹奏的琴声清脆悦耳，令人陶醉。"
    ),

    Exercise(
        id = "u91_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s3_p2_m3_1", "琴", "qín", "alat musik / piano"),
            MatchPairItem("u91_s3_p2_m3_2", "售票员", "shòupiàoyuán", "penjual tiket"),
            MatchPairItem("u91_s3_p2_m3_3", "小提琴", "xiǎotíqín", "biola"),
            MatchPairItem("u91_s3_p2_m3_4", "入场券", "rùchǎngquàn", "tiket masuk")
        )
    ),

    Exercise(
        id = "u91_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alat musik / piano",
        sentenceWithBlank = "琴 (________)",
        targetHanzi = "琴",
        targetPinyin = "qín",
        correctAnswer = "qin",
        keyboardKeys = listOf("q", "i", "n", "a", "e", "o", "u", "g", "b", "c", "d", "h"),
        audioToSpeak = "琴"
    ),

    Exercise(
        id = "u91_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penjual tiket di loket teater membantu kami memilih dua kursi yang bagus.",
        targetHanzi = "剧院 窗口 的 售票员 帮 我们 选 了 好 座位 。",
        targetPinyin = "Jùyuàn chuāngkǒu de shòupiàoyuán bāng wǒmen xuǎn le hǎo zuòwèi .",
        wordChips = listOf("剧院:Jùyuàn", "窗口:chuāngkǒu", "的:de", "售票员:shòupiàoyuán", "帮:bāng", "我们:wǒmen", "选:xuǎn", "了:le", "好:hǎo", "座位:zuòwèi", "。:."),
        correctAnswer = "剧院,窗口,的,售票员,帮,我们,选,了,好,座位,。",
        illustrationRes = 0,
        audioToSpeak = "剧院窗口的售票员帮我们选了好座位。"
    ),

    Exercise(
        id = "u91_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "售票员 告诉 我们 今晚 的 话剧 票 已经 卖完 了 。",
        targetPinyin = "Shòupiàoyuán gàosu wǒmen jīnwǎn de huàjù piào yǐjīng màiwán le .",
        targetTranslation = "Penjual tiket memberi tahu kami bahwa tiket drama malam ini sudah habis terjual.",
        correctAnswer = "Shòupiàoyuán gàosu wǒmen jīnwǎn de huàjù piào yǐjīng màiwán le .\n售票员 告诉 我们 今晚 的 话剧 票 已经 卖完 了 。",
        options = listOf(
            "Shòupiàoyuán gàosu wǒmen jīnwǎn de huàjù piào yǐjīng màiwán le .\n售票员 告诉 我们 今晚 的 话剧 票 已经 卖完 了 。",
            "Māma zài yángtái shàng zhòng le hěnduō piàoliang huā .\n妈妈 在 阳台 上 种 了 很多 漂亮 花 。",
            "Zuótiān xiàwǔ wǒ hé péngyou qù shūdiàn mǎi xīn cídiǎn .\n昨天 下午 我 和 朋友 去 书店 买 新 词典 。"
        ),
        audioToSpeak = "售票员告诉我们今晚的话剧票已经卖完了。"
    ),

    Exercise(
        id = "u91_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "售票员",
        targetPinyin = "shòupiàoyuán",
        targetTranslation = "penjual tiket",
        correctAnswer = "penjual tiket",
        audioToSpeak = "售票员",
        pictureOptions = listOf(
            PictureOption("u91_s3_p2_opt7_1", "penjual tiket", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u91_s3_p2_opt7_2", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u91_s3_p2_opt7_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u91_s3_p2_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u91_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penjual tiket",
        sentenceWithBlank = "售票员 (________)",
        targetHanzi = "售票员",
        targetPinyin = "shòupiàoyuán",
        correctAnswer = "shoupiaoyuan",
        keyboardKeys = listOf("s", "h", "o", "u", "p", "i", "a", "y", "n", "e", "g", "d"),
        audioToSpeak = "售票员"
    ),

    Exercise(
        id = "u91_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sudah belajar memainkan alat musik sejak kecil selama sepuluh tahun.",
        targetHanzi = "他 从小 学 琴 ， 至今 已经 坚持 十 年 了 。",
        targetPinyin = "Tā cóngxiǎo xué qín , zhìjīn yǐjīng jiānchí shí nián le .",
        wordChips = listOf("他:Tā", "从小:cóngxiǎo", "学:xué", "琴:qín", "，:,", "至今:zhìjīn", "已经:yǐjīng", "坚持:jiānchí", "十:shí", "年:nián", "了:le", "。:."),
        correctAnswer = "他,从小,学,琴,，,至今,已经,坚持,十,年,了,。",
        audioToSpeak = "他从小学琴，至今已经坚持十年了。"
    ),

    Exercise(
        id = "u91_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s3_p2_m10_1", "琴", "qín", "instrumen musik"),
            MatchPairItem("u91_s3_p2_m10_2", "售票员", "shòupiàoyuán", "petugas loket"),
            MatchPairItem("u91_s3_p2_m10_3", "悦耳", "yuè’ěr", "merdu di telinga"),
            MatchPairItem("u91_s3_p2_m10_4", "窗口", "chuāngkǒu", "loket pelayanan")
        )
    )
)
