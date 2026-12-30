package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 50 - Stage 3: Tahun Baru, Akhir Pekan & Seperempat Jam
 * Kosakata: 新年 (xīnnián), 周末 (zhōumò), 刻 (kè)
 */

val bab50Stage3Part1Exercises = listOf(
    Exercise(
        id = "u50_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝你新年快乐万事如意",
        targetPinyin = "Zhù nǐ xīnnián kuàilè wànshìrúyì",
        targetTranslation = "Selamat Tahun Baru, semoga segala urusan lancar.",
        dialogueSpeakerText = "现在已经八点一刻了",
        dialogueSpeakerPinyin = "Xiànzài yǐjīng bādiǎn yíkè le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("祝:Zhù", "你:nǐ", "快乐:kuàilè", "万事如意:wànshìrúyì", "新年:xīnnián"),
        correctAnswer = "祝,你,新年,快乐,万事如意",
        audioToSpeak = "祝你新年快乐万事如意。"
    ),
    Exercise(
        id = "u50_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在已经八点一刻了",
        targetPinyin = "Xiànzài yǐjīng bādiǎn yíkè le",
        targetTranslation = "Sekarang sudah pukul delapan lewat seperempat.",
        dialogueSpeakerText = "祝你新年快乐万事如意",
        dialogueSpeakerPinyin = "Zhù nǐ xīnnián kuàilè wànshìrúyì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一刻:yíkè", "了:le", "已经:yǐjīng", "现在:Xiànzài", "八点:bādiǎn"),
        correctAnswer = "现在,已经,八点,一刻,了",
        audioToSpeak = "现在已经八点一刻了。"
    ),
    Exercise(
        id = "u50_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝你新年快乐万事如意",
        targetPinyin = "Zhù nǐ xīnnián kuàilè wànshìrúyì",
        targetTranslation = "Selamat Tahun Baru, semoga segala urusan lancar.",
        sentenceWithBlank = "____ 你 新年 快乐 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝:Zhù", "万事如意:wànshìrúyì", "你:nǐ", "快乐:kuàilè"),
        correctAnswer = "祝,万事如意",
        audioToSpeak = "祝你新年快乐万事如意。"
    ),
    Exercise(
        id = "u50_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在已经八点一刻了",
        targetPinyin = "Xiànzài yǐjīng bādiǎn yíkè le",
        targetTranslation = "Sekarang sudah pukul delapan lewat seperempat.",
        sentenceWithBlank = "____ 已经 八点 一刻 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "了:le", "一刻:yíkè", "已经:yǐjīng"),
        correctAnswer = "现在,了",
        audioToSpeak = "现在已经八点一刻了。"
    ),
    Exercise(
        id = "u50_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新年",
        targetPinyin = "xīnnián",
        targetTranslation = "tahun baru",
        correctAnswer = "tahun baru",
        audioToSpeak = "新年",
        pictureOptions = listOf(
            PictureOption("u50_s3_p1_p1_1", "tahun baru", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u50_s3_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u50_s3_p1_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u50_s3_p1_p1_2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u50_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周末",
        targetPinyin = "zhōumò",
        targetTranslation = "akhir pekan",
        correctAnswer = "akhir pekan",
        audioToSpeak = "周末",
        pictureOptions = listOf(
            PictureOption("u50_s3_p1_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u50_s3_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u50_s3_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u50_s3_p1_p2_1", "akhir pekan", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u50_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s3_p1_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u50_s3_p1_q3_pc1_opt2", "dahulu / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u50_s3_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u50_s3_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u50_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s3_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u50_s3_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u50_s3_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u50_s3_p1_q3_pc2_opt2", "setelah / kelak", "", R.drawable.art_pos_back, true)
        )
    ),
    Exercise(
        id = "u50_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s3_p1_q3_1", "新年", "xīnnián", "tahun baru"),
            MatchPairItem("u50_s3_p1_q3_2", "周末", "zhōumò", "akhir pekan"),
            MatchPairItem("u50_s3_p1_q3_3", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s3_p1_q3_4", "以后", "yǐhòu", "setelah / kelak")
        )
    ),
    Exercise(
        id = "u50_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun baru",
        sentenceWithBlank = "新年 (________)",
        targetHanzi = "新年",
        targetPinyin = "xīnnián",
        correctAnswer = "xinnian",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "新年"
    ),
    Exercise(
        id = "u50_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir pekan",
        sentenceWithBlank = "周末 (________)",
        targetHanzi = "周末",
        targetPinyin = "zhōumò",
        correctAnswer = "zhoumo",
        keyboardKeys = listOf("z", "h", "o", "u", "m", "a", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "周末"
    ),
    Exercise(
        id = "u50_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 你 新年 快乐 万事如意",
        targetPinyin = "Zhù nǐ xīnnián kuàilè wànshìrúyì",
        targetTranslation = "Selamat Tahun Baru, semoga segala urusan lancar.",
        options = listOf(
            "Selamat Tahun Baru, semoga segala urusan lancar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat Tahun Baru, semoga segala urusan lancar.",
        audioToSpeak = "祝你新年快乐万事如意。"
    ),
    Exercise(
        id = "u50_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 已经 八点 一刻 了",
        targetPinyin = "Xiànzài yǐjīng bādiǎn yíkè le",
        targetTranslation = "Sekarang sudah pukul delapan lewat seperempat.",
        options = listOf(
            "Sekarang sudah pukul delapan lewat seperempat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang sudah pukul delapan lewat seperempat.",
        audioToSpeak = "现在已经八点一刻了。"
    ),
    Exercise(
        id = "u50_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "祝 你 新年 快乐 万事如意",
        targetPinyin = "Zhù nǐ xīnnián kuàilè wànshìrúyì",
        targetTranslation = "Selamat Tahun Baru, semoga segala urusan lancar.",
        sentenceWithBlank = "Selamat ________, semoga segala urusan lancar.",
        options = listOf("setelah", "dahulu", "kemudian", "tahun baru"),
        correctAnswer = "tahun baru",
        audioToSpeak = "祝你新年快乐万事如意。"
    ),
    Exercise(
        id = "u50_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat Tahun Baru, semoga segala urusan lancar.",
        targetHanzi = "祝 你 新年 快乐 万事如意",
        targetPinyin = "Zhù nǐ xīnnián kuàilè wànshìrúyì",
        wordChips = listOf("祝:Zhù", "你:nǐ", "快乐:kuàilè", "万事如意:wànshìrúyì", "新年:xīnnián"),
        correctAnswer = "祝,你,新年,快乐,万事如意",
        illustrationRes = 0,
        audioToSpeak = "祝你新年快乐万事如意。"
    ),
    Exercise(
        id = "u50_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sekarang sudah pukul delapan lewat seperempat.",
        targetHanzi = "现在 已经 八点 一刻 了",
        targetPinyin = "Xiànzài yǐjīng bādiǎn yíkè le",
        wordChips = listOf("一刻:yíkè", "了:le", "已经:yǐjīng", "现在:Xiànzài", "八点:bādiǎn"),
        correctAnswer = "现在,已经,八点,一刻,了",
        audioToSpeak = "现在已经八点一刻了。"
    )
)

val bab50Stage3Part2Exercises = listOf(
    Exercise(
        id = "u50_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周末",
        targetPinyin = "zhōumò",
        targetTranslation = "akhir pekan",
        correctAnswer = "akhir pekan",
        audioToSpeak = "周末",
        pictureOptions = listOf(
            PictureOption("u50_s3_p2_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u50_s3_p2_p1_1", "akhir pekan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u50_s3_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u50_s3_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u50_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刻",
        targetPinyin = "kè",
        targetTranslation = "seperempat jam (15 menit)",
        correctAnswer = "seperempat jam (15 menit)",
        audioToSpeak = "刻",
        pictureOptions = listOf(
            PictureOption("u50_s3_p2_p2_1", "seperempat jam (15 menit)", "", R.drawable.art_time_clock, true),
            PictureOption("u50_s3_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u50_s3_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u50_s3_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u50_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s3_p2_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u50_s3_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u50_s3_p2_q3_pc1_opt3", "dahulu / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u50_s3_p2_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u50_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s3_p2_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u50_s3_p2_q3_pc2_opt2", "setelah / kelak", "", R.drawable.art_pos_back, true),
            PictureOption("u50_s3_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u50_s3_p2_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u50_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s3_p2_q3_1", "周末", "zhōumò", "akhir pekan"),
            MatchPairItem("u50_s3_p2_q3_2", "刻", "kè", "seperempat jam (15 menit)"),
            MatchPairItem("u50_s3_p2_q3_3", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s3_p2_q3_4", "以后", "yǐhòu", "setelah / kelak")
        )
    ),
    Exercise(
        id = "u50_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir pekan",
        sentenceWithBlank = "周末 (________)",
        targetHanzi = "周末",
        targetPinyin = "zhōumò",
        correctAnswer = "zhoumo",
        keyboardKeys = listOf("z", "h", "o", "u", "m", "a", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "周末"
    ),
    Exercise(
        id = "u50_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seperempat jam (15 menit)",
        sentenceWithBlank = "刻 (________)",
        targetHanzi = "刻",
        targetPinyin = "kè",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "刻"
    ),
    Exercise(
        id = "u50_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每逢新年 前夕 家家户户 都会认真 打扫卫生贴 春联",
        targetPinyin = "Měiféngxīnnián qiánxī jiājiāhùhù dōuhuìrènzhēn dǎsǎowèishēngtiē chūnlián",
        targetTranslation = "Menjelang Tahun Baru setiap keluarga membersihkan rumah dan menempel bait musim semi.",
        options = listOf(
            "Menjelang Tahun Baru setiap keluarga membersihkan rumah dan menempel bait musim semi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjelang Tahun Baru setiap keluarga membersihkan rumah dan menempel bait musim semi.",
        audioToSpeak = "每逢新年前夕家家户户都会认真打扫卫生贴春联。"
    ),
    Exercise(
        id = "u50_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末我 通常睡到 自然醒然后约 朋友去 公园吃 早午餐",
        targetPinyin = "Zhōumòwǒ tōngchángshuìdào zìránxǐngránhòuyuē péngyouqù gōngyuánchī zǎowǔcān",
        targetTranslation = "Akhir pekan saya biasanya bangun santai lalu janjian brunch dengan teman di taman.",
        options = listOf(
            "Akhir pekan saya biasanya bangun santai lalu janjian brunch dengan teman di taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya biasanya bangun santai lalu janjian brunch dengan teman di taman.",
        audioToSpeak = "周末我通常睡到自然醒然后约朋友去公园吃早午餐。"
    ),
    Exercise(
        id = "u50_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每逢新年 前夕 家家户户 都会认真 打扫卫生贴 春联",
        targetPinyin = "Měiféngxīnnián qiánxī jiājiāhùhù dōuhuìrènzhēn dǎsǎowèishēngtiē chūnlián",
        targetTranslation = "Menjelang Tahun Baru setiap keluarga membersihkan rumah dan menempel bait musim semi.",
        sentenceWithBlank = "Arti dari 「周末」 adalah ________.",
        options = listOf("kemudian", "akhir pekan", "setelah", "dahulu"),
        correctAnswer = "akhir pekan",
        audioToSpeak = "每逢新年前夕家家户户都会认真打扫卫生贴春联。"
    ),
    Exercise(
        id = "u50_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjelang Tahun Baru setiap keluarga membersihkan rumah dan menempel bait musim semi.",
        targetHanzi = "每逢新年 前夕 家家户户 都会认真 打扫卫生贴 春联",
        targetPinyin = "Měiféngxīnnián qiánxī jiājiāhùhù dōuhuìrènzhēn dǎsǎowèishēngtiē chūnlián",
        wordChips = listOf("春联:chūnlián", "家家户户:jiājiāhùhù", "都会认真:dōuhuìrènzhēn", "前夕:qiánxī", "每逢新年:Měiféngxīnnián", "打扫卫生贴:dǎsǎowèishēngtiē"),
        correctAnswer = "每逢新年,前夕,家家户户,都会认真,打扫卫生贴,春联",
        illustrationRes = 0,
        audioToSpeak = "每逢新年前夕家家户户都会认真打扫卫生贴春联。"
    ),
    Exercise(
        id = "u50_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan saya biasanya bangun santai lalu janjian brunch dengan teman di taman.",
        targetHanzi = "周末我 通常睡到 自然醒然后约 朋友去 公园吃 早午餐",
        targetPinyin = "Zhōumòwǒ tōngchángshuìdào zìránxǐngránhòuyuē péngyouqù gōngyuánchī zǎowǔcān",
        wordChips = listOf("公园吃:gōngyuánchī", "朋友去:péngyouqù", "通常睡到:tōngchángshuìdào", "周末我:Zhōumòwǒ", "自然醒然后约:zìránxǐngránhòuyuē", "早午餐:zǎowǔcān"),
        correctAnswer = "周末我,通常睡到,自然醒然后约,朋友去,公园吃,早午餐",
        audioToSpeak = "周末我通常睡到自然醒然后约朋友去公园吃早午餐。"
    )
)
