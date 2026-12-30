package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 231 - Stage 1: Pelabuhan, Penerbangan & Truk
 * Kosakata: 港口 (gǎngkǒu), 航空 (hángkōng), 货车 (huòchē)
 */

val bab231Stage1Part1Exercises = listOf(
    Exercise(
        id = "u231_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座港口每天都有很多货船",
        targetPinyin = "Zhèzuò gǎngkǒu měitiān dōu yǒu hěnduō huòchuán",
        targetTranslation = "Pelabuhan ini setiap hari kedatangan banyak kapal barang.",
        dialogueSpeakerText = "现在航空物流越来越方便了",
        dialogueSpeakerPinyin = "Xiànzài hángkōng wùliú yuèláiyuè fāngbiàn le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("货船:huòchuán", "港口:gǎngkǒu", "每天:měitiān", "都:dōu", "很多:hěnduō", "这座:Zhèzuò", "有:yǒu"),
        correctAnswer = "这座,港口,每天,都,有,很多,货船",
        audioToSpeak = "这座港口每天都有很多货船。"
    ),
    Exercise(
        id = "u231_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在航空物流越来越方便了",
        targetPinyin = "Xiànzài hángkōng wùliú yuèláiyuè fāngbiàn le",
        targetTranslation = "Sekarang logistik penerbangan semakin praktis.",
        dialogueSpeakerText = "这座港口每天都有很多货船",
        dialogueSpeakerPinyin = "Zhèzuò gǎngkǒu měitiān dōu yǒu hěnduō huòchuán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "航空:hángkōng", "现在:Xiànzài", "越来越:yuèláiyuè", "方便:fāngbiàn", "物流:wùliú"),
        correctAnswer = "现在,航空,物流,越来越,方便,了",
        audioToSpeak = "现在航空物流越来越方便了。"
    ),
    Exercise(
        id = "u231_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座港口每天都有很多货船",
        targetPinyin = "Zhèzuò gǎngkǒu měitiān dōu yǒu hěnduō huòchuán",
        targetTranslation = "Pelabuhan ini setiap hari kedatangan banyak kapal barang.",
        sentenceWithBlank = "____ 港口 每天 都 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "货船:huòchuán", "港口:gǎngkǒu", "每天:měitiān"),
        correctAnswer = "这座,货船",
        audioToSpeak = "这座港口每天都有很多货船。"
    ),
    Exercise(
        id = "u231_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在航空物流越来越方便了",
        targetPinyin = "Xiànzài hángkōng wùliú yuèláiyuè fāngbiàn le",
        targetTranslation = "Sekarang logistik penerbangan semakin praktis.",
        sentenceWithBlank = "____ 航空 物流 越来越 方便 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "了:le", "航空:hángkōng", "越来越:yuèláiyuè"),
        correctAnswer = "现在,了",
        audioToSpeak = "现在航空物流越来越方便了。"
    ),
    Exercise(
        id = "u231_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s1_p1_p1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u231_s1_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u231_s1_p1_p1_1", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s1_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u231_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s1_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u231_s1_p1_p2_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u231_s1_p1_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u231_s1_p1_p2_1", "penerbangan", "", R.drawable.art_tour_airport, true)
        )
    ),
    Exercise(
        id = "u231_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "货车",
        targetPinyin = "huòchē",
        targetTranslation = "truk barang",
        correctAnswer = "truk barang",
        audioToSpeak = "货车",
        pictureOptions = listOf(
            PictureOption("u231_s1_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u231_s1_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u231_s1_p1_q3_pc1_opt3", "truk barang", "", R.drawable.art_shop_mall, true),
            PictureOption("u231_s1_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u231_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便捷",
        targetPinyin = "biànjié",
        targetTranslation = "praktis dan cepat",
        correctAnswer = "praktis dan cepat",
        audioToSpeak = "便捷",
        pictureOptions = listOf(
            PictureOption("u231_s1_p1_q3_pc2_opt2", "praktis dan cepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u231_s1_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u231_s1_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u231_s1_p1_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u231_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s1_p1_q3_1", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s1_p1_q3_2", "航空", "hángkōng", "penerbangan"),
            MatchPairItem("u231_s1_p1_q3_3", "货车", "huòchē", "truk barang"),
            MatchPairItem("u231_s1_p1_q3_4", "便捷", "biànjié", "praktis dan cepat")
        )
    ),
    Exercise(
        id = "u231_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelabuhan",
        sentenceWithBlank = "港口 (________)",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        correctAnswer = "gangkou",
        keyboardKeys = listOf("g", "a", "n", "k", "o", "u", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "港口"
    ),
    Exercise(
        id = "u231_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penerbangan",
        sentenceWithBlank = "航空 (________)",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        correctAnswer = "hangkong",
        keyboardKeys = listOf("h", "a", "n", "g", "k", "o", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "航空"
    ),
    Exercise(
        id = "u231_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 港口 每天 都 有 很多 货船",
        targetPinyin = "Zhèzuò gǎngkǒu měitiān dōu yǒu hěnduō huòchuán",
        targetTranslation = "Pelabuhan ini setiap hari kedatangan banyak kapal barang.",
        options = listOf(
            "Pelabuhan ini setiap hari kedatangan banyak kapal barang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pelabuhan ini setiap hari kedatangan banyak kapal barang.",
        audioToSpeak = "这座港口每天都有很多货船。"
    ),
    Exercise(
        id = "u231_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 航空 物流 越来越 方便 了",
        targetPinyin = "Xiànzài hángkōng wùliú yuèláiyuè fāngbiàn le",
        targetTranslation = "Sekarang logistik penerbangan semakin praktis.",
        options = listOf(
            "Sekarang logistik penerbangan semakin praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang logistik penerbangan semakin praktis.",
        audioToSpeak = "现在航空物流越来越方便了。"
    ),
    Exercise(
        id = "u231_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这座 港口 每天 都 有 很多 货船",
        targetPinyin = "Zhèzuò gǎngkǒu měitiān dōu yǒu hěnduō huòchuán",
        targetTranslation = "Pelabuhan ini setiap hari kedatangan banyak kapal barang.",
        sentenceWithBlank = "________ ini setiap hari kedatangan banyak kapal barang.",
        options = listOf("praktis dan cepat", "truk barang", "pelabuhan", "penerbangan"),
        correctAnswer = "pelabuhan",
        audioToSpeak = "这座港口每天都有很多货船。"
    ),
    Exercise(
        id = "u231_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelabuhan ini setiap hari kedatangan banyak kapal barang.",
        targetHanzi = "这座 港口 每天 都 有 很多 货船",
        targetPinyin = "Zhèzuò gǎngkǒu měitiān dōu yǒu hěnduō huòchuán",
        wordChips = listOf("货船:huòchuán", "港口:gǎngkǒu", "每天:měitiān", "都:dōu", "很多:hěnduō", "这座:Zhèzuò", "有:yǒu"),
        correctAnswer = "这座,港口,每天,都,有,很多,货船",
        illustrationRes = 0,
        audioToSpeak = "这座港口每天都有很多货船。"
    ),
    Exercise(
        id = "u231_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sekarang logistik penerbangan semakin praktis.",
        targetHanzi = "现在 航空 物流 越来越 方便 了",
        targetPinyin = "Xiànzài hángkōng wùliú yuèláiyuè fāngbiàn le",
        wordChips = listOf("了:le", "航空:hángkōng", "现在:Xiànzài", "越来越:yuèláiyuè", "方便:fāngbiàn", "物流:wùliú"),
        correctAnswer = "现在,航空,物流,越来越,方便,了",
        audioToSpeak = "现在航空物流越来越方便了。"
    )
)

val bab231Stage1Part2Exercises = listOf(
    Exercise(
        id = "u231_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s1_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u231_s1_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u231_s1_p2_p1_1", "penerbangan", "", R.drawable.art_tour_airport, true),
            PictureOption("u231_s1_p2_p1_2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u231_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "货车",
        targetPinyin = "huòchē",
        targetTranslation = "truk barang",
        correctAnswer = "truk barang",
        audioToSpeak = "货车",
        pictureOptions = listOf(
            PictureOption("u231_s1_p2_p2_1", "truk barang", "", R.drawable.art_shop_mall, true),
            PictureOption("u231_s1_p2_p2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u231_s1_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u231_s1_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u231_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s1_p2_q3_pc1_opt4", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s1_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u231_s1_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u231_s1_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u231_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便捷",
        targetPinyin = "biànjié",
        targetTranslation = "praktis dan cepat",
        correctAnswer = "praktis dan cepat",
        audioToSpeak = "便捷",
        pictureOptions = listOf(
            PictureOption("u231_s1_p2_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u231_s1_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u231_s1_p2_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u231_s1_p2_q3_pc2_opt2", "praktis dan cepat", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u231_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s1_p2_q3_1", "航空", "hángkōng", "penerbangan"),
            MatchPairItem("u231_s1_p2_q3_2", "货车", "huòchē", "truk barang"),
            MatchPairItem("u231_s1_p2_q3_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s1_p2_q3_4", "便捷", "biànjié", "praktis dan cepat")
        )
    ),
    Exercise(
        id = "u231_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penerbangan",
        sentenceWithBlank = "航空 (________)",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        correctAnswer = "hangkong",
        keyboardKeys = listOf("h", "a", "n", "g", "k", "o", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "航空"
    ),
    Exercise(
        id = "u231_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "truk barang",
        sentenceWithBlank = "货车 (________)",
        targetHanzi = "货车",
        targetPinyin = "huòchē",
        correctAnswer = "huoche",
        keyboardKeys = listOf("h", "u", "o", "c", "e", "a", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "货车"
    ),
    Exercise(
        id = "u231_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 辆 货车 正 往 港口 开 去",
        targetPinyin = "Nà liàng huòchē zhèng wǎng gǎngkǒu kāi qù",
        targetTranslation = "Truk barang itu sedang melaju menuju pelabuhan.",
        options = listOf(
            "Truk barang itu sedang melaju menuju pelabuhan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Truk barang itu sedang melaju menuju pelabuhan.",
        audioToSpeak = "那辆货车正往港口开去。"
    ),
    Exercise(
        id = "u231_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 在 一家 航空 公司 工作",
        targetPinyin = "Tā zài yìjiā hángkōng gōngsī gōngzuò",
        targetTranslation = "Dia bekerja di sebuah perusahaan penerbangan.",
        options = listOf(
            "Dia bekerja di sebuah perusahaan penerbangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia bekerja di sebuah perusahaan penerbangan.",
        audioToSpeak = "他在一家航空公司工作。"
    ),
    Exercise(
        id = "u231_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "那 辆 货车 正 往 港口 开 去",
        targetPinyin = "Nà liàng huòchē zhèng wǎng gǎngkǒu kāi qù",
        targetTranslation = "Truk barang itu sedang melaju menuju pelabuhan.",
        sentenceWithBlank = "Arti dari 「航空」 adalah ________.",
        options = listOf("pelabuhan", "penerbangan", "truk barang", "praktis dan cepat"),
        correctAnswer = "penerbangan",
        audioToSpeak = "那辆货车正往港口开去。"
    ),
    Exercise(
        id = "u231_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Truk barang itu sedang melaju menuju pelabuhan.",
        targetHanzi = "那 辆 货车 正 往 港口 开 去",
        targetPinyin = "Nà liàng huòchē zhèng wǎng gǎngkǒu kāi qù",
        wordChips = listOf("辆:liàng", "货车:huòchē", "那:Nà", "开:kāi", "港口:gǎngkǒu", "去:qù", "正:zhèng", "往:wǎng"),
        correctAnswer = "那,辆,货车,正,往,港口,开,去",
        illustrationRes = 0,
        audioToSpeak = "那辆货车正往港口开去。"
    ),
    Exercise(
        id = "u231_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia bekerja di sebuah perusahaan penerbangan.",
        targetHanzi = "他 在 一家 航空 公司 工作",
        targetPinyin = "Tā zài yìjiā hángkōng gōngsī gōngzuò",
        wordChips = listOf("他:Tā", "公司:gōngsī", "一家:yìjiā", "在:zài", "工作:gōngzuò", "航空:hángkōng"),
        correctAnswer = "他,在,一家,航空,公司,工作",
        audioToSpeak = "他在一家航空公司工作。"
    )
)
