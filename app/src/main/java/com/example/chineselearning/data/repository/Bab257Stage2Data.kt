package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 257 - Stage 2: Naskah, Draf & Skenario
 * Kosakata: 稿件 (gǎojiàn), 稿子 (gǎozi), 剧本 (jùběn)
 */

val bab257Stage2Part1Exercises = listOf(
    Exercise(
        id = "u257_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稿件",
        targetPinyin = "gǎojiàn",
        targetTranslation = "naskah artikel",
        correctAnswer = "naskah artikel",
        audioToSpeak = "稿件",
        pictureOptions = listOf(
            PictureOption("u257_s2_p1_p1_1", "naskah artikel", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s2_p1_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u257_s2_p1_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u257_s2_p1_p1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u257_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稿子",
        targetPinyin = "gǎozi",
        targetTranslation = "draf tulisan",
        correctAnswer = "draf tulisan",
        audioToSpeak = "稿子",
        pictureOptions = listOf(
            PictureOption("u257_s2_p1_p2_1", "draf tulisan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u257_s2_p1_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u257_s2_p1_p2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u257_s2_p1_p2_4", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u257_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s2_p1_q3_1", "稿件", "gǎojiàn", "naskah artikel"),
            MatchPairItem("u257_s2_p1_q3_2", "稿子", "gǎozi", "draf tulisan"),
            MatchPairItem("u257_s2_p1_q3_3", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s2_p1_q3_4", "诗歌", "shīgē", "puisi / sajak")
        )
    ),
    Exercise(
        id = "u257_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naskah artikel",
        sentenceWithBlank = "稿件 (________)",
        targetHanzi = "稿件",
        targetPinyin = "gǎojiàn",
        correctAnswer = "gaojian",
        keyboardKeys = listOf("g", "a", "o", "j", "i", "n", "e", "u", "b", "d", "h", "l"),
        audioToSpeak = "稿件"
    ),
    Exercise(
        id = "u257_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "draf tulisan",
        sentenceWithBlank = "稿子 (________)",
        targetHanzi = "稿子",
        targetPinyin = "gǎozi",
        correctAnswer = "gaozi",
        keyboardKeys = listOf("g", "a", "o", "z", "i", "e", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "稿子"
    ),
    Exercise(
        id = "u257_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "编辑 正在 仔细 审阅 作者 寄来的 稿件",
        targetPinyin = "Biānjí zhèngzài zǐxì shěnyuè zuòzhě jìláide gǎojiàn",
        targetTranslation = "Editor sedang memeriksa naskah kiriman penulis dengan teliti.",
        options = listOf(
            "Editor sedang memeriksa naskah kiriman penulis dengan teliti.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Editor sedang memeriksa naskah kiriman penulis dengan teliti.",
        audioToSpeak = "编辑正在仔细审阅作者寄来的稿件。"
    ),
    Exercise(
        id = "u257_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "演讲 之前 我把 演讲 稿子 修改 了 三遍",
        targetPinyin = "Yǎnjiǎng zhīqián wǒbǎ yǎnjiǎng gǎozi xiūgǎi le sānbiàn",
        targetTranslation = "Sebelum berpidato, saya merevisi draf pidato tiga kali.",
        options = listOf(
            "Sebelum berpidato, saya merevisi draf pidato tiga kali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum berpidato, saya merevisi draf pidato tiga kali.",
        audioToSpeak = "演讲之前我把演讲稿子修改了三遍。"
    ),
    Exercise(
        id = "u257_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "编辑 正在 仔细 审阅 作者 寄来的 稿件",
        targetPinyin = "Biānjí zhèngzài zǐxì shěnyuè zuòzhě jìláide gǎojiàn",
        targetTranslation = "Editor sedang memeriksa naskah kiriman penulis dengan teliti.",
        sentenceWithBlank = "Editor sedang memeriksa naskah kiriman penulis dengan teliti. (arti 稿件 = ________)",
        options = listOf("naskah artikel", "puisi klasik", "puisi", "prosa"),
        correctAnswer = "naskah artikel",
        audioToSpeak = "编辑正在仔细审阅作者寄来的稿件。"
    ),
    Exercise(
        id = "u257_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Editor sedang memeriksa naskah kiriman penulis dengan teliti.",
        targetHanzi = "编辑 正在 仔细 审阅 作者 寄来的 稿件",
        targetPinyin = "Biānjí zhèngzài zǐxì shěnyuè zuòzhě jìláide gǎojiàn",
        wordChips = listOf("编辑:Biānjí", "正在:zhèngzài", "仔细:zǐxì", "审阅:shěnyuè", "作者:zuòzhě", "寄来的:jìláide", "稿件:gǎojiàn"),
        correctAnswer = "编辑,正在,仔细,审阅,作者,寄来的,稿件",
        illustrationRes = 0,
        audioToSpeak = "编辑正在仔细审阅作者寄来的稿件。"
    ),
    Exercise(
        id = "u257_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum berpidato, saya merevisi draf pidato tiga kali.",
        targetHanzi = "演讲 之前 我把 演讲 稿子 修改 了 三遍",
        targetPinyin = "Yǎnjiǎng zhīqián wǒbǎ yǎnjiǎng gǎozi xiūgǎi le sānbiàn",
        wordChips = listOf("演讲:Yǎnjiǎng", "之前:zhīqián", "我把:wǒbǎ", "演讲:yǎnjiǎng", "稿子:gǎozi", "修改:xiūgǎi", "了:le", "三遍:sānbiàn"),
        correctAnswer = "演讲,之前,我把,演讲,稿子,修改,了,三遍",
        audioToSpeak = "演讲之前我把演讲稿子修改了三遍。"
    )
)

val bab257Stage2Part2Exercises = listOf(
    Exercise(
        id = "u257_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稿子",
        targetPinyin = "gǎozi",
        targetTranslation = "draf tulisan",
        correctAnswer = "draf tulisan",
        audioToSpeak = "稿子",
        pictureOptions = listOf(
            PictureOption("u257_s2_p2_p1_1", "draf tulisan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u257_s2_p2_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u257_s2_p2_p1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u257_s2_p2_p1_4", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u257_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剧本",
        targetPinyin = "jùběn",
        targetTranslation = "naskah drama / skenario",
        correctAnswer = "naskah drama / skenario",
        audioToSpeak = "剧本",
        pictureOptions = listOf(
            PictureOption("u257_s2_p2_p2_1", "naskah drama / skenario", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u257_s2_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u257_s2_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u257_s2_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u257_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s2_p2_q3_1", "稿子", "gǎozi", "draf tulisan"),
            MatchPairItem("u257_s2_p2_q3_2", "剧本", "jùběn", "naskah drama / skenario"),
            MatchPairItem("u257_s2_p2_q3_3", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s2_p2_q3_4", "诗歌", "shīgē", "puisi / sajak")
        )
    ),
    Exercise(
        id = "u257_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "draf tulisan",
        sentenceWithBlank = "稿子 (________)",
        targetHanzi = "稿子",
        targetPinyin = "gǎozi",
        correctAnswer = "gaozi",
        keyboardKeys = listOf("g", "a", "o", "z", "i", "e", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "稿子"
    ),
    Exercise(
        id = "u257_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naskah drama / skenario",
        sentenceWithBlank = "剧本 (________)",
        targetHanzi = "剧本",
        targetPinyin = "jùběn",
        correctAnswer = "juben",
        keyboardKeys = listOf("j", "u", "b", "e", "n", "a", "i", "o", "d", "g", "h", "l"),
        audioToSpeak = "剧本"
    ),
    Exercise(
        id = "u257_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 悬疑 电影 的 剧本 写得 非常 精彩",
        targetPinyin = "Zhèbù xuányí diànyǐng de jùběn xiěde fēicháng jīngcǎi",
        targetTranslation = "Skenario film misteri ini ditulis dengan sangat memukau.",
        options = listOf(
            "Skenario film misteri ini ditulis dengan sangat memukau.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Skenario film misteri ini ditulis dengan sangat memukau.",
        audioToSpeak = "这部悬疑电影的剧本写得非常精彩。"
    ),
    Exercise(
        id = "u257_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "记者 熬夜 终于 把 新闻 稿件 写完了",
        targetPinyin = "Jìzhě áoyè zhōngyú bǎ xīnwén gǎojiàn xiěwánle",
        targetTranslation = "Wartawan begadang dan akhirnya menyelesaikan naskah berita.",
        options = listOf(
            "Wartawan begadang dan akhirnya menyelesaikan naskah berita.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Wartawan begadang dan akhirnya menyelesaikan naskah berita.",
        audioToSpeak = "记者熬夜终于把新闻稿件写完了。"
    ),
    Exercise(
        id = "u257_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这部 悬疑 电影 的 剧本 写得 非常 精彩",
        targetPinyin = "Zhèbù xuányí diànyǐng de jùběn xiěde fēicháng jīngcǎi",
        targetTranslation = "Skenario film misteri ini ditulis dengan sangat memukau.",
        sentenceWithBlank = "Skenario film misteri ini ditulis dengan sangat memukau. (arti 稿子 = ________)",
        options = listOf("draf tulisan", "puisi klasik", "puisi", "prosa"),
        correctAnswer = "draf tulisan",
        audioToSpeak = "这部悬疑电影的剧本写得非常精彩。"
    ),
    Exercise(
        id = "u257_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Skenario film misteri ini ditulis dengan sangat memukau.",
        targetHanzi = "这部 悬疑 电影 的 剧本 写得 非常 精彩",
        targetPinyin = "Zhèbù xuányí diànyǐng de jùběn xiěde fēicháng jīngcǎi",
        wordChips = listOf("这部:Zhèbù", "悬疑:xuányí", "电影:diànyǐng", "的:de", "剧本:jùběn", "写得:xiěde", "非常:fēicháng", "精彩:jīngcǎi"),
        correctAnswer = "这部,悬疑,电影,的,剧本,写得,非常,精彩",
        illustrationRes = 0,
        audioToSpeak = "这部悬疑电影的剧本写得非常精彩。"
    ),
    Exercise(
        id = "u257_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Wartawan begadang dan akhirnya menyelesaikan naskah berita.",
        targetHanzi = "记者 熬夜 终于 把 新闻 稿件 写完了",
        targetPinyin = "Jìzhě áoyè zhōngyú bǎ xīnwén gǎojiàn xiěwánle",
        wordChips = listOf("记者:Jìzhě", "熬夜:áoyè", "终于:zhōngyú", "把:bǎ", "新闻:xīnwén", "稿件:gǎojiàn", "写完了:xiěwánle"),
        correctAnswer = "记者,熬夜,终于,把,新闻,稿件,写完了",
        audioToSpeak = "记者熬夜终于把新闻稿件写完了。"
    )
)
