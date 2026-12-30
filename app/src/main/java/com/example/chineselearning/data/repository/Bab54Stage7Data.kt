package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 54 - Stage 7: Kali (Tuntas) & Ke Atas
 * Kosakata: 遍 (biàn), 以上 (yǐshàng)
 */

val bab54Stage7Part1Exercises = listOf(
    Exercise(
        id = "u54_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本好书我读了两遍",
        targetPinyin = "Zhèběn hǎoshū wǒdú leliǎng biàn",
        targetTranslation = "Buku bagus ini sudah saya baca dua kali tuntas.",
        dialogueSpeakerText = "六十岁以上老人免票参观",
        dialogueSpeakerPinyin = "Liùshísuì yǐshàng lǎorén miǎnpiào cānguān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我读:wǒdú", "这本:Zhèběn", "遍:biàn", "了两:leliǎng", "好书:hǎoshū"),
        correctAnswer = "这本,好书,我读,了两,遍",
        audioToSpeak = "这本好书我读了两遍。"
    ),
    Exercise(
        id = "u54_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "六十岁以上老人免票参观",
        targetPinyin = "Liùshísuì yǐshàng lǎorén miǎnpiào cānguān",
        targetTranslation = "Lansia usia enam puluh tahun ke atas gratis masuk berkunjung.",
        dialogueSpeakerText = "这本好书我读了两遍",
        dialogueSpeakerPinyin = "Zhèběn hǎoshū wǒdú leliǎng biàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("参观:cānguān", "以上:yǐshàng", "免票:miǎnpiào", "老人:lǎorén", "六十岁:Liùshísuì"),
        correctAnswer = "六十岁,以上,老人,免票,参观",
        audioToSpeak = "六十岁以上老人免票参观。"
    ),
    Exercise(
        id = "u54_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本好书我读了两遍",
        targetPinyin = "Zhèběn hǎoshū wǒdú leliǎng biàn",
        targetTranslation = "Buku bagus ini sudah saya baca dua kali tuntas.",
        sentenceWithBlank = "____ 好书 我读 了两 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这本:Zhèběn", "遍:biàn", "我读:wǒdú", "了两:leliǎng"),
        correctAnswer = "这本,遍",
        audioToSpeak = "这本好书我读了两遍。"
    ),
    Exercise(
        id = "u54_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "六十岁以上老人免票参观",
        targetPinyin = "Liùshísuì yǐshàng lǎorén miǎnpiào cānguān",
        targetTranslation = "Lansia usia enam puluh tahun ke atas gratis masuk berkunjung.",
        sentenceWithBlank = "____ 以上 老人 免票 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("六十岁:Liùshísuì", "参观:cānguān", "以上:yǐshàng", "免票:miǎnpiào"),
        correctAnswer = "六十岁,参观",
        audioToSpeak = "六十岁以上老人免票参观。"
    ),
    Exercise(
        id = "u54_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遍",
        targetPinyin = "biàn",
        targetTranslation = "kali (tuntas dari awal-akhir)",
        correctAnswer = "kali (tuntas dari awal-akhir)",
        audioToSpeak = "遍",
        pictureOptions = listOf(
            PictureOption("u54_s7_p1_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u54_s7_p1_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u54_s7_p1_p1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u54_s7_p1_p1_1", "kali (tuntas dari awal-akhir)", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u54_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以上",
        targetPinyin = "yǐshàng",
        targetTranslation = "ke atas / lebih dari",
        correctAnswer = "ke atas / lebih dari",
        audioToSpeak = "以上",
        pictureOptions = listOf(
            PictureOption("u54_s7_p1_p2_1", "ke atas / lebih dari", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u54_s7_p1_p2_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u54_s7_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u54_s7_p1_p2_3", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u54_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s7_p1_q3_pc1_opt4", "harus / wajib mutlak", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s7_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u54_s7_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u54_s7_p1_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u54_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s7_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u54_s7_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u54_s7_p1_q3_pc2_opt2", "seharusnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u54_s7_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u54_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s7_p1_q3_1", "遍", "biàn", "kali (tuntas dari awal-akhir)"),
            MatchPairItem("u54_s7_p1_q3_2", "以上", "yǐshàng", "ke atas / lebih dari"),
            MatchPairItem("u54_s7_p1_q3_3", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s7_p1_q3_4", "应该", "yīnggāi", "seharusnya")
        )
    ),
    Exercise(
        id = "u54_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kali (tuntas dari awal-akhir)",
        sentenceWithBlank = "遍 (________)",
        targetHanzi = "遍",
        targetPinyin = "biàn",
        correctAnswer = "bian",
        keyboardKeys = listOf("b", "i", "a", "n", "e", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "遍"
    ),
    Exercise(
        id = "u54_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ke atas / lebih dari",
        sentenceWithBlank = "以上 (________)",
        targetHanzi = "以上",
        targetPinyin = "yǐshàng",
        correctAnswer = "yishang",
        keyboardKeys = listOf("y", "i", "s", "h", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "以上"
    ),
    Exercise(
        id = "u54_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 好书 我读 了两 遍",
        targetPinyin = "Zhèběn hǎoshū wǒdú leliǎng biàn",
        targetTranslation = "Buku bagus ini sudah saya baca dua kali tuntas.",
        options = listOf(
            "Buku bagus ini sudah saya baca dua kali tuntas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku bagus ini sudah saya baca dua kali tuntas.",
        audioToSpeak = "这本好书我读了两遍。"
    ),
    Exercise(
        id = "u54_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "六十岁 以上 老人 免票 参观",
        targetPinyin = "Liùshísuì yǐshàng lǎorén miǎnpiào cānguān",
        targetTranslation = "Lansia usia enam puluh tahun ke atas gratis masuk berkunjung.",
        options = listOf(
            "Lansia usia enam puluh tahun ke atas gratis masuk berkunjung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lansia usia enam puluh tahun ke atas gratis masuk berkunjung.",
        audioToSpeak = "六十岁以上老人免票参观。"
    ),
    Exercise(
        id = "u54_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这本 好书 我读 了两 遍",
        targetPinyin = "Zhèběn hǎoshū wǒdú leliǎng biàn",
        targetTranslation = "Buku bagus ini sudah saya baca dua kali tuntas.",
        sentenceWithBlank = "Buku bagus ini sudah saya baca dua ________ tuntas.",
        options = listOf("sepatutnya", "kali (tuntas dari awal-akhir)", "harus", "seharusnya"),
        correctAnswer = "kali (tuntas dari awal-akhir)",
        audioToSpeak = "这本好书我读了两遍。"
    ),
    Exercise(
        id = "u54_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku bagus ini sudah saya baca dua kali tuntas.",
        targetHanzi = "这本 好书 我读 了两 遍",
        targetPinyin = "Zhèběn hǎoshū wǒdú leliǎng biàn",
        wordChips = listOf("我读:wǒdú", "这本:Zhèběn", "遍:biàn", "了两:leliǎng", "好书:hǎoshū"),
        correctAnswer = "这本,好书,我读,了两,遍",
        illustrationRes = 0,
        audioToSpeak = "这本好书我读了两遍。"
    ),
    Exercise(
        id = "u54_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lansia usia enam puluh tahun ke atas gratis masuk berkunjung.",
        targetHanzi = "六十岁 以上 老人 免票 参观",
        targetPinyin = "Liùshísuì yǐshàng lǎorén miǎnpiào cānguān",
        wordChips = listOf("参观:cānguān", "以上:yǐshàng", "免票:miǎnpiào", "老人:lǎorén", "六十岁:Liùshísuì"),
        correctAnswer = "六十岁,以上,老人,免票,参观",
        audioToSpeak = "六十岁以上老人免票参观。"
    )
)

val bab54Stage7Part2Exercises = listOf(
    Exercise(
        id = "u54_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遍",
        targetPinyin = "biàn",
        targetTranslation = "kali (tuntas dari awal-akhir)",
        correctAnswer = "kali (tuntas dari awal-akhir)",
        audioToSpeak = "遍",
        pictureOptions = listOf(
            PictureOption("u54_s7_p2_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u54_s7_p2_p1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u54_s7_p2_p1_1", "kali (tuntas dari awal-akhir)", "", R.drawable.art_tour_travel, true),
            PictureOption("u54_s7_p2_p1_2", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u54_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以上",
        targetPinyin = "yǐshàng",
        targetTranslation = "ke atas / lebih dari",
        correctAnswer = "ke atas / lebih dari",
        audioToSpeak = "以上",
        pictureOptions = listOf(
            PictureOption("u54_s7_p2_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u54_s7_p2_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u54_s7_p2_p2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u54_s7_p2_p2_1", "ke atas / lebih dari", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u54_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s7_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u54_s7_p2_q3_pc1_opt4", "harus / wajib mutlak", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s7_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u54_s7_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u54_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s7_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u54_s7_p2_q3_pc2_opt4", "seharusnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u54_s7_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u54_s7_p2_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u54_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s7_p2_q3_1", "遍", "biàn", "kali (tuntas dari awal-akhir)"),
            MatchPairItem("u54_s7_p2_q3_2", "以上", "yǐshàng", "ke atas / lebih dari"),
            MatchPairItem("u54_s7_p2_q3_3", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s7_p2_q3_4", "应该", "yīnggāi", "seharusnya")
        )
    ),
    Exercise(
        id = "u54_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kali (tuntas dari awal-akhir)",
        sentenceWithBlank = "遍 (________)",
        targetHanzi = "遍",
        targetPinyin = "biàn",
        correctAnswer = "bian",
        keyboardKeys = listOf("b", "i", "a", "n", "e", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "遍"
    ),
    Exercise(
        id = "u54_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ke atas / lebih dari",
        sentenceWithBlank = "以上 (________)",
        targetHanzi = "以上",
        targetPinyin = "yǐshàng",
        correctAnswer = "yishang",
        keyboardKeys = listOf("y", "i", "s", "h", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "以上"
    ),
    Exercise(
        id = "u54_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "提交报告 之前请 从头到尾 仔细检查 一遍避免 错别字",
        targetPinyin = "Tíjiāobàogào zhīqiánqǐng cóngtóudàowěi zǐxìjiǎnchá yíbiànbìmiǎn cuòbiézì",
        targetTranslation = "Sebelum menyerahkan laporan harap periksa teliti sekali lagi agar tidak ada salah ketik.",
        options = listOf(
            "Sebelum menyerahkan laporan harap periksa teliti sekali lagi agar tidak ada salah ketik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum menyerahkan laporan harap periksa teliti sekali lagi agar tidak ada salah ketik.",
        audioToSpeak = "提交报告之前请从头到尾仔细检查一遍避免错别字。"
    ),
    Exercise(
        id = "u54_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "本次活动 要求参加 人员年满 十八岁以上并 提前在线 登记",
        targetPinyin = "Běncìhuódòng yāoqiúcānjiā rényuánniánmǎn shíbāsuìyǐshàngbìng tíqiánzàixiàn dēngjì",
        targetTranslation = "Acara ini mensyaratkan peserta berusia delapan belas tahun ke atas dan daftar daring.",
        options = listOf(
            "Acara ini mensyaratkan peserta berusia delapan belas tahun ke atas dan daftar daring.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Acara ini mensyaratkan peserta berusia delapan belas tahun ke atas dan daftar daring.",
        audioToSpeak = "本次活动要求参加人员年满十八岁以上并提前在线登记。"
    ),
    Exercise(
        id = "u54_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "提交报告 之前请 从头到尾 仔细检查 一遍避免 错别字",
        targetPinyin = "Tíjiāobàogào zhīqiánqǐng cóngtóudàowěi zǐxìjiǎnchá yíbiànbìmiǎn cuòbiézì",
        targetTranslation = "Sebelum menyerahkan laporan harap periksa teliti sekali lagi agar tidak ada salah ketik.",
        sentenceWithBlank = "Sebelum menyerahkan laporan harap periksa teliti se________ lagi agar tidak ada salah ketik.",
        options = listOf("sepatutnya", "harus", "seharusnya", "kali (tuntas dari awal-akhir)"),
        correctAnswer = "kali (tuntas dari awal-akhir)",
        audioToSpeak = "提交报告之前请从头到尾仔细检查一遍避免错别字。"
    ),
    Exercise(
        id = "u54_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum menyerahkan laporan harap periksa teliti sekali lagi agar tidak ada salah ketik.",
        targetHanzi = "提交报告 之前请 从头到尾 仔细检查 一遍避免 错别字",
        targetPinyin = "Tíjiāobàogào zhīqiánqǐng cóngtóudàowěi zǐxìjiǎnchá yíbiànbìmiǎn cuòbiézì",
        wordChips = listOf("从头到尾:cóngtóudàowěi", "一遍避免:yíbiànbìmiǎn", "提交报告:Tíjiāobàogào", "之前请:zhīqiánqǐng", "错别字:cuòbiézì", "仔细检查:zǐxìjiǎnchá"),
        correctAnswer = "提交报告,之前请,从头到尾,仔细检查,一遍避免,错别字",
        illustrationRes = 0,
        audioToSpeak = "提交报告之前请从头到尾仔细检查一遍避免错别字。"
    ),
    Exercise(
        id = "u54_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Acara ini mensyaratkan peserta berusia delapan belas tahun ke atas dan daftar daring.",
        targetHanzi = "本次活动 要求参加 人员年满 十八岁以上并 提前在线 登记",
        targetPinyin = "Běncìhuódòng yāoqiúcānjiā rényuánniánmǎn shíbāsuìyǐshàngbìng tíqiánzàixiàn dēngjì",
        wordChips = listOf("本次活动:Běncìhuódòng", "人员年满:rényuánniánmǎn", "提前在线:tíqiánzàixiàn", "要求参加:yāoqiúcānjiā", "登记:dēngjì", "十八岁以上并:shíbāsuìyǐshàngbìng"),
        correctAnswer = "本次活动,要求参加,人员年满,十八岁以上并,提前在线,登记",
        audioToSpeak = "本次活动要求参加人员年满十八岁以上并提前在线登记。"
    )
)
