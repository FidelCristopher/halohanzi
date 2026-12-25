package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab162Stage2Part1Exercises = listOf(
    Exercise(
        id = "u162_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丑",
        targetPinyin = "chǒu",
        targetTranslation = "jelek / buruk rupa",
        correctAnswer = "jelek / buruk rupa",
        audioToSpeak = "丑",
        pictureOptions = listOf(
            PictureOption("u162_s2_p1_opt1_1", "jelek / buruk rupa", "", R.drawable.art_mod_wrong, true),
            PictureOption("u162_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u162_s2_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u162_s2_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u162_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从事",
        targetPinyin = "cóngshì",
        targetTranslation = "menekuni / bergerak di",
        correctAnswer = "menekuni / bergerak di",
        audioToSpeak = "从事",
        pictureOptions = listOf(
            PictureOption("u162_s2_p1_opt2_1", "menekuni / bergerak di", "", R.drawable.art_work_office, true),
            PictureOption("u162_s2_p1_opt2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u162_s2_p1_opt2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u162_s2_p1_opt2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u162_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s2_p1_m3_1", "丑", "chǒu", "jelek / buruk rupa"),
            MatchPairItem("u162_s2_p1_m3_2", "从事", "cóngshì", "menekuni / bergerak di"),
            MatchPairItem("u162_s2_p1_m3_3", "短期", "duǎnqī", "jangka pendek"),
            MatchPairItem("u162_s2_p1_m3_4", "合同", "hétóng", "kontrak")
        )
    ),

    Exercise(
        id = "u162_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelek / buruk rupa",
        sentenceWithBlank = "丑 (________)",
        targetHanzi = "丑",
        targetPinyin = "chǒu",
        correctAnswer = "chou",
        keyboardKeys = listOf("c", "h", "o", "u", "n", "g", "s", "i", "d", "a", "q", "e"),
        audioToSpeak = "丑"
    ),

    Exercise(
        id = "u162_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menekuni / bergerak di",
        sentenceWithBlank = "从事 (________)",
        targetHanzi = "从事",
        targetPinyin = "cóngshì",
        correctAnswer = "congshi",
        keyboardKeys = listOf("c", "o", "n", "g", "s", "h", "i", "u", "d", "a", "q", "e"),
        audioToSpeak = "从事"
    ),

    Exercise(
        id = "u162_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "评价 一 件 艺术品 不能 只 看 外表 美 丑 。",
        targetPinyin = "Píngjià yí jiàn yìshùpǐn bùnéng zhǐ kàn wàibiǎo měi chǒu .",
        targetTranslation = "Menilai sebuah karya seni tidak bisa hanya melihat cantik atau jelek tampilannya.",
        correctAnswer = "Píngjià yí jiàn yìshùpǐn bùnéng zhǐ kàn wàibiǎo měi chǒu .\n评价 一 件 艺术品 不能 只 看 外表 美 丑 。",
        options = listOf(
            "Píngjià yí jiàn yìshùpǐn bùnéng zhǐ kàn wàibiǎo měi chǒu .\n评价 一 件 艺术品 不能 只 看 外表 美 丑 。",
            "Wǒmen měitiān zǎoshang qī diǎn qǐchuáng .\n我们 每天 早上 七 点 起床 。",
            "Wàimiàn xiàyǔ le , qǐng dài shàng yǔsǎn .\n外面 下雨 了 ， 请 带 上 雨伞 。"
        ),
        audioToSpeak = "评价一件艺术品不能只看外表美丑。"
    ),

    Exercise(
        id = "u162_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 毕业 后 一直 从事 国际 贸易 与 法律 咨询 工作 。",
        targetPinyin = "Tā bìyè hòu yìzhí cóngshì guójì màoyì yǔ fǎlǜ zīxún gōngzuò .",
        targetTranslation = "Sejak lulus ia terus menekuni pekerjaan perdagangan internasional dan konsultasi hukum.",
        correctAnswer = "Tā bìyè hòu yìzhí cóngshì guójì màoyì yǔ fǎlǜ zīxún gōngzuò .\n她 毕业 后 一直 从事 国际 贸易 与 法律 咨询 工作 。",
        options = listOf(
            "Tā bìyè hòu yìzhí cóngshì guójì màoyì yǔ fǎlǜ zīxún gōngzuò .\n她 毕业 后 一直 从事 国际 贸易 与 法律 咨询 工作 。",
            "Tā zuótiān zài shāngchǎng mǎi le yì jiàn wàitào .\n他 昨天 在 商场 买 了 一 件 外套 。",
            "Zhè ge gōngyuán de qiūtiān fēngjǐng hěn měi .\n这 个 公园 的 秋天 风景 很 美 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "她毕业后一直从事国际贸易与法律咨询工作。"
    ),

    Exercise(
        id = "u162_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayahnya telah menekuni pekerjaan pendidikan bahasa selama tiga puluh tahun.",
        targetHanzi = "他 父亲 从事 语言 教育 工作 三十 年 了 。",
        targetPinyin = "Tā fùqin cóngshì yǔyán jiàoyù gōngzuò sānshí nián le .",
        wordChips = listOf("他:Tā", "父亲:fùqin", "从事:cóngshì", "语言:yǔyán", "教育:jiàoyù", "工作:gōngzuò", "三十:sānshí", "年:nián", "了:le", "。:."),
        correctAnswer = "他,父亲,从事,语言,教育,工作,三十,年,了,。",
        illustrationRes = 0,
        audioToSpeak = "他父亲从事语言教育工作三十年了。"
    ),

    Exercise(
        id = "u162_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meski bentuk kotak ini agak jelek, bahannya sangat kokoh dan awet.",
        targetHanzi = "这 个 盒子 虽然 有点儿 丑 ， 但是 很 结实 。",
        targetPinyin = "Zhè ge hézi suīrán yǒudiǎnr chǒu , dànshì hěn jiēshi .",
        wordChips = listOf("这:Zhè", "个:ge", "盒子:hézi", "虽然:suīrán", "有点儿:yǒudiǎnr", "丑:chǒu", "，:,", "但是:dànshì", "很:hěn", "结实:jiēshi", "。:."),
        correctAnswer = "这,个,盒子,虽然,有点儿,丑,，,但是,很,结实,。",
        audioToSpeak = "这个盒子虽然有点儿丑，但是很结实。"
    ),

    Exercise(
        id = "u162_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semakin banyak anak muda tertarik menekuni bidang kecerdasan buatan.",
        targetHanzi = "越来越 多 年轻人 从事 人工 智能 研究 。",
        targetPinyin = "Yuèláiyuè duō niánqīngrén cóngshì réngōng zhìnéng yánjiū .",
        wordChips = listOf("越来越:Yuèláiyuè", "多:duō", "年轻人:niánqīngrén", "从事:cóngshì", "人工:réngōng", "智能:zhìnéng", "研究:yánjiū", "。:."),
        correctAnswer = "越来越,多,年轻人,从事,人工,智能,研究,。",
        audioToSpeak = "越来越多年轻人从事人工智能研究。"
    )
)

val bab162Stage2Part2Exercises = listOf(
    Exercise(
        id = "u162_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短期",
        targetPinyin = "duǎnqī",
        targetTranslation = "jangka pendek",
        correctAnswer = "jangka pendek",
        audioToSpeak = "短期",
        pictureOptions = listOf(
            PictureOption("u162_s2_p2_opt1_1", "jangka pendek", "", R.drawable.art_calendar_clock, true),
            PictureOption("u162_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u162_s2_p2_opt1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u162_s2_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u162_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合同",
        targetPinyin = "hétóng",
        targetTranslation = "kontrak",
        correctAnswer = "kontrak",
        audioToSpeak = "合同",
        pictureOptions = listOf(
            PictureOption("u162_s2_p2_opt2_1", "kontrak", "", R.drawable.art_work_clipboard, true),
            PictureOption("u162_s2_p2_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u162_s2_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u162_s2_p2_opt2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u162_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s2_p2_m3_1", "短期", "duǎnqī", "jangka pendek"),
            MatchPairItem("u162_s2_p2_m3_2", "合同", "hétóng", "kontrak"),
            MatchPairItem("u162_s2_p2_m3_3", "丑", "chǒu", "jelek / buruk rupa"),
            MatchPairItem("u162_s2_p2_m3_4", "从事", "cóngshì", "menekuni / bergerak di")
        )
    ),

    Exercise(
        id = "u162_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jangka pendek",
        sentenceWithBlank = "短期 (________)",
        targetHanzi = "短期",
        targetPinyin = "duǎnqī",
        correctAnswer = "duanqi",
        keyboardKeys = listOf("d", "u", "a", "n", "q", "i", "h", "e", "t", "o", "g", "c"),
        audioToSpeak = "短期"
    ),

    Exercise(
        id = "u162_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kontrak",
        sentenceWithBlank = "合同 (________)",
        targetHanzi = "合同",
        targetPinyin = "hétóng",
        correctAnswer = "hetong",
        keyboardKeys = listOf("h", "e", "t", "o", "n", "g", "d", "u", "a", "q", "i", "c"),
        audioToSpeak = "合同"
    ),

    Exercise(
        id = "u162_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 既 要 关注 短期 目标 ， 也 要 规划 长远 发展 。",
        targetPinyin = "Wǒmen jì yào guānzhù duǎnqī mùbiāo , yě yào guīhuà chángyuǎn fāzhǎn .",
        targetTranslation = "Kita selain memperhatikan target jangka pendek, juga harus merencanakan perkembangan jangka panjang.",
        correctAnswer = "Wǒmen jì yào guānzhù duǎnqī mùbiāo , yě yào guīhuà chángyuǎn fāzhǎn .\n我们 既 要 关注 短期 目标 ， 也 要 规划 长远 发展 。",
        options = listOf(
            "Wǒmen jì yào guānzhù duǎnqī mùbiāo , yě yào guīhuà chángyuǎn fāzhǎn .\n我们 既 要 关注 短期 目标 ， 也 要 规划 长远 发展 。",
            "Wǒ xǐhuan zài zhōumò tīng yīnyuè hé kàn diànyǐng .\n我 喜欢 在 周末 听 音乐 和 看 电影 。",
            "Māma zài chúfáng zuò le hěn duō hǎochī de cài .\n妈妈 在 厨房 做 了 很 多 好吃 的 菜 。"
        ),
        audioToSpeak = "我们既要关注短期目标，也要规划长远发展。"
    ),

    Exercise(
        id = "u162_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "签署 合同 之前 请 逐条 仔细 阅读 所有 条款 。",
        targetPinyin = "Qiānshǔ hétóng zhīqián qǐng zhútiáo zǐxì yuèdú suǒyǒu tiáokuǎn .",
        targetTranslation = "Sebelum menandatangani kontrak, harap baca seluruh pasal satu per satu dengan teliti.",
        correctAnswer = "Qiānshǔ hétóng zhīqián qǐng zhútiáo zǐxì yuèdú suǒyǒu tiáokuǎn .\n签署 合同 之前 请 逐条 仔细 阅读 所有 条款 。",
        options = listOf(
            "Qiānshǔ hétóng zhīqián qǐng zhútiáo zǐxì yuèdú suǒyǒu tiáokuǎn .\n签署 合同 之前 请 逐条 仔细 阅读 所有 条款 。",
            "Gēge jīntiān qù jīchǎng jiē yí wèi lǎo péngyou .\n哥哥 今天 去 机场 接 一 位 老 朋友 。",
            "Zhè tiáo jiē shàng yǒu hěn duō tèsè kāfēiguǎn .\n这 条 街 上 有 很 多 特色 咖啡馆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "签署合同之前请逐条仔细阅读所有条款。"
    ),

    Exercise(
        id = "u162_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua perusahaan akhirnya mencapai kesepakatan dan resmi meneken kontrak.",
        targetHanzi = "两 家 公司 正式 签订 了 合作 合同 。",
        targetPinyin = "Liǎng jiā gōngsī zhèngshì qiāndìng le hézuò hétóng .",
        wordChips = listOf("两:Liǎng", "家:jiā", "公司:gōngsī", "正式:zhèngshì", "签订:qiāndìng", "了:le", "合作:hézuò", "合同:hétóng", "。:."),
        correctAnswer = "两,家,公司,正式,签订,了,合作,合同,。",
        illustrationRes = 0,
        audioToSpeak = "两家公司正式签订了合作合同。"
    ),

    Exercise(
        id = "u162_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia mengikuti program pelatihan bahasa jangka pendek selama empat minggu.",
        targetHanzi = "她 参加 了 一 个 短期 汉语 培训 班 。",
        targetPinyin = "Tā cānjiā le yí ge duǎnqī Hànyǔ péixùn bān .",
        wordChips = listOf("她:Tā", "参加:cānjiā", "了:le", "一:yí", "个:ge", "短期:duǎnqī", "汉语:Hànyǔ", "培训:péixùn", "班:bān", "。:."),
        correctAnswer = "她,参加,了,一,个,短期,汉语,培训,班,。",
        audioToSpeak = "她参加了一个短期汉语培训班。"
    ),

    Exercise(
        id = "u162_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penasihat hukum sedang memeriksa detail kontrak kerja sama ini.",
        targetHanzi = "法律 顾问 正在 审阅 这 份 商务 合同 。",
        targetPinyin = "Fǎlǜ gùwèn zhèngzài shěnyuè zhè fèn shāngwù hétóng .",
        wordChips = listOf("法律:Fǎlǜ", "顾问:gùwèn", "正在:zhèngzài", "审阅:shěnyuè", "这:zhè", "份:fèn", "商务:shāngwù", "合同:hétóng", "。:."),
        correctAnswer = "法律,顾问,正在,审阅,这,份,商务,合同,。",
        audioToSpeak = "法律顾问正在审阅这份商务合同。"
    )
)
