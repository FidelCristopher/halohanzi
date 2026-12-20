package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab97Stage3Part1Exercises = listOf(
    Exercise(
        id = "u97_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暖和",
        targetPinyin = "nuǎnhuo",
        targetTranslation = "hangat",
        correctAnswer = "hangat",
        audioToSpeak = "暖和",
        pictureOptions = listOf(
            PictureOption("u97_s3_p1_opt1_1", "hangat", "", R.drawable.art_sun_morning, true),
            PictureOption("u97_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u97_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u97_s3_p1_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u97_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Warga menyumbangkan mantel tebal agar anak-anak di pegunungan tetap hangat di musim dingin.",
        targetHanzi = "大家 捐赠 厚 棉衣 让 山区 孩子 冬天 更 暖和 。",
        targetPinyin = "Dàjiā juānzèng hòu miányī ràng shānqū háizi dōngtiān gèng nuǎnhuo .",
        wordChips = listOf("大家:Dàjiā", "捐赠:juānzèng", "厚:hòu", "棉衣:miányī", "让:ràng", "山区:shānqū", "孩子:háizi", "冬天:dōngtiān", "更:gèng", "暖和:nuǎnhuo", "。:."),
        correctAnswer = "大家,捐赠,厚,棉衣,让,山区,孩子,冬天,更,暖和,。",
        audioToSpeak = "大家捐赠厚棉衣让山区孩子冬天更暖和。"
    ),

    Exercise(
        id = "u97_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s3_p1_m3_1", "暖和", "nuǎnhuo", "hangat"),
            MatchPairItem("u97_s3_p1_m3_2", "平常", "píngcháng", "biasa / biasanya"),
            MatchPairItem("u97_s3_p1_m3_3", "捐赠", "juānzèng", "menyumbangkan"),
            MatchPairItem("u97_s3_p1_m3_4", "敬老院", "jìnglǎoyuàn", "panti jompo")
        )
    ),

    Exercise(
        id = "u97_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hangat",
        sentenceWithBlank = "暖和 (________)",
        targetHanzi = "暖和",
        targetPinyin = "nuǎnhuo",
        correctAnswer = "nuanhuo",
        keyboardKeys = listOf("n", "u", "a", "h", "o", "e", "i", "g", "b", "d", "s", "t"),
        audioToSpeak = "暖和"
    ),

    Exercise(
        id = "u97_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di hari biasa pun dia sering mengunjungi kakek nenek yang tinggal sendiri di lingkungan.",
        targetHanzi = "他 平常 也 经常 去 探望 社区 里 的 独居 老人 。",
        targetPinyin = "Tā píngcháng yě jīngcháng qù tànwàng shèqū lǐ de dújū lǎorén .",
        wordChips = listOf("他:Tā", "平常:píngcháng", "也:yě", "经常:jīngcháng", "去:qù", "探望:tànwàng", "社区:shèqū", "里:lǐ", "的:de", "独居:dújū", "老人:lǎorén", "。:."),
        correctAnswer = "他,平常,也,经常,去,探望,社区,里,的,独居,老人,。",
        illustrationRes = 0,
        audioToSpeak = "他平常也经常去探望社区里的独居老人。"
    ),

    Exercise(
        id = "u97_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 敬老院 的 房间 阳光 充足 ， 非常 暖和 舒适 。",
        targetPinyin = "Dōngtiān jìnglǎoyuàn de fángjiān yángguāng chōngzú , fēicháng nuǎnhuo shūshì .",
        targetTranslation = "Di musim dingin kamar panti jompo cukup sinar matahari sehingga sangat hangat dan nyaman.",
        correctAnswer = "Dōngtiān jìnglǎoyuàn de fángjiān yángguāng chōngzú , fēicháng nuǎnhuo shūshì .\n冬天 敬老院 的 房间 阳光 充足 ， 非常 暖和 舒适 。",
        options = listOf(
            "Dōngtiān jìnglǎoyuàn de fángjiān yángguāng chōngzú , fēicháng nuǎnhuo shūshì .\n冬天 敬老院 的 房间 阳光 充足 ， 非常 暖和 舒适 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "冬天敬老院的房间阳光充足，非常暖和舒适。"
    ),

    Exercise(
        id = "u97_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平常",
        targetPinyin = "píngcháng",
        targetTranslation = "biasa / biasanya",
        correctAnswer = "biasa / biasanya",
        audioToSpeak = "平常",
        pictureOptions = listOf(
            PictureOption("u97_s3_p1_opt7_1", "biasa / biasanya", "", R.drawable.art_cal_today, true),
            PictureOption("u97_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u97_s3_p1_opt7_3", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u97_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u97_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "biasa / biasanya",
        sentenceWithBlank = "平常 (________)",
        targetHanzi = "平常",
        targetPinyin = "píngcháng",
        correctAnswer = "pingchang",
        keyboardKeys = listOf("p", "i", "n", "g", "c", "h", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "平常"
    ),

    Exercise(
        id = "u97_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tindakan kecil sehari-hari yang penuh kepedulian dapat membangun masyarakat yang harmonis.",
        targetHanzi = "平常 生活 中 的 小 善举 能 汇聚 社会 正能量 。",
        targetPinyin = "Píngcháng shēnghuó zhōng de xiǎo shànjǔ néng huìjù shèhuì zhèngnéngliàng .",
        wordChips = listOf("平常:Píngcháng", "生活:shēnghuó", "中:zhōng", "的:de", "小:xiǎo", "善举:shànjǔ", "能:néng", "汇聚:huìjù", "社会:shèhuì", "正能量:zhèngnéngliàng", "。:."),
        correctAnswer = "平常,生活,中,的,小,善举,能,汇聚,社会,正能量,。",
        audioToSpeak = "平常生活中的小善举能汇聚社会正能量。"
    ),

    Exercise(
        id = "u97_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s3_p1_m10_1", "暖和", "nuǎnhuo", "terasa hangat"),
            MatchPairItem("u97_s3_p1_m10_2", "平常", "píngcháng", "hari biasa"),
            MatchPairItem("u97_s3_p1_m10_3", "探望", "tànwàng", "menjenguk"),
            MatchPairItem("u97_s3_p1_m10_4", "善举", "shànjǔ", "perbuatan baik")
        )
    )
)

val bab97Stage3Part2Exercises = listOf(
    Exercise(
        id = "u97_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "青年",
        targetPinyin = "qīngnián",
        targetTranslation = "pemuda / kaum muda",
        correctAnswer = "pemuda / kaum muda",
        audioToSpeak = "青年",
        pictureOptions = listOf(
            PictureOption("u97_s3_p2_opt1_1", "pemuda / kaum muda", "", R.drawable.art_person_murid, true),
            PictureOption("u97_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u97_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u97_s3_p2_opt1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u97_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para relawan pemuda aktif berpartisipasi dalam kegiatan bakti sosial dan donor darah.",
        targetHanzi = "青年 志愿者 积极 参与 社区 公益 献血 活动 。",
        targetPinyin = "Qīngnián zhìyuànzhě jījí cānyù shèqū gōngyì xiànxuè huódòng .",
        wordChips = listOf("青年:Qīngnián", "志愿者:zhìyuànzhě", "积极:jījí", "参与:cānyù", "社区:shèqū", "公益:gōngyì", "献血:xiànxuè", "活动:huódòng", "。:."),
        correctAnswer = "青年,志愿者,积极,参与,社区,公益,献血,活动,。",
        audioToSpeak = "青年志愿者积极参与社区公益献血活动。"
    ),

    Exercise(
        id = "u97_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s3_p2_m3_1", "青年", "qīngnián", "pemuda / kaum muda"),
            MatchPairItem("u97_s3_p2_m3_2", "人数", "rénshù", "jumlah orang"),
            MatchPairItem("u97_s3_p2_m3_3", "献血", "xiànxuè", "donor darah"),
            MatchPairItem("u97_s3_p2_m3_4", "参与", "cānyù", "berpartisipasi")
        )
    ),

    Exercise(
        id = "u97_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemuda / kaum muda",
        sentenceWithBlank = "青年 (________)",
        targetHanzi = "青年",
        targetPinyin = "qīngnián",
        correctAnswer = "qingnian",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "s"),
        audioToSpeak = "青年"
    ),

    Exercise(
        id = "u97_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tahun ini jumlah orang yang mendaftar kegiatan lari amal meningkat dua kali lipat.",
        targetHanzi = "今年 报名 参加 慈善 长跑 的 人数 翻了 一倍 。",
        targetPinyin = "Jīnnián bàomíng cānjiā císhàn chángpǎo de rénshù fānle yíbèi .",
        wordChips = listOf("今年:Jīnnián", "报名:bàomíng", "参加:cānjiā", "慈善:císhàn", "长跑:chángpǎo", "的:de", "人数:rénshù", "翻了:fānle", "一倍:yíbèi", "。:."),
        correctAnswer = "今年,报名,参加,慈善,长跑,的,人数,翻了,一倍,。",
        illustrationRes = 0,
        audioToSpeak = "今年报名参加慈善长跑的人数翻了一倍。"
    ),

    Exercise(
        id = "u97_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "当代 青年 勇于 承担 责任 ， 乐于 奉献 爱心 。",
        targetPinyin = "Dāngdài qīngnián yǒngyú chéngdān zérèn , lèyú fèngxiàn àixīn .",
        targetTranslation = "Pemuda masa kini berani memikul tanggung jawab dan senang berbagi kasih sayang.",
        correctAnswer = "Dāngdài qīngnián yǒngyú chéngdān zérèn , lèyú fèngxiàn àixīn .\n当代 青年 勇于 承担 责任 ， 乐于 奉献 爱心 。",
        options = listOf(
            "Dāngdài qīngnián yǒngyú chéngdān zérèn , lèyú fèngxiàn àixīn .\n当代 青年 勇于 承担 责任 ， 乐于 奉献 爱心 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "当代青年勇于承担责任，乐于奉献爱心。"
    ),

    Exercise(
        id = "u97_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人数",
        targetPinyin = "rénshù",
        targetTranslation = "jumlah orang",
        correctAnswer = "jumlah orang",
        audioToSpeak = "人数",
        pictureOptions = listOf(
            PictureOption("u97_s3_p2_opt7_1", "jumlah orang", "", R.drawable.art_edu_classroom, true),
            PictureOption("u97_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u97_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u97_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u97_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah orang",
        sentenceWithBlank = "人数 (________)",
        targetHanzi = "人数",
        targetPinyin = "rénshù",
        correctAnswer = "renshu",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "u", "a", "i", "o", "g", "b", "d"),
        audioToSpeak = "人数"
    ),

    Exercise(
        id = "u97_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jumlah peserta kelas kursus gratis di balai komunitas terus bertambah setiap bulan.",
        targetHanzi = "社区 免费 培训班 的 参与 人数 每月 都 在 增加 。",
        targetPinyin = "Shèqū miǎnfèi péixùnbān de cānyù rénshù měiyuè dōu zài zēngjiā .",
        wordChips = listOf("社区:Shèqū", "免费:miǎnfèi", "培训班:péixùnbān", "的:de", "参与:cānyù", "人数:rénshù", "每月:měiyuè", "都:dōu", "在:zài", "增加:zēngjiā", "。:."),
        correctAnswer = "社区,免费,培训班,的,参与,人数,每月,都,在,增加,。",
        audioToSpeak = "社区免费培训班的参与人数每月都在增加。"
    ),

    Exercise(
        id = "u97_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s3_p2_m10_1", "青年", "qīngnián", "generasi muda"),
            MatchPairItem("u97_s3_p2_m10_2", "人数", "rénshù", "total peserta"),
            MatchPairItem("u97_s3_p2_m10_3", "慈善", "císhàn", "amal / filantropi"),
            MatchPairItem("u97_s3_p2_m10_4", "奉献", "fèngxiàn", "berbakti / memberi")
        )
    )
)
