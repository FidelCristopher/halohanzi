package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 129 (New HSK 5) — Stage 5: 展示, 诊断, 治, 治疗
val bab129Stage5Part1Exercises = listOf(
    Exercise(
        id = "u129_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展示",
        targetPinyin = "zhǎnshì",
        targetTranslation = "menampilkan / memamerkan",
        correctAnswer = "menampilkan / memamerkan",
        audioToSpeak = "展示",
        pictureOptions = listOf(
            PictureOption("u129_s5_p1_q1_o_1", "menampilkan / memamerkan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u129_s5_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u129_s5_p1_q1_o_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u129_s5_p1_q1_o_4", "minum", "", R.drawable.art_action_drink, false)
        )
    ),

    Exercise(
        id = "u129_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诊断",
        targetPinyin = "zhěnduàn",
        targetTranslation = "mendiagnosis",
        correctAnswer = "mendiagnosis",
        audioToSpeak = "诊断",
        pictureOptions = listOf(
            PictureOption("u129_s5_p1_q2_o_1", "mendiagnosis", "", R.drawable.art_work_clipboard, true),
            PictureOption("u129_s5_p1_q2_o_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u129_s5_p1_q2_o_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u129_s5_p1_q2_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u129_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s5_p1_q3_1", "展示", "zhǎnshì", "menampilkan / memamerkan"),
            MatchPairItem("u129_s5_p1_q3_2", "诊断", "zhěnduàn", "mendiagnosis"),
            MatchPairItem("u129_s5_p1_q3_3", "成果", "chéngguǒ", "hasil karya"),
            MatchPairItem("u129_s5_p1_q3_4", "准确", "zhǔnquè", "akurat")
        )
    ),

    Exercise(
        id = "u129_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menampilkan / memamerkan",
        sentenceWithBlank = "展示 (________)",
        targetHanzi = "展示",
        targetPinyin = "zhǎnshì",
        correctAnswer = "zhanshi",
        keyboardKeys = listOf("z", "h", "a", "n", "s", "i", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "展示"
    ),

    Exercise(
        id = "u129_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendiagnosis",
        sentenceWithBlank = "诊断 (________)",
        targetHanzi = "诊断",
        targetPinyin = "zhěnduàn",
        correctAnswer = "zhenduan",
        keyboardKeys = listOf("z", "h", "e", "n", "d", "u", "a", "i", "o", "b", "g", "j"),
        audioToSpeak = "诊断"
    ),

    Exercise(
        id = "u129_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "博览会 集中 展示 了 全球 最新 的 智能 医疗 成果",
        targetPinyin = "Bólǎnhuì jízhōng zhǎnshì le quánqiú zuìxīn de zhìnéng yīliáo chéngguǒ",
        targetTranslation = "Pameran ini secara terpusat menampilkan capaian medis pintar terbaru dunia.",
        options = listOf(
            "Pameran ini secara terpusat menampilkan capaian medis pintar terbaru dunia.",
            "Seminar ini membahas strategi pengelolaan waktu belajar bagi pelajar mandiri.",
            "Kompetisi ini mempertemukan tim olahraga terbaik dari berbagai universitas.",
            "Festival ini merayakan keragaman seni musik dan kuliner tradisional daerah."
        ),
        correctAnswer = "Pameran ini secara terpusat menampilkan capaian medis pintar terbaru dunia.",
        audioToSpeak = "博览会集中展示了全球最新的智能医疗成果。"
    ),

    Exercise(
        id = "u129_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 结合 化验 结果 迅速 做出 了 准确 的 诊断",
        targetPinyin = "Yīshēng jiéhé huàyàn jiéguǒ xùnsù zuòchū le zhǔnquè de zhěnduàn",
        targetTranslation = "Dokter menggabungkan hasil laboratorium dan segera membuat diagnosis yang akurat.",
        options = listOf(
            "Dokter menggabungkan hasil laboratorium dan segera membuat diagnosis yang akurat.",
            "Arsitek menggabungkan unsur kayu dan kaca dalam desain ruang baca rumah.",
            "Koki menggabungkan rempah lokal dan sayuran segar dalam sup andalannya.",
            "Guru menggabungkan permainan kosakata dan latihan audio di kelas Mandarin."
        ),
        correctAnswer = "Dokter menggabungkan hasil laboratorium dan segera membuat diagnosis yang akurat.",
        audioToSpeak = "医生结合化验结果迅速做出了准确的诊断。"
    ),

    Exercise(
        id = "u129_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早期 精准 诊断 对 许多 疾病 的 康复 至 关 重要",
        targetPinyin = "Zǎoqī jīngzhǔn zhěnduàn duì xǔduō jíbìng de kāngfù zhì guān zhòngyào",
        targetTranslation = "Diagnosis dini yang tepat sangat menentukan pemulihan berbagai penyakit.",
        sentenceWithBlank = "________ dini yang tepat sangat menentukan pemulihan berbagai penyakit.",
        options = listOf("Diagnosis", "Sarung tangan", "Prosedur", "Barang bekas"),
        correctAnswer = "Diagnosis",
        audioToSpeak = "早期精准诊断对许多疾病的康复至关重要。"
    ),

    Exercise(
        id = "u129_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pameran kesehatan ini menampilkan berbagai alat pengukur detak jantung modern.",
        targetHanzi = "展台 展示 了 新型 健康 仪器",
        targetPinyin = "Zhǎntái zhǎnshì le xīnxíng jiànkāng yíqì",
        wordChips = listOf("展台:Zhǎntái", "展示:zhǎnshì", "了:le", "新型:xīnxíng", "健康:jiànkāng", "仪器:yíqì"),
        correctAnswer = "展台,展示,了,新型,健康,仪器",
        illustrationRes = 0,
        audioToSpeak = "展台展示了新型健康仪器。"
    ),

    Exercise(
        id = "u129_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hasil diagnosis dokter menunjukkan kondisinya hanya butuh istirahat cukup.",
        targetHanzi = "医生 诊断 他 只是 轻微 感冒",
        targetPinyin = "Yīshēng zhěnduàn tā zhǐshì qīngwēi gǎnmào",
        wordChips = listOf("医生:Yīshēng", "诊断:zhěnduàn", "他:tā", "只是:zhǐshì", "轻微:qīngwēi", "感冒:gǎnmào"),
        correctAnswer = "医生,诊断,他,只是,轻微,感冒",
        audioToSpeak = "医生诊断他只是轻微感冒。"
    )
)

val bab129Stage5Part2Exercises = listOf(
    Exercise(
        id = "u129_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "治",
        targetPinyin = "zhì",
        targetTranslation = "mengobati / menyembuhkan",
        correctAnswer = "mengobati / menyembuhkan",
        audioToSpeak = "治",
        pictureOptions = listOf(
            PictureOption("u129_s5_p2_q1_o_1", "mengobati / menyembuhkan", "", R.drawable.art_med_healthy, true),
            PictureOption("u129_s5_p2_q1_o_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u129_s5_p2_q1_o_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u129_s5_p2_q1_o_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u129_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "治疗",
        targetPinyin = "zhìliáo",
        targetTranslation = "pengobatan medis",
        correctAnswer = "pengobatan medis",
        audioToSpeak = "治疗",
        pictureOptions = listOf(
            PictureOption("u129_s5_p2_q2_o_1", "pengobatan medis", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u129_s5_p2_q2_o_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u129_s5_p2_q2_o_3", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u129_s5_p2_q2_o_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u129_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s5_p2_q3_1", "治", "zhì", "mengobati / menyembuhkan"),
            MatchPairItem("u129_s5_p2_q3_2", "治疗", "zhìliáo", "pengobatan medis"),
            MatchPairItem("u129_s5_p2_q3_3", "治好", "zhìhǎo", "sembuh tuntas"),
            MatchPairItem("u129_s5_p2_q3_4", "方案", "fāng'àn", "rencana terapi")
        )
    ),

    Exercise(
        id = "u129_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengobati / menyembuhkan",
        sentenceWithBlank = "治 (________)",
        targetHanzi = "治",
        targetPinyin = "zhì",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "治"
    ),

    Exercise(
        id = "u129_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengobatan medis",
        sentenceWithBlank = "治疗 (________)",
        targetHanzi = "治疗",
        targetPinyin = "zhìliáo",
        correctAnswer = "zhiliao",
        keyboardKeys = listOf("z", "h", "i", "l", "a", "o", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "治疗"
    ),

    Exercise(
        id = "u129_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 位 老 中医 医术 高明 治 好 了 许多 疑难 杂症",
        targetPinyin = "Zhè wèi lǎo Zhōngyī yīshù gāomíng zhì hǎo le xǔduō yínán zázhèng",
        targetTranslation = "Tabib senior pengobatan tradisional ini sangat ahli dan menyembuhkan banyak penyakit sulit.",
        options = listOf(
            "Tabib senior pengobatan tradisional ini sangat ahli dan menyembuhkan banyak penyakit sulit.",
            "Pelatih renang ini sangat berpengalaman dan membimbing banyak juara nasional.",
            "Koki senior ini sangat telaten dan menciptakan banyak hidangan khas baru.",
            "Guru bahasa ini sangat sabar dan membantu banyak pemula lancar berbicara."
        ),
        correctAnswer = "Tabib senior pengobatan tradisional ini sangat ahli dan menyembuhkan banyak penyakit sulit.",
        audioToSpeak = "这位老中医医术高明治好了许多疑难杂症。"
    ),

    Exercise(
        id = "u129_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 积极 配合 医生 的 治疗 方案 很快 就 会 痊愈",
        targetPinyin = "Zhǐyào jījí pèihé yīshēng de zhìliáo fāng'àn hěnkuài jiù huì quányù",
        targetTranslation = "Asalkan aktif bekerja sama dengan rencana pengobatan dokter, sebentar lagi pasti sembuh.",
        options = listOf(
            "Asalkan aktif bekerja sama dengan rencana pengobatan dokter, sebentar lagi pasti sembuh.",
            "Asalkan rutin berlatih berbicara setiap hari, sebentar lagi pasti lancar berbahasa.",
            "Asalkan berangkat tiga puluh menit lebih awal, kita pasti tiba sebelum acara mulai.",
            "Asalkan menyiapkan payung sejak pagi, kita tidak akan kehujanan saat pulang."
        ),
        correctAnswer = "Asalkan aktif bekerja sama dengan rencana pengobatan dokter, sebentar lagi pasti sembuh.",
        audioToSpeak = "只要积极配合医生的治疗方案很快就会痊愈。"
    ),

    Exercise(
        id = "u129_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过 一 个 月 的 康复 治疗 他 的 膝盖 完全 恢复 了",
        targetPinyin = "Jīngguò yí gè yuè de kāngfù zhìliáo tā de xīgài wánquán huīfù le",
        targetTranslation = "Setelah satu bulan pengobatan pemulihan, lututnya pulih sepenuhnya.",
        sentenceWithBlank = "Setelah satu bulan ________ pemulihan, lututnya pulih sepenuhnya.",
        options = listOf("pengobatan", "pameran", "prosedur", "ancaman"),
        correctAnswer = "pengobatan",
        audioToSpeak = "经过一个月的康复治疗他的膝盖完全恢复了。"
    ),

    Exercise(
        id = "u129_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penyakit ringan seperti flu lebih baik diobati sejak gejala awal muncul.",
        targetHanzi = "小病 早 发现 早 治 更 安心",
        targetPinyin = "Xiǎobìng zǎo fāxiàn zǎo zhì gèng ānxīn",
        wordChips = listOf("小病:Xiǎobìng", "早:zǎo", "发现:fāxiàn", "早:zǎo", "治:zhì", "更:gèng", "安心:ānxīn"),
        correctAnswer = "小病,早,发现,早,治,更,安心",
        illustrationRes = 0,
        audioToSpeak = "小病早发现早治更安心。"
    ),

    Exercise(
        id = "u129_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter menyusun rencana pengobatan yang paling sesuai untuk pasien.",
        targetHanzi = "医生 制定 了 科学 治疗 方案",
        targetPinyin = "Yīshēng zhìdìng le kēxué zhìliáo fāng'àn",
        wordChips = listOf("医生:Yīshēng", "制定:zhìdìng", "了:le", "科学:kēxué", "治疗:zhìliáo", "方案:fāng'àn"),
        correctAnswer = "医生,制定,了,科学,治疗,方案",
        audioToSpeak = "医生制定了科学治疗方案。"
    )
)
