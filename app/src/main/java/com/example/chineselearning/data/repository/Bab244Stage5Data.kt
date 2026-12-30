package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 244 - Stage 5: Merusak, Cedera & Berlebihan
 * Kosakata: 损坏 (sǔnhuài), 损伤 (sǔnshāng), 夸张 (kuāzhāng)
 */

val bab244Stage5Part1Exercises = listOf(
    Exercise(
        id = "u244_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "借阅图书馆的书籍要爱护别损坏",
        targetPinyin = "Jièyuè túshūguǎn de shūjí yào àihù bié sǔnhuài",
        targetTranslation = "Buku yang dipinjam dari perpustakaan harus dijaga agar tidak rusak.",
        dialogueSpeakerText = "长时间戴耳机听大声音乐会损伤听力",
        dialogueSpeakerPinyin = "Chángshíjiān dàiěrjī tīng dàshēng yīnyuè huì sǔnshāng tīnglì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "别:bié", "要:yào", "爱护:àihù", "损坏:sǔnhuài", "书籍:shūjí", "借阅:Jièyuè", "图书馆:túshūguǎn"),
        correctAnswer = "借阅,图书馆,的,书籍,要,爱护,别,损坏",
        audioToSpeak = "借阅图书馆的书籍要爱护别损坏。"
    ),
    Exercise(
        id = "u244_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "长时间戴耳机听大声音乐会损伤听力",
        targetPinyin = "Chángshíjiān dàiěrjī tīng dàshēng yīnyuè huì sǔnshāng tīnglì",
        targetTranslation = "Memakai headset terlalu lama dengan volume keras dapat merusak pendengaran.",
        dialogueSpeakerText = "借阅图书馆的书籍要爱护别损坏",
        dialogueSpeakerPinyin = "Jièyuè túshūguǎn de shūjí yào àihù bié sǔnhuài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大声:dàshēng", "会:huì", "听力:tīnglì", "长时间:Chángshíjiān", "听:tīng", "戴耳机:dàiěrjī", "损伤:sǔnshāng", "音乐:yīnyuè"),
        correctAnswer = "长时间,戴耳机,听,大声,音乐,会,损伤,听力",
        audioToSpeak = "长时间戴耳机听大声音乐会损伤听力。"
    ),
    Exercise(
        id = "u244_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "借阅图书馆的书籍要爱护别损坏",
        targetPinyin = "Jièyuè túshūguǎn de shūjí yào àihù bié sǔnhuài",
        targetTranslation = "Buku yang dipinjam dari perpustakaan harus dijaga agar tidak rusak.",
        sentenceWithBlank = "____ 图书馆 的 书籍 要 爱护 别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("借阅:Jièyuè", "损坏:sǔnhuài", "的:de", "别:bié"),
        correctAnswer = "借阅,损坏",
        audioToSpeak = "借阅图书馆的书籍要爱护别损坏。"
    ),
    Exercise(
        id = "u244_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "长时间戴耳机听大声音乐会损伤听力",
        targetPinyin = "Chángshíjiān dàiěrjī tīng dàshēng yīnyuè huì sǔnshāng tīnglì",
        targetTranslation = "Memakai headset terlalu lama dengan volume keras dapat merusak pendengaran.",
        sentenceWithBlank = "____ 戴耳机 听 大声 音乐 会 损伤 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("长时间:Chángshíjiān", "听力:tīnglì", "大声:dàshēng", "会:huì"),
        correctAnswer = "长时间,听力",
        audioToSpeak = "长时间戴耳机听大声音乐会损伤听力。"
    ),
    Exercise(
        id = "u244_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "损坏",
        targetPinyin = "sǔnhuài",
        targetTranslation = "merusak / rusak",
        correctAnswer = "merusak / rusak",
        audioToSpeak = "损坏",
        pictureOptions = listOf(
            PictureOption("u244_s5_p1_p1_1", "merusak / rusak", "", R.drawable.art_mod_wrong, true),
            PictureOption("u244_s5_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u244_s5_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u244_s5_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u244_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "损伤",
        targetPinyin = "sǔnshāng",
        targetTranslation = "cedera / merusak fungsi",
        correctAnswer = "cedera / merusak fungsi",
        audioToSpeak = "损伤",
        pictureOptions = listOf(
            PictureOption("u244_s5_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u244_s5_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u244_s5_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u244_s5_p1_p2_1", "cedera / merusak fungsi", "", R.drawable.art_med_emergency, true)
        )
    ),
    Exercise(
        id = "u244_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s5_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u244_s5_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u244_s5_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u244_s5_p1_q3_pc1_opt4", "pabrikan / produsen", "", R.drawable.art_city_construction, true)
        )
    ),
    Exercise(
        id = "u244_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s5_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u244_s5_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u244_s5_p1_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u244_s5_p1_q3_pc2_opt2", "mendirikan usaha", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u244_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s5_p1_q3_1", "损坏", "sǔnhuài", "merusak / rusak"),
            MatchPairItem("u244_s5_p1_q3_2", "损伤", "sǔnshāng", "cedera / merusak fungsi"),
            MatchPairItem("u244_s5_p1_q3_3", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s5_p1_q3_4", "创办", "chuàngbàn", "mendirikan usaha")
        )
    ),
    Exercise(
        id = "u244_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merusak / rusak",
        sentenceWithBlank = "损坏 (________)",
        targetHanzi = "损坏",
        targetPinyin = "sǔnhuài",
        correctAnswer = "sunhuai",
        keyboardKeys = listOf("s", "u", "n", "h", "a", "i", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "损坏"
    ),
    Exercise(
        id = "u244_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cedera / merusak fungsi",
        sentenceWithBlank = "损伤 (________)",
        targetHanzi = "损伤",
        targetPinyin = "sǔnshāng",
        correctAnswer = "sunshang",
        keyboardKeys = listOf("s", "u", "n", "h", "a", "g", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "损伤"
    ),
    Exercise(
        id = "u244_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "借阅 图书馆 的 书籍 要 爱护 别 损坏",
        targetPinyin = "Jièyuè túshūguǎn de shūjí yào àihù bié sǔnhuài",
        targetTranslation = "Buku yang dipinjam dari perpustakaan harus dijaga agar tidak rusak.",
        options = listOf(
            "Buku yang dipinjam dari perpustakaan harus dijaga agar tidak rusak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku yang dipinjam dari perpustakaan harus dijaga agar tidak rusak.",
        audioToSpeak = "借阅图书馆的书籍要爱护别损坏。"
    ),
    Exercise(
        id = "u244_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长时间 戴耳机 听 大声 音乐 会 损伤 听力",
        targetPinyin = "Chángshíjiān dàiěrjī tīng dàshēng yīnyuè huì sǔnshāng tīnglì",
        targetTranslation = "Memakai headset terlalu lama dengan volume keras dapat merusak pendengaran.",
        options = listOf(
            "Memakai headset terlalu lama dengan volume keras dapat merusak pendengaran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Memakai headset terlalu lama dengan volume keras dapat merusak pendengaran.",
        audioToSpeak = "长时间戴耳机听大声音乐会损伤听力。"
    ),
    Exercise(
        id = "u244_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "借阅 图书馆 的 书籍 要 爱护 别 损坏",
        targetPinyin = "Jièyuè túshūguǎn de shūjí yào àihù bié sǔnhuài",
        targetTranslation = "Buku yang dipinjam dari perpustakaan harus dijaga agar tidak rusak.",
        sentenceWithBlank = "Arti dari 「损坏」 adalah ________.",
        options = listOf("merusak", "memperluas", "mendirikan usaha", "pabrikan"),
        correctAnswer = "merusak",
        audioToSpeak = "借阅图书馆的书籍要爱护别损坏。"
    ),
    Exercise(
        id = "u244_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku yang dipinjam dari perpustakaan harus dijaga agar tidak rusak.",
        targetHanzi = "借阅 图书馆 的 书籍 要 爱护 别 损坏",
        targetPinyin = "Jièyuè túshūguǎn de shūjí yào àihù bié sǔnhuài",
        wordChips = listOf("的:de", "别:bié", "要:yào", "爱护:àihù", "损坏:sǔnhuài", "书籍:shūjí", "借阅:Jièyuè", "图书馆:túshūguǎn"),
        correctAnswer = "借阅,图书馆,的,书籍,要,爱护,别,损坏",
        illustrationRes = 0,
        audioToSpeak = "借阅图书馆的书籍要爱护别损坏。"
    ),
    Exercise(
        id = "u244_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Memakai headset terlalu lama dengan volume keras dapat merusak pendengaran.",
        targetHanzi = "长时间 戴耳机 听 大声 音乐 会 损伤 听力",
        targetPinyin = "Chángshíjiān dàiěrjī tīng dàshēng yīnyuè huì sǔnshāng tīnglì",
        wordChips = listOf("大声:dàshēng", "会:huì", "听力:tīnglì", "长时间:Chángshíjiān", "听:tīng", "戴耳机:dàiěrjī", "损伤:sǔnshāng", "音乐:yīnyuè"),
        correctAnswer = "长时间,戴耳机,听,大声,音乐,会,损伤,听力",
        audioToSpeak = "长时间戴耳机听大声音乐会损伤听力。"
    )
)

val bab244Stage5Part2Exercises = listOf(
    Exercise(
        id = "u244_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "损伤",
        targetPinyin = "sǔnshāng",
        targetTranslation = "cedera / merusak fungsi",
        correctAnswer = "cedera / merusak fungsi",
        audioToSpeak = "损伤",
        pictureOptions = listOf(
            PictureOption("u244_s5_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u244_s5_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u244_s5_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u244_s5_p2_p1_1", "cedera / merusak fungsi", "", R.drawable.art_med_emergency, true)
        )
    ),
    Exercise(
        id = "u244_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夸张",
        targetPinyin = "kuāzhāng",
        targetTranslation = "berlebihan / lebay",
        correctAnswer = "berlebihan / lebay",
        audioToSpeak = "夸张",
        pictureOptions = listOf(
            PictureOption("u244_s5_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u244_s5_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u244_s5_p2_p2_1", "berlebihan / lebay", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u244_s5_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u244_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s5_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u244_s5_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u244_s5_p2_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u244_s5_p2_q3_pc1_opt4", "pabrikan / produsen", "", R.drawable.art_city_construction, true)
        )
    ),
    Exercise(
        id = "u244_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s5_p2_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u244_s5_p2_q3_pc2_opt2", "mendirikan usaha", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u244_s5_p2_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u244_s5_p2_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u244_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s5_p2_q3_1", "损伤", "sǔnshāng", "cedera / merusak fungsi"),
            MatchPairItem("u244_s5_p2_q3_2", "夸张", "kuāzhāng", "berlebihan / lebay"),
            MatchPairItem("u244_s5_p2_q3_3", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s5_p2_q3_4", "创办", "chuàngbàn", "mendirikan usaha")
        )
    ),
    Exercise(
        id = "u244_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cedera / merusak fungsi",
        sentenceWithBlank = "损伤 (________)",
        targetHanzi = "损伤",
        targetPinyin = "sǔnshāng",
        correctAnswer = "sunshang",
        keyboardKeys = listOf("s", "u", "n", "h", "a", "g", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "损伤"
    ),
    Exercise(
        id = "u244_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlebihan / lebay",
        sentenceWithBlank = "夸张 (________)",
        targetHanzi = "夸张",
        targetPinyin = "kuāzhāng",
        correctAnswer = "kuazhang",
        keyboardKeys = listOf("k", "u", "a", "z", "h", "n", "g", "e", "i", "o", "b", "d"),
        audioToSpeak = "夸张"
    ),
    Exercise(
        id = "u244_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 讲 故事 时的 表情 非常 夸张 有趣",
        targetPinyin = "Tā jiǎng gùshi shíde biǎoqíng fēicháng kuāzhāng yǒuqù",
        targetTranslation = "Ekspresinya saat bercerita sangat berlebihan dan lucu.",
        options = listOf(
            "Ekspresinya saat bercerita sangat berlebihan dan lucu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ekspresinya saat bercerita sangat berlebihan dan lucu.",
        audioToSpeak = "他讲故事时的表情非常夸张有趣。"
    ),
    Exercise(
        id = "u244_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "收货 时 请 检查 外包装 有没有 损坏",
        targetPinyin = "Shōuhuò shí qǐng jiǎnchá wàibāozhuāng yǒuméiyǒu sǔnhuài",
        targetTranslation = "Saat menerima barang, periksa apakah kemasan luarnya ada yang rusak.",
        options = listOf(
            "Saat menerima barang, periksa apakah kemasan luarnya ada yang rusak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menerima barang, periksa apakah kemasan luarnya ada yang rusak.",
        audioToSpeak = "收货时请检查外包装有没有损坏。"
    ),
    Exercise(
        id = "u244_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 讲 故事 时的 表情 非常 夸张 有趣",
        targetPinyin = "Tā jiǎng gùshi shíde biǎoqíng fēicháng kuāzhāng yǒuqù",
        targetTranslation = "Ekspresinya saat bercerita sangat berlebihan dan lucu.",
        sentenceWithBlank = "Arti dari 「损伤」 adalah ________.",
        options = listOf("pabrikan", "memperluas", "cedera", "mendirikan usaha"),
        correctAnswer = "cedera",
        audioToSpeak = "他讲故事时的表情非常夸张有趣。"
    ),
    Exercise(
        id = "u244_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ekspresinya saat bercerita sangat berlebihan dan lucu.",
        targetHanzi = "他 讲 故事 时的 表情 非常 夸张 有趣",
        targetPinyin = "Tā jiǎng gùshi shíde biǎoqíng fēicháng kuāzhāng yǒuqù",
        wordChips = listOf("时的:shíde", "他:Tā", "有趣:yǒuqù", "讲:jiǎng", "表情:biǎoqíng", "故事:gùshi", "非常:fēicháng", "夸张:kuāzhāng"),
        correctAnswer = "他,讲,故事,时的,表情,非常,夸张,有趣",
        illustrationRes = 0,
        audioToSpeak = "他讲故事时的表情非常夸张有趣。"
    ),
    Exercise(
        id = "u244_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat menerima barang, periksa apakah kemasan luarnya ada yang rusak.",
        targetHanzi = "收货 时 请 检查 外包装 有没有 损坏",
        targetPinyin = "Shōuhuò shí qǐng jiǎnchá wàibāozhuāng yǒuméiyǒu sǔnhuài",
        wordChips = listOf("时:shí", "外包装:wàibāozhuāng", "检查:jiǎnchá", "有没有:yǒuméiyǒu", "请:qǐng", "损坏:sǔnhuài", "收货:Shōuhuò"),
        correctAnswer = "收货,时,请,检查,外包装,有没有,损坏",
        audioToSpeak = "收货时请检查外包装有没有损坏。"
    )
)
