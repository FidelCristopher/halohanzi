package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 269 - Stage 6: Terhubung, Selisih & Tidak Langsung
 * Kosakata: 相连 (xiānglián), 相差 (xiāngchà), 间接 (jiànjiē)
 */

val bab269Stage6Part1Exercises = listOf(
    Exercise(
        id = "u269_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相连",
        targetPinyin = "xiānglián",
        targetTranslation = "saling terhubung",
        correctAnswer = "saling terhubung",
        audioToSpeak = "相连",
        pictureOptions = listOf(
            PictureOption("u269_s6_p1_p1_1", "saling terhubung", "", R.drawable.art_two_friends, true),
            PictureOption("u269_s6_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u269_s6_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u269_s6_p1_p1_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u269_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相差",
        targetPinyin = "xiāngchà",
        targetTranslation = "berselisih / berbeda",
        correctAnswer = "berselisih / berbeda",
        audioToSpeak = "相差",
        pictureOptions = listOf(
            PictureOption("u269_s6_p1_p2_1", "berselisih / berbeda", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u269_s6_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u269_s6_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u269_s6_p1_p2_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u269_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s6_p1_q3_1", "相连", "xiānglián", "saling terhubung"),
            MatchPairItem("u269_s6_p1_q3_2", "相差", "xiāngchà", "berselisih / berbeda"),
            MatchPairItem("u269_s6_p1_q3_3", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s6_p1_q3_4", "常年", "chángnián", "sepanjang tahun")
        )
    ),
    Exercise(
        id = "u269_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saling terhubung",
        sentenceWithBlank = "相连 (________)",
        targetHanzi = "相连",
        targetPinyin = "xiānglián",
        correctAnswer = "xianglian",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "l", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "相连"
    ),
    Exercise(
        id = "u269_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berselisih / berbeda",
        sentenceWithBlank = "相差 (________)",
        targetHanzi = "相差",
        targetPinyin = "xiāngchà",
        correctAnswer = "xiangcha",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "h", "e", "o", "u", "b", "d"),
        audioToSpeak = "相差"
    ),
    Exercise(
        id = "u269_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 两栋 教学楼 通过 空中 走廊 彼此 相连",
        targetPinyin = "Zhè liǎngdòng jiàoxuélóu tōngguò kōngzhōng zǒuláng bǐcǐ xiānglián",
        targetTranslation = "Kedua gedung kelas ini saling terhubung lewat jembatan koridor.",
        options = listOf(
            "Kedua gedung kelas ini saling terhubung lewat jembatan koridor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kedua gedung kelas ini saling terhubung lewat jembatan koridor.",
        audioToSpeak = "这两栋教学楼通过空中走廊彼此相连。"
    ),
    Exercise(
        id = "u269_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我和 妹妹 年龄 相差 三岁 感情 非常 好",
        targetPinyin = "Wǒhé mèimei niánlíng xiāngchà sānsuì gǎnqíng fēicháng hǎo",
        targetTranslation = "Usia saya dan adik berselisih tiga tahun, hubungan kami sangat akrab.",
        options = listOf(
            "Usia saya dan adik berselisih tiga tahun, hubungan kami sangat akrab.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Usia saya dan adik berselisih tiga tahun, hubungan kami sangat akrab.",
        audioToSpeak = "我和妹妹年龄相差三岁感情非常好。"
    ),
    Exercise(
        id = "u269_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 两栋 教学楼 通过 空中 走廊 彼此 相连",
        targetPinyin = "Zhè liǎngdòng jiàoxuélóu tōngguò kōngzhōng zǒuláng bǐcǐ xiānglián",
        targetTranslation = "Kedua gedung kelas ini saling terhubung lewat jembatan koridor.",
        sentenceWithBlank = "Kedua gedung kelas ini saling terhubung lewat jembatan koridor. (arti 相连 = ________)",
        options = listOf("saling terhubung", "masa kini", "sepanjang tahun", "berlanjut"),
        correctAnswer = "saling terhubung",
        audioToSpeak = "这两栋教学楼通过空中走廊彼此相连。"
    ),
    Exercise(
        id = "u269_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua gedung kelas ini saling terhubung lewat jembatan koridor.",
        targetHanzi = "这 两栋 教学楼 通过 空中 走廊 彼此 相连",
        targetPinyin = "Zhè liǎngdòng jiàoxuélóu tōngguò kōngzhōng zǒuláng bǐcǐ xiānglián",
        wordChips = listOf("这:Zhè", "两栋:liǎngdòng", "教学楼:jiàoxuélóu", "通过:tōngguò", "空中:kōngzhōng", "走廊:zǒuláng", "彼此:bǐcǐ", "相连:xiānglián"),
        correctAnswer = "这,两栋,教学楼,通过,空中,走廊,彼此,相连",
        illustrationRes = 0,
        audioToSpeak = "这两栋教学楼通过空中走廊彼此相连。"
    ),
    Exercise(
        id = "u269_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Usia saya dan adik berselisih tiga tahun, hubungan kami sangat akrab.",
        targetHanzi = "我和 妹妹 年龄 相差 三岁 感情 非常 好",
        targetPinyin = "Wǒhé mèimei niánlíng xiāngchà sānsuì gǎnqíng fēicháng hǎo",
        wordChips = listOf("我和:Wǒhé", "妹妹:mèimei", "年龄:niánlíng", "相差:xiāngchà", "三岁:sānsuì", "感情:gǎnqíng", "非常:fēicháng", "好:hǎo"),
        correctAnswer = "我和,妹妹,年龄,相差,三岁,感情,非常,好",
        audioToSpeak = "我和妹妹年龄相差三岁感情非常好。"
    )
)

val bab269Stage6Part2Exercises = listOf(
    Exercise(
        id = "u269_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相差",
        targetPinyin = "xiāngchà",
        targetTranslation = "berselisih / berbeda",
        correctAnswer = "berselisih / berbeda",
        audioToSpeak = "相差",
        pictureOptions = listOf(
            PictureOption("u269_s6_p2_p1_1", "berselisih / berbeda", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u269_s6_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u269_s6_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u269_s6_p2_p1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u269_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "间接",
        targetPinyin = "jiànjiē",
        targetTranslation = "tidak langsung",
        correctAnswer = "tidak langsung",
        audioToSpeak = "间接",
        pictureOptions = listOf(
            PictureOption("u269_s6_p2_p2_1", "tidak langsung", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u269_s6_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u269_s6_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u269_s6_p2_p2_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u269_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s6_p2_q3_1", "相差", "xiāngchà", "berselisih / berbeda"),
            MatchPairItem("u269_s6_p2_q3_2", "间接", "jiànjiē", "tidak langsung"),
            MatchPairItem("u269_s6_p2_q3_3", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s6_p2_q3_4", "常年", "chángnián", "sepanjang tahun")
        )
    ),
    Exercise(
        id = "u269_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berselisih / berbeda",
        sentenceWithBlank = "相差 (________)",
        targetHanzi = "相差",
        targetPinyin = "xiāngchà",
        correctAnswer = "xiangcha",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "h", "e", "o", "u", "b", "d"),
        audioToSpeak = "相差"
    ),
    Exercise(
        id = "u269_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak langsung",
        sentenceWithBlank = "间接 (________)",
        targetHanzi = "间接",
        targetPinyin = "jiànjiē",
        correctAnswer = "jianjie",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "间接"
    ),
    Exercise(
        id = "u269_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 两款 手机 价格 相差 不大 功能 各有优势",
        targetPinyin = "Zhè liǎngkuǎn shǒujī jiàgé xiāngchà búdà gōngnéng gèyǒuyōushì",
        targetTranslation = "Harga kedua ponsel ini tidak berselisih jauh, fiturnya punya keunggulan masing-masing.",
        options = listOf(
            "Harga kedua ponsel ini tidak berselisih jauh, fiturnya punya keunggulan masing-masing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harga kedua ponsel ini tidak berselisih jauh, fiturnya punya keunggulan masing-masing.",
        audioToSpeak = "这两款手机价格相差不大功能各有优势。"
    ),
    Exercise(
        id = "u269_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "熬夜 会 间接 影响 第二天 的 工作 专注力",
        targetPinyin = "Áoyè huì jiànjiē yǐngxiǎng dì'èrtiān de gōngzuò zhuānzhùlì",
        targetTranslation = "Begadang secara tidak langsung memengaruhi fokus kerja keesokan harinya.",
        options = listOf(
            "Begadang secara tidak langsung memengaruhi fokus kerja keesokan harinya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Begadang secara tidak langsung memengaruhi fokus kerja keesokan harinya.",
        audioToSpeak = "熬夜会间接影响第二天的工作专注力。"
    ),
    Exercise(
        id = "u269_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 两款 手机 价格 相差 不大 功能 各有优势",
        targetPinyin = "Zhè liǎngkuǎn shǒujī jiàgé xiāngchà búdà gōngnéng gèyǒuyōushì",
        targetTranslation = "Harga kedua ponsel ini tidak berselisih jauh, fiturnya punya keunggulan masing-masing.",
        sentenceWithBlank = "Harga kedua ponsel ini tidak berselisih jauh, fiturnya punya keunggulan masing-masing. (arti 相差 = ________)",
        options = listOf("berselisih", "masa kini", "sepanjang tahun", "berlanjut"),
        correctAnswer = "berselisih",
        audioToSpeak = "这两款手机价格相差不大功能各有优势。"
    ),
    Exercise(
        id = "u269_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harga kedua ponsel ini tidak berselisih jauh, fiturnya punya keunggulan masing-masing.",
        targetHanzi = "这 两款 手机 价格 相差 不大 功能 各有优势",
        targetPinyin = "Zhè liǎngkuǎn shǒujī jiàgé xiāngchà búdà gōngnéng gèyǒuyōushì",
        wordChips = listOf("这:Zhè", "两款:liǎngkuǎn", "手机:shǒujī", "价格:jiàgé", "相差:xiāngchà", "不大:búdà", "功能:gōngnéng", "各有优势:gèyǒuyōushì"),
        correctAnswer = "这,两款,手机,价格,相差,不大,功能,各有优势",
        illustrationRes = 0,
        audioToSpeak = "这两款手机价格相差不大功能各有优势。"
    ),
    Exercise(
        id = "u269_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Begadang secara tidak langsung memengaruhi fokus kerja keesokan harinya.",
        targetHanzi = "熬夜 会 间接 影响 第二天 的 工作 专注力",
        targetPinyin = "Áoyè huì jiànjiē yǐngxiǎng dì'èrtiān de gōngzuò zhuānzhùlì",
        wordChips = listOf("熬夜:Áoyè", "会:huì", "间接:jiànjiē", "影响:yǐngxiǎng", "第二天:dì'èrtiān", "的:de", "工作:gōngzuò", "专注力:zhuānzhùlì"),
        correctAnswer = "熬夜,会,间接,影响,第二天,的,工作,专注力",
        audioToSpeak = "熬夜会间接影响第二天的工作专注力。"
    )
)
