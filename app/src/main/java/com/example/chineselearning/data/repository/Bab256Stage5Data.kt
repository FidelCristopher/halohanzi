package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 256 - Stage 5: Mengembalikan, Selisih & Tagihan
 * Kosakata: 归还 (guīhuán), 出入 (chūrù), 账单 (zhàngdān)
 */

val bab256Stage5Part1Exercises = listOf(
    Exercise(
        id = "u256_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "图书馆借的书请在一个月内按时归还",
        targetPinyin = "Túshūguǎn jiède shūqǐng zài yígèyuè nèi ànshí guīhuán",
        targetTranslation = "Buku pinjaman perpustakaan mohon dikembalikan tepat waktu dalam sebulan.",
        dialogueSpeakerText = "这个方案的预算和实际花费有些出入",
        dialogueSpeakerPinyin = "Zhège fāng'ànde yùsuàn hé shíjì huāfèi yǒuxiē chūrù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("图书馆:Túshūguǎn", "一个月:yígèyuè", "按时:ànshí", "书请:shūqǐng", "归还:guīhuán", "在:zài", "借的:jiède", "内:nèi"),
        correctAnswer = "图书馆,借的,书请,在,一个月,内,按时,归还",
        audioToSpeak = "图书馆借的书请在一个月内按时归还。"
    ),
    Exercise(
        id = "u256_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个方案的预算和实际花费有些出入",
        targetPinyin = "Zhège fāng'ànde yùsuàn hé shíjì huāfèi yǒuxiē chūrù",
        targetTranslation = "Anggaran rencana ini sedikit berselisih dengan pengeluaran aktual.",
        dialogueSpeakerText = "图书馆借的书请在一个月内按时归还",
        dialogueSpeakerPinyin = "Túshūguǎn jiède shūqǐng zài yígèyuè nèi ànshí guīhuán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("实际:shíjì", "预算:yùsuàn", "和:hé", "方案的:fāng'ànde", "花费:huāfèi", "出入:chūrù", "有些:yǒuxiē", "这个:Zhège"),
        correctAnswer = "这个,方案的,预算,和,实际,花费,有些,出入",
        audioToSpeak = "这个方案的预算和实际花费有些出入。"
    ),
    Exercise(
        id = "u256_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "图书馆借的书请在一个月内按时归还",
        targetPinyin = "Túshūguǎn jiède shūqǐng zài yígèyuè nèi ànshí guīhuán",
        targetTranslation = "Buku pinjaman perpustakaan mohon dikembalikan tepat waktu dalam sebulan.",
        sentenceWithBlank = "____ 借的 书请 在 一个月 内 按时 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("图书馆:Túshūguǎn", "归还:guīhuán", "一个月:yígèyuè", "按时:ànshí"),
        correctAnswer = "图书馆,归还",
        audioToSpeak = "图书馆借的书请在一个月内按时归还。"
    ),
    Exercise(
        id = "u256_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个方案的预算和实际花费有些出入",
        targetPinyin = "Zhège fāng'ànde yùsuàn hé shíjì huāfèi yǒuxiē chūrù",
        targetTranslation = "Anggaran rencana ini sedikit berselisih dengan pengeluaran aktual.",
        sentenceWithBlank = "____ 方案的 预算 和 实际 花费 有些 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "出入:chūrù", "实际:shíjì", "预算:yùsuàn"),
        correctAnswer = "这个,出入",
        audioToSpeak = "这个方案的预算和实际花费有些出入。"
    ),
    Exercise(
        id = "u256_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "归还",
        targetPinyin = "guīhuán",
        targetTranslation = "mengembalikan",
        correctAnswer = "mengembalikan",
        audioToSpeak = "归还",
        pictureOptions = listOf(
            PictureOption("u256_s5_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u256_s5_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u256_s5_p1_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u256_s5_p1_p1_1", "mengembalikan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u256_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出入",
        targetPinyin = "chūrù",
        targetTranslation = "selisih / keluar masuk",
        correctAnswer = "selisih / keluar masuk",
        audioToSpeak = "出入",
        pictureOptions = listOf(
            PictureOption("u256_s5_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u256_s5_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u256_s5_p1_p2_1", "selisih / keluar masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u256_s5_p1_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u256_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s5_p1_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u256_s5_p1_q3_pc1_opt1", "gelar akademik", "", R.drawable.art_edu_school, true),
            PictureOption("u256_s5_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u256_s5_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u256_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s5_p1_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u256_s5_p1_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u256_s5_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u256_s5_p1_q3_pc2_opt1", "dosen pembimbing", "", R.drawable.art_person_guru, true)
        )
    ),
    Exercise(
        id = "u256_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s5_p1_q3_1", "归还", "guīhuán", "mengembalikan"),
            MatchPairItem("u256_s5_p1_q3_2", "出入", "chūrù", "selisih / keluar masuk"),
            MatchPairItem("u256_s5_p1_q3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s5_p1_q3_4", "导师", "dǎoshī", "dosen pembimbing")
        )
    ),
    Exercise(
        id = "u256_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengembalikan",
        sentenceWithBlank = "归还 (________)",
        targetHanzi = "归还",
        targetPinyin = "guīhuán",
        correctAnswer = "guihuan",
        keyboardKeys = listOf("g", "u", "i", "h", "a", "n", "e", "o", "b", "d", "j", "l"),
        audioToSpeak = "归还"
    ),
    Exercise(
        id = "u256_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selisih / keluar masuk",
        sentenceWithBlank = "出入 (________)",
        targetHanzi = "出入",
        targetPinyin = "chūrù",
        correctAnswer = "churu",
        keyboardKeys = listOf("c", "h", "u", "r", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "出入"
    ),
    Exercise(
        id = "u256_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "图书馆 借的 书请 在 一个月 内 按时 归还",
        targetPinyin = "Túshūguǎn jiède shūqǐng zài yígèyuè nèi ànshí guīhuán",
        targetTranslation = "Buku pinjaman perpustakaan mohon dikembalikan tepat waktu dalam sebulan.",
        options = listOf(
            "Buku pinjaman perpustakaan mohon dikembalikan tepat waktu dalam sebulan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku pinjaman perpustakaan mohon dikembalikan tepat waktu dalam sebulan.",
        audioToSpeak = "图书馆借的书请在一个月内按时归还。"
    ),
    Exercise(
        id = "u256_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 方案的 预算 和 实际 花费 有些 出入",
        targetPinyin = "Zhège fāng'ànde yùsuàn hé shíjì huāfèi yǒuxiē chūrù",
        targetTranslation = "Anggaran rencana ini sedikit berselisih dengan pengeluaran aktual.",
        options = listOf(
            "Anggaran rencana ini sedikit berselisih dengan pengeluaran aktual.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anggaran rencana ini sedikit berselisih dengan pengeluaran aktual.",
        audioToSpeak = "这个方案的预算和实际花费有些出入。"
    ),
    Exercise(
        id = "u256_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "图书馆 借的 书请 在 一个月 内 按时 归还",
        targetPinyin = "Túshūguǎn jiède shūqǐng zài yígèyuè nèi ànshí guīhuán",
        targetTranslation = "Buku pinjaman perpustakaan mohon dikembalikan tepat waktu dalam sebulan.",
        sentenceWithBlank = "Arti dari 「归还」 adalah ________.",
        options = listOf("melanjutkan studi", "gelar akademik", "mengembalikan", "dosen pembimbing"),
        correctAnswer = "mengembalikan",
        audioToSpeak = "图书馆借的书请在一个月内按时归还。"
    ),
    Exercise(
        id = "u256_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku pinjaman perpustakaan mohon dikembalikan tepat waktu dalam sebulan.",
        targetHanzi = "图书馆 借的 书请 在 一个月 内 按时 归还",
        targetPinyin = "Túshūguǎn jiède shūqǐng zài yígèyuè nèi ànshí guīhuán",
        wordChips = listOf("图书馆:Túshūguǎn", "一个月:yígèyuè", "按时:ànshí", "书请:shūqǐng", "归还:guīhuán", "在:zài", "借的:jiède", "内:nèi"),
        correctAnswer = "图书馆,借的,书请,在,一个月,内,按时,归还",
        illustrationRes = 0,
        audioToSpeak = "图书馆借的书请在一个月内按时归还。"
    ),
    Exercise(
        id = "u256_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anggaran rencana ini sedikit berselisih dengan pengeluaran aktual.",
        targetHanzi = "这个 方案的 预算 和 实际 花费 有些 出入",
        targetPinyin = "Zhège fāng'ànde yùsuàn hé shíjì huāfèi yǒuxiē chūrù",
        wordChips = listOf("实际:shíjì", "预算:yùsuàn", "和:hé", "方案的:fāng'ànde", "花费:huāfèi", "出入:chūrù", "有些:yǒuxiē", "这个:Zhège"),
        correctAnswer = "这个,方案的,预算,和,实际,花费,有些,出入",
        audioToSpeak = "这个方案的预算和实际花费有些出入。"
    )
)

val bab256Stage5Part2Exercises = listOf(
    Exercise(
        id = "u256_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出入",
        targetPinyin = "chūrù",
        targetTranslation = "selisih / keluar masuk",
        correctAnswer = "selisih / keluar masuk",
        audioToSpeak = "出入",
        pictureOptions = listOf(
            PictureOption("u256_s5_p2_p1_1", "selisih / keluar masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u256_s5_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u256_s5_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u256_s5_p2_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u256_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "账单",
        targetPinyin = "zhàngdān",
        targetTranslation = "tagihan / bon",
        correctAnswer = "tagihan / bon",
        audioToSpeak = "账单",
        pictureOptions = listOf(
            PictureOption("u256_s5_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u256_s5_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u256_s5_p2_p2_1", "tagihan / bon", "", R.drawable.art_pay_cashier, true),
            PictureOption("u256_s5_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u256_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s5_p2_q3_pc1_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u256_s5_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u256_s5_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u256_s5_p2_q3_pc1_opt2", "gelar akademik", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u256_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s5_p2_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u256_s5_p2_q3_pc2_opt4", "dosen pembimbing", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s5_p2_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u256_s5_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u256_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s5_p2_q3_1", "出入", "chūrù", "selisih / keluar masuk"),
            MatchPairItem("u256_s5_p2_q3_2", "账单", "zhàngdān", "tagihan / bon"),
            MatchPairItem("u256_s5_p2_q3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s5_p2_q3_4", "导师", "dǎoshī", "dosen pembimbing")
        )
    ),
    Exercise(
        id = "u256_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selisih / keluar masuk",
        sentenceWithBlank = "出入 (________)",
        targetHanzi = "出入",
        targetPinyin = "chūrù",
        correctAnswer = "churu",
        keyboardKeys = listOf("c", "h", "u", "r", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "出入"
    ),
    Exercise(
        id = "u256_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tagihan / bon",
        sentenceWithBlank = "账单 (________)",
        targetHanzi = "账单",
        targetPinyin = "zhàngdān",
        correctAnswer = "zhangdan",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "d", "e", "i", "o", "u", "b", "j"),
        audioToSpeak = "账单"
    ),
    Exercise(
        id = "u256_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "服务员 你好 请 把 我们的 账单 拿 过来",
        targetPinyin = "Fúwùyuán nǐhǎo qǐng bǎ wǒmende zhàngdān ná guòlái",
        targetTranslation = "Permisi pelayan, tolong bawakan tagihan kami.",
        options = listOf(
            "Permisi pelayan, tolong bawakan tagihan kami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi pelayan, tolong bawakan tagihan kami.",
        audioToSpeak = "服务员你好请把我们的账单拿过来。"
    ),
    Exercise(
        id = "u256_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每月底 我 都会 检查 信用卡 账单 明细",
        targetPinyin = "Měiyuèdǐ wǒ dōuhuì jiǎnchá xìnyòngkǎ zhàngdān míngxì",
        targetTranslation = "Setiap akhir bulan saya selalu memeriksa rincian tagihan kartu kredit.",
        options = listOf(
            "Setiap akhir bulan saya selalu memeriksa rincian tagihan kartu kredit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap akhir bulan saya selalu memeriksa rincian tagihan kartu kredit.",
        audioToSpeak = "每月底我都会检查信用卡账单明细。"
    ),
    Exercise(
        id = "u256_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "服务员 你好 请 把 我们的 账单 拿 过来",
        targetPinyin = "Fúwùyuán nǐhǎo qǐng bǎ wǒmende zhàngdān ná guòlái",
        targetTranslation = "Permisi pelayan, tolong bawakan tagihan kami.",
        sentenceWithBlank = "Arti dari 「出入」 adalah ________.",
        options = listOf("melanjutkan studi", "dosen pembimbing", "gelar akademik", "selisih"),
        correctAnswer = "selisih",
        audioToSpeak = "服务员你好请把我们的账单拿过来。"
    ),
    Exercise(
        id = "u256_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi pelayan, tolong bawakan tagihan kami.",
        targetHanzi = "服务员 你好 请 把 我们的 账单 拿 过来",
        targetPinyin = "Fúwùyuán nǐhǎo qǐng bǎ wǒmende zhàngdān ná guòlái",
        wordChips = listOf("拿:ná", "你好:nǐhǎo", "过来:guòlái", "账单:zhàngdān", "把:bǎ", "服务员:Fúwùyuán", "请:qǐng", "我们的:wǒmende"),
        correctAnswer = "服务员,你好,请,把,我们的,账单,拿,过来",
        illustrationRes = 0,
        audioToSpeak = "服务员你好请把我们的账单拿过来。"
    ),
    Exercise(
        id = "u256_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap akhir bulan saya selalu memeriksa rincian tagihan kartu kredit.",
        targetHanzi = "每月底 我 都会 检查 信用卡 账单 明细",
        targetPinyin = "Měiyuèdǐ wǒ dōuhuì jiǎnchá xìnyòngkǎ zhàngdān míngxì",
        wordChips = listOf("账单:zhàngdān", "明细:míngxì", "都会:dōuhuì", "我:wǒ", "检查:jiǎnchá", "信用卡:xìnyòngkǎ", "每月底:Měiyuèdǐ"),
        correctAnswer = "每月底,我,都会,检查,信用卡,账单,明细",
        audioToSpeak = "每月底我都会检查信用卡账单明细。"
    )
)
