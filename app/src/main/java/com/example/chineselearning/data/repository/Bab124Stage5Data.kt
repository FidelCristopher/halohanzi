package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 124 (New HSK 5) — Stage 5: 斜, 元旦, 赠, 赠送
val bab124Stage5Part1Exercises = listOf(
    Exercise(
        id = "u124_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "斜",
        targetPinyin = "xié",
        targetTranslation = "miring",
        correctAnswer = "miring",
        audioToSpeak = "斜",
        pictureOptions = listOf(
            PictureOption("u124_s5_p1_q1_o_1", "miring", "", R.drawable.art_hobby_painting, true),
            PictureOption("u124_s5_p1_q1_o_2", "ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u124_s5_p1_q1_o_3", "ke bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u124_s5_p1_q1_o_4", "di dalam", "", R.drawable.art_pos_in, false)
        )
    ),

    Exercise(
        id = "u124_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "元旦",
        targetPinyin = "Yuándàn",
        targetTranslation = "Tahun Baru Masehi",
        correctAnswer = "Tahun Baru Masehi",
        audioToSpeak = "元旦",
        pictureOptions = listOf(
            PictureOption("u124_s5_p1_q2_o_1", "Tahun Baru Masehi", "", R.drawable.art_rel_wedding, true),
            PictureOption("u124_s5_p1_q2_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u124_s5_p1_q2_o_3", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u124_s5_p1_q2_o_4", "kamar rawat", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u124_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s5_p1_q3_1", "斜", "xié", "miring"),
            MatchPairItem("u124_s5_p1_q3_2", "元旦", "Yuándàn", "Tahun Baru Masehi"),
            MatchPairItem("u124_s5_p1_q3_3", "挂正", "guàzhèng", "menggantung lurus"),
            MatchPairItem("u124_s5_p1_q3_4", "联欢", "liánhuān", "pesta kebersamaan")
        )
    ),

    Exercise(
        id = "u124_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "miring",
        sentenceWithBlank = "斜 (________)",
        targetHanzi = "斜",
        targetPinyin = "xié",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "斜"
    ),

    Exercise(
        id = "u124_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tahun Baru Masehi",
        sentenceWithBlank = "元旦 (________)",
        targetHanzi = "元旦",
        targetPinyin = "Yuándàn",
        correctAnswer = "yuandan",
        keyboardKeys = listOf("y", "u", "a", "n", "d", "e", "i", "o", "b", "g", "h", "j"),
        audioToSpeak = "元旦"
    ),

    Exercise(
        id = "u124_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "墙 上 那 幅 合影 有点 斜 请 帮忙 摆 正 一下",
        targetPinyin = "Qiáng shang nà fú héyǐng yǒudiǎn xié qǐng bāngmáng bǎi zhèng yíxià",
        targetTranslation = "Foto bersama di dinding itu agak miring, tolong bantu luruskan sebentar.",
        options = listOf(
            "Foto bersama di dinding itu agak miring, tolong bantu luruskan sebentar.",
            "Lampu meja di sudut kamar itu agak redup, tolong ganti bohlamnya.",
            "Teh hangat di dalam teko itu sudah habis, tolong seduhkan yang baru.",
            "Koper besar di samping pintu itu cukup berat, mari angkat bersama-sama."
        ),
        correctAnswer = "Foto bersama di dinding itu agak miring, tolong bantu luruskan sebentar.",
        audioToSpeak = "墙上那幅合影有点斜请帮忙摆正一下。"
    ),

    Exercise(
        id = "u124_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每年 元旦 前夕 学校 都 会 举办 热闹 的 迎新 晚会",
        targetPinyin = "Měinián Yuándàn qiánxī xuéxiào dōu huì jǔbàn rènao de yíngxīn wǎnhuì",
        targetTranslation = "Setiap malam menjelang Tahun Baru Masehi, sekolah menggelar pesta penyambutan meriah.",
        options = listOf(
            "Setiap malam menjelang Tahun Baru Masehi, sekolah menggelar pesta penyambutan meriah.",
            "Setiap awal musim semi, warga desa bergotong royong membersihkan saluran irigasi.",
            "Setiap akhir pekan pertama, museum seni membuka tiket masuk gratis bagi pelajar.",
            "Setiap pagi hari Senin, seluruh karyawan mengikuti rapat singkat penyelarasan target."
        ),
        correctAnswer = "Setiap malam menjelang Tahun Baru Masehi, sekolah menggelar pesta penyambutan meriah.",
        audioToSpeak = "每年元旦前夕学校都会举办热闹的迎新晚会。"
    ),

    Exercise(
        id = "u124_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "元旦 假期 我 打算 和 家人 一起 去 温泉 度假",
        targetPinyin = "Yuándàn jiàqī wǒ dǎsuàn hé jiārén yìqǐ qù wēnquán dùjià",
        targetTranslation = "Saat libur Tahun Baru Masehi saya berencana berlibur ke pemandian air panas bersama keluarga.",
        sentenceWithBlank = "Saat libur ________ saya berencana berlibur ke pemandian air panas bersama keluarga.",
        options = listOf("Tahun Baru Masehi", "ibu kota provinsi", "detail kecil", "isi ulang"),
        correctAnswer = "Tahun Baru Masehi",
        audioToSpeak = "元旦假期我打算和家人一起去温泉度假。"
    ),

    Exercise(
        id = "u124_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sinar matahari sore masuk miring menerangi ruang tamu yang hangat.",
        targetHanzi = "夕阳 斜 照 进 温暖 的 客厅",
        targetPinyin = "Xīyáng xié zhào jìn wēnnuǎn de kètīng",
        wordChips = listOf("夕阳:Xīyáng", "斜:xié", "照:zhào", "进:jìn", "温暖:wēnnuǎn", "的:de", "客厅:kètīng"),
        correctAnswer = "夕阳,斜,照,进,温暖,的,客厅",
        illustrationRes = 0,
        audioToSpeak = "夕阳斜照进温暖的客厅。"
    ),

    Exercise(
        id = "u124_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selamat Tahun Baru Masehi, semoga semuanya sehat dan bahagia!",
        targetHanzi = "祝 大家 元旦 快乐 平安 健康",
        targetPinyin = "Zhù dàjiā Yuándàn kuàilè píng'ān jiànkāng",
        wordChips = listOf("祝:Zhù", "大家:dàjiā", "元旦:Yuándàn", "快乐:kuàilè", "平安:píng'ān", "健康:jiànkāng"),
        correctAnswer = "祝,大家,元旦,快乐,平安,健康",
        audioToSpeak = "祝大家元旦快乐平安健康。"
    )
)

val bab124Stage5Part2Exercises = listOf(
    Exercise(
        id = "u124_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赠",
        targetPinyin = "zèng",
        targetTranslation = "menghadiahkan",
        correctAnswer = "menghadiahkan",
        audioToSpeak = "赠",
        pictureOptions = listOf(
            PictureOption("u124_s5_p2_q1_o_1", "menghadiahkan", "", R.drawable.art_etq_gift, true),
            PictureOption("u124_s5_p2_q1_o_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u124_s5_p2_q1_o_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u124_s5_p2_q1_o_4", "pena", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),

    Exercise(
        id = "u124_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赠送",
        targetPinyin = "zèngsòng",
        targetTranslation = "memberikan hadiah",
        correctAnswer = "memberikan hadiah",
        audioToSpeak = "赠送",
        pictureOptions = listOf(
            PictureOption("u124_s5_p2_q2_o_1", "memberikan hadiah", "", R.drawable.art_etq_bow, true),
            PictureOption("u124_s5_p2_q2_o_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u124_s5_p2_q2_o_3", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u124_s5_p2_q2_o_4", "kebugaran", "", R.drawable.art_sport_fitness, false)
        )
    ),

    Exercise(
        id = "u124_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s5_p2_q3_1", "赠", "zèng", "menghadiahkan"),
            MatchPairItem("u124_s5_p2_q3_2", "赠送", "zèngsòng", "memberikan hadiah"),
            MatchPairItem("u124_s5_p2_q3_3", "纪念品", "jìniànpǐn", "suvenir / cendera mata"),
            MatchPairItem("u124_s5_p2_q3_4", "心意", "xīnyì", "ketulusan hati")
        )
    ),

    Exercise(
        id = "u124_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghadiahkan",
        sentenceWithBlank = "赠 (________)",
        targetHanzi = "赠",
        targetPinyin = "zèng",
        correctAnswer = "zeng",
        keyboardKeys = listOf("z", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "赠"
    ),

    Exercise(
        id = "u124_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberikan hadiah",
        sentenceWithBlank = "赠送 (________)",
        targetHanzi = "赠送",
        targetPinyin = "zèngsòng",
        correctAnswer = "zengsong",
        keyboardKeys = listOf("z", "e", "n", "g", "s", "o", "a", "i", "u", "b", "d", "h"),
        audioToSpeak = "赠送"
    ),

    Exercise(
        id = "u124_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "作者 在 新书 扉页 上 亲笔 写下 赠 给 读者 的 寄语",
        targetPinyin = "Zuòzhě zài xīnshū fēiyè shang qīnbǐ xiěxià zèng gěi dúzhě de jìyǔ",
        targetTranslation = "Penulis menuliskan sendiri pesan yang dihadiahkan kepada pembaca di halaman depan buku barunya.",
        options = listOf(
            "Penulis menuliskan sendiri pesan yang dihadiahkan kepada pembaca di halaman depan buku barunya.",
            "Pelukis memamerkan dua puluh karya pemandangan pegunungan di galeri seni kota.",
            "Koki menjelaskan rahasia racikan bumbu sup tradisional kepada para peserta kelas.",
            "Pemandu membagikan peta rute sejarah kepada seluruh anggota rombongan wisata."
        ),
        correctAnswer = "Penulis menuliskan sendiri pesan yang dihadiahkan kepada pembaca di halaman depan buku barunya.",
        audioToSpeak = "作者在新书扉页上亲笔写下赠给读者的寄语。"
    ),

    Exercise(
        id = "u124_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "主办方 向 每 位 来宾 赠送 了 一 份 精美 纪念品",
        targetPinyin = "Zhǔbànfāng xiàng měi wèi láibīn zèngsòng le yí fèn jīngměi jìniànpǐn",
        targetTranslation = "Penyelenggara memberikan hadiah satu cendera mata cantik kepada setiap tamu undangan.",
        options = listOf(
            "Penyelenggara memberikan hadiah satu cendera mata cantik kepada setiap tamu undangan.",
            "Perpustakaan meminjamkan lima buku referensi tambahan kepada mahasiswa tingkat akhir.",
            "Restoran menyajikan sepoci teh melati hangat gratis di setiap meja keluarga.",
            "Stasiun mengumumkan jadwal keberangkatan kereta tambahan selama masa liburan."
        ),
        correctAnswer = "Penyelenggara memberikan hadiah satu cendera mata cantik kepada setiap tamu undangan.",
        audioToSpeak = "主办方向每位来宾赠送了一份精美纪念品。"
    ),

    Exercise(
        id = "u124_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老 朋友 临别 时 互相 赠送 了 充满 心意 的 礼物",
        targetPinyin = "Lǎo péngyou línbié shí hùxiāng zèngsòng le chōngmǎn xīnyì de lǐwù",
        targetTranslation = "Saat hendak berpisah, sahabat lama saling memberikan hadiah yang penuh ketulusan.",
        sentenceWithBlank = "Saat hendak berpisah, sahabat lama saling ________ yang penuh ketulusan.",
        options = listOf("memberikan hadiah", "mengisi ulang", "berpamitan", "mengukur"),
        correctAnswer = "memberikan hadiah",
        audioToSpeak = "老朋友临别时互相赠送了充满心意的礼物。"
    ),

    Exercise(
        id = "u124_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap pembelian dua buku hari ini gratis hadiah pembatas buku cantik.",
        targetHanzi = "买 书 即 赠 精美 书签 一 枚",
        targetPinyin = "Mǎi shū jí zèng jīngměi shūqiān yì méi",
        wordChips = listOf("买:Mǎi", "书:shū", "即:jí", "赠:zèng", "精美:jīngměi", "书签:shūqiān", "一:yì", "枚:méi"),
        correctAnswer = "买,书,即,赠,精美,书签,一,枚",
        illustrationRes = 0,
        audioToSpeak = "买书即赠精美书签一枚。"
    ),

    Exercise(
        id = "u124_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah memberikan hadiah buku bacaan baru kepada siswa berprestasi.",
        targetHanzi = "学校 给 学生 赠送 了 新 图书",
        targetPinyin = "Xuéxiào gěi xuésheng zèngsòng le xīn túshū",
        wordChips = listOf("学校:Xuéxiào", "给:gěi", "学生:xuésheng", "赠送:zèngsòng", "了:le", "新:xīn", "图书:túshū"),
        correctAnswer = "学校,给,学生,赠送,了,新,图书",
        audioToSpeak = "学校给学生赠送了新图书。"
    )
)
