package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 35 - Stage 6: Menutup, Meminjam & Mengembalikan
 * Kosakata: 关 (guān), 借 (jiè), 还 (huán)
 */

val bab35Stage6Part1Exercises = listOf(
    Exercise(
        id = "u35_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门记得关窗户",
        targetPinyin = "Chūmén jìde guān chuānghu",
        targetTranslation = "Keluar rumah ingat tutup jendela.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("窗户:chuānghu", "记得:jìde", "出门:Chūmén", "关:guān"),
        correctAnswer = "出门,记得,关,窗户",
        audioToSpeak = "出门记得关窗户。"
    ),
    Exercise(
        id = "u35_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我去图书馆借书",
        targetPinyin = "Wǒ qù túshūguǎn jiè shū",
        targetTranslation = "Saya ke perpustakaan meminjam buku.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "去:qù", "书:shū", "借:jiè", "图书馆:túshūguǎn"),
        correctAnswer = "我,去,图书馆,借,书",
        audioToSpeak = "我去图书馆借书。"
    ),
    Exercise(
        id = "u35_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门记得关窗户",
        targetPinyin = "Chūmén jìde guān chuānghu",
        targetTranslation = "Keluar rumah ingat tutup jendela.",
        sentenceWithBlank = "____ 记得 关 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "窗户:chuānghu", "记得:jìde", "关:guān"),
        correctAnswer = "出门,窗户",
        audioToSpeak = "出门记得关窗户。"
    ),
    Exercise(
        id = "u35_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我去图书馆借书",
        targetPinyin = "Wǒ qù túshūguǎn jiè shū",
        targetTranslation = "Saya ke perpustakaan meminjam buku.",
        sentenceWithBlank = "____ 去 图书馆 借 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "书:shū", "去:qù", "借:jiè"),
        correctAnswer = "我,书",
        audioToSpeak = "我去图书馆借书。"
    ),
    Exercise(
        id = "u35_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关",
        targetPinyin = "guān",
        targetTranslation = "menutup / mematikan",
        correctAnswer = "menutup / mematikan",
        audioToSpeak = "关",
        pictureOptions = listOf(
            PictureOption("u35_s6_p1_p1_1", "menutup / mematikan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u35_s6_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u35_s6_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u35_s6_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u35_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "借",
        targetPinyin = "jiè",
        targetTranslation = "meminjam",
        correctAnswer = "meminjam",
        audioToSpeak = "借",
        pictureOptions = listOf(
            PictureOption("u35_s6_p1_p2_1", "meminjam", "", R.drawable.art_yuan_currency, true),
            PictureOption("u35_s6_p1_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u35_s6_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u35_s6_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u35_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s6_p1_q3_pc1_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u35_s6_p1_q3_pc1_opt2", "rumah / bangunan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s6_p1_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u35_s6_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u35_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s6_p1_q3_pc2_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u35_s6_p1_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u35_s6_p1_q3_pc2_opt1", "ruangan / kamar", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s6_p1_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u35_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s6_p1_q3_1", "关", "guān", "menutup / mematikan"),
            MatchPairItem("u35_s6_p1_q3_2", "借", "jiè", "meminjam"),
            MatchPairItem("u35_s6_p1_q3_3", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s6_p1_q3_4", "屋子", "wūzi", "ruangan / kamar")
        )
    ),
    Exercise(
        id = "u35_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menutup / mematikan",
        sentenceWithBlank = "关 (________)",
        targetHanzi = "关",
        targetPinyin = "guān",
        correctAnswer = "guan",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "关"
    ),
    Exercise(
        id = "u35_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminjam",
        sentenceWithBlank = "借 (________)",
        targetHanzi = "借",
        targetPinyin = "jiè",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "借"
    ),
    Exercise(
        id = "u35_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 记得 关 窗户",
        targetPinyin = "Chūmén jìde guān chuānghu",
        targetTranslation = "Keluar rumah ingat tutup jendela.",
        options = listOf(
            "Keluar rumah ingat tutup jendela.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keluar rumah ingat tutup jendela.",
        audioToSpeak = "出门记得关窗户。"
    ),
    Exercise(
        id = "u35_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去 图书馆 借 书",
        targetPinyin = "Wǒ qù túshūguǎn jiè shū",
        targetTranslation = "Saya ke perpustakaan meminjam buku.",
        options = listOf(
            "Saya ke perpustakaan meminjam buku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya ke perpustakaan meminjam buku.",
        audioToSpeak = "我去图书馆借书。"
    ),
    Exercise(
        id = "u35_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出门 记得 关 窗户",
        targetPinyin = "Chūmén jìde guān chuānghu",
        targetTranslation = "Keluar rumah ingat tutup jendela.",
        sentenceWithBlank = "Arti dari 「关」 adalah ________.",
        options = listOf("menutup", "ruangan", "kamar mandi", "rumah"),
        correctAnswer = "menutup",
        audioToSpeak = "出门记得关窗户。"
    ),
    Exercise(
        id = "u35_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluar rumah ingat tutup jendela.",
        targetHanzi = "出门 记得 关 窗户",
        targetPinyin = "Chūmén jìde guān chuānghu",
        wordChips = listOf("窗户:chuānghu", "记得:jìde", "出门:Chūmén", "关:guān"),
        correctAnswer = "出门,记得,关,窗户",
        illustrationRes = 0,
        audioToSpeak = "出门记得关窗户。"
    ),
    Exercise(
        id = "u35_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya ke perpustakaan meminjam buku.",
        targetHanzi = "我 去 图书馆 借 书",
        targetPinyin = "Wǒ qù túshūguǎn jiè shū",
        wordChips = listOf("我:Wǒ", "去:qù", "书:shū", "借:jiè", "图书馆:túshūguǎn"),
        correctAnswer = "我,去,图书馆,借,书",
        audioToSpeak = "我去图书馆借书。"
    )
)

val bab35Stage6Part2Exercises = listOf(
    Exercise(
        id = "u35_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "借",
        targetPinyin = "jiè",
        targetTranslation = "meminjam",
        correctAnswer = "meminjam",
        audioToSpeak = "借",
        pictureOptions = listOf(
            PictureOption("u35_s6_p2_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u35_s6_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u35_s6_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u35_s6_p2_p1_1", "meminjam", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u35_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "还",
        targetPinyin = "huán",
        targetTranslation = "mengembalikan",
        correctAnswer = "mengembalikan",
        audioToSpeak = "还",
        pictureOptions = listOf(
            PictureOption("u35_s6_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u35_s6_p2_p2_1", "mengembalikan", "", R.drawable.art_two_friends, true),
            PictureOption("u35_s6_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u35_s6_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u35_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s6_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u35_s6_p2_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u35_s6_p2_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u35_s6_p2_q3_pc1_opt3", "rumah / bangunan", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u35_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s6_p2_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u35_s6_p2_q3_pc2_opt2", "ruangan / kamar", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s6_p2_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u35_s6_p2_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u35_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s6_p2_q3_1", "借", "jiè", "meminjam"),
            MatchPairItem("u35_s6_p2_q3_2", "还", "huán", "mengembalikan"),
            MatchPairItem("u35_s6_p2_q3_3", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s6_p2_q3_4", "屋子", "wūzi", "ruangan / kamar")
        )
    ),
    Exercise(
        id = "u35_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminjam",
        sentenceWithBlank = "借 (________)",
        targetHanzi = "借",
        targetPinyin = "jiè",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "借"
    ),
    Exercise(
        id = "u35_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengembalikan",
        sentenceWithBlank = "还 (________)",
        targetHanzi = "还",
        targetPinyin = "huán",
        correctAnswer = "huan",
        keyboardKeys = listOf("h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "还"
    ),
    Exercise(
        id = "u35_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从 图书馆 借的书 记得 按时还 回去",
        targetPinyin = "Cóng túshūguǎn jièdeshū jìde ànshíhuán huíqù",
        targetTranslation = "Buku yang dipinjam dari perpustakaan ingat dikembalikan tepat waktu.",
        options = listOf(
            "Buku yang dipinjam dari perpustakaan ingat dikembalikan tepat waktu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku yang dipinjam dari perpustakaan ingat dikembalikan tepat waktu.",
        audioToSpeak = "从图书馆借的书记得按时还回去。"
    ),
    Exercise(
        id = "u35_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "睡前 请关好 燃气和 客厅 的 电视机",
        targetPinyin = "Shuìqián qǐngguānhǎo ránqìhé kètīng de diànshìjī",
        targetTranslation = "Sebelum tidur harap matikan kompor gas dan TV ruang tamu.",
        options = listOf(
            "Sebelum tidur harap matikan kompor gas dan TV ruang tamu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum tidur harap matikan kompor gas dan TV ruang tamu.",
        audioToSpeak = "睡前请关好燃气和客厅的电视机。"
    ),
    Exercise(
        id = "u35_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "从 图书馆 借的书 记得 按时还 回去",
        targetPinyin = "Cóng túshūguǎn jièdeshū jìde ànshíhuán huíqù",
        targetTranslation = "Buku yang dipinjam dari perpustakaan ingat dikembalikan tepat waktu.",
        sentenceWithBlank = "Arti dari 「借」 adalah ________.",
        options = listOf("rumah", "kamar mandi", "ruangan", "meminjam"),
        correctAnswer = "meminjam",
        audioToSpeak = "从图书馆借的书记得按时还回去。"
    ),
    Exercise(
        id = "u35_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku yang dipinjam dari perpustakaan ingat dikembalikan tepat waktu.",
        targetHanzi = "从 图书馆 借的书 记得 按时还 回去",
        targetPinyin = "Cóng túshūguǎn jièdeshū jìde ànshíhuán huíqù",
        wordChips = listOf("回去:huíqù", "记得:jìde", "从:Cóng", "借的书:jièdeshū", "图书馆:túshūguǎn", "按时还:ànshíhuán"),
        correctAnswer = "从,图书馆,借的书,记得,按时还,回去",
        illustrationRes = 0,
        audioToSpeak = "从图书馆借的书记得按时还回去。"
    ),
    Exercise(
        id = "u35_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum tidur harap matikan kompor gas dan TV ruang tamu.",
        targetHanzi = "睡前 请关好 燃气和 客厅 的 电视机",
        targetPinyin = "Shuìqián qǐngguānhǎo ránqìhé kètīng de diànshìjī",
        wordChips = listOf("电视机:diànshìjī", "的:de", "燃气和:ránqìhé", "客厅:kètīng", "睡前:Shuìqián", "请关好:qǐngguānhǎo"),
        correctAnswer = "睡前,请关好,燃气和,客厅,的,电视机",
        audioToSpeak = "睡前请关好燃气和客厅的电视机。"
    )
)
