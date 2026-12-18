package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab39Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (假期 -> masa liburan)
    Exercise(
        id = "u39_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假期",
        targetPinyin = "jiàqī",
        targetTranslation = "masa liburan",
        correctAnswer = "masa liburan",
        audioToSpeak = "假期",
        pictureOptions = listOf(
            PictureOption("u39_s5_p1_opt1", "masa liburan", "", R.drawable.art_tour_travel, true),
            PictureOption("u39_s5_p1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u39_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u39_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Memanfaatkan liburan sekeluarga berwisata.)
    Exercise(
        id = "u39_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memanfaatkan masa liburan yang berharga, sekeluarga pergi wisata.",
        targetHanzi = "趁 着 难得 假期 ， 全家 去 旅游 。",
        targetPinyin = "Chèn zhe nándé jiàqī , quánjiā qù lǚyóu .",
        wordChips = listOf("趁:chèn", "着:zhe", "难得:nándé", "假期:jiàqī", "，:,", "全家:quánjiā", "去:qù", "旅游:lǚyóu", "。:."),
        correctAnswer = "趁,着,难得,假期,，,全家,去,旅游,。",
        audioToSpeak = "趁着难得的国庆节长假期，我们全家决定去自驾游。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Masa Libur & Mulai Libur)
    Exercise(
        id = "u39_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s5_p1_m1", "假期", "jiàqī", "masa liburan"),
            MatchPairItem("u39_s5_p1_m2", "放假", "fàngjià", "mulai libur"),
            MatchPairItem("u39_s5_p1_m3", "寒假", "hánjià", "libur musim dingin"),
            MatchPairItem("u39_s5_p1_m4", "学校", "xuéxiào", "sekolah")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (liburan -> jiàqī)
    Exercise(
        id = "u39_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa liburan",
        sentenceWithBlank = "假期 (________)",
        targetHanzi = "假期",
        targetPinyin = "jiàqī",
        correctAnswer = "jiaqi",
        keyboardKeys = listOf("j", "i", "a", "q", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "假期"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jumat depan sekolah secara resmi mulai libur.",
        targetHanzi = "下 个 星期五 学校 开始 正式 放假 。",
        targetPinyin = "Xià gè xīngqīwǔ xuéxiào kāishǐ zhèngshì fàngjià .",
        wordChips = listOf("下:xià", "个:gè", "星期五:xīngqīwǔ", "学校:xuéxiào", "开始:kāishǐ", "正式:zhèngshì", "放假:fàngjià", "。:."),
        correctAnswer = "下,个,星期五,学校,开始,正式,放假,。",
        illustrationRes = 0,
        audioToSpeak = "下个星期五学校开始正式放寒假。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 暑假 假期 我 打算 去 公司 实习 。",
        targetPinyin = "Zhège shǔjià jiàqī wǒ dǎsuàn qù gōngsī shíxí .",
        targetTranslation = "Liburan musim panas ini saya berencana magang di kantor.",
        correctAnswer = "Zhège shǔjià jiàqī wǒ dǎsuàn qù gōngsī shíxí .\n这个 暑假 假期 我 打算 去 公司 实习 。",
        options = listOf(
            "Zhège shǔjià jiàqī wǒ dǎsuàn qù gōngsī shíxí .\n这个 暑假 假期 我 打算 去 公司 实习 。",
            "Zhège hánjià jiàqī tā dǎsuàn qù nóngcūn tànqīn .\n这个 寒假 假期 他 打算 去 农村 探亲 。",
            "Zhège guóqìng jiàqī wǒmen dǎsuàn qù sēnlín lùyíng .\n这个 国庆 假期 我们 打算 去 森林 露营 。"
        ),
        audioToSpeak = "这个暑假假期我打算去公司实习。"
    ),

    // 7. Soal 7: Pilihan Gambar (放假 -> libur / cuti)
    Exercise(
        id = "u39_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放假",
        targetPinyin = "fàngjià",
        targetTranslation = "libur / cuti",
        correctAnswer = "libur / cuti",
        audioToSpeak = "放假",
        pictureOptions = listOf(
            PictureOption("u39_s5_p1_opt7_1", "libur / cuti", "", R.drawable.art_tour_travel, true),
            PictureOption("u39_s5_p1_opt7_2", "stasiun", "", R.drawable.art_trans_train_station, false),
            PictureOption("u39_s5_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u39_s5_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (libur -> fàngjià)
    Exercise(
        id = "u39_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "libur / cuti",
        sentenceWithBlank = "放假 (________)",
        targetHanzi = "放假",
        targetPinyin = "fàngjià",
        correctAnswer = "fangjia",
        keyboardKeys = listOf("f", "a", "n", "g", "j", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "放假"
    ),

    // 9. Soal 9: Susun Kalimat (Setelah libur, kita bersama pergi ke pantai.)
    Exercise(
        id = "u39_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah libur, kita bersama pergi main ke pantai.",
        targetHanzi = "放假 之后 ， 咱们 一起 去 海边 玩 。",
        targetPinyin = "Fàngjià zhīhòu , zánmen yìqǐ qù hǎibiān wán .",
        wordChips = listOf("放假:fàngjià", "之后:zhīhòu", "，:,", "咱们:zánmen", "一起:yìqǐ", "去:qù", "海边:hǎibiān", "玩:wán", "。:."),
        correctAnswer = "放假,之后,，,咱们,一起,去,海边,玩,。",
        audioToSpeak = "放假之后，咱们一起去海边玩。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Liburan & Mulai Libur)
    Exercise(
        id = "u39_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s5_p1_m10_1", "假期", "jiàqī", "masa liburan"),
            MatchPairItem("u39_s5_p1_m10_2", "放假", "fàngjià", "libur"),
            MatchPairItem("u39_s5_p1_m3", "正式", "zhèngshì", "resmi"),
            MatchPairItem("u39_s5_p1_m4", "海边", "hǎibiān", "tepi laut")
        )
    )
)

val bab39Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (节日 -> hari raya / festival)
    Exercise(
        id = "u39_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节日",
        targetPinyin = "jiérì",
        targetTranslation = "hari raya",
        correctAnswer = "hari raya",
        audioToSpeak = "节日",
        pictureOptions = listOf(
            PictureOption("u39_s5_p2_opt1", "hari raya", "", R.drawable.ic_etq_gift_giving, true),
            PictureOption("u39_s5_p2_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u39_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u39_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Saat perayaan keluarga kumpul paling bahagia.)
    Exercise(
        id = "u39_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat hari raya sekeluarga berkumpul paling bahagia.",
        targetHanzi = "过节 时 一家 人 团聚 最 幸福 。",
        targetPinyin = "Guòjié shí yìjiā rén tuánjù zuì xìngfú .",
        wordChips = listOf("过节:guòjié", "时:shí", "一家:yìjiā", "人:rén", "团聚:tuánjù", "最:zuì", "幸福:xìngfú", "。:."),
        correctAnswer = "过节,时,一家,人,团聚,最,幸福,。",
        audioToSpeak = "过节的时候一家人围坐在一起吃团圆饭是最幸福的。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Merayakan & Hari Raya)
    Exercise(
        id = "u39_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s5_p2_m1", "过节", "guòjié", "merayakan festival"),
            MatchPairItem("u39_s5_p2_m2", "节日", "jiérì", "hari raya / festival"),
            MatchPairItem("u39_s5_p2_m3", "中秋节", "Zhōngqiūjié", "Festival Kue Bulan"),
            MatchPairItem("u39_s5_p2_m4", "传统", "chuántǒng", "tradisional")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (merayakan hari raya -> guòjié)
    Exercise(
        id = "u39_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merayakan hari raya",
        sentenceWithBlank = "过节 (________)",
        targetHanzi = "过节",
        targetPinyin = "guòjié",
        correctAnswer = "guojie",
        keyboardKeys = listOf("g", "u", "o", "j", "i", "e", "a", "b", "d", "h", "l", "m"),
        audioToSpeak = "过节"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Festival Musim Gugur adalah festival tradisional yang sangat penting.",
        targetHanzi = "中秋节 是 中国 非常 重要 的 传统 节日 。",
        targetPinyin = "Zhōngqiūjié shì Zhōngguó fēicháng zhòngyào de chuántǒng jiérì .",
        wordChips = listOf("中秋节:Zhōngqiūjié", "是:shì", "中国:Zhōngguó", "非常:fēicháng", "重要:zhòngyào", "的:de", "传统:chuántǒng", "节日:jiérì", "。:."),
        correctAnswer = "中秋节,是,中国,非常,重要,的,传统,节日,。",
        illustrationRes = 0,
        audioToSpeak = "中秋节是中国一个非常重要而温馨的传统节日。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每 逢 过节 家里 到处 充满 欢笑 。",
        targetPinyin = "Měi féng guòjié jiālǐ dàochù chōngmǎn huānxiào .",
        targetTranslation = "Setiap hari raya di rumah selalu penuh tawa.",
        correctAnswer = "Měi féng guòjié jiālǐ dàochù chōngmǎn huānxiào .\n每 逢 过节 家里 到处 充满 欢笑 。",
        options = listOf(
            "Měi féng guòjié jiālǐ dàochù chōngmǎn huānxiào .\n每 逢 过节 家里 到处 充满 欢笑 。",
            "Měi féng jiājié jiēshang dàochù guàmǎn cǎidēng .\n每 逢 佳节 街上 到处 挂满 彩灯 。",
            "Měi féng xīnnián yuànlǐ dàochù tiēmǎn chūnlián .\n每 逢 新年 院里 到处 贴满 春联 。"
        ),
        audioToSpeak = "每逢过节家里到处充满欢笑。"
    ),

    // 7. Soal 7: Pilihan Gambar (过节 -> merayakan festival)
    Exercise(
        id = "u39_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过节",
        targetPinyin = "guòjié",
        targetTranslation = "merayakan hari raya",
        correctAnswer = "merayakan hari raya",
        audioToSpeak = "过节",
        pictureOptions = listOf(
            PictureOption("u39_s5_p2_opt7_1", "merayakan hari raya", "", R.drawable.ic_etq_welcome_door, true),
            PictureOption("u39_s5_p2_opt7_2", "kado", "", R.drawable.ic_etq_gift_giving, false),
            PictureOption("u39_s5_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u39_s5_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (festival -> jiérì)
    Exercise(
        id = "u39_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "festival / hari raya",
        sentenceWithBlank = "节日 (________)",
        targetHanzi = "节日",
        targetPinyin = "jiérì",
        correctAnswer = "jieri",
        keyboardKeys = listOf("j", "i", "e", "r", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "节日"
    ),

    // 9. Soal 9: Susun Kalimat (Tahun Baru Imlek adalah festival meriah.)
    Exercise(
        id = "u39_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun Baru Imlek adalah festival perayaan paling meriah di Tiongkok.",
        targetHanzi = "春节 是 中国 最 热闹 的 盛大 节日 。",
        targetPinyin = "Chūnjié shì Zhōngguó zuì rènao de shèngdà jiérì .",
        wordChips = listOf("春节:Chūnjié", "是:shì", "中国:Zhōngguó", "最:zuì", "热闹:rènao", "的:de", "盛大:shèngdà", "节日:jiérì", "。:."),
        correctAnswer = "春节,是,中国,最,热闹,的,盛大,节日,。",
        audioToSpeak = "春节是中国最热闹的盛大节日。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pariwisata Bab 39)
    Exercise(
        id = "u39_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s5_p2_m10_1", "宾馆", "bīnguǎn", "hotel"),
            MatchPairItem("u39_s5_p2_m10_2", "护照", "hùzhào", "paspor"),
            MatchPairItem("u39_s5_p2_m3", "照相", "zhàoxiàng", "berfoto"),
            MatchPairItem("u39_s5_p2_m4", "节日", "jiérì", "hari raya")
        )
    )
)
