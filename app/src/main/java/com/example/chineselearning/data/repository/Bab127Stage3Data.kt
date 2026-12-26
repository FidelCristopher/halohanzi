package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 127 (New HSK 5) — Stage 3: 群体, 摔, 提倡, 跳高
val bab127Stage3Part1Exercises = listOf(
    Exercise(
        id = "u127_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "群体",
        targetPinyin = "qúntǐ",
        targetTranslation = "kelompok / komunitas",
        correctAnswer = "kelompok / komunitas",
        audioToSpeak = "群体",
        pictureOptions = listOf(
            PictureOption("u127_s3_p1_q1_o_1", "kelompok / komunitas", "", R.drawable.art_two_friends, true),
            PictureOption("u127_s3_p1_q1_o_2", "satu orang", "", R.drawable.art_person_single, false),
            PictureOption("u127_s3_p1_q1_o_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u127_s3_p1_q1_o_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    Exercise(
        id = "u127_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摔",
        targetPinyin = "shuāi",
        targetTranslation = "terjatuh",
        correctAnswer = "terjatuh",
        audioToSpeak = "摔",
        pictureOptions = listOf(
            PictureOption("u127_s3_p1_q2_o_1", "terjatuh", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u127_s3_p1_q2_o_2", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u127_s3_p1_q2_o_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u127_s3_p1_q2_o_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),

    Exercise(
        id = "u127_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s3_p1_q3_1", "群体", "qúntǐ", "kelompok / komunitas"),
            MatchPairItem("u127_s3_p1_q3_2", "摔", "shuāi", "terjatuh"),
            MatchPairItem("u127_s3_p1_q3_3", "社区", "shèqū", "komunitas"),
            MatchPairItem("u127_s3_p1_q3_4", "防滑", "fánghuá", "antiselip")
        )
    ),

    Exercise(
        id = "u127_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelompok / komunitas",
        sentenceWithBlank = "群体 (________)",
        targetHanzi = "群体",
        targetPinyin = "qúntǐ",
        correctAnswer = "qunti",
        keyboardKeys = listOf("q", "u", "n", "t", "i", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "群体"
    ),

    Exercise(
        id = "u127_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terjatuh",
        sentenceWithBlank = "摔 (________)",
        targetHanzi = "摔",
        targetPinyin = "shuāi",
        correctAnswer = "shuai",
        keyboardKeys = listOf("s", "h", "u", "a", "i", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "摔"
    ),

    Exercise(
        id = "u127_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 项 全民 健身 活动 吸引 了 不同 年龄 群体 参与",
        targetPinyin = "Zhè xiàng quánmín jiànshēn huódòng xīyǐn le bùtóng niánlíng qúntǐ cānyù",
        targetTranslation = "Kegiatan kebugaran masyarakat ini menarik partisipasi berbagai kelompok usia.",
        options = listOf(
            "Kegiatan kebugaran masyarakat ini menarik partisipasi berbagai kelompok usia.",
            "Pameran kerajinan lokal ini memajang karya terbaik dari dua puluh perajin.",
            "Program beasiswa baru ini membuka kesempatan belajar bagi mahasiswa berprestasi.",
            "Aplikasi kamus ini memudahkan pemula memahami urutan goresan karakter."
        ),
        correctAnswer = "Kegiatan kebugaran masyarakat ini menarik partisipasi berbagai kelompok usia.",
        audioToSpeak = "这项全民健身活动吸引了不同年龄群体参与。"
    ),

    Exercise(
        id = "u127_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨后 路面 湿滑 骑 自行车 拐弯 时 小心 别 摔 倒",
        targetPinyin = "Yǔhòu lùmiàn shīhuá qí zìxíngchē guǎiwān shí xiǎoxīn bié shuāi dǎo",
        targetTranslation = "Jalanan licin setelah hujan, saat berbelok naik sepeda hati-hati jangan sampai terjatuh.",
        options = listOf(
            "Jalanan licin setelah hujan, saat berbelok naik sepeda hati-hati jangan sampai terjatuh.",
            "Udara sore cukup sejuk, saat berolahraga di taman jangan lupa membawa air minum.",
            "Angin laut cukup kencang, saat berjalan di dermaga pegang topi dengan erat.",
            "Lalu lintas pagi cukup padat, saat menuju stasiun berangkatlah lebih awal."
        ),
        correctAnswer = "Jalanan licin setelah hujan, saat berbelok naik sepeda hati-hati jangan sampai terjatuh.",
        audioToSpeak = "雨后路面湿滑骑自行车拐弯时小心别摔倒。"
    ),

    Exercise(
        id = "u127_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小 宝宝 刚 学会 走路 虽然 偶尔 摔 倒 却 很快 爬起来",
        targetPinyin = "Xiǎo bǎobao gāng xuéhuì zǒulù suīrán ǒu'ěr shuāi dǎo què hěnkuài páqǐlái",
        targetTranslation = "Balita yang baru belajar berjalan meski sesekali terjatuh langsung bangkit kembali.",
        sentenceWithBlank = "Balita yang baru belajar berjalan meski sesekali ________ langsung bangkit kembali.",
        options = listOf("terjatuh", "melompat", "memotret", "melambai"),
        correctAnswer = "terjatuh",
        audioToSpeak = "小宝宝刚学会走路虽然偶尔摔倒却很快爬起来。"
    ),

    Exercise(
        id = "u127_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kelompok pehobi lari pagi di taman kota makin hari makin ramai.",
        targetHanzi = "公园 晨跑 群体 越来越 壮大",
        targetPinyin = "Gōngyuán chénpǎo qúntǐ yuèláiyuè zhuàngdà",
        wordChips = listOf("公园:Gōngyuán", "晨跑:chénpǎo", "群体:qúntǐ", "越来越:yuèláiyuè", "壮大:zhuàngdà"),
        correctAnswer = "公园,晨跑,群体,越来越,壮大",
        illustrationRes = 0,
        audioToSpeak = "公园晨跑群体越来越壮大。"
    ),

    Exercise(
        id = "u127_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hati-hati memegang cangkir keramik ini, jangan sampai jatuh pecah.",
        targetHanzi = "拿 稳 杯子 别 摔 碎 了",
        targetPinyin = "Ná wěn bēizi bié shuāi suì le",
        wordChips = listOf("拿:Ná", "稳:wěn", "杯子:bēizi", "别:bié", "摔:shuāi", "碎:suì", "了:le"),
        correctAnswer = "拿,稳,杯子,别,摔,碎,了",
        audioToSpeak = "拿稳杯子别摔碎了。"
    )
)

val bab127Stage3Part2Exercises = listOf(
    Exercise(
        id = "u127_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提倡",
        targetPinyin = "tíchàng",
        targetTranslation = "menganjurkan",
        correctAnswer = "menganjurkan",
        audioToSpeak = "提倡",
        pictureOptions = listOf(
            PictureOption("u127_s3_p2_q1_o_1", "menganjurkan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u127_s3_p2_q1_o_2", "belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u127_s3_p2_q1_o_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u127_s3_p2_q1_o_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u127_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跳高",
        targetPinyin = "tiàogāo",
        targetTranslation = "lompat tinggi",
        correctAnswer = "lompat tinggi",
        audioToSpeak = "跳高",
        pictureOptions = listOf(
            PictureOption("u127_s3_p2_q2_o_1", "lompat tinggi", "", R.drawable.art_pos_up, true),
            PictureOption("u127_s3_p2_q2_o_2", "ke bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u127_s3_p2_q2_o_3", "ke kiri", "", R.drawable.art_pos_left, false),
            PictureOption("u127_s3_p2_q2_o_4", "ke kanan", "", R.drawable.art_pos_right, false)
        )
    ),

    Exercise(
        id = "u127_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s3_p2_q3_1", "提倡", "tíchàng", "menganjurkan"),
            MatchPairItem("u127_s3_p2_q3_2", "跳高", "tiàogāo", "lompat tinggi"),
            MatchPairItem("u127_s3_p2_q3_3", "绿色", "lǜsè", "ramah lingkungan"),
            MatchPairItem("u127_s3_p2_q3_4", "横杆", "hénggān", "mistar lompat")
        )
    ),

    Exercise(
        id = "u127_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menganjurkan",
        sentenceWithBlank = "提倡 (________)",
        targetHanzi = "提倡",
        targetPinyin = "tíchàng",
        correctAnswer = "tichang",
        keyboardKeys = listOf("t", "i", "c", "h", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "提倡"
    ),

    Exercise(
        id = "u127_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lompat tinggi",
        sentenceWithBlank = "跳高 (________)",
        targetHanzi = "跳高",
        targetPinyin = "tiàogāo",
        correctAnswer = "tiaogao",
        keyboardKeys = listOf("t", "i", "a", "o", "g", "e", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "跳高"
    ),

    Exercise(
        id = "u127_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "社会 积极 提倡 绿色 出行 和 每天 坚持 体育 锻炼",
        targetPinyin = "Shèhuì jījí tíchàng lǜsè chūxíng hé měitiān jiānchí tǐyù duànliàn",
        targetTranslation = "Masyarakat aktif menganjurkan perjalanan ramah lingkungan dan rutin berolahraga setiap hari.",
        options = listOf(
            "Masyarakat aktif menganjurkan perjalanan ramah lingkungan dan rutin berolahraga setiap hari.",
            "Sekolah menyediakan berbagai pilihan kegiatan ekstrakurikuler seni dan musik.",
            "Perusahaan memberikan penghargaan tahunan kepada tim dengan inovasi terbaik.",
            "Perpustakaan memperpanjang jam operasional hingga malam selama musim ujian."
        ),
        correctAnswer = "Masyarakat aktif menganjurkan perjalanan ramah lingkungan dan rutin berolahraga setiap hari.",
        audioToSpeak = "社会积极提倡绿色出行和每天坚持体育锻炼。"
    ),

    Exercise(
        id = "u127_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 校 运会 跳高 决赛 中 他 轻盈 地 跃过 了 新 高度",
        targetPinyin = "Zài xiào yùnhuì tiàogāo juésài zhōng tā qīngyíng de yuèguò le xīn gāodù",
        targetTranslation = "Pada final lompat tinggi pekan olahraga sekolah, ia melompati ketinggian baru dengan lincah.",
        options = listOf(
            "Pada final lompat tinggi pekan olahraga sekolah, ia melompati ketinggian baru dengan lincah.",
            "Pada babak penyisihan renang gaya dada, ia mencatat waktu tercepat di kelompoknya.",
            "Pada sesi latihan pagi di lapangan, seluruh siswa melakukan peregangan bersama.",
            "Pada upacara penutupan kejuaraan, kepala sekolah menyerahkan piala bergilir."
        ),
        correctAnswer = "Pada final lompat tinggi pekan olahraga sekolah, ia melompati ketinggian baru dengan lincah.",
        audioToSpeak = "在校运会跳高决赛中他轻盈地跃过了新高度。"
    ),

    Exercise(
        id = "u127_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 提倡 勤俭 节约 反对 任何 形式 的 食物 浪费",
        targetPinyin = "Wǒmen tíchàng qínjiǎn jiéyuē fǎnduì rènhé xíngshì de shíwù làngfèi",
        targetTranslation = "Kita menganjurkan hidup hemat dan menolak segala bentuk pemborosan makanan.",
        sentenceWithBlank = "Kita ________ hidup hemat dan menolak segala bentuk pemborosan makanan.",
        options = listOf("menganjurkan", "menggelengkan", "menabrak", "menangkap"),
        correctAnswer = "menganjurkan",
        audioToSpeak = "我们提倡勤俭节约反对任何形式的食物浪费。"
    ),

    Exercise(
        id = "u127_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak laki-laki sangat berbakat dalam cabang atletik lompat tinggi.",
        targetHanzi = "哥哥 是 学校 跳高 队 的 主力",
        targetPinyin = "Gēge shì xuéxiào tiàogāo duì de zhǔlì",
        wordChips = listOf("哥哥:Gēge", "是:shì", "学校:xuéxiào", "跳高:tiàogāo", "队:duì", "的:de", "主力:zhǔlì"),
        correctAnswer = "哥哥,是,学校,跳高,队,的,主力",
        illustrationRes = 0,
        audioToSpeak = "哥哥是学校跳高队的主力。"
    ),

    Exercise(
        id = "u127_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komunitas kami menganjurkan gaya hidup sehat dan aktif bergerak.",
        targetHanzi = "社区 提倡 健康 积极 的 生活 方式",
        targetPinyin = "Shèqū tíchàng jiànkāng jījí de shēnghuó fāngshì",
        wordChips = listOf("社区:Shèqū", "提倡:tíchàng", "健康:jiànkāng", "积极:jījí", "的:de", "生活:shēnghuó", "方式:fāngshì"),
        correctAnswer = "社区,提倡,健康,积极,的,生活,方式",
        audioToSpeak = "社区提倡健康积极的生活方式。"
    )
)
