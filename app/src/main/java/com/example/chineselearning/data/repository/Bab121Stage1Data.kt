package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 121 (New HSK 5) — Stage 1: 半夜, 傍晚, 本人, 敌人
val bab121Stage1Part1Exercises = listOf(
    Exercise(
        id = "u121_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "半夜",
        targetPinyin = "bànyè",
        targetTranslation = "tengah malam",
        correctAnswer = "tengah malam",
        audioToSpeak = "半夜",
        pictureOptions = listOf(
            PictureOption("u121_s1_p1_q1_o_1", "tengah malam", "", R.drawable.art_action_sleep, true),
            PictureOption("u121_s1_p1_q1_o_2", "matahari pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u121_s1_p1_q1_o_3", "olahraga lari", "", R.drawable.art_sport_running, false),
            PictureOption("u121_s1_p1_q1_o_4", "sarapan", "", R.drawable.art_action_eat, false)
        )
    ),

    Exercise(
        id = "u121_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "傍晚",
        targetPinyin = "bàngwǎn",
        targetTranslation = "senja / menjelang malam",
        correctAnswer = "senja / menjelang malam",
        audioToSpeak = "傍晚",
        pictureOptions = listOf(
            PictureOption("u121_s1_p1_q2_o_1", "senja / menjelang malam", "", R.drawable.art_weather_sunny, true),
            PictureOption("u121_s1_p1_q2_o_2", "hujan deras", "", R.drawable.art_weather_rain, false),
            PictureOption("u121_s1_p1_q2_o_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u121_s1_p1_q2_o_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u121_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s1_p1_q3_1", "半夜", "bànyè", "tengah malam"),
            MatchPairItem("u121_s1_p1_q3_2", "傍晚", "bàngwǎn", "senja"),
            MatchPairItem("u121_s1_p1_q3_3", "熬夜", "áoyè", "begadang"),
            MatchPairItem("u121_s1_p1_q3_4", "散步", "sànbù", "jalan santai")
        )
    ),

    Exercise(
        id = "u121_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tengah malam",
        sentenceWithBlank = "半夜 (________)",
        targetHanzi = "半夜",
        targetPinyin = "bànyè",
        correctAnswer = "banye",
        keyboardKeys = listOf("b", "a", "n", "y", "e", "i", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "半夜"
    ),

    Exercise(
        id = "u121_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "senja / menjelang malam",
        sentenceWithBlank = "傍晚 (________)",
        targetHanzi = "傍晚",
        targetPinyin = "bàngwǎn",
        correctAnswer = "bangwan",
        keyboardKeys = listOf("b", "a", "n", "g", "w", "e", "i", "o", "u", "d", "h", "j"),
        audioToSpeak = "傍晚"
    ),

    Exercise(
        id = "u121_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 身体 健康 平时 尽量 不要 熬 到 半夜",
        targetPinyin = "Wèile shēntǐ jiànkāng píngshí jǐnliàng búyào áo dào bànyè",
        targetTranslation = "Demi kesehatan tubuh, sehari-hari usahakan jangan begadang hingga tengah malam.",
        options = listOf(
            "Demi kesehatan tubuh, sehari-hari usahakan jangan begadang hingga tengah malam.",
            "Demi ketepatan waktu, sehari-hari usahakan berangkat lima belas menit lebih awal.",
            "Demi kebersihan kamar, sehari-hari usahakan merapikan meja sebelum tidur.",
            "Demi kelancaran belajar, sehari-hari usahakan mengulang sepuluh kosakata baru."
        ),
        correctAnswer = "Demi kesehatan tubuh, sehari-hari usahakan jangan begadang hingga tengah malam.",
        audioToSpeak = "为了身体健康平时尽量不要熬到半夜。"
    ),

    Exercise(
        id = "u121_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 时分 微风 拂面 最 适合 在 河边 散步",
        targetPinyin = "Bàngwǎn shífēn wēifēng fúmiàn zuì shìhé zài hébiān sànbù",
        targetTranslation = "Menjelang senja saat angin sepoi bertiup paling cocok berjalan santai di tepi sungai.",
        options = listOf(
            "Menjelang senja saat angin sepoi bertiup paling cocok berjalan santai di tepi sungai.",
            "Menjelang siang saat matahari terik paling nyaman beristirahat di dalam ruangan.",
            "Menjelang liburan panjang saat tiket cepat habis paling aman memesan lebih awal.",
            "Menjelang musim dingin saat udara mulai sejuk paling tepat menyiapkan mantel hangat."
        ),
        correctAnswer = "Menjelang senja saat angin sepoi bertiup paling cocok berjalan santai di tepi sungai.",
        audioToSpeak = "傍晚时分微风拂面最适合在河边散步。"
    ),

    Exercise(
        id = "u121_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "昨天 半夜 突然 下起 了 一 场 倾盆 大雨",
        targetPinyin = "Zuótiān bànyè tūrán xiàqǐ le yì chǎng qīngpén dàyǔ",
        targetTranslation = "Kemarin tengah malam tiba-tiba turun hujan deras sekali.",
        sentenceWithBlank = "Kemarin ________ tiba-tiba turun hujan deras sekali.",
        options = listOf("tengah malam", "pejalan kaki", "kenalan", "populasi"),
        correctAnswer = "tengah malam",
        audioToSpeak = "昨天半夜突然下起了一场倾盆大雨。"
    ),

    Exercise(
        id = "u121_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Awan di langit tampak berwarna jingga keemasan saat senja tiba.",
        targetHanzi = "傍晚 的 天空 呈现 温暖 晚霞",
        targetPinyin = "Bàngwǎn de tiānkōng chéngxiàn wēnnuǎn wǎnxiá",
        wordChips = listOf("傍晚:Bàngwǎn", "的:de", "天空:tiānkōng", "呈现:chéngxiàn", "温暖:wēnnuǎn", "晚霞:wǎnxiá"),
        correctAnswer = "傍晚,的,天空,呈现,温暖,晚霞",
        illustrationRes = 0,
        audioToSpeak = "傍晚的天空呈现温暖晚霞。"
    ),

    Exercise(
        id = "u121_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia masih membaca buku hingga tengah malam menjelang ujian.",
        targetHanzi = "他 经常 看书 到 半夜",
        targetPinyin = "Tā jīngcháng kànshū dào bànyè",
        wordChips = listOf("他:Tā", "经常:jīngcháng", "看书:kànshū", "到:dào", "半夜:bànyè"),
        correctAnswer = "他,经常,看书,到,半夜",
        audioToSpeak = "他经常看书到半夜。"
    )
)

val bab121Stage1Part2Exercises = listOf(
    Exercise(
        id = "u121_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本人",
        targetPinyin = "běnrén",
        targetTranslation = "diri sendiri / bersangkutan",
        correctAnswer = "diri sendiri / bersangkutan",
        audioToSpeak = "本人",
        pictureOptions = listOf(
            PictureOption("u121_s1_p2_q1_o_1", "diri sendiri / bersangkutan", "", R.drawable.art_person_single, true),
            PictureOption("u121_s1_p2_q1_o_2", "dua teman", "", R.drawable.art_two_friends, false),
            PictureOption("u121_s1_p2_q1_o_3", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u121_s1_p2_q1_o_4", "tetangga", "", R.drawable.art_rel_neighbor, false)
        )
    ),

    Exercise(
        id = "u121_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敌人",
        targetPinyin = "dírén",
        targetTranslation = "musuh / lawan",
        correctAnswer = "musuh / lawan",
        audioToSpeak = "敌人",
        pictureOptions = listOf(
            PictureOption("u121_s1_p2_q2_o_1", "musuh / lawan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u121_s1_p2_q2_o_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u121_s1_p2_q2_o_3", "membungkuk", "", R.drawable.art_etq_bow, false),
            PictureOption("u121_s1_p2_q2_o_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u121_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s1_p2_q3_1", "本人", "běnrén", "diri sendiri"),
            MatchPairItem("u121_s1_p2_q3_2", "敌人", "dírén", "musuh / lawan"),
            MatchPairItem("u121_s1_p2_q3_3", "签字", "qiānzì", "tanda tangan"),
            MatchPairItem("u121_s1_p2_q3_4", "战胜", "zhànshèng", "mengalahkan")
        )
    ),

    Exercise(
        id = "u121_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diri sendiri / bersangkutan",
        sentenceWithBlank = "本人 (________)",
        targetHanzi = "本人",
        targetPinyin = "běnrén",
        correctAnswer = "benren",
        keyboardKeys = listOf("b", "e", "n", "r", "a", "i", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "本人"
    ),

    Exercise(
        id = "u121_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musuh / lawan",
        sentenceWithBlank = "敌人 (________)",
        targetHanzi = "敌人",
        targetPinyin = "dírén",
        correctAnswer = "diren",
        keyboardKeys = listOf("d", "i", "r", "e", "n", "a", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "敌人"
    ),

    Exercise(
        id = "u121_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "领取 重要 证件 时 必须 由 本人 亲自 签字",
        targetPinyin = "Lǐngqǔ zhòngyào zhèngjiàn shí bìxū yóu běnrén qīnzì qiānzì",
        targetTranslation = "Saat mengambil dokumen penting, harus ditandatangani langsung oleh yang bersangkutan.",
        options = listOf(
            "Saat mengambil dokumen penting, harus ditandatangani langsung oleh yang bersangkutan.",
            "Saat memasuki ruang ujian, semua peserta wajib mematikan perangkat elektronik.",
            "Saat mengirim paket internasional, pengirim wajib menuliskan alamat lengkap.",
            "Saat meminjam buku referensi, mahasiswa wajib menunjukkan kartu perpustakaan."
        ),
        correctAnswer = "Saat mengambil dokumen penting, harus ditandatangani langsung oleh yang bersangkutan.",
        audioToSpeak = "领取重要证件时必须由本人亲自签字。"
    ),

    Exercise(
        id = "u121_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "懒惰 和 拖延 往往 是 进步 最大 的 敌人",
        targetPinyin = "Lǎnduò hé tuōyán wǎngwǎng shì jìnbù zuìdà de dírén",
        targetTranslation = "Kemalasan dan kebiasaan menunda sering kali menjadi musuh terbesar kemajuan.",
        options = listOf(
            "Kemalasan dan kebiasaan menunda sering kali menjadi musuh terbesar kemajuan.",
            "Kedisiplinan dan ketekunan sering kali menjadi kunci utama kesuksesan belajar.",
            "Kerja sama dan komunikasi terbuka sering kali mempermudah penyelesaian tugas tim.",
            "Istirahat cukup dan olahraga teratur sering kali menjaga daya tahan tubuh."
        ),
        correctAnswer = "Kemalasan dan kebiasaan menunda sering kali menjadi musuh terbesar kemajuan.",
        audioToSpeak = "懒惰和拖延往往是进步最大的敌人。"
    ),

    Exercise(
        id = "u121_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这份 银行 业务 需要 本人 携带 身份证 办理",
        targetPinyin = "Zhèfèn yínháng yèwù xūyào běnrén xiédài shēnfènzhèng bànlǐ",
        targetTranslation = "Urusan bank ini mengharuskan yang bersangkutan membawa kartu identitas sendiri.",
        sentenceWithBlank = "Urusan bank ini mengharuskan ________ membawa kartu identitas sendiri.",
        options = listOf("yang bersangkutan", "kerumunan", "pejalan kaki", "makan malam"),
        correctAnswer = "yang bersangkutan",
        audioToSpeak = "这份银行业务需要本人携带身份证办理。"
    ),

    Exercise(
        id = "u121_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keberanian membantu kita menaklukkan rasa takut di dalam hati.",
        targetHanzi = "恐惧 是 成功 的 最大 敌人",
        targetPinyin = "Kǒngjù shì chénggōng de zuìdà dírén",
        wordChips = listOf("恐惧:Kǒngjù", "是:shì", "成功:chénggōng", "的:de", "最大:zuìdà", "敌人:dírén"),
        correctAnswer = "恐惧,是,成功,的,最大,敌人",
        illustrationRes = 0,
        audioToSpeak = "恐惧是成功的最大敌人。"
    ),

    Exercise(
        id = "u121_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menurut pendapat saya pribadi, rencana ini sangat masuk akal.",
        targetHanzi = "我 本人 非常 赞同 这个 方案",
        targetPinyin = "Wǒ běnrén fēicháng zàntóng zhège fāng'àn",
        wordChips = listOf("我:Wǒ", "本人:běnrén", "非常:fēicháng", "赞同:zàntóng", "这个:zhège", "方案:fāng'àn"),
        correctAnswer = "我,本人,非常,赞同,这个,方案",
        audioToSpeak = "我本人非常赞同这个方案。"
    )
)
