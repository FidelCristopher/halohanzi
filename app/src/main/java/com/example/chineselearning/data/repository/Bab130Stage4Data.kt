package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 130 (New HSK 5) — Stage 4: 宿舍, 吸管, 吸收, 享受
val bab130Stage4Part1Exercises = listOf(
    Exercise(
        id = "u130_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宿舍",
        targetPinyin = "sùshè",
        targetTranslation = "asrama",
        correctAnswer = "asrama",
        audioToSpeak = "宿舍",
        pictureOptions = listOf(
            PictureOption("u130_s4_p1_q1_o_1", "asrama", "", R.drawable.art_fam_room, true),
            PictureOption("u130_s4_p1_q1_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u130_s4_p1_q1_o_3", "belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u130_s4_p1_q1_o_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),

    Exercise(
        id = "u130_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸管",
        targetPinyin = "xīguǎn",
        targetTranslation = "sedotan",
        correctAnswer = "sedotan",
        audioToSpeak = "吸管",
        pictureOptions = listOf(
            PictureOption("u130_s4_p1_q2_o_1", "sedotan", "", R.drawable.art_food_cup, true),
            PictureOption("u130_s4_p1_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u130_s4_p1_q2_o_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u130_s4_p1_q2_o_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u130_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s4_p1_q3_1", "宿舍", "sùshè", "asrama"),
            MatchPairItem("u130_s4_p1_q3_2", "吸管", "xīguǎn", "sedotan"),
            MatchPairItem("u130_s4_p1_q3_3", "室友", "shìyǒu", "teman sekamar"),
            MatchPairItem("u130_s4_p1_q3_4", "环保", "huánbǎo", "ramah lingkungan")
        )
    ),

    Exercise(
        id = "u130_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asrama",
        sentenceWithBlank = "宿舍 (________)",
        targetHanzi = "宿舍",
        targetPinyin = "sùshè",
        correctAnswer = "sushe",
        keyboardKeys = listOf("s", "u", "h", "e", "a", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "宿舍"
    ),

    Exercise(
        id = "u130_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedotan",
        sentenceWithBlank = "吸管 (________)",
        targetHanzi = "吸管",
        targetPinyin = "xīguǎn",
        correctAnswer = "xiguan",
        keyboardKeys = listOf("x", "i", "g", "u", "a", "n", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "吸管"
    ),

    Exercise(
        id = "u130_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 宿舍 里 大家 约定 晚上 十一点 准时 熄灯 休息",
        targetPinyin = "Dàxué sùshè lǐ dàjiā yuēdìng wǎnshang shíyīdiǎn zhǔnshí xīdēng xiūxi",
        targetTranslation = "Di asrama universitas, semua sepakat mematikan lampu dan istirahat tepat pukul sebelas malam.",
        options = listOf(
            "Di asrama universitas, semua sepakat mematikan lampu dan istirahat tepat pukul sebelas malam.",
            "Di kantin sekolah, semua siswa mengantre tertib mengambil makan siang bergizi.",
            "Di taman lingkungan, warga berkumpul melakukan senam pagi setiap hari Minggu.",
            "Di klinik kampus, dokter melayani konsultasi kesehatan gratis bagi mahasiswa."
        ),
        correctAnswer = "Di asrama universitas, semua sepakat mematikan lampu dan istirahat tepat pukul sebelas malam.",
        audioToSpeak = "大学宿舍里大家约定晚上十一点准时熄灯休息。"
    ),

    Exercise(
        id = "u130_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 减少 塑料 污染 这 家 饮品店 改用 了 纸质 吸管",
        targetPinyin = "Wèile jiǎnshǎo sùliào wūrǎn zhè jiā yǐnpǐndiàn gǎiyòng le zhǐzhì xīguǎn",
        targetTranslation = "Demi mengurangi polusi plastik, kedai minuman ini beralih menggunakan sedotan kertas.",
        options = listOf(
            "Demi mengurangi polusi plastik, kedai minuman ini beralih menggunakan sedotan kertas.",
            "Demi menjaga kesegaran buah, supermarket ini mengatur suhu ruang penyimpanan secara otomatis.",
            "Demi mempermudah pengunjung, museum ini menyediakan panduan audio dalam lima bahasa.",
            "Demi meningkatkan keamanan, pengelola gedung menambah penerangan di seluruh koridor."
        ),
        correctAnswer = "Demi mengurangi polusi plastik, kedai minuman ini beralih menggunakan sedotan kertas.",
        audioToSpeak = "为了减少塑料污染这家饮品店改用了纸质吸管。"
    ),

    Exercise(
        id = "u130_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 宿舍 四 个 同学 每天 早上 都 一起 去 操场 晨跑",
        targetPinyin = "Wǒmen sùshè sì gè tóngxué měitiān zǎoshang dōu yìqǐ qù cāochǎng chénpǎo",
        targetTranslation = "Empat mahasiswa di asrama kami setiap pagi bersama-sama pergi lari pagi di lapangan.",
        sentenceWithBlank = "Empat mahasiswa di ________ kami setiap pagi bersama-sama pergi lari pagi di lapangan.",
        options = listOf("asrama", "sedotan", "nutrisi", "identitas"),
        correctAnswer = "asrama",
        audioToSpeak = "我们宿舍四个同学每天早上都一起去操场晨跑。"
    ),

    Exercise(
        id = "u130_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Boleh tolong beri saya satu sedotan kertas untuk jus jeruk ini?",
        targetHanzi = "请 给 我 一 根 环保 吸管",
        targetPinyin = "Qǐng gěi wǒ yì gēn huánbǎo xīguǎn",
        wordChips = listOf("请:Qǐng", "给:gěi", "我:wǒ", "一:yì", "根:gēn", "环保:huánbǎo", "吸管:xīguǎn"),
        correctAnswer = "请,给,我,一,根,环保,吸管",
        illustrationRes = 0,
        audioToSpeak = "请给我一根环保吸管。"
    ),

    Exercise(
        id = "u130_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asrama mahasiswa ini bersih, terang, dan dekat dengan perpustakaan.",
        targetHanzi = "学校 宿舍 干净 明亮 又 舒适",
        targetPinyin = "Xuéxiào sùshè gānjìng míngliàng yòu shūshì",
        wordChips = listOf("学校:Xuéxiào", "宿舍:sùshè", "干净:gānjìng", "明亮:míngliàng", "又:yòu", "舒适:shūshì"),
        correctAnswer = "学校,宿舍,干净,明亮,又,舒适",
        audioToSpeak = "学校宿舍干净明亮又舒适。"
    )
)

val bab130Stage4Part2Exercises = listOf(
    Exercise(
        id = "u130_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸收",
        targetPinyin = "xīshōu",
        targetTranslation = "menyerap",
        correctAnswer = "menyerap",
        audioToSpeak = "吸收",
        pictureOptions = listOf(
            PictureOption("u130_s4_p2_q1_o_1", "menyerap", "", R.drawable.art_nature_flower, true),
            PictureOption("u130_s4_p2_q1_o_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u130_s4_p2_q1_o_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u130_s4_p2_q1_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u130_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "享受",
        targetPinyin = "xiǎngshòu",
        targetTranslation = "menikmati",
        correctAnswer = "menikmati",
        audioToSpeak = "享受",
        pictureOptions = listOf(
            PictureOption("u130_s4_p2_q2_o_1", "menikmati", "", R.drawable.art_sun_morning, true),
            PictureOption("u130_s4_p2_q2_o_2", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u130_s4_p2_q2_o_3", "kamar rawat", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u130_s4_p2_q2_o_4", "sakit kepala", "", R.drawable.art_med_headache, false)
        )
    ),

    Exercise(
        id = "u130_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s4_p2_q3_1", "吸收", "xīshōu", "menyerap"),
            MatchPairItem("u130_s4_p2_q3_2", "享受", "xiǎngshòu", "menikmati"),
            MatchPairItem("u130_s4_p2_q3_3", "营养", "yíngyǎng", "nutrisi / gizi"),
            MatchPairItem("u130_s4_p2_q3_4", "阳光", "yángguāng", "sinar matahari")
        )
    ),

    Exercise(
        id = "u130_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyerap",
        sentenceWithBlank = "吸收 (________)",
        targetHanzi = "吸收",
        targetPinyin = "xīshōu",
        correctAnswer = "xishou",
        keyboardKeys = listOf("x", "i", "s", "h", "o", "u", "a", "e", "b", "d", "g", "j"),
        audioToSpeak = "吸收"
    ),

    Exercise(
        id = "u130_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menikmati",
        sentenceWithBlank = "享受 (________)",
        targetHanzi = "享受",
        targetPinyin = "xiǎngshòu",
        correctAnswer = "xiangshou",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "s", "h", "o", "u", "e", "b", "d"),
        audioToSpeak = "享受"
    ),

    Exercise(
        id = "u130_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "适当 晒 太阳 能 促进 人体 更好地 吸收 钙质",
        targetPinyin = "Shìdàng shài tàiyáng néng cùjìn réntǐ gènghǎode xīshōu gàizhì",
        targetTranslation = "Berjemur matahari secukupnya membantu tubuh manusia menyerap kalsium lebih baik.",
        options = listOf(
            "Berjemur matahari secukupnya membantu tubuh manusia menyerap kalsium lebih baik.",
            "Menyalakan lampu belajar terang membantu mata membaca teks kecil lebih nyaman.",
            "Menyimpan bahan kering di toples kaca membantu bumbu dapur awet lebih lama.",
            "Membawa payung lipat di musim hujan membantu perjalanan tetap lancar."
        ),
        correctAnswer = "Berjemur matahari secukupnya membantu tubuh manusia menyerap kalsium lebih baik.",
        audioToSpeak = "适当晒太阳能促进人体更好地吸收钙质。"
    ),

    Exercise(
        id = "u130_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 在 阳台 喝 杯 花茶 静静 享受 温暖 的 阳光",
        targetPinyin = "Zhōumò zài yángtái hē bēi huāchá jìngjìng xiǎngshòu wēnnuǎn de yángguāng",
        targetTranslation = "Akhir pekan minum secangkir teh bunga di balkon sambil tenang menikmati hangatnya matahari.",
        options = listOf(
            "Akhir pekan minum secangkir teh bunga di balkon sambil tenang menikmati hangatnya matahari.",
            "Hari kerja menyusun jadwal rapat di kantor sambil memeriksa laporan bulanan.",
            "Pagi hari menyiapkan bekal makan siang sehat di dapur sebelum berangkat.",
            "Malam hari mengulang kosakata baru di ruang baca sebelum beristirahat."
        ),
        correctAnswer = "Akhir pekan minum secangkir teh bunga di balkon sambil tenang menikmati hangatnya matahari.",
        audioToSpeak = "周末在阳台喝杯花茶静静享受温暖的阳光。"
    ),

    Exercise(
        id = "u130_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "绿色 植物 能 吸收 二氧化碳 并 释放 新鲜 氧气",
        targetPinyin = "Lǜsè zhíwù néng xīshōu èryǎnghuàtàn bìng shìfàng xīnxiān yǎngqì",
        targetTranslation = "Tanaman hijau dapat menyerap karbon dioksida dan melepaskan oksigen segar.",
        sentenceWithBlank = "Tanaman hijau dapat ________ karbon dioksida dan melepaskan oksigen segar.",
        options = listOf("menyerap", "mengelola", "memeras", "menikmati"),
        correctAnswer = "menyerap",
        audioToSpeak = "绿色植物能吸收二氧化碳并释放新鲜氧气。"
    ),

    Exercise(
        id = "u130_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mari kita nikmati proses belajar dan berolahraga setiap hari.",
        targetHanzi = "学会 享受 运动 带来 的 快乐",
        targetPinyin = "Xuéhuì xiǎngshòu yùndòng dàilái de kuàilè",
        wordChips = listOf("学会:Xuéhuì", "享受:xiǎngshòu", "运动:yùndòng", "带来:dàilái", "的:de", "快乐:kuàilè"),
        correctAnswer = "学会,享受,运动,带来,的,快乐",
        illustrationRes = 0,
        audioToSpeak = "学会享受运动带来的快乐。"
    ),

    Exercise(
        id = "u130_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makanan bergizi yang mudah dicerna membantu tubuh menyerap sari makanan.",
        targetHanzi = "均衡 饮食 便于 身体 吸收 营养",
        targetPinyin = "Jūnhéng yǐnshí biànyú shēntǐ xīshōu yíngyǎng",
        wordChips = listOf("均衡:Jūnhéng", "饮食:yǐnshí", "便于:biànyú", "身体:shēntǐ", "吸收:xīshōu", "营养:yíngyǎng"),
        correctAnswer = "均衡,饮食,便于,身体,吸收,营养",
        audioToSpeak = "均衡饮食便于身体吸收营养。"
    )
)
