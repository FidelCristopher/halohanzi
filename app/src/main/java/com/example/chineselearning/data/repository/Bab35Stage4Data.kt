package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 35 - Stage 4: Mesin Cuci, Membersihkan & Menyapu
 * Kosakata: 洗衣机 (xǐyījī), 打扫 (dǎsǎo), 扫 (sǎo)
 */

val bab35Stage4Part1Exercises = listOf(
    Exercise(
        id = "u35_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "用洗衣机洗衣服很省力",
        targetPinyin = "Yòng xǐyījī xǐyīfu hěn shěnglì",
        targetTranslation = "Mencuci baju pakai mesin cuci sangat hemat tenaga.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("用:Yòng", "很:hěn", "省力:shěnglì", "洗衣服:xǐyīfu", "洗衣机:xǐyījī"),
        correctAnswer = "用,洗衣机,洗衣服,很,省力",
        audioToSpeak = "用洗衣机洗衣服很省力。"
    ),
    Exercise(
        id = "u35_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末一起打扫房间",
        targetPinyin = "Zhōumò yìqǐ dǎsǎo fángjiān",
        targetTranslation = "Akhir pekan bersihkan kamar bersama-sama.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("打扫:dǎsǎo", "一起:yìqǐ", "周末:Zhōumò", "房间:fángjiān"),
        correctAnswer = "周末,一起,打扫,房间",
        audioToSpeak = "周末一起打扫房间。"
    ),
    Exercise(
        id = "u35_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "用洗衣机洗衣服很省力",
        targetPinyin = "Yòng xǐyījī xǐyīfu hěn shěnglì",
        targetTranslation = "Mencuci baju pakai mesin cuci sangat hemat tenaga.",
        sentenceWithBlank = "____ 洗衣机 洗衣服 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("用:Yòng", "省力:shěnglì", "很:hěn", "洗衣服:xǐyīfu"),
        correctAnswer = "用,省力",
        audioToSpeak = "用洗衣机洗衣服很省力。"
    ),
    Exercise(
        id = "u35_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末一起打扫房间",
        targetPinyin = "Zhōumò yìqǐ dǎsǎo fángjiān",
        targetTranslation = "Akhir pekan bersihkan kamar bersama-sama.",
        sentenceWithBlank = "____ 一起 打扫 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "房间:fángjiān", "打扫:dǎsǎo", "一起:yìqǐ"),
        correctAnswer = "周末,房间",
        audioToSpeak = "周末一起打扫房间。"
    ),
    Exercise(
        id = "u35_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗衣机",
        targetPinyin = "xǐyījī",
        targetTranslation = "mesin cuci",
        correctAnswer = "mesin cuci",
        audioToSpeak = "洗衣机",
        pictureOptions = listOf(
            PictureOption("u35_s4_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u35_s4_p1_p1_1", "mesin cuci", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u35_s4_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u35_s4_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u35_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打扫",
        targetPinyin = "dǎsǎo",
        targetTranslation = "membersihkan",
        correctAnswer = "membersihkan",
        audioToSpeak = "打扫",
        pictureOptions = listOf(
            PictureOption("u35_s4_p1_p2_1", "membersihkan", "", R.drawable.art_clean_bath, true),
            PictureOption("u35_s4_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u35_s4_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u35_s4_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u35_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s4_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u35_s4_p1_q3_pc1_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u35_s4_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u35_s4_p1_q3_pc1_opt4", "rumah / bangunan", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u35_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s4_p1_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u35_s4_p1_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u35_s4_p1_q3_pc2_opt1", "ruangan / kamar", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s4_p1_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u35_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s4_p1_q3_1", "洗衣机", "xǐyījī", "mesin cuci"),
            MatchPairItem("u35_s4_p1_q3_2", "打扫", "dǎsǎo", "membersihkan"),
            MatchPairItem("u35_s4_p1_q3_3", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s4_p1_q3_4", "屋子", "wūzi", "ruangan / kamar")
        )
    ),
    Exercise(
        id = "u35_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mesin cuci",
        sentenceWithBlank = "洗衣机 (________)",
        targetHanzi = "洗衣机",
        targetPinyin = "xǐyījī",
        correctAnswer = "xiyiji",
        keyboardKeys = listOf("x", "i", "y", "j", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "洗衣机"
    ),
    Exercise(
        id = "u35_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membersihkan",
        sentenceWithBlank = "打扫 (________)",
        targetHanzi = "打扫",
        targetPinyin = "dǎsǎo",
        correctAnswer = "dasao",
        keyboardKeys = listOf("d", "a", "s", "o", "e", "i", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "打扫"
    ),
    Exercise(
        id = "u35_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "用 洗衣机 洗衣服 很 省力",
        targetPinyin = "Yòng xǐyījī xǐyīfu hěn shěnglì",
        targetTranslation = "Mencuci baju pakai mesin cuci sangat hemat tenaga.",
        options = listOf(
            "Mencuci baju pakai mesin cuci sangat hemat tenaga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mencuci baju pakai mesin cuci sangat hemat tenaga.",
        audioToSpeak = "用洗衣机洗衣服很省力。"
    ),
    Exercise(
        id = "u35_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 一起 打扫 房间",
        targetPinyin = "Zhōumò yìqǐ dǎsǎo fángjiān",
        targetTranslation = "Akhir pekan bersihkan kamar bersama-sama.",
        options = listOf(
            "Akhir pekan bersihkan kamar bersama-sama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan bersihkan kamar bersama-sama.",
        audioToSpeak = "周末一起打扫房间。"
    ),
    Exercise(
        id = "u35_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "用 洗衣机 洗衣服 很 省力",
        targetPinyin = "Yòng xǐyījī xǐyīfu hěn shěnglì",
        targetTranslation = "Mencuci baju pakai mesin cuci sangat hemat tenaga.",
        sentenceWithBlank = "Mencuci baju pakai ________ sangat hemat tenaga.",
        options = listOf("mesin cuci", "kamar mandi", "rumah", "ruangan"),
        correctAnswer = "mesin cuci",
        audioToSpeak = "用洗衣机洗衣服很省力。"
    ),
    Exercise(
        id = "u35_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mencuci baju pakai mesin cuci sangat hemat tenaga.",
        targetHanzi = "用 洗衣机 洗衣服 很 省力",
        targetPinyin = "Yòng xǐyījī xǐyīfu hěn shěnglì",
        wordChips = listOf("用:Yòng", "很:hěn", "省力:shěnglì", "洗衣服:xǐyīfu", "洗衣机:xǐyījī"),
        correctAnswer = "用,洗衣机,洗衣服,很,省力",
        illustrationRes = 0,
        audioToSpeak = "用洗衣机洗衣服很省力。"
    ),
    Exercise(
        id = "u35_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan bersihkan kamar bersama-sama.",
        targetHanzi = "周末 一起 打扫 房间",
        targetPinyin = "Zhōumò yìqǐ dǎsǎo fángjiān",
        wordChips = listOf("打扫:dǎsǎo", "一起:yìqǐ", "周末:Zhōumò", "房间:fángjiān"),
        correctAnswer = "周末,一起,打扫,房间",
        audioToSpeak = "周末一起打扫房间。"
    )
)

val bab35Stage4Part2Exercises = listOf(
    Exercise(
        id = "u35_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打扫",
        targetPinyin = "dǎsǎo",
        targetTranslation = "membersihkan",
        correctAnswer = "membersihkan",
        audioToSpeak = "打扫",
        pictureOptions = listOf(
            PictureOption("u35_s4_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u35_s4_p2_p1_1", "membersihkan", "", R.drawable.art_clean_bath, true),
            PictureOption("u35_s4_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u35_s4_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u35_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扫",
        targetPinyin = "sǎo",
        targetTranslation = "menyapu / memindai",
        correctAnswer = "menyapu / memindai",
        audioToSpeak = "扫",
        pictureOptions = listOf(
            PictureOption("u35_s4_p2_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u35_s4_p2_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u35_s4_p2_p2_1", "menyapu / memindai", "", R.drawable.art_clean_bath, true),
            PictureOption("u35_s4_p2_p2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u35_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s4_p2_q3_pc1_opt2", "rumah / bangunan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s4_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u35_s4_p2_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u35_s4_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u35_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s4_p2_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u35_s4_p2_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u35_s4_p2_q3_pc2_opt3", "ruangan / kamar", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s4_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u35_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s4_p2_q3_1", "打扫", "dǎsǎo", "membersihkan"),
            MatchPairItem("u35_s4_p2_q3_2", "扫", "sǎo", "menyapu / memindai"),
            MatchPairItem("u35_s4_p2_q3_3", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s4_p2_q3_4", "屋子", "wūzi", "ruangan / kamar")
        )
    ),
    Exercise(
        id = "u35_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membersihkan",
        sentenceWithBlank = "打扫 (________)",
        targetHanzi = "打扫",
        targetPinyin = "dǎsǎo",
        correctAnswer = "dasao",
        keyboardKeys = listOf("d", "a", "s", "o", "e", "i", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "打扫"
    ),
    Exercise(
        id = "u35_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyapu / memindai",
        sentenceWithBlank = "扫 (________)",
        targetHanzi = "扫",
        targetPinyin = "sǎo",
        correctAnswer = "sao",
        keyboardKeys = listOf("s", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "扫"
    ),
    Exercise(
        id = "u35_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸正在 院子里扫 落叶 我帮 他倒 垃圾",
        targetPinyin = "Bàbazhèngzài yuànzilǐsǎo luòyè wǒbāng tādào lājī",
        targetTranslation = "Ayah sedang menyapu daun gugur di halaman, saya bantu buang sampah.",
        options = listOf(
            "Ayah sedang menyapu daun gugur di halaman, saya bantu buang sampah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayah sedang menyapu daun gugur di halaman, saya bantu buang sampah.",
        audioToSpeak = "爸爸正在院子里扫落叶我帮他倒垃圾。"
    ),
    Exercise(
        id = "u35_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每周日 早上全家 一起把 家里 打扫得 干干净净",
        targetPinyin = "Měizhōurì zǎoshangquánjiā yìqǐbǎ jiālǐ dǎsǎode gāngānjìngjìng",
        targetTranslation = "Setiap Minggu pagi sekeluarga membersihkan rumah hingga kinclong.",
        options = listOf(
            "Setiap Minggu pagi sekeluarga membersihkan rumah hingga kinclong.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap Minggu pagi sekeluarga membersihkan rumah hingga kinclong.",
        audioToSpeak = "每周日早上全家一起把家里打扫得干干净净。"
    ),
    Exercise(
        id = "u35_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爸爸正在 院子里扫 落叶 我帮 他倒 垃圾",
        targetPinyin = "Bàbazhèngzài yuànzilǐsǎo luòyè wǒbāng tādào lājī",
        targetTranslation = "Ayah sedang menyapu daun gugur di halaman, saya bantu buang sampah.",
        sentenceWithBlank = "Arti dari 「打扫」 adalah ________.",
        options = listOf("rumah", "kamar mandi", "ruangan", "membersihkan"),
        correctAnswer = "membersihkan",
        audioToSpeak = "爸爸正在院子里扫落叶我帮他倒垃圾。"
    ),
    Exercise(
        id = "u35_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah sedang menyapu daun gugur di halaman, saya bantu buang sampah.",
        targetHanzi = "爸爸正在 院子里扫 落叶 我帮 他倒 垃圾",
        targetPinyin = "Bàbazhèngzài yuànzilǐsǎo luòyè wǒbāng tādào lājī",
        wordChips = listOf("我帮:wǒbāng", "他倒:tādào", "落叶:luòyè", "垃圾:lājī", "院子里扫:yuànzilǐsǎo", "爸爸正在:Bàbazhèngzài"),
        correctAnswer = "爸爸正在,院子里扫,落叶,我帮,他倒,垃圾",
        illustrationRes = 0,
        audioToSpeak = "爸爸正在院子里扫落叶我帮他倒垃圾。"
    ),
    Exercise(
        id = "u35_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap Minggu pagi sekeluarga membersihkan rumah hingga kinclong.",
        targetHanzi = "每周日 早上全家 一起把 家里 打扫得 干干净净",
        targetPinyin = "Měizhōurì zǎoshangquánjiā yìqǐbǎ jiālǐ dǎsǎode gāngānjìngjìng",
        wordChips = listOf("干干净净:gāngānjìngjìng", "打扫得:dǎsǎode", "一起把:yìqǐbǎ", "家里:jiālǐ", "早上全家:zǎoshangquánjiā", "每周日:Měizhōurì"),
        correctAnswer = "每周日,早上全家,一起把,家里,打扫得,干干净净",
        audioToSpeak = "每周日早上全家一起把家里打扫得干干净净。"
    )
)
