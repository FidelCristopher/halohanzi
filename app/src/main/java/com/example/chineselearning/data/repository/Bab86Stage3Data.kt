package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab86Stage3Part1Exercises = listOf(
    Exercise(
        id = "u86_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内心",
        targetPinyin = "nèixīn",
        targetTranslation = "hati / batin",
        correctAnswer = "hati / batin",
        audioToSpeak = "内心",
        pictureOptions = listOf(
            PictureOption("u86_s3_p1_opt1_1", "hati / batin", "", R.drawable.art_rel_care, true),
            PictureOption("u86_s3_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u86_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u86_s3_p1_opt1_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u86_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjaga ketenangan batin juga sangat penting bagi kesehatan tubuh.",
        targetHanzi = "保持 内心 平静 对 身体 健康 很 重要 。",
        targetPinyin = "Bǎochí nèixīn píngjìng duì shēntǐ jiànkāng hěn zhòngyào .",
        wordChips = listOf("保持:Bǎochí", "内心:nèixīn", "平静:píngjìng", "对:duì", "身体:shēntǐ", "健康:jiànkāng", "很:hěn", "重要:zhòngyào", "。:."),
        correctAnswer = "保持,内心,平静,对,身体,健康,很,重要,。",
        audioToSpeak = "保持内心平静对身体健康很重要。"
    ),

    Exercise(
        id = "u86_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s3_p1_m3_1", "内心", "nèixīn", "hati / batin"),
            MatchPairItem("u86_s3_p1_m3_2", "皮肤", "pífū", "kulit"),
            MatchPairItem("u86_s3_p1_m3_3", "平静", "píngjìng", "tenang"),
            MatchPairItem("u86_s3_p1_m3_4", "过敏", "guòmǐn", "alergi")
        )
    ),

    Exercise(
        id = "u86_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hati / batin",
        sentenceWithBlank = "内心 (________)",
        targetHanzi = "内心",
        targetPinyin = "nèixīn",
        correctAnswer = "neixin",
        keyboardKeys = listOf("n", "e", "i", "x", "a", "o", "u", "g", "b", "c", "d", "h"),
        audioToSpeak = "内心"
    ),

    Exercise(
        id = "u86_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak minum air putih dan makan buah membuat kulit tetap sehat.",
        targetHanzi = "多 喝 水 和 吃 水果 能 让 皮肤 保持 健康 。",
        targetPinyin = "Duō hē shuǐ hé chī shuǐguǒ néng ràng pífū bǎochí jiànkāng .",
        wordChips = listOf("多:Duō", "喝:hē", "水:shuǐ", "和:hé", "吃:chī", "水果:shuǐguǒ", "能:néng", "让:ràng", "皮肤:pífū", "保持:bǎochí", "健康:jiànkāng", "。:."),
        correctAnswer = "多,喝,水,和,吃,水果,能,让,皮肤,保持,健康,。",
        illustrationRes = 0,
        audioToSpeak = "多喝水和吃水果能让皮肤保持健康。"
    ),

    Exercise(
        id = "u86_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 阳光 太 强烈 ， 出门 要 注意 保护 皮肤 。",
        targetPinyin = "Xiàtiān yángguāng tài qiángliè , chūmén yào zhùyì bǎohù pífū .",
        targetTranslation = "Sinar matahari musim panas terlalu terik, keluar rumah harus menjaga kulit.",
        correctAnswer = "Xiàtiān yángguāng tài qiángliè , chūmén yào zhùyì bǎohù pífū .\n夏天 阳光 太 强烈 ， 出门 要 注意 保护 皮肤 。",
        options = listOf(
            "Xiàtiān yángguāng tài qiángliè , chūmén yào zhùyì bǎohù pífū .\n夏天 阳光 太 强烈 ， 出门 要 注意 保护 皮肤 。",
            "Gēge měi gè xīngqītiān dōu qù yóuyǒngguǎn duànliàn shēntǐ .\n哥哥 每 个 星期天 都 去 游泳馆 锻炼 身体 。",
            "Zhè jiàn chènshān de miànliào fēicháng shūfu érqiě tòuqì .\n这 件 衬衫 的 面料 非常 舒服 而且 透气 。"
        ),
        audioToSpeak = "夏天阳光太强烈，出门要注意保护皮肤。"
    ),

    Exercise(
        id = "u86_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "皮肤",
        targetPinyin = "pífū",
        targetTranslation = "kulit",
        correctAnswer = "kulit",
        audioToSpeak = "皮肤",
        pictureOptions = listOf(
            PictureOption("u86_s3_p1_opt7_1", "kulit", "", R.drawable.art_body_face, true),
            PictureOption("u86_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u86_s3_p1_opt7_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u86_s3_p1_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u86_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kulit",
        sentenceWithBlank = "皮肤 (________)",
        targetHanzi = "皮肤",
        targetPinyin = "pífū",
        correctAnswer = "pifu",
        keyboardKeys = listOf("p", "i", "f", "u", "a", "e", "o", "n", "g", "b", "c", "h"),
        audioToSpeak = "皮肤"
    ),

    Exercise(
        id = "u86_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar hasil pemeriksaan normal, hati saya akhirnya merasa lega.",
        targetHanzi = "听到 检查 结果 正常 ， 我 内心 终于 放心 了 。",
        targetPinyin = "Tīngdào jiǎnchá jiéguǒ zhèngcháng , wǒ nèixīn zhōngyú fàngxīn le .",
        wordChips = listOf("听到:Tīngdào", "检查:jiǎnchá", "结果:jiéguǒ", "正常:zhèngcháng", "，:,", "我:wǒ", "内心:nèixīn", "终于:zhōngyú", "放心:fàngxīn", "了:le", "。:."),
        correctAnswer = "听到,检查,结果,正常,，,我,内心,终于,放心,了,。",
        audioToSpeak = "听到检查结果正常，我内心终于放心了。"
    ),

    Exercise(
        id = "u86_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s3_p1_m10_1", "内心", "nèixīn", "lubuk hati"),
            MatchPairItem("u86_s3_p1_m10_2", "皮肤", "pífū", "kulit tubuh"),
            MatchPairItem("u86_s3_p1_m10_3", "放心", "fàngxīn", "lega / tenang"),
            MatchPairItem("u86_s3_p1_m10_4", "正常", "zhèngcháng", "normal")
        )
    )
)

val bab86Stage3Part2Exercises = listOf(
    Exercise(
        id = "u86_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全身",
        targetPinyin = "quánshēn",
        targetTranslation = "seluruh tubuh",
        correctAnswer = "seluruh tubuh",
        audioToSpeak = "全身",
        pictureOptions = listOf(
            PictureOption("u86_s3_p2_opt1_1", "seluruh tubuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s3_p2_opt1_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u86_s3_p2_opt1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u86_s3_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u86_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat demam tinggi, seluruh tubuh terasa lemah dan tidak bertenaga.",
        targetHanzi = "发烧 时 感觉 全身 没有 力气 ， 很 想 休息 。",
        targetPinyin = "Fāshāo shí gǎnjué quánshēn méiyǒu lìqi , hěn xiǎng xiūxi .",
        wordChips = listOf("发烧:Fāshāo", "时:shí", "感觉:gǎnjué", "全身:quánshēn", "没有:méiyǒu", "力气:lìqi", "，:,", "很:hěn", "想:xiǎng", "休息:xiūxi", "。:."),
        correctAnswer = "发烧,时,感觉,全身,没有,力气,，,很,想,休息,。",
        audioToSpeak = "发烧时感觉全身没有力气，很想休息。"
    ),

    Exercise(
        id = "u86_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s3_p2_m3_1", "全身", "quánshēn", "seluruh tubuh"),
            MatchPairItem("u86_s3_p2_m3_2", "身", "shēn", "tubuh / setelan"),
            MatchPairItem("u86_s3_p2_m3_3", "发烧", "fāshāo", "demam"),
            MatchPairItem("u86_s3_p2_m3_4", "力气", "lìqi", "tenaga")
        )
    ),

    Exercise(
        id = "u86_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seluruh tubuh",
        sentenceWithBlank = "全身 (________)",
        targetHanzi = "全身",
        targetPinyin = "quánshēn",
        correctAnswer = "quanshen",
        keyboardKeys = listOf("q", "u", "a", "n", "s", "h", "e", "i", "o", "g", "b", "d"),
        audioToSpeak = "全身"
    ),

    Exercise(
        id = "u86_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah berlari pagi setengah jam, seluruh tubuh berkeringat dan terasa bugar.",
        targetHanzi = "晨跑 半 小时 后 ， 我 出了 一 身 汗 。",
        targetPinyin = "Chénpǎo bàn xiǎoshí hòu , wǒ chūle yì shēn hàn .",
        wordChips = listOf("晨跑:Chénpǎo", "半:bàn", "小时:xiǎoshí", "后:hòu", "，:,", "我:wǒ", "出了:chūle", "一:yì", "身:shēn", "汗:hàn", "。:."),
        correctAnswer = "晨跑,半,小时,后,，,我,出了,一,身,汗,。",
        illustrationRes = 0,
        audioToSpeak = "晨跑半小时后，我出了一身汗。"
    ),

    Exercise(
        id = "u86_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 坚持 游泳 可以 锻炼 到 全身 的 肌肉 。",
        targetPinyin = "Měitiān jiānchí yóuyǒng kěyǐ duànliàn dào quánshēn de jīròu .",
        targetTranslation = "Rutin berenang setiap hari dapat melatih otot seluruh tubuh.",
        correctAnswer = "Měitiān jiānchí yóuyǒng kěyǐ duànliàn dào quánshēn de jīròu .\n每天 坚持 游泳 可以 锻炼 到 全身 的 肌肉 。",
        options = listOf(
            "Měitiān jiānchí yóuyǒng kěyǐ duànliàn dào quánshēn de jīròu .\n每天 坚持 游泳 可以 锻炼 到 全身 的 肌肉 。",
            "Māma zài chúfáng lǐ zuò le yì guō rèhūhū de niúròutāng .\n妈妈 在 厨房 里 做 了 一 锅 热乎乎 的 牛肉汤 。",
            "Zuótiān xiàwǔ wǒ hé péngyou qù shūdiàn mǎi le xīn cídiǎn .\n昨天 下午 我 和 朋友 去 书店 买 了 新 词典 。"
        ),
        audioToSpeak = "每天坚持游泳可以锻炼到全身的肌肉。"
    ),

    Exercise(
        id = "u86_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身",
        targetPinyin = "shēn",
        targetTranslation = "tubuh / pakaian",
        correctAnswer = "tubuh / pakaian",
        audioToSpeak = "身",
        pictureOptions = listOf(
            PictureOption("u86_s3_p2_opt7_1", "tubuh / pakaian", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u86_s3_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u86_s3_p2_opt7_3", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u86_s3_p2_opt7_4", "bibi", "", R.drawable.art_rel_aunt, false)
        )
    ),

    Exercise(
        id = "u86_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tubuh / setelan",
        sentenceWithBlank = "身 (________)",
        targetHanzi = "身",
        targetPinyin = "shēn",
        correctAnswer = "shen",
        keyboardKeys = listOf("s", "h", "e", "n", "a", "i", "o", "u", "g", "b", "c", "d"),
        audioToSpeak = "身"
    ),

    Exercise(
        id = "u86_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia mengenakan satu setelan baju olahraga yang rapi untuk lari pagi.",
        targetHanzi = "他 穿 着 一 身 整齐 的 运动服 去 跑步 。",
        targetPinyin = "Tā chuān zhe yì shēn zhěngqí de yùndòngfú qù pǎobù .",
        wordChips = listOf("他:Tā", "穿:chuān", "着:zhe", "一:yì", "身:shēn", "整齐:zhěngqí", "的:de", "运动服:yùndòngfú", "去:qù", "跑步:pǎobù", "。:."),
        correctAnswer = "他,穿,着,一,身,整齐,的,运动服,去,跑步,。",
        audioToSpeak = "他穿着一身整齐的运动服去跑步。"
    ),

    Exercise(
        id = "u86_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s3_p2_m10_1", "全身", "quánshēn", "sekujur tubuh"),
            MatchPairItem("u86_s3_p2_m10_2", "身", "shēn", "badan / setelan"),
            MatchPairItem("u86_s3_p2_m10_3", "肌肉", "jīròu", "otot"),
            MatchPairItem("u86_s3_p2_m10_4", "汗", "hàn", "keringat")
        )
    )
)
