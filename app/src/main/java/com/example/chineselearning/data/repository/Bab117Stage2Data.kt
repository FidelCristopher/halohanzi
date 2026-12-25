package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 117 (New HSK 5) — Stage 2: 柜子, 锅, 火锅, 家电
val bab117Stage2Part1Exercises = listOf(
    Exercise(
        id = "u117_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "柜子",
        targetPinyin = "guìzi",
        targetTranslation = "lemari",
        correctAnswer = "lemari",
        audioToSpeak = "柜子",
        pictureOptions = listOf(
            PictureOption("u117_s2_p1_q1_o_1", "lemari", "", R.drawable.art_fam_home, true),
            PictureOption("u117_s2_p1_q1_o_2", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u117_s2_p1_q1_o_3", "taksi kota", "", R.drawable.art_trans_taxi, false),
            PictureOption("u117_s2_p1_q1_o_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u117_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "锅",
        targetPinyin = "guō",
        targetTranslation = "panci / wajan",
        correctAnswer = "panci / wajan",
        audioToSpeak = "锅",
        pictureOptions = listOf(
            PictureOption("u117_s2_p1_q2_o_1", "panci / wajan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u117_s2_p1_q2_o_2", "buku Mandarin", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u117_s2_p1_q2_o_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u117_s2_p1_q2_o_4", "mantel tebal", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u117_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s2_p1_q3_1", "柜子", "guìzi", "lemari"),
            MatchPairItem("u117_s2_p1_q3_2", "锅", "guō", "panci / wajan"),
            MatchPairItem("u117_s2_p1_q3_3", "收纳", "shōunà", "penyimpanan rapi"),
            MatchPairItem("u117_s2_p1_q3_4", "厨房", "chúfáng", "dapur")
        )
    ),

    Exercise(
        id = "u117_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lemari",
        sentenceWithBlank = "柜子 (________)",
        targetHanzi = "柜子",
        targetPinyin = "guìzi",
        correctAnswer = "guizi",
        keyboardKeys = listOf("g", "u", "i", "z", "a", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "柜子"
    ),

    Exercise(
        id = "u117_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panci / wajan",
        sentenceWithBlank = "锅 (________)",
        targetHanzi = "锅",
        targetPinyin = "guō",
        correctAnswer = "guo",
        keyboardKeys = listOf("g", "u", "o", "a", "e", "i", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "锅"
    ),

    Exercise(
        id = "u117_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 洗 干净 的 碗 放 回 厨房 柜子 里",
        targetPinyin = "Qǐng bǎ xǐ gānjìng de wǎn fàng huí chúfáng guìzi lǐ",
        targetTranslation = "Tolong masukkan kembali mangkuk yang sudah dicuci bersih ke dalam lemari dapur.",
        options = listOf(
            "Tolong masukkan kembali mangkuk yang sudah dicuci bersih ke dalam lemari dapur.",
            "Tolong letakkan kembali buku bacaan yang sudah selesai ke atas rak.",
            "Tolong simpan kembali payung lipat yang sudah kering di dekat pintu.",
            "Tolong rapikan kembali kursi kayu di sekitar meja ruang makan."
        ),
        correctAnswer = "Tolong masukkan kembali mangkuk yang sudah dicuci bersih ke dalam lemari dapur.",
        audioToSpeak = "请把洗干净的碗放回厨房柜子里。"
    ),

    Exercise(
        id = "u117_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 用 新 买 的 铁 锅 炒 了 两 道 拿手菜",
        targetPinyin = "Bàba yòng xīn mǎi de tiě guō chǎo le liǎng dào náshǒucài",
        targetTranslation = "Ayah memakai wajan besi yang baru dibeli untuk menumis dua hidangan andalan.",
        options = listOf(
            "Ayah memakai wajan besi yang baru dibeli untuk menumis dua hidangan andalan.",
            "Ibu memakai teko keramik baru untuk menyeduh teh melati hangat.",
            "Kakak memakai kamera baru untuk memotret pemandangan senja di pantai.",
            "Adik memakai sepatu baru untuk mengikuti latihan lari di lapangan."
        ),
        correctAnswer = "Ayah memakai wajan besi yang baru dibeli untuk menumis dua hidangan andalan.",
        audioToSpeak = "爸爸用新买的铁锅炒了两道拿手菜。"
    ),

    Exercise(
        id = "u117_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 个 木头 柜子 空间 很 大 能 放 很多 东西",
        targetPinyin = "Zhè gè mùtou guìzi kōngjiān hěn dà néng fàng hěnduō dōngxi",
        targetTranslation = "Ruang lemari kayu ini sangat besar, bisa menampung banyak barang.",
        sentenceWithBlank = "Ruang ________ kayu ini sangat besar, bisa menampung banyak barang.",
        options = listOf("lemari", "selimut", "baskom", "saku"),
        correctAnswer = "lemari",
        audioToSpeak = "这个木头柜子空间很大能放很多东西。"
    ),

    Exercise(
        id = "u117_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sup ayam di dalam panci sudah matang dan beraroma harum.",
        targetHanzi = "锅 里 的 鸡汤 已经 炖 好 了",
        targetPinyin = "Guō lǐ de jītāng yǐjīng dùn hǎo le",
        wordChips = listOf("锅:Guō", "里:lǐ", "的:de", "鸡汤:jītāng", "已经:yǐjīng", "炖:dùn", "好:hǎo", "了:le"),
        correctAnswer = "锅,里,的,鸡汤,已经,炖,好,了",
        illustrationRes = 0,
        audioToSpeak = "锅里的鸡汤已经炖好了。"
    ),

    Exercise(
        id = "u117_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pakaian musim dingin tersimpan rapi di dalam lemari besar.",
        targetHanzi = "冬装 整齐 放 在 大 柜子 里",
        targetPinyin = "Dōngzhuāng zhěngqí fàng zài dà guìzi lǐ",
        wordChips = listOf("冬装:Dōngzhuāng", "整齐:zhěngqí", "放:fàng", "在:zài", "大:dà", "柜子:guìzi", "里:lǐ"),
        correctAnswer = "冬装,整齐,放,在,大,柜子,里",
        audioToSpeak = "冬装整齐放在大柜子里。"
    )
)

val bab117Stage2Part2Exercises = listOf(
    Exercise(
        id = "u117_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "火锅",
        targetPinyin = "huǒguō",
        targetTranslation = "hotpot",
        correctAnswer = "hotpot",
        audioToSpeak = "火锅",
        pictureOptions = listOf(
            PictureOption("u117_s2_p2_q1_o_1", "hotpot", "", R.drawable.art_food_noodles, true),
            PictureOption("u117_s2_p2_q1_o_2", "kue ulang tahun", "", R.drawable.art_food_cake, false),
            PictureOption("u117_s2_p2_q1_o_3", "air putih", "", R.drawable.art_food_water, false),
            PictureOption("u117_s2_p2_q1_o_4", "teh hijau", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u117_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家电",
        targetPinyin = "jiādiàn",
        targetTranslation = "elektronik rumah tangga",
        correctAnswer = "elektronik rumah tangga",
        audioToSpeak = "家电",
        pictureOptions = listOf(
            PictureOption("u117_s2_p2_q2_o_1", "elektronik rumah tangga", "", R.drawable.art_shop_mall, true),
            PictureOption("u117_s2_p2_q2_o_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u117_s2_p2_q2_o_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u117_s2_p2_q2_o_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u117_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s2_p2_q3_1", "火锅", "huǒguō", "hotpot"),
            MatchPairItem("u117_s2_p2_q3_2", "家电", "jiādiàn", "elektronik rumah"),
            MatchPairItem("u117_s2_p2_q3_3", "热闹", "rènao", "meriah"),
            MatchPairItem("u117_s2_p2_q3_4", "智能", "zhìnéng", "pintar / cerdas")
        )
    ),

    Exercise(
        id = "u117_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hotpot",
        sentenceWithBlank = "火锅 (________)",
        targetHanzi = "火锅",
        targetPinyin = "huǒguō",
        correctAnswer = "huoguo",
        keyboardKeys = listOf("h", "u", "o", "g", "a", "e", "i", "b", "d", "j", "l", "m"),
        audioToSpeak = "火锅"
    ),

    Exercise(
        id = "u117_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "elektronik rumah tangga",
        sentenceWithBlank = "家电 (________)",
        targetHanzi = "家电",
        targetPinyin = "jiādiàn",
        correctAnswer = "jiadian",
        keyboardKeys = listOf("j", "i", "a", "d", "n", "e", "o", "u", "b", "g", "h", "l"),
        audioToSpeak = "家电"
    ),

    Exercise(
        id = "u117_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 和 朋友 一起 吃 热气腾腾 的 火锅 最 开心",
        targetPinyin = "Dōngtiān hé péngyou yìqǐ chī rèqìténgténg de huǒguō zuì kāixīn",
        targetTranslation = "Saat musim dingin makan hotpot yang mengepul hangat bersama teman paling menyenangkan.",
        options = listOf(
            "Saat musim dingin makan hotpot yang mengepul hangat bersama teman paling menyenangkan.",
            "Saat musim panas minum jus buah dingin di tepi pantai paling menyegarkan.",
            "Saat akhir pekan bersepeda santai di taman kota paling menyehatkan.",
            "Saat liburan panjang mengunjungi museum budaya bersama keluarga paling berkesan."
        ),
        correctAnswer = "Saat musim dingin makan hotpot yang mengepul hangat bersama teman paling menyenangkan.",
        audioToSpeak = "冬天和朋友一起吃热气腾腾的火锅最开心。"
    ),

    Exercise(
        id = "u117_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如今 越 来 越 多 家庭 选购 智能 节能 家电",
        targetPinyin = "Rújīn yuè lái yuè duō jiātíng xuǎngòu zhìnéng jiénéng jiādiàn",
        targetTranslation = "Kini semakin banyak keluarga memilih elektronik rumah tangga pintar dan hemat energi.",
        options = listOf(
            "Kini semakin banyak keluarga memilih elektronik rumah tangga pintar dan hemat energi.",
            "Kini semakin banyak pelajar memanfaatkan kamus digital untuk berlatih Mandarin.",
            "Kini semakin banyak warga memilih transportasi umum untuk mengurangi kemacetan.",
            "Kini semakin banyak perusahaan menyediakan ruang kerja fleksibel bagi karyawan."
        ),
        correctAnswer = "Kini semakin banyak keluarga memilih elektronik rumah tangga pintar dan hemat energi.",
        audioToSpeak = "如今越来越多家庭选购智能节能家电。"
    ),

    Exercise(
        id = "u117_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今晚 大家 约 好 去 那 家 老字号 吃 火锅",
        targetPinyin = "Jīnwǎn dàjiā yuē hǎo qù nà jiā lǎozìhào chī huǒguō",
        targetTranslation = "Malam ini semua berjanji pergi ke restoran legendaris itu untuk makan hotpot.",
        sentenceWithBlank = "Malam ini semua berjanji pergi ke restoran legendaris itu untuk makan ________.",
        options = listOf("hotpot", "seprai", "lemari", "lampu meja"),
        correctAnswer = "hotpot",
        audioToSpeak = "今晚大家约好去那家老字号吃火锅。"
    ),

    Exercise(
        id = "u117_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pusat perbelanjaan ini menjual berbagai elektronik rumah tangga berkualitas.",
        targetHanzi = "这里 的 智能 家电 很 受欢迎",
        targetPinyin = "Zhèlǐ de zhìnéng jiādiàn hěn shòuhuānyíng",
        wordChips = listOf("这里:Zhèlǐ", "的:de", "智能:zhìnéng", "家电:jiādiàn", "很:hěn", "受欢迎:shòuhuānyíng"),
        correctAnswer = "这里,的,智能,家电,很,受欢迎",
        illustrationRes = 0,
        audioToSpeak = "这里的智能家电很受欢迎。"
    ),

    Exercise(
        id = "u117_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keluarga kami sering makan hotpot bersama pada akhir pekan.",
        targetHanzi = "周末 我们 全家 一起 吃 火锅",
        targetPinyin = "Zhōumò wǒmen quánjiā yìqǐ chī huǒguō",
        wordChips = listOf("周末:Zhōumò", "我们:wǒmen", "全家:quánjiā", "一起:yìqǐ", "吃:chī", "火锅:huǒguō"),
        correctAnswer = "周末,我们,全家,一起,吃,火锅",
        audioToSpeak = "周末我们全家一起吃火锅。"
    )
)
