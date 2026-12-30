package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 43 - Stage 5: Menerima Kiriman, Mendapat Sambutan & Menanggung
 * Kosakata: 收到 (shōudào), 受到 (shòudào), 受 (shòu)
 */

val bab43Stage5Part1Exercises = listOf(
    Exercise(
        id = "u43_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "快递今天上午收到了",
        targetPinyin = "Kuàidì jīntiān shàngwǔ shōudào le",
        targetTranslation = "Paket kurir sudah diterima pagi ini.",
        dialogueSpeakerText = "这部电影受到大家欢迎",
        dialogueSpeakerPinyin = "Zhèbù diànyǐng shòudào dàjiā huānyíng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:jīntiān", "收到:shōudào", "上午:shàngwǔ", "快递:Kuàidì", "了:le"),
        correctAnswer = "快递,今天,上午,收到,了",
        audioToSpeak = "快递今天上午收到了。"
    ),
    Exercise(
        id = "u43_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部电影受到大家欢迎",
        targetPinyin = "Zhèbù diànyǐng shòudào dàjiā huānyíng",
        targetTranslation = "Film ini mendapat sambutan hangat dari semua orang.",
        dialogueSpeakerText = "快递今天上午收到了",
        dialogueSpeakerPinyin = "Kuàidì jīntiān shàngwǔ shōudào le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这部:Zhèbù", "欢迎:huānyíng", "受到:shòudào", "大家:dàjiā", "电影:diànyǐng"),
        correctAnswer = "这部,电影,受到,大家,欢迎",
        audioToSpeak = "这部电影受到大家欢迎。"
    ),
    Exercise(
        id = "u43_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "快递今天上午收到了",
        targetPinyin = "Kuàidì jīntiān shàngwǔ shōudào le",
        targetTranslation = "Paket kurir sudah diterima pagi ini.",
        sentenceWithBlank = "____ 今天 上午 收到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("快递:Kuàidì", "了:le", "今天:jīntiān", "收到:shōudào"),
        correctAnswer = "快递,了",
        audioToSpeak = "快递今天上午收到了。"
    ),
    Exercise(
        id = "u43_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部电影受到大家欢迎",
        targetPinyin = "Zhèbù diànyǐng shòudào dàjiā huānyíng",
        targetTranslation = "Film ini mendapat sambutan hangat dari semua orang.",
        sentenceWithBlank = "____ 电影 受到 大家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这部:Zhèbù", "欢迎:huānyíng", "受到:shòudào", "大家:dàjiā"),
        correctAnswer = "这部,欢迎",
        audioToSpeak = "这部电影受到大家欢迎。"
    ),
    Exercise(
        id = "u43_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收到",
        targetPinyin = "shōudào",
        targetTranslation = "menerima kiriman",
        correctAnswer = "menerima kiriman",
        audioToSpeak = "收到",
        pictureOptions = listOf(
            PictureOption("u43_s5_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u43_s5_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u43_s5_p1_p1_1", "menerima kiriman", "", R.drawable.art_pos_left, true),
            PictureOption("u43_s5_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u43_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受到",
        targetPinyin = "shòudào",
        targetTranslation = "mendapat sambutan/pujian",
        correctAnswer = "mendapat sambutan/pujian",
        audioToSpeak = "受到",
        pictureOptions = listOf(
            PictureOption("u43_s5_p1_p2_1", "mendapat sambutan/pujian", "", R.drawable.art_trans_go, true),
            PictureOption("u43_s5_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u43_s5_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u43_s5_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u43_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s5_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u43_s5_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u43_s5_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u43_s5_p1_q3_pc1_opt2", "situs web", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u43_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s5_p1_q3_pc2_opt2", "buku elektronik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s5_p1_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u43_s5_p1_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u43_s5_p1_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u43_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s5_p1_q3_1", "收到", "shōudào", "menerima kiriman"),
            MatchPairItem("u43_s5_p1_q3_2", "受到", "shòudào", "mendapat sambutan/pujian"),
            MatchPairItem("u43_s5_p1_q3_3", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s5_p1_q3_4", "电子书", "diànzǐshū", "buku elektronik")
        )
    ),
    Exercise(
        id = "u43_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima kiriman",
        sentenceWithBlank = "收到 (________)",
        targetHanzi = "收到",
        targetPinyin = "shōudào",
        correctAnswer = "shoudao",
        keyboardKeys = listOf("s", "h", "o", "u", "d", "a", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "收到"
    ),
    Exercise(
        id = "u43_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendapat sambutan/pujian",
        sentenceWithBlank = "受到 (________)",
        targetHanzi = "受到",
        targetPinyin = "shòudào",
        correctAnswer = "shoudao",
        keyboardKeys = listOf("s", "h", "o", "u", "d", "a", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "受到"
    ),
    Exercise(
        id = "u43_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快递 今天 上午 收到 了",
        targetPinyin = "Kuàidì jīntiān shàngwǔ shōudào le",
        targetTranslation = "Paket kurir sudah diterima pagi ini.",
        options = listOf(
            "Paket kurir sudah diterima pagi ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Paket kurir sudah diterima pagi ini.",
        audioToSpeak = "快递今天上午收到了。"
    ),
    Exercise(
        id = "u43_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 电影 受到 大家 欢迎",
        targetPinyin = "Zhèbù diànyǐng shòudào dàjiā huānyíng",
        targetTranslation = "Film ini mendapat sambutan hangat dari semua orang.",
        options = listOf(
            "Film ini mendapat sambutan hangat dari semua orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Film ini mendapat sambutan hangat dari semua orang.",
        audioToSpeak = "这部电影受到大家欢迎。"
    ),
    Exercise(
        id = "u43_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "快递 今天 上午 收到 了",
        targetPinyin = "Kuàidì jīntiān shàngwǔ shōudào le",
        targetTranslation = "Paket kurir sudah diterima pagi ini.",
        sentenceWithBlank = "Arti dari 「收到」 adalah ________.",
        options = listOf("situs web", "headphone", "buku elektronik", "menerima kiriman"),
        correctAnswer = "menerima kiriman",
        audioToSpeak = "快递今天上午收到了。"
    ),
    Exercise(
        id = "u43_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Paket kurir sudah diterima pagi ini.",
        targetHanzi = "快递 今天 上午 收到 了",
        targetPinyin = "Kuàidì jīntiān shàngwǔ shōudào le",
        wordChips = listOf("今天:jīntiān", "收到:shōudào", "上午:shàngwǔ", "快递:Kuàidì", "了:le"),
        correctAnswer = "快递,今天,上午,收到,了",
        illustrationRes = 0,
        audioToSpeak = "快递今天上午收到了。"
    ),
    Exercise(
        id = "u43_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Film ini mendapat sambutan hangat dari semua orang.",
        targetHanzi = "这部 电影 受到 大家 欢迎",
        targetPinyin = "Zhèbù diànyǐng shòudào dàjiā huānyíng",
        wordChips = listOf("这部:Zhèbù", "欢迎:huānyíng", "受到:shòudào", "大家:dàjiā", "电影:diànyǐng"),
        correctAnswer = "这部,电影,受到,大家,欢迎",
        audioToSpeak = "这部电影受到大家欢迎。"
    )
)

val bab43Stage5Part2Exercises = listOf(
    Exercise(
        id = "u43_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受到",
        targetPinyin = "shòudào",
        targetTranslation = "mendapat sambutan/pujian",
        correctAnswer = "mendapat sambutan/pujian",
        audioToSpeak = "受到",
        pictureOptions = listOf(
            PictureOption("u43_s5_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u43_s5_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u43_s5_p2_p1_1", "mendapat sambutan/pujian", "", R.drawable.art_trans_go, true),
            PictureOption("u43_s5_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u43_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受",
        targetPinyin = "shòu",
        targetTranslation = "menerima / menanggung",
        correctAnswer = "menerima / menanggung",
        audioToSpeak = "受",
        pictureOptions = listOf(
            PictureOption("u43_s5_p2_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u43_s5_p2_p2_1", "menerima / menanggung", "", R.drawable.art_eval_trophy, true),
            PictureOption("u43_s5_p2_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u43_s5_p2_p2_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u43_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s5_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u43_s5_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u43_s5_p2_q3_pc1_opt4", "situs web", "", R.drawable.art_digi_internet, true),
            PictureOption("u43_s5_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u43_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s5_p2_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u43_s5_p2_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u43_s5_p2_q3_pc2_opt1", "buku elektronik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s5_p2_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u43_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s5_p2_q3_1", "受到", "shòudào", "mendapat sambutan/pujian"),
            MatchPairItem("u43_s5_p2_q3_2", "受", "shòu", "menerima / menanggung"),
            MatchPairItem("u43_s5_p2_q3_3", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s5_p2_q3_4", "电子书", "diànzǐshū", "buku elektronik")
        )
    ),
    Exercise(
        id = "u43_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendapat sambutan/pujian",
        sentenceWithBlank = "受到 (________)",
        targetHanzi = "受到",
        targetPinyin = "shòudào",
        correctAnswer = "shoudao",
        keyboardKeys = listOf("s", "h", "o", "u", "d", "a", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "受到"
    ),
    Exercise(
        id = "u43_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima / menanggung",
        sentenceWithBlank = "受 (________)",
        targetHanzi = "受",
        targetPinyin = "shòu",
        correctAnswer = "shou",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "受"
    ),
    Exercise(
        id = "u43_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她的公益 项目 受到了 社会 各界的 一致好评",
        targetPinyin = "Tādegōngyì xiàngmù shòudàole shèhuì gèjiède yízhìhǎopíng",
        targetTranslation = "Proyek sosialnya mendapat pujian serempak dari berbagai kalangan masyarakat.",
        options = listOf(
            "Proyek sosialnya mendapat pujian serempak dari berbagai kalangan masyarakat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Proyek sosialnya mendapat pujian serempak dari berbagai kalangan masyarakat.",
        audioToSpeak = "她的公益项目受到了社会各界的一致好评。"
    ),
    Exercise(
        id = "u43_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你寄来 的家乡 特产我 刚刚收到 谢谢你 这么客气",
        targetPinyin = "Nǐjìlái dejiāxiāng tèchǎnwǒ gānggāngshōudào xièxienǐ zhèmekèqi",
        targetTranslation = "Oleh-oleh kampung yang kamu kirim baru saja saya terima, terima kasih banyak.",
        options = listOf(
            "Oleh-oleh kampung yang kamu kirim baru saja saya terima, terima kasih banyak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Oleh-oleh kampung yang kamu kirim baru saja saya terima, terima kasih banyak.",
        audioToSpeak = "你寄来的家乡特产我刚刚收到谢谢你这么客气。"
    ),
    Exercise(
        id = "u43_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她的公益 项目 受到了 社会 各界的 一致好评",
        targetPinyin = "Tādegōngyì xiàngmù shòudàole shèhuì gèjiède yízhìhǎopíng",
        targetTranslation = "Proyek sosialnya mendapat pujian serempak dari berbagai kalangan masyarakat.",
        sentenceWithBlank = "Arti dari 「受到」 adalah ________.",
        options = listOf("situs web", "headphone", "mendapat sambutan", "buku elektronik"),
        correctAnswer = "mendapat sambutan",
        audioToSpeak = "她的公益项目受到了社会各界的一致好评。"
    ),
    Exercise(
        id = "u43_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Proyek sosialnya mendapat pujian serempak dari berbagai kalangan masyarakat.",
        targetHanzi = "她的公益 项目 受到了 社会 各界的 一致好评",
        targetPinyin = "Tādegōngyì xiàngmù shòudàole shèhuì gèjiède yízhìhǎopíng",
        wordChips = listOf("各界的:gèjiède", "受到了:shòudàole", "她的公益:Tādegōngyì", "一致好评:yízhìhǎopíng", "社会:shèhuì", "项目:xiàngmù"),
        correctAnswer = "她的公益,项目,受到了,社会,各界的,一致好评",
        illustrationRes = 0,
        audioToSpeak = "她的公益项目受到了社会各界的一致好评。"
    ),
    Exercise(
        id = "u43_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Oleh-oleh kampung yang kamu kirim baru saja saya terima, terima kasih banyak.",
        targetHanzi = "你寄来 的家乡 特产我 刚刚收到 谢谢你 这么客气",
        targetPinyin = "Nǐjìlái dejiāxiāng tèchǎnwǒ gānggāngshōudào xièxienǐ zhèmekèqi",
        wordChips = listOf("刚刚收到:gānggāngshōudào", "这么客气:zhèmekèqi", "特产我:tèchǎnwǒ", "的家乡:dejiāxiāng", "谢谢你:xièxienǐ", "你寄来:Nǐjìlái"),
        correctAnswer = "你寄来,的家乡,特产我,刚刚收到,谢谢你,这么客气",
        audioToSpeak = "你寄来的家乡特产我刚刚收到谢谢你这么客气。"
    )
)
