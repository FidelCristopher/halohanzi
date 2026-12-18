package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab87Stage2Part1Exercises = listOf(
    Exercise(
        id = "u87_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "队员",
        targetPinyin = "duìyuán",
        targetTranslation = "anggota tim",
        correctAnswer = "anggota tim",
        audioToSpeak = "队员",
        pictureOptions = listOf(
            PictureOption("u87_s2_p1_opt1_1", "anggota tim", "", R.drawable.art_sport_soccer, true),
            PictureOption("u87_s2_p1_opt1_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u87_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u87_s2_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u87_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para anggota tim saling mendukung sehingga kerja sama semakin kompak.",
        targetHanzi = "队员 们 互相 鼓励 ， 配合 得 越来越 默契 。",
        targetPinyin = "Duìyuán men hùxiāng gǔlì , pèihé de yuèláiyuè mòqì .",
        wordChips = listOf("队员:Duìyuán", "们:men", "互相:hùxiāng", "鼓励:gǔlì", "，:,", "配合:pèihé", "得:de", "越来越:yuèláiyuè", "默契:mòqì", "。:."),
        correctAnswer = "队员,们,互相,鼓励,，,配合,得,越来越,默契,。",
        audioToSpeak = "队员们互相鼓励，配合得越来越默契。"
    ),

    Exercise(
        id = "u87_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s2_p1_m3_1", "队员", "duìyuán", "anggota tim"),
            MatchPairItem("u87_s2_p1_m3_2", "汗", "hàn", "keringat"),
            MatchPairItem("u87_s2_p1_m3_3", "默契", "mòqì", "kompak / sehati"),
            MatchPairItem("u87_s2_p1_m3_4", "教练", "jiàoliàn", "pelatih")
        )
    ),

    Exercise(
        id = "u87_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anggota tim",
        sentenceWithBlank = "队员 (________)",
        targetHanzi = "队员",
        targetPinyin = "duìyuán",
        correctAnswer = "duiyuan",
        keyboardKeys = listOf("d", "u", "i", "y", "a", "n", "e", "o", "g", "b", "c", "h"),
        audioToSpeak = "队员"
    ),

    Exercise(
        id = "u87_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meski berkeringat deras di lapangan, semua tetap tersenyum bahagia.",
        targetHanzi = "虽然 满头 大 汗 ， 大家 依然 笑 得 很 开心 。",
        targetPinyin = "Suīrán mǎntóu dà hàn , dàjiā yīrán xiào de hěn kāixīn .",
        wordChips = listOf("虽然:Suīrán", "满头:mǎntóu", "大:dà", "汗:hàn", "，:,", "大家:dàjiā", "依然:yīrán", "笑:xiào", "得:de", "很:hěn", "开心:kāixīn", "。:."),
        correctAnswer = "虽然,满头,大,汗,，,大家,依然,笑,得,很,开心,。",
        illustrationRes = 0,
        audioToSpeak = "虽然满头大汗，大家依然笑得很开心。"
    ),

    Exercise(
        id = "u87_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每次 胜利 的 背后 都 离 不 开 队员 的 汗水 。",
        targetPinyin = "Měicì shènglì de bèihòu dōu lí bù kāi duìyuán de hànshuǐ .",
        targetTranslation = "Di balik setiap kemenangan tidak terlepas dari keringat para anggota tim.",
        correctAnswer = "Měicì shènglì de bèihòu dōu lí bù kāi duìyuán de hànshuǐ .\n每次 胜利 的 背后 都 离 不 开 队员 的 汗水 。",
        options = listOf(
            "Měicì shènglì de bèihòu dōu lí bù kāi duìyuán de hànshuǐ .\n每次 胜利 的 背后 都 离 不 开 队员 的 汗水 。",
            "Zhè jiā cāntīng de miàntiáo wèidao tèbié xiāngtián kěkǒu .\n这 家 餐厅 的 面条 味道 特别 香甜 可口 。",
            "Wǒ zài túshūguǎn jiè le sān běn lìshǐ gùshi shū .\n我 在 图书馆 借 了 三 本 历史 故事 书 。"
        ),
        audioToSpeak = "每次胜利的背后都离不开队员的汗水。"
    ),

    Exercise(
        id = "u87_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汗",
        targetPinyin = "hàn",
        targetTranslation = "keringat",
        correctAnswer = "keringat",
        audioToSpeak = "汗",
        pictureOptions = listOf(
            PictureOption("u87_s2_p1_opt7_1", "keringat", "", R.drawable.art_weather_hot, true),
            PictureOption("u87_s2_p1_opt7_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u87_s2_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u87_s2_p1_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u87_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keringat",
        sentenceWithBlank = "汗 (________)",
        targetHanzi = "汗",
        targetPinyin = "hàn",
        correctAnswer = "han",
        keyboardKeys = listOf("h", "a", "n", "e", "i", "o", "u", "g", "b", "c", "d", "k"),
        audioToSpeak = "汗"
    ),

    Exercise(
        id = "u87_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah berolahraga dan berkeringat, segera seka tubuh dan minum air.",
        targetHanzi = "运动 流 汗 后 ， 要 及时 擦干 并 补充 水分 。",
        targetPinyin = "Yùndòng liú hàn hòu , yào jíshí cāgān bìng bǔchōng shuǐfèn .",
        wordChips = listOf("运动:Yùndòng", "流:liú", "汗:hàn", "后:hòu", "，:,", "要:yào", "及时:jíshí", "擦干:cāgān", "并:bìng", "补充:bǔchōng", "水分:shuǐfèn", "。:."),
        correctAnswer = "运动,流,汗,后,，,要,及时,擦干,并,补充,水分,。",
        audioToSpeak = "运动流汗后，要及时擦干并补充水分。"
    ),

    Exercise(
        id = "u87_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s2_p1_m10_1", "队员", "duìyuán", "pemain tim"),
            MatchPairItem("u87_s2_p1_m10_2", "汗", "hàn", "peluh / keringat"),
            MatchPairItem("u87_s2_p1_m10_3", "胜利", "shènglì", "kemenangan"),
            MatchPairItem("u87_s2_p1_m10_4", "水分", "shuǐfèn", "cairan tubuh")
        )
    )
)

val bab87Stage2Part2Exercises = listOf(
    Exercise(
        id = "u87_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "活",
        targetPinyin = "huó",
        targetTranslation = "hidup / lincah",
        correctAnswer = "hidup / lincah",
        audioToSpeak = "活",
        pictureOptions = listOf(
            PictureOption("u87_s2_p2_opt1_1", "hidup / lincah", "", R.drawable.art_med_healthy, true),
            PictureOption("u87_s2_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u87_s2_p2_opt1_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u87_s2_p2_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u87_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan berolahraga teratur, tubuh menjadi lebih sehat dan penuh semangat hidup.",
        targetHanzi = "通过 锻炼 身体 ， 我们 活 得 更加 健康 快乐 。",
        targetPinyin = "Tōngguò duànliàn shēntǐ , wǒmen huó de gèngjiā jiànkāng kuàilè .",
        wordChips = listOf("通过:Tōngguò", "锻炼:duànliàn", "身体:shēntǐ", "，:,", "我们:wǒmen", "活:huó", "得:de", "更加:gèngjiā", "健康:jiànkāng", "快乐:kuàilè", "。:."),
        correctAnswer = "通过,锻炼,身体,，,我们,活,得,更加,健康,快乐,。",
        audioToSpeak = "通过锻炼身体，我们活得更加健康快乐。"
    ),

    Exercise(
        id = "u87_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s2_p2_m3_1", "活", "huó", "hidup / lincah"),
            MatchPairItem("u87_s2_p2_m3_2", "活动", "huódòng", "aktivitas / bergerak"),
            MatchPairItem("u87_s2_p2_m3_3", "活力", "huólì", "vitalitas / semangat"),
            MatchPairItem("u87_s2_p2_m3_4", "户外", "hùwài", "luar ruangan")
        )
    ),

    Exercise(
        id = "u87_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hidup / lincah",
        sentenceWithBlank = "活 (________)",
        targetHanzi = "活",
        targetPinyin = "huó",
        correctAnswer = "huo",
        keyboardKeys = listOf("h", "u", "o", "a", "e", "i", "n", "g", "b", "c", "d", "k"),
        audioToSpeak = "活"
    ),

    Exercise(
        id = "u87_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Duduk lama di kantor perlu berdiri menggerakkan bahu dan lengan.",
        targetHanzi = "坐 久 了 要 站 起来 活动 一下 筋骨 。",
        targetPinyin = "Zuò jiǔ le yào zhàn qǐlái huódòng yíxià jīngǔ .",
        wordChips = listOf("坐:Zuò", "久:jiǔ", "了:le", "要:yào", "站:zhàn", "起来:qǐlái", "活动:huódòng", "一下:yíxià", "筋骨:jīngǔ", "。:."),
        correctAnswer = "坐,久,了,要,站,起来,活动,一下,筋骨,。",
        illustrationRes = 0,
        audioToSpeak = "坐久了要站起来活动一下筋骨。"
    ),

    Exercise(
        id = "u87_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 每 周 都 组织 丰富 多彩 的 体育 活动 。",
        targetPinyin = "Xuéxiào měi zhōu dōu zǔzhī fēngfù duōcǎi de tǐyù huódòng .",
        targetTranslation = "Sekolah setiap minggu mengadakan berbagai kegiatan olahraga yang meriah.",
        correctAnswer = "Xuéxiào měi zhōu dōu zǔzhī fēngfù duōcǎi de tǐyù huódòng .\n学校 每 周 都 组织 丰富 多彩 的 体育 活动 。",
        options = listOf(
            "Xuéxiào měi zhōu dōu zǔzhī fēngfù duōcǎi de tǐyù huódòng .\n学校 每 周 都 组织 丰富 多彩 的 体育 活动 。",
            "Zhè běn xiǎoshuō de gùshi qíngjié fēicháng gǎnrén dòngtīng .\n这 本 小说 的 故事 情节 非常 感人 动听 。",
            "Míngtiān xiàwǔ wǒmen qù shāngchǎng mǎi xīn yīfu hé xiézi .\n明天 下午 我们 去 商场 买 新 衣服 和 鞋子 。"
        ),
        audioToSpeak = "学校每周都组织丰富多彩的体育活动。"
    ),

    Exercise(
        id = "u87_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "活动",
        targetPinyin = "huódòng",
        targetTranslation = "aktivitas olahraga",
        correctAnswer = "aktivitas olahraga",
        audioToSpeak = "活动",
        pictureOptions = listOf(
            PictureOption("u87_s2_p2_opt7_1", "aktivitas olahraga", "", R.drawable.art_sport_running, true),
            PictureOption("u87_s2_p2_opt7_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u87_s2_p2_opt7_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u87_s2_p2_opt7_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u87_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aktivitas / bergerak",
        sentenceWithBlank = "活动 (________)",
        targetHanzi = "活动",
        targetPinyin = "huódòng",
        correctAnswer = "huodong",
        keyboardKeys = listOf("h", "u", "o", "d", "n", "g", "a", "e", "i", "b", "c", "k"),
        audioToSpeak = "活动"
    ),

    Exercise(
        id = "u87_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan kami sering mengikuti kegiatan olahraga luar ruangan di taman.",
        targetHanzi = "周末 我们 常常 参加 公园 的 户外 健身 活动 。",
        targetPinyin = "Zhōumò wǒmen chángcháng cānjiā gōngyuán de hùwài jiànshēn huódòng .",
        wordChips = listOf("周末:Zhōumò", "我们:wǒmen", "常常:chángcháng", "参加:cānjiā", "公园:gōngyuán", "的:de", "户外:hùwài", "健身:jiànshēn", "活动:huódòng", "。:."),
        correctAnswer = "周末,我们,常常,参加,公园,的,户外,健身,活动,。",
        audioToSpeak = "周末我们常常参加公园的户外健身活动。"
    ),

    Exercise(
        id = "u87_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s2_p2_m10_1", "活", "huó", "hidup aktif"),
            MatchPairItem("u87_s2_p2_m10_2", "活动", "huódòng", "kegiatan / gerak"),
            MatchPairItem("u87_s2_p2_m10_3", "组织", "zǔzhī", "mengadakan"),
            MatchPairItem("u87_s2_p2_m10_4", "筋骨", "jīngǔ", "otot & tulang")
        )
    )
)
