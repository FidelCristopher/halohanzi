package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab92Stage4Part1Exercises = listOf(
    Exercise(
        id = "u92_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小说",
        targetPinyin = "xiǎoshuō",
        targetTranslation = "novel / fiksi",
        correctAnswer = "novel / fiksi",
        audioToSpeak = "小说",
        pictureOptions = listOf(
            PictureOption("u92_s4_p1_opt1_1", "novel / fiksi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u92_s4_p1_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u92_s4_p1_opt1_3", "lari", "", R.drawable.art_sport_running, false),
            PictureOption("u92_s4_p1_opt1_4", "panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u92_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Novel klasik ini penggambarannya sangat hidup dan karakter tokohnya kuat.",
        targetHanzi = "这 部 经典 小说 描写 生动 ， 人物 鲜明 。",
        targetPinyin = "Zhè bù jīngdiǎn xiǎoshuō miáoxiě shēngdòng , rénwù xiānmíng .",
        wordChips = listOf("这:Zhè", "部:bù", "经典:jīngdiǎn", "小说:xiǎoshuō", "描写:miáoxiě", "生动:shēngdòng", "，:,", "人物:rénwù", "鲜明:xiānmíng", "。:."),
        correctAnswer = "这,部,经典,小说,描写,生动,，,人物,鲜明,。",
        audioToSpeak = "这部经典小说描写生动，人物鲜明。"
    ),

    Exercise(
        id = "u92_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s4_p1_m3_1", "小说", "xiǎoshuō", "novel / fiksi"),
            MatchPairItem("u92_s4_p1_m3_2", "小组", "xiǎozǔ", "kelompok kecil / tim"),
            MatchPairItem("u92_s4_p1_m3_3", "描写", "miáoxiě", "penggambaran"),
            MatchPairItem("u92_s4_p1_m3_4", "作家", "zuòjiā", "penulis / pengarang")
        )
    ),

    Exercise(
        id = "u92_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "novel / fiksi",
        sentenceWithBlank = "小说 (________)",
        targetHanzi = "小说",
        targetPinyin = "xiǎoshuō",
        correctAnswer = "xiaoshuo",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "u", "e", "n", "g", "b", "d"),
        audioToSpeak = "小说"
    ),

    Exercise(
        id = "u92_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kelompok baca sastra kami berkumpul setiap minggu untuk berbagi ulasan buku.",
        targetHanzi = "我们 的 读书 小组 每周 聚会 分享 书评 。",
        targetPinyin = "Wǒmen de dúshū xiǎozǔ měizhōu jùhuì fēnxiǎng shūpíng .",
        wordChips = listOf("我们:Wǒmen", "的:de", "读书:dúshū", "小组:xiǎozǔ", "每周:měizhōu", "聚会:jùhuì", "分享:fēnxiǎng", "书评:shūpíng", "。:."),
        correctAnswer = "我们,的,读书,小组,每周,聚会,分享,书评,。",
        illustrationRes = 0,
        audioToSpeak = "我们的读书小组每周聚会分享书评。"
    ),

    Exercise(
        id = "u92_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 长篇 小说 既有 传统 韵味 ， 又有 现代 气息 。",
        targetPinyin = "Zhè běn chángpiān xiǎoshuō jìyǒu chuántǒng yùnwèi , yòuyǒu xiàndài qìxī .",
        targetTranslation = "Novel panjang ini memadukan pesona tradisional sekaligus nuansa modern.",
        correctAnswer = "Zhè běn chángpiān xiǎoshuō jìyǒu chuántǒng yùnwèi , yòuyǒu xiàndài qìxī .\n这 本 长篇 小说 既有 传统 韵味 ， 又有 现代 气息 。",
        options = listOf(
            "Zhè běn chángpiān xiǎoshuō jìyǒu chuántǒng yùnwèi , yòuyǒu xiàndài qìxī .\n这 本 长篇 小说 既有 传统 韵味 ， 又有 现代 气息 。",
            "Bàba měitiān qīdiǎn bàn qíchē qù gōngsī shàngbān .\n爸爸 每天 七点 半 骑车 去 公司 上班 。",
            "Jīntiān wǎnshang de yuèliang yòu yuán yòu míngliàng .\n今天 晚上 的 月亮 又 圆 又 明亮 。"
        ),
        audioToSpeak = "这本长篇小说既有传统韵味，又有现代气息。"
    ),

    Exercise(
        id = "u92_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小组",
        targetPinyin = "xiǎozǔ",
        targetTranslation = "kelompok kecil / tim",
        correctAnswer = "kelompok kecil / tim",
        audioToSpeak = "小组",
        pictureOptions = listOf(
            PictureOption("u92_s4_p1_opt7_1", "kelompok kecil / tim", "", R.drawable.art_two_friends, true),
            PictureOption("u92_s4_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u92_s4_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u92_s4_p1_opt7_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u92_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelompok kecil / tim",
        sentenceWithBlank = "小组 (________)",
        targetHanzi = "小组",
        targetPinyin = "xiǎozǔ",
        correctAnswer = "xiaozu",
        keyboardKeys = listOf("x", "i", "a", "o", "z", "u", "e", "n", "g", "b", "d", "s"),
        audioToSpeak = "小组"
    ),

    Exercise(
        id = "u92_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kelompok desain pameran sedang berdiskusi tentang tata pencahayaan galeri.",
        targetHanzi = "设计 小组 正在 讨论 展厅 的 灯光 布局 。",
        targetPinyin = "Shèjì xiǎozǔ zhèngzài tǎolùn zhǎntīng de dēngguāng bùjú .",
        wordChips = listOf("设计:Shèjì", "小组:xiǎozǔ", "正在:zhèngzài", "讨论:tǎolùn", "展厅:zhǎntīng", "的:de", "灯光:dēngguāng", "布局:bùjú", "。:."),
        correctAnswer = "设计,小组,正在,讨论,展厅,的,灯光,布局,。",
        audioToSpeak = "设计小组正在讨论展厅的灯光布局。"
    ),

    Exercise(
        id = "u92_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s4_p1_m10_1", "小说", "xiǎoshuō", "cerita novel"),
            MatchPairItem("u92_s4_p1_m10_2", "小组", "xiǎozǔ", "tim diskusi"),
            MatchPairItem("u92_s4_p1_m10_3", "韵味", "yùnwèi", "nuansa klasik"),
            MatchPairItem("u92_s4_p1_m10_4", "书评", "shūpíng", "ulasan buku")
        )
    )
)

val bab92Stage4Part2Exercises = listOf(
    Exercise(
        id = "u92_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辛苦",
        targetPinyin = "xīnkǔ",
        targetTranslation = "kerja keras / melelahkan",
        correctAnswer = "kerja keras / melelahkan",
        audioToSpeak = "辛苦",
        pictureOptions = listOf(
            PictureOption("u92_s4_p2_opt1_1", "kerja keras / melelahkan", "", R.drawable.art_sport_fitness, true),
            PictureOption("u92_s4_p2_opt1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u92_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u92_s4_p2_opt1_4", "anak laki-laki", "", R.drawable.art_child_boy, false)
        )
    ),

    Exercise(
        id = "u92_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Proses penciptaan karya seni memang melelahkan, tetapi hasilnya membawa kebahagiaan besar.",
        targetHanzi = "艺术 创作 虽然 辛苦 ， 但 收获 满满 成就感 。",
        targetPinyin = "Yìshù chuàngzuò suīrán xīnkǔ , dàn shōuhuò mǎnmǎn chéngjiùgǎn .",
        wordChips = listOf("艺术:Yìshù", "创作:chuàngzuò", "虽然:suīrán", "辛苦:xīnkǔ", "，:,", "但:dàn", "收获:shōuhuò", "满满:mǎnmǎn", "成就感:chéngjiùgǎn", "。:."),
        correctAnswer = "艺术,创作,虽然,辛苦,，,但,收获,满满,成就感,。",
        audioToSpeak = "艺术创作虽然辛苦，但收获满满成就感。"
    ),

    Exercise(
        id = "u92_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s4_p2_m3_1", "辛苦", "xīnkǔ", "kerja keras / lelah"),
            MatchPairItem("u92_s4_p2_m3_2", "艺术", "yìshù", "seni"),
            MatchPairItem("u92_s4_p2_m3_3", "创作", "chuàngzuò", "penciptaan karya"),
            MatchPairItem("u92_s4_p2_m3_4", "欣赏", "xīnshǎng", "mengapresiasi")
        )
    ),

    Exercise(
        id = "u92_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kerja keras / melelahkan",
        sentenceWithBlank = "辛苦 (________)",
        targetHanzi = "辛苦",
        targetPinyin = "xīnkǔ",
        correctAnswer = "xinku",
        keyboardKeys = listOf("x", "i", "n", "k", "u", "a", "e", "o", "g", "b", "d", "s"),
        audioToSpeak = "辛苦"
    ),

    Exercise(
        id = "u92_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seni kaligrafi dan seni lukis tinta merupakan warisan budaya yang sangat berharga.",
        targetHanzi = "书法 和 水墨画 都 是 珍贵 的 传统 艺术 。",
        targetPinyin = "Shūfǎ hé shuǐmòhuà dōu shì zhēnguì de chuántǒng yìshù .",
        wordChips = listOf("书法:Shūfǎ", "和:hé", "水墨画:shuǐmòhuà", "都:dōu", "是:shì", "珍贵:zhēnguì", "的:de", "传统:chuántǒng", "艺术:yìshù", "。:."),
        correctAnswer = "书法,和,水墨画,都,是,珍贵,的,传统,艺术,。",
        illustrationRes = 0,
        audioToSpeak = "书法和水墨画都是珍贵的传统艺术。"
    ),

    Exercise(
        id = "u92_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 多年 辛苦 练习 ， 他 的 素描 水平 提高 很快 。",
        targetPinyin = "Jīngguò duōnián xīnkǔ liànxí , tā de sùmiáo shuǐpíng tígāo hěnkuài .",
        targetTranslation = "Setelah bertahun-tahun berlatih keras, kemampuan sketsanya meningkat pesat.",
        correctAnswer = "Jīngguò duōnián xīnkǔ liànxí , tā de sùmiáo shuǐpíng tígāo hěnkuài .\n经过 多年 辛苦 练习 ， 他 的 素描 水平 提高 很快 。",
        options = listOf(
            "Jīngguò duōnián xīnkǔ liànxí , tā de sùmiáo shuǐpíng tígāo hěnkuài .\n经过 多年 辛苦 练习 ， 他 的 素描 水平 提高 很快 。",
            "Wǒmen dǎsuàn míngnián chūntiān qù nánfāng lǚyóu .\n我们 打算 明年 春天 去 南方 旅游 。",
            "Zhè jiā yīyuàn de yīshēng hé hùshi dōu hěn rèqíng .\n这 家 医院 的 医生 和 护士 都 很 热情 。"
        ),
        audioToSpeak = "经过多年辛苦练习，他的素描水平提高很快。"
    ),

    Exercise(
        id = "u92_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "艺术",
        targetPinyin = "yìshù",
        targetTranslation = "seni",
        correctAnswer = "seni",
        audioToSpeak = "艺术",
        pictureOptions = listOf(
            PictureOption("u92_s4_p2_opt7_1", "seni", "", R.drawable.art_hobby_painting, true),
            PictureOption("u92_s4_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u92_s4_p2_opt7_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u92_s4_p2_opt7_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u92_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seni",
        sentenceWithBlank = "艺术 (________)",
        targetHanzi = "艺术",
        targetPinyin = "yìshù",
        correctAnswer = "yishu",
        keyboardKeys = listOf("y", "i", "s", "h", "u", "a", "e", "o", "n", "g", "b", "d"),
        audioToSpeak = "艺术"
    ),

    Exercise(
        id = "u92_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengunjungi pameran seni secara rutin dapat menumbuhkan kepekaan estetika kita.",
        targetHanzi = "经常 参观 艺术 展览 能 培养 我们 的 审美 能力 。",
        targetPinyin = "Jīngcháng cānguān yìshù zhǎnlǎn néng péiyǎng wǒmen de shěnměi nénglì .",
        wordChips = listOf("经常:Jīngcháng", "参观:cānguān", "艺术:yìshù", "展览:zhǎnlǎn", "能:néng", "培养:péiyǎng", "我们:wǒmen", "的:de", "审美:shěnměi", "能力:nénglì", "。:."),
        correctAnswer = "经常,参观,艺术,展览,能,培养,我们,的,审美,能力,。",
        audioToSpeak = "经常参观艺术展览能培养我们的审美能力。"
    ),

    Exercise(
        id = "u92_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s4_p2_m10_1", "辛苦", "xīnkǔ", "bersusah payah"),
            MatchPairItem("u92_s4_p2_m10_2", "艺术", "yìshù", "kesenian"),
            MatchPairItem("u92_s4_p2_m10_3", "素描", "sùmiáo", "sketsa"),
            MatchPairItem("u92_s4_p2_m10_4", "水墨画", "shuǐmòhuà", "lukisan tinta")
        )
    )
)
