package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab167Stage5Part1Exercises = listOf(
    Exercise(
        id = "u167_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行走",
        targetPinyin = "xíngzǒu",
        targetTranslation = "berjalan",
        correctAnswer = "berjalan",
        audioToSpeak = "行走",
        pictureOptions = listOf(
            PictureOption("u167_s5_p1_opt1_1", "berjalan", "", R.drawable.art_sport_running, true),
            PictureOption("u167_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u167_s5_p1_opt1_3", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u167_s5_p1_opt1_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u167_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运",
        targetPinyin = "yùn",
        targetTranslation = "mengangkut",
        correctAnswer = "mengangkut",
        audioToSpeak = "运",
        pictureOptions = listOf(
            PictureOption("u167_s5_p1_opt2_1", "mengangkut", "", R.drawable.art_trans_train, true),
            PictureOption("u167_s5_p1_opt2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u167_s5_p1_opt2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u167_s5_p1_opt2_4", "mandi", "", R.drawable.art_clean_bath, false)
        )
    ),

    Exercise(
        id = "u167_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s5_p1_m3_1", "行走", "xíngzǒu", "berjalan"),
            MatchPairItem("u167_s5_p1_m3_2", "运", "yùn", "mengangkut"),
            MatchPairItem("u167_s5_p1_m3_3", "运输", "yùnshū", "transportasi / pengangkutan"),
            MatchPairItem("u167_s5_p1_m3_4", "在线", "zàixiàn", "daring / online")
        )
    ),

    Exercise(
        id = "u167_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjalan",
        sentenceWithBlank = "行走 (________)",
        targetHanzi = "行走",
        targetPinyin = "xíngzǒu",
        correctAnswer = "xingzou",
        keyboardKeys = listOf("x", "i", "n", "g", "z", "o", "u", "y", "s", "h", "a", "e"),
        audioToSpeak = "行走"
    ),

    Exercise(
        id = "u167_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengangkut",
        sentenceWithBlank = "运 (________)",
        targetHanzi = "运",
        targetPinyin = "yùn",
        correctAnswer = "yun",
        keyboardKeys = listOf("y", "u", "n", "x", "i", "g", "z", "o", "s", "h", "a", "e"),
        audioToSpeak = "运"
    ),

    Exercise(
        id = "u167_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大雪 过后 路面 很 滑 ， 行走 时 要 格外 小心 。",
        targetPinyin = "Dàxuě guòhòu lùmiàn hěn huá , xíngzǒu shí yào géwài xiǎoxīn .",
        targetTranslation = "Setelah salju lebat, permukaan jalan sangat licin; berhati-hatilah saat berjalan.",
        correctAnswer = "Setelah salju lebat, permukaan jalan sangat licin; berhati-hatilah saat berjalan.",
        audioToSpeak = "大雪过后路面很滑，行走时要格外小心。",
        options = listOf(
            "Setelah salju lebat, permukaan jalan sangat licin; berhati-hatilah saat berjalan.",
            "Truk logistik itu mengangkut buah segar menuju pasar induk.",
            "Layanan pelanggan daring tersedia sepanjang hari untuk membantu penumpang.",
            "Sistem pengangkutan barang modern menggunakan pelacakan digital."
        )
    ),

    Exercise(
        id = "u167_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 批 救援 物资 已经 连夜 运 往 灾区 。",
        targetPinyin = "Zhè pī jiùyuán wùzī yǐjīng liányè yùn wǎng zāiqū .",
        targetTranslation = "Pasokan bantuan ini telah diangkut sepanjang malam menuju daerah bencana.",
        correctAnswer = "Pasokan bantuan ini telah diangkut sepanjang malam menuju daerah bencana.",
        illustrationRes = 0,
        audioToSpeak = "这批救援物资已经连夜运往灾区。",
        options = listOf(
            "Pasokan bantuan ini telah diangkut sepanjang malam menuju daerah bencana.",
            "Pejalan kaki diminta selalu berjalan di trotoar sebelah kanan.",
            "Anda dapat memilih kursi pesawat secara daring sebelum keberangkatan.",
            "Biaya transportasi laut lebih hemat untuk barang berukuran besar."
        )
    ),

    Exercise(
        id = "u167_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berjalan di jalan setapak pegunungan membuat hati terasa sangat tenang.",
        targetHanzi = "行走 在 山间 小路 上 ， 心情 格外 舒畅 。",
        targetPinyin = "Xíngzǒu zài shānjiān xiǎolù shàng , xīnqíng géwài shūchàng .",
        wordChips = listOf("行走:Xíngzǒu", "在:zài", "山间:shānjiān", "小路:xiǎolù", "上:shàng", "，:,", "心情:xīnqíng", "格外:géwài", "舒畅:shūchàng", "。:."),
        correctAnswer = "行走,在,山间,小路,上,，,心情,格外,舒畅,。",
        illustrationRes = 0,
        audioToSpeak = "行走在山间小路上，心情格外舒畅。"
    ),

    Exercise(
        id = "u167_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para pekerja sedang mengangkut kotak barang tersebut ke dalam gudang.",
        targetHanzi = "工人们 正在 把 这 批 货物 运 进 仓库 。",
        targetPinyin = "Gōngrénmen zhèngzài bǎ zhè pī huòwù yùn jìn cāngkù .",
        wordChips = listOf("工人们:Gōngrénmen", "正在:zhèngzài", "把:bǎ", "这:zhè", "批:pī", "货物:huòwù", "运:yùn", "进:jìn", "仓库:cāngkù", "。:."),
        correctAnswer = "工人们,正在,把,这,批,货物,运,进,仓库,。",
        audioToSpeak = "工人们正在把这批货物运进仓库。"
    ),

    Exercise(
        id = "u167_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah kaki pulih, ia akhirnya bisa berjalan sendiri tanpa tongkat.",
        targetHanzi = "腿伤 恢复 后 ， 他 终于 可以 独立 行走 了 。",
        targetPinyin = "Tuǐshāng huīfù hòu , tā zhōngyú kěyǐ dúlì xíngzǒu le .",
        wordChips = listOf("腿伤:Tuǐshāng", "恢复:huīfù", "后:hòu", "，:,", "他:tā", "终于:zhōngyú", "可以:kěyǐ", "独立:dúlì", "行走:xíngzǒu", "了:le", "。:."),
        correctAnswer = "腿伤,恢复,后,，,他,终于,可以,独立,行走,了,。",
        audioToSpeak = "腿伤恢复后，他终于可以独立行走了。"
    )
)

val bab167Stage5Part2Exercises = listOf(
    Exercise(
        id = "u167_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运输",
        targetPinyin = "yùnshū",
        targetTranslation = "transportasi / pengangkutan",
        correctAnswer = "transportasi / pengangkutan",
        audioToSpeak = "运输",
        pictureOptions = listOf(
            PictureOption("u167_s5_p2_opt1_1", "transportasi / pengangkutan", "", R.drawable.art_trans_car, true),
            PictureOption("u167_s5_p2_opt1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u167_s5_p2_opt1_3", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u167_s5_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u167_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在线",
        targetPinyin = "zàixiàn",
        targetTranslation = "daring / online",
        correctAnswer = "daring / online",
        audioToSpeak = "在线",
        pictureOptions = listOf(
            PictureOption("u167_s5_p2_opt2_1", "daring / online", "", R.drawable.art_digi_internet, true),
            PictureOption("u167_s5_p2_opt2_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u167_s5_p2_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u167_s5_p2_opt2_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u167_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s5_p2_m3_1", "运输", "yùnshū", "transportasi / pengangkutan"),
            MatchPairItem("u167_s5_p2_m3_2", "在线", "zàixiàn", "daring / online"),
            MatchPairItem("u167_s5_p2_m3_3", "行走", "xíngzǒu", "berjalan"),
            MatchPairItem("u167_s5_p2_m3_4", "运", "yùn", "mengangkut")
        )
    ),

    Exercise(
        id = "u167_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "transportasi / pengangkutan",
        sentenceWithBlank = "运输 (________)",
        targetHanzi = "运输",
        targetPinyin = "yùnshū",
        correctAnswer = "yunshu",
        keyboardKeys = listOf("y", "u", "n", "s", "h", "z", "a", "i", "x", "e", "g", "o"),
        audioToSpeak = "运输"
    ),

    Exercise(
        id = "u167_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daring / online",
        sentenceWithBlank = "在线 (________)",
        targetHanzi = "在线",
        targetPinyin = "zàixiàn",
        correctAnswer = "zaixian",
        keyboardKeys = listOf("z", "a", "i", "x", "n", "y", "u", "s", "h", "e", "g", "o"),
        audioToSpeak = "在线"
    ),

    Exercise(
        id = "u167_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冷链 运输 保证 了 新鲜 食材 的 品质 安全 。",
        targetPinyin = "Lěngliàn yùnshū bǎozhèng le xīnxiān shícái de pǐnzhì ānquán .",
        targetTranslation = "Pengangkutan rantai dingin menjamin keamanan kualitas bahan makanan segar.",
        correctAnswer = "Pengangkutan rantai dingin menjamin keamanan kualitas bahan makanan segar.",
        audioToSpeak = "冷链运输保证了新鲜食材的品质安全。",
        options = listOf(
            "Pengangkutan rantai dingin menjamin keamanan kualitas bahan makanan segar.",
            "Penumpang dapat mengubah jadwal tiket secara daring melalui aplikasi.",
            "Para pendaki berjalan perlahan menuruni lereng sebelum hari gelap.",
            "Perusahaan logistik mengangkut ribuan paket setiap hari."
        )
    ),

    Exercise(
        id = "u167_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 买 火车票 非常 方便 ， 直接 在线 选座 就行 。",
        targetPinyin = "Xiànzài mǎi huǒchēpiào fēicháng fāngbiàn , zhíjiē zàixiàn xuǎnzuò jiùxíng .",
        targetTranslation = "Sekarang membeli tiket kereta sangat praktis, cukup pilih kursi secara daring.",
        correctAnswer = "Sekarang membeli tiket kereta sangat praktis, cukup pilih kursi secara daring.",
        illustrationRes = 0,
        audioToSpeak = "现在买火车票非常方便，直接在线选座就行。",
        options = listOf(
            "Sekarang membeli tiket kereta sangat praktis, cukup pilih kursi secara daring.",
            "Sistem transportasi kereta api berperan penting dalam pengiriman barang.",
            "Setelah hujan reda, kami berjalan santai menuju pelabuhan.",
            "Kapal kontainer itu mengangkut berbagai produk industri ke luar negeri."
        )
    ),

    Exercise(
        id = "u167_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan ini bergerak di bidang transportasi udara dan logistik internasional.",
        targetHanzi = "这 家 公司 专门 负责 国际 航空 运输 。",
        targetPinyin = "Zhè jiā gōngsī zhuānmén fùzé guójì hángkōng yùnshū .",
        wordChips = listOf("这:Zhè", "家:jiā", "公司:gōngsī", "专门:zhuānmén", "负责:fùzé", "国际:guójì", "航空:hángkōng", "运输:yùnshū", "。:."),
        correctAnswer = "这,家,公司,专门,负责,国际,航空,运输,。",
        illustrationRes = 0,
        audioToSpeak = "这家公司专门负责国际航空运输。"
    ),

    Exercise(
        id = "u167_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ada pertanyaan tentang perjalanan, silakan hubungi layanan pelanggan daring kami.",
        targetHanzi = "如果 有 任何 疑问 ， 请 随时 咨询 在线 客服 。",
        targetPinyin = "Rúguǒ yǒu rènhé yíwèn , qǐng suíshí zīxún zàixiàn kèfú .",
        wordChips = listOf("如果:Rúguǒ", "有:yǒu", "任何:rènhé", "疑问:yíwèn", "，:,", "请:qǐng", "随时:suíshí", "咨询:zīxún", "在线:zàixiàn", "客服:kèfú", "。:."),
        correctAnswer = "如果,有,任何,疑问,，,请,随时,咨询,在线,客服,。",
        audioToSpeak = "如果有任何疑问，请随时咨询在线客服。"
    ),

    Exercise(
        id = "u167_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berkat transportasi modern dan layanan daring, perjalanan jauh kini semakin mudah.",
        targetHanzi = "有了 现代 运输 和 在线 服务 ， 长途 出行 更 轻松 。",
        targetPinyin = "Yǒule xiàndài yùnshū hé zàixiàn fúwù , chángtú chūxíng gèng qīngsōng .",
        wordChips = listOf("有了:Yǒule", "现代:xiàndài", "运输:yùnshū", "和:hé", "在线:zàixiàn", "服务:fúwù", "，:,", "长途:chángtú", "出行:chūxíng", "更:gèng", "轻松:qīngsōng", "。:."),
        correctAnswer = "有了,现代,运输,和,在线,服务,，,长途,出行,更,轻松,。",
        audioToSpeak = "有了现代运输和在线服务，长途出行更轻松。"
    )
)
