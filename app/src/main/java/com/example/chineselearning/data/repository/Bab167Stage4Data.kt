package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab167Stage4Part1Exercises = listOf(
    Exercise(
        id = "u167_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万一",
        targetPinyin = "wànyī",
        targetTranslation = "kalau-kalau / berjaga-jaga",
        correctAnswer = "kalau-kalau / berjaga-jaga",
        audioToSpeak = "万一",
        pictureOptions = listOf(
            PictureOption("u167_s4_p1_opt1_1", "kalau-kalau / berjaga-jaga", "", R.drawable.art_log_question, true),
            PictureOption("u167_s4_p1_opt1_2", "trofi", "", R.drawable.art_eval_trophy, false),
            PictureOption("u167_s4_p1_opt1_3", "matahari pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u167_s4_p1_opt1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u167_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "线路",
        targetPinyin = "xiànlù",
        targetTranslation = "jalur / lintasan",
        correctAnswer = "jalur / lintasan",
        audioToSpeak = "线路",
        pictureOptions = listOf(
            PictureOption("u167_s4_p1_opt2_1", "jalur / lintasan", "", R.drawable.art_pos_front, true),
            PictureOption("u167_s4_p1_opt2_2", "baju", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u167_s4_p1_opt2_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u167_s4_p1_opt2_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u167_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s4_p1_m3_1", "万一", "wànyī", "kalau-kalau / berjaga-jaga"),
            MatchPairItem("u167_s4_p1_m3_2", "线路", "xiànlù", "jalur / lintasan"),
            MatchPairItem("u167_s4_p1_m3_3", "行程", "xíngchéng", "jadwal perjalanan"),
            MatchPairItem("u167_s4_p1_m3_4", "行驶", "xíngshǐ", "melaju / berkendara")
        )
    ),

    Exercise(
        id = "u167_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalau-kalau / berjaga-jaga",
        sentenceWithBlank = "万一 (________)",
        targetHanzi = "万一",
        targetPinyin = "wànyī",
        correctAnswer = "wanyi",
        keyboardKeys = listOf("w", "a", "n", "y", "i", "x", "l", "u", "c", "h", "e", "g"),
        audioToSpeak = "万一"
    ),

    Exercise(
        id = "u167_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalur / lintasan",
        sentenceWithBlank = "线路 (________)",
        targetHanzi = "线路",
        targetPinyin = "xiànlù",
        correctAnswer = "xianlu",
        keyboardKeys = listOf("x", "i", "a", "n", "l", "u", "w", "y", "c", "h", "e", "g"),
        audioToSpeak = "线路"
    ),

    Exercise(
        id = "u167_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "带 上 雨伞 吧 ， 万一 下午 突然 下雨 呢 。",
        targetPinyin = "Dài shàng yǔsǎn ba , wànyī xiàwǔ tūrán xiàyǔ ne .",
        targetTranslation = "Bawalah payung, kalau-kalau sore nanti tiba-tiba hujan.",
        correctAnswer = "Bawalah payung, kalau-kalau sore nanti tiba-tiba hujan.",
        audioToSpeak = "带上雨伞吧，万一下午突然下雨呢。",
        options = listOf(
            "Bawalah payung, kalau-kalau sore nanti tiba-tiba hujan.",
            "Jalur kereta bawah tanah nomor dua sangat ramai saat jam pulang kerja.",
            "Jadwal perjalanan dinas minggu depan sudah dikonfirmasi.",
            "Mobil itu melaju dengan kecepatan stabil di jalan tol."
        )
    ),

    Exercise(
        id = "u167_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 条 公交 线路 经过 火车站 和 市中心 。",
        targetPinyin = "Zhè tiáo gōngjiāo xiànlù jīngguò huǒchēzhàn hé shìzhōngxīn .",
        targetTranslation = "Jalur bus kota ini melewati stasiun kereta api dan pusat kota.",
        correctAnswer = "Jalur bus kota ini melewati stasiun kereta api dan pusat kota.",
        illustrationRes = 0,
        audioToSpeak = "这条公交线路经过火车站和市中心。",
        options = listOf(
            "Jalur bus kota ini melewati stasiun kereta api dan pusat kota.",
            "Kami berangkat lebih awal kalau-kalau jalanan macet parah.",
            "Jadwal perjalanan wisata hari ini dimulai pukul delapan pagi.",
            "Kendaraan dilarang melaju terlalu cepat di area sekolah."
        )
    ),

    Exercise(
        id = "u167_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Simpanlah nomor telepon darurat, kalau-kalau terjadi kendala di perjalanan.",
        targetHanzi = "存 好 紧急 电话 ， 万一 路上 遇到 困难 。",
        targetPinyin = "Cún hǎo jǐnjí diànhuà , wànyī lùshang yùdào kùnnan .",
        wordChips = listOf("存:Cún", "好:hǎo", "紧急:jǐnjí", "电话:diànhuà", "，:,", "万一:wànyī", "路上:lùshang", "遇到:yùdào", "困难:kùnnan", "。:."),
        correctAnswer = "存,好,紧急,电话,，,万一,路上,遇到,困难,。",
        illustrationRes = 0,
        audioToSpeak = "存好紧急电话，万一路上遇到困难。"
    ),

    Exercise(
        id = "u167_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun depan kota ini akan membuka dua jalur kereta bawah tanah baru.",
        targetHanzi = "明年 这 座 城市 将 开通 两 条 新 线路 。",
        targetPinyin = "Míngnián zhè zuò chéngshì jiāng kāitōng liǎng tiáo xīn xiànlù .",
        wordChips = listOf("明年:Míngnián", "这:zhè", "座:zuò", "城市:chéngshì", "将:jiāng", "开通:kāitōng", "两:liǎng", "条:tiáo", "新:xīn", "线路:xiànlù", "。:."),
        correctAnswer = "明年,这,座,城市,将,开通,两,条,新,线路,。",
        audioToSpeak = "明年这座城市将开通两条新线路。"
    ),

    Exercise(
        id = "u167_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau-kalau kamu ketinggalan kereta terakhir, segera hubungi saya.",
        targetHanzi = "万一 你 错过 了 末班车 ， 马上 联系 我 。",
        targetPinyin = "Wànyī nǐ cuòguò le mòbānchē , mǎshàng liánxì wǒ .",
        wordChips = listOf("万一:Wànyī", "你:nǐ", "错过:cuòguò", "了:le", "末班车:mòbānchē", "，:,", "马上:mǎshàng", "联系:liánxì", "我:wǒ", "。:."),
        correctAnswer = "万一,你,错过,了,末班车,，,马上,联系,我,。",
        audioToSpeak = "万一你错过了末班车，马上联系我。"
    )
)

val bab167Stage4Part2Exercises = listOf(
    Exercise(
        id = "u167_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行程",
        targetPinyin = "xíngchéng",
        targetTranslation = "jadwal perjalanan",
        correctAnswer = "jadwal perjalanan",
        audioToSpeak = "行程",
        pictureOptions = listOf(
            PictureOption("u167_s4_p2_opt1_1", "jadwal perjalanan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u167_s4_p2_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u167_s4_p2_opt1_3", "kacamata / hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u167_s4_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u167_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行驶",
        targetPinyin = "xíngshǐ",
        targetTranslation = "melaju / berkendara",
        correctAnswer = "melaju / berkendara",
        audioToSpeak = "行驶",
        pictureOptions = listOf(
            PictureOption("u167_s4_p2_opt2_1", "melaju / berkendara", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u167_s4_p2_opt2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u167_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u167_s4_p2_opt2_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u167_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s4_p2_m3_1", "行程", "xíngchéng", "jadwal perjalanan"),
            MatchPairItem("u167_s4_p2_m3_2", "行驶", "xíngshǐ", "melaju / berkendara"),
            MatchPairItem("u167_s4_p2_m3_3", "万一", "wànyī", "kalau-kalau / berjaga-jaga"),
            MatchPairItem("u167_s4_p2_m3_4", "线路", "xiànlù", "jalur / lintasan")
        )
    ),

    Exercise(
        id = "u167_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jadwal perjalanan",
        sentenceWithBlank = "行程 (________)",
        targetHanzi = "行程",
        targetPinyin = "xíngchéng",
        correctAnswer = "xingcheng",
        keyboardKeys = listOf("x", "i", "n", "g", "c", "h", "e", "s", "w", "a", "l", "u"),
        audioToSpeak = "行程"
    ),

    Exercise(
        id = "u167_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melaju / berkendara",
        sentenceWithBlank = "行驶 (________)",
        targetHanzi = "行驶",
        targetPinyin = "xíngshǐ",
        correctAnswer = "xingshi",
        keyboardKeys = listOf("x", "i", "n", "g", "s", "h", "c", "e", "w", "a", "l", "u"),
        audioToSpeak = "行驶"
    ),

    Exercise(
        id = "u167_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 航班 延误 ， 我们 不得不 调整 后续 行程 。",
        targetPinyin = "Yīnwèi hángbān yánwù , wǒmen bùdébù tiáozhěng hòuxù xíngchéng .",
        targetTranslation = "Karena penerbangan tertunda, kami terpaksa menyesuaikan jadwal perjalanan berikutnya.",
        correctAnswer = "Karena penerbangan tertunda, kami terpaksa menyesuaikan jadwal perjalanan berikutnya.",
        audioToSpeak = "因为航班延误，我们不得不调整后续行程。",
        options = listOf(
            "Karena penerbangan tertunda, kami terpaksa menyesuaikan jadwal perjalanan berikutnya.",
            "Kapal pesiar itu melaju perlahan meninggalkan pelabuhan saat senja.",
            "Jalur listrik di stasiun sedang diperiksa oleh tim teknisi.",
            "Bawalah jaket tebal kalau-kalau suhu di puncak sangat dingin."
        )
    ),

    Exercise(
        id = "u167_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "汽车 在 宽阔 的 高速 公路 上 平稳 行驶 。",
        targetPinyin = "Qìchē zài kuānkuò de gāosù gōnglù shàng píngwěn xíngshǐ .",
        targetTranslation = "Mobil melaju dengan stabil di atas jalan tol yang lebar.",
        correctAnswer = "Mobil melaju dengan stabil di atas jalan tol yang lebar.",
        illustrationRes = 0,
        audioToSpeak = "汽车在宽阔的高速公路上平稳行驶。",
        options = listOf(
            "Mobil melaju dengan stabil di atas jalan tol yang lebar.",
            "Jadwal perjalanan kami selama lima hari sudah tersusun rapi.",
            "Jalur bus ekspres ini hanya berhenti di tiga halte utama.",
            "Harap siapkan paspor cadangan kalau-kalau diperlukan di loket."
        )
    ),

    Exercise(
        id = "u167_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jadwal perjalanan dinas beliau minggu ini sangat padat.",
        targetHanzi = "他 这 周 的 出差 行程 安排 得 非常 紧凑 。",
        targetPinyin = "Tā zhè zhōu de chūchāi xíngchéng ānpái de fēicháng jǐncòu .",
        wordChips = listOf("他:Tā", "这:zhè", "周:zhōu", "的:de", "出差:chūchāi", "行程:xíngchéng", "安排:ānpái", "得:de", "非常:fēicháng", "紧凑:jǐncòu", "。:."),
        correctAnswer = "他,这,周,的,出差,行程,安排,得,非常,紧凑,。",
        illustrationRes = 0,
        audioToSpeak = "他这周的出差行程安排得非常紧凑。"
    ),

    Exercise(
        id = "u167_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat berkendara di malam hari, pastikan lampu depan menyala dengan benar.",
        targetHanzi = "夜间 行驶 时 ， 请 正确 使用 车灯 。",
        targetPinyin = "Yèjiān xíngshǐ shí , qǐng zhèngquè shǐyòng chēdēng .",
        wordChips = listOf("夜间:Yèjiān", "行驶:xíngshǐ", "时:shí", "，:,", "请:qǐng", "正确:zhèngquè", "使用:shǐyòng", "车灯:chēdēng", "。:."),
        correctAnswer = "夜间,行驶,时,，,请,正确,使用,车灯,。",
        audioToSpeak = "夜间行驶时，请正确使用车灯。"
    ),

    Exercise(
        id = "u167_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandu wisata membagikan jadwal perjalanan detail kepada setiap anggota rombongan.",
        targetHanzi = "导游 给 每 位 游客 发 了 详细 的 行程表 。",
        targetPinyin = "Dǎoyóu gěi měi wèi yóukè fā le xiángxì de xíngchéngbiǎo .",
        wordChips = listOf("导游:Dǎoyóu", "给:gěi", "每:měi", "位:wèi", "游客:yóukè", "发:fā", "了:le", "详细:xiángxì", "的:de", "行程表:xíngchéngbiǎo", "。:."),
        correctAnswer = "导游,给,每,位,游客,发,了,详细,的,行程表,。",
        audioToSpeak = "导游给每位游客发了详细的行程表。"
    )
)
