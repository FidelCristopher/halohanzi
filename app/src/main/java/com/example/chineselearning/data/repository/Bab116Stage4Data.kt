package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 116 (New HSK 5) — Stage 4: 邮局, 在内, 住房, 住宿
val bab116Stage4Part1Exercises = listOf(
    Exercise(
        id = "u116_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮局",
        targetPinyin = "yóujú",
        targetTranslation = "kantor pos",
        correctAnswer = "kantor pos",
        audioToSpeak = "邮局",
        pictureOptions = listOf(
            PictureOption("u116_s4_p1_q1_o_1", "kantor pos", "", R.drawable.art_etq_gift, true),
            PictureOption("u116_s4_p1_q1_o_2", "restoran", "", R.drawable.art_food_noodles, false),
            PictureOption("u116_s4_p1_q1_o_3", "kamar rawat", "", R.drawable.art_med_healthy, false),
            PictureOption("u116_s4_p1_q1_o_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u116_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在内",
        targetPinyin = "zàinèi",
        targetTranslation = "termasuk / di dalam",
        correctAnswer = "termasuk / di dalam",
        audioToSpeak = "在内",
        pictureOptions = listOf(
            PictureOption("u116_s4_p1_q2_o_1", "termasuk / di dalam", "", R.drawable.art_work_clipboard, true),
            PictureOption("u116_s4_p1_q2_o_2", "piala juara", "", R.drawable.art_eval_trophy, false),
            PictureOption("u116_s4_p1_q2_o_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u116_s4_p1_q2_o_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u116_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s4_p1_q3_1", "邮局", "yóujú", "kantor pos"),
            MatchPairItem("u116_s4_p1_q3_2", "在内", "zàinèi", "termasuk / di dalam"),
            MatchPairItem("u116_s4_p1_q3_3", "包裹", "bāoguǒ", "paket"),
            MatchPairItem("u116_s4_p1_q3_4", "费用", "fèiyòng", "biaya")
        )
    ),

    Exercise(
        id = "u116_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kantor pos",
        sentenceWithBlank = "邮局 (________)",
        targetHanzi = "邮局",
        targetPinyin = "yóujú",
        correctAnswer = "youju",
        keyboardKeys = listOf("y", "o", "u", "j", "a", "e", "i", "b", "d", "g", "h", "l"),
        audioToSpeak = "邮局"
    ),

    Exercise(
        id = "u116_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "termasuk / di dalam",
        sentenceWithBlank = "在内 (________)",
        targetHanzi = "在内",
        targetPinyin = "zàinèi",
        correctAnswer = "zainei",
        keyboardKeys = listOf("z", "a", "i", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "在内"
    ),

    Exercise(
        id = "u116_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 下午 要 去 邮局 给 家乡 的 父母 寄 包裹",
        targetPinyin = "Wǒ xiàwǔ yào qù yóujú gěi jiāxiāng de fùmǔ jì bāoguǒ",
        targetTranslation = "Sore ini saya mau pergi ke kantor pos untuk mengirim paket ke orang tua di kampung.",
        options = listOf(
            "Sore ini saya mau pergi ke kantor pos untuk mengirim paket ke orang tua di kampung.",
            "Pagi ini saya mau pergi ke bank untuk membuka rekening tabungan baru.",
            "Siang ini saya mau pergi ke pasar swalayan untuk membeli buah segar.",
            "Malam ini saya mau pergi ke stasiun untuk menjemput teman lama."
        ),
        correctAnswer = "Sore ini saya mau pergi ke kantor pos untuk mengirim paket ke orang tua di kampung.",
        audioToSpeak = "我下午要去邮局给家乡的父母寄包裹。"
    ),

    Exercise(
        id = "u116_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "包括 早餐 在内 这 次 旅行 的 费用 很 合理",
        targetPinyin = "Bāokuò zǎocān zàinèi zhè cì lǚxíng de fèiyòng hěn hélǐ",
        targetTranslation = "Termasuk sarapan di dalamnya, biaya perjalanan kali ini sangat wajar.",
        options = listOf(
            "Termasuk sarapan di dalamnya, biaya perjalanan kali ini sangat wajar.",
            "Selain tiket pesawat, seluruh jadwal wisata sudah dikonfirmasi agen.",
            "Sebelum berangkat ke bandara, semua peserta telah memeriksa paspor.",
            "Setelah tiba di hotel, kami langsung beristirahat di kamar masing-masing."
        ),
        correctAnswer = "Termasuk sarapan di dalamnya, biaya perjalanan kali ini sangat wajar.",
        audioToSpeak = "包括早餐在内这次旅行的费用很合理。"
    ),

    Exercise(
        id = "u116_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请问 附近 最近 的 邮局 在 哪 条 街",
        targetPinyin = "Qǐngwèn fùjìn zuìjìn de yóujú zài nǎ tiáo jiē",
        targetTranslation = "Permisi, kantor pos terdekat di sekitar sini berada di jalan mana?",
        sentenceWithBlank = "Permisi, ________ terdekat di sekitar sini berada di jalan mana?",
        options = listOf("kantor pos", "kamar tidur", "ruang baca", "ambang jendela"),
        correctAnswer = "kantor pos",
        audioToSpeak = "请问附近最近的邮局在哪条街？"
    ),

    Exercise(
        id = "u116_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Termasuk guru, ada dua puluh orang yang ikut kunjungan ini.",
        targetHanzi = "连 老师 在内 一共 二十 人",
        targetPinyin = "Lián lǎoshī zàinèi yígòng èrshí rén",
        wordChips = listOf("连:Lián", "老师:lǎoshī", "在内:zàinèi", "一共:yígòng", "二十:èrshí", "人:rén"),
        correctAnswer = "连,老师,在内,一共,二十,人",
        illustrationRes = 0,
        audioToSpeak = "连老师在内一共二十人。"
    ),

    Exercise(
        id = "u116_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kantor pos di depan kampus buka setiap Senin sampai Sabtu.",
        targetHanzi = "学校 对面 的 邮局 很 方便",
        targetPinyin = "Xuéxiào duìmiàn de yóujú hěn fāngbiàn",
        wordChips = listOf("学校:Xuéxiào", "对面:duìmiàn", "的:de", "邮局:yóujú", "很:hěn", "方便:fāngbiàn"),
        correctAnswer = "学校,对面,的,邮局,很,方便",
        audioToSpeak = "学校对面的邮局很方便。"
    )
)

val bab116Stage4Part2Exercises = listOf(
    Exercise(
        id = "u116_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住房",
        targetPinyin = "zhùfáng",
        targetTranslation = "hunian / perumahan",
        correctAnswer = "hunian / perumahan",
        audioToSpeak = "住房",
        pictureOptions = listOf(
            PictureOption("u116_s4_p2_q1_o_1", "hunian / perumahan", "", R.drawable.art_rel_couple, true),
            PictureOption("u116_s4_p2_q1_o_2", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u116_s4_p2_q1_o_3", "kue ulang tahun", "", R.drawable.art_food_cake, false),
            PictureOption("u116_s4_p2_q1_o_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),

    Exercise(
        id = "u116_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住宿",
        targetPinyin = "zhùsù",
        targetTranslation = "penginapan / menginap",
        correctAnswer = "penginapan / menginap",
        audioToSpeak = "住宿",
        pictureOptions = listOf(
            PictureOption("u116_s4_p2_q2_o_1", "penginapan / menginap", "", R.drawable.art_tour_hotel, true),
            PictureOption("u116_s4_p2_q2_o_2", "internet", "", R.drawable.art_digi_internet, false),
            PictureOption("u116_s4_p2_q2_o_3", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u116_s4_p2_q2_o_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u116_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s4_p2_q3_1", "住房", "zhùfáng", "hunian / perumahan"),
            MatchPairItem("u116_s4_p2_q3_2", "住宿", "zhùsù", "penginapan / menginap"),
            MatchPairItem("u116_s4_p2_q3_3", "条件", "tiáojiàn", "kondisi / fasilitas"),
            MatchPairItem("u116_s4_p2_q3_4", "安排", "ānpái", "mengatur")
        )
    ),

    Exercise(
        id = "u116_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hunian / perumahan",
        sentenceWithBlank = "住房 (________)",
        targetHanzi = "住房",
        targetPinyin = "zhùfáng",
        correctAnswer = "zhufang",
        keyboardKeys = listOf("z", "h", "u", "f", "a", "n", "g", "e", "i", "o", "b", "d"),
        audioToSpeak = "住房"
    ),

    Exercise(
        id = "u116_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penginapan / menginap",
        sentenceWithBlank = "住宿 (________)",
        targetHanzi = "住宿",
        targetPinyin = "zhùsù",
        correctAnswer = "zhusu",
        keyboardKeys = listOf("z", "h", "u", "s", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "住宿"
    ),

    Exercise(
        id = "u116_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "近年来 城市 居民 的 住房 条件 得到 了 明显 改善",
        targetPinyin = "Jìnniánlái chéngshì jūmín de zhùfáng tiáojiàn dédào le míngxiǎn gǎishàn",
        targetTranslation = "Belakangan ini kondisi hunian warga kota mengalami perbaikan yang nyata.",
        options = listOf(
            "Belakangan ini kondisi hunian warga kota mengalami perbaikan yang nyata.",
            "Belakangan ini jaringan transportasi kereta cepat meluas ke banyak kota.",
            "Belakangan ini minat membaca masyarakat meningkat di perpustakaan digital.",
            "Belakangan ini jumlah taman hijau publik bertambah di berbagai distrik."
        ),
        correctAnswer = "Belakangan ini kondisi hunian warga kota mengalami perbaikan yang nyata.",
        audioToSpeak = "近年来城市居民的住房条件得到了明显改善。"
    ),

    Exercise(
        id = "u116_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "主办方 为 远道而来 的 嘉宾 安排 了 舒适 的 住宿",
        targetPinyin = "Zhǔbànfāng wèi yuǎndào'érlái de jiābīn ānpái le shūshì de zhùsù",
        targetTranslation = "Penyelenggara menyiapkan penginapan yang nyaman bagi tamu dari jauh.",
        options = listOf(
            "Penyelenggara menyiapkan penginapan yang nyaman bagi tamu dari jauh.",
            "Panitia menyiapkan sertifikat penghargaan bagi seluruh pembicara seminar.",
            "Sekolah menyiapkan bus khusus untuk kegiatan kunjungan museum sejarah.",
            "Perusahaan menyiapkan pelatihan bahasa asing bagi karyawan baru."
        ),
        correctAnswer = "Penyelenggara menyiapkan penginapan yang nyaman bagi tamu dari jauh.",
        audioToSpeak = "主办方为远道而来的嘉宾安排了舒适的住宿。"
    ),

    Exercise(
        id = "u116_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出国 留学 之前 要 先 落实 好 住宿 问题",
        targetPinyin = "Chūguó liúxué zhīqián yào xiān luòshí hǎo zhùsù wèntí",
        targetTranslation = "Sebelum kuliah di luar negeri, harus memastikan dulu urusan penginapan.",
        sentenceWithBlank = "Sebelum kuliah di luar negeri, harus memastikan dulu urusan ________.",
        options = listOf("penginapan", "setelan jas", "dinding", "kantor pos"),
        correctAnswer = "penginapan",
        audioToSpeak = "出国留学之前要先落实好住宿问题。"
    ),

    Exercise(
        id = "u116_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemerintah membangun banyak perumahan terjangkau bagi keluarga muda.",
        targetHanzi = "新 建 的 住房 非常 宽敞",
        targetPinyin = "Xīn jiàn de zhùfáng fēicháng kuānchǎng",
        wordChips = listOf("新:Xīn", "建:jiàn", "的:de", "住房:zhùfáng", "非常:fēicháng", "宽敞:kuānchǎng"),
        correctAnswer = "新,建,的,住房,非常,宽敞",
        illustrationRes = 0,
        audioToSpeak = "新建的住房非常宽敞。"
    ),

    Exercise(
        id = "u116_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Biaya penginapan di hotel dekat stasiun cukup terjangkau.",
        targetHanzi = "车站 附近 的 住宿 费用 合理",
        targetPinyin = "Chēzhàn fùjìn de zhùsù fèiyòng hélǐ",
        wordChips = listOf("车站:Chēzhàn", "附近:fùjìn", "的:de", "住宿:zhùsù", "费用:fèiyòng", "合理:hélǐ"),
        correctAnswer = "车站,附近,的,住宿,费用,合理",
        audioToSpeak = "车站附近的住宿费用合理。"
    )
)
