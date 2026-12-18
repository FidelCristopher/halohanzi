package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab35Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (搬 -> memindahkan barang)
    Exercise(
        id = "u35_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搬",
        targetPinyin = "bān",
        targetTranslation = "memindahkan",
        correctAnswer = "memindahkan",
        audioToSpeak = "搬",
        pictureOptions = listOf(
            PictureOption("u35_s4_p1_opt1", "memindahkan", "", R.drawable.art_cloth_bag, true),
            PictureOption("u35_s4_p1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u35_s4_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s4_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dua orang memindahkan meja kayu keluar.)
    Exercise(
        id = "u35_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dua orang memindahkan meja kayu ini ke luar.",
        targetHanzi = "两 个 人 把 这 张 木桌 搬 出去 。",
        targetPinyin = "Liǎng gè rén bǎ zhè zhāng mùzhuō bān chūqù .",
        wordChips = listOf("两:liǎng", "个:gè", "人:rén", "把:bǎ", "这:zhè", "张:zhāng", "木桌:mùzhuō", "搬:bān", "出去:chūqù", "。:."),
        correctAnswer = "两,个,人,把,这,张,木桌,搬,出去,。",
        audioToSpeak = "两个人合力把这张木桌搬出去。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Memindahkan & Pindah Rumah)
    Exercise(
        id = "u35_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s4_p1_m1", "搬", "bān", "mengangkat / memindahkan"),
            MatchPairItem("u35_s4_p1_m2", "搬家", "bānjiā", "pindah rumah"),
            MatchPairItem("u35_s4_p1_m3", "出去", "chūqù", "ke luar"),
            MatchPairItem("u35_s4_p1_m4", "准备", "zhǔnbèi", "bersiap")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (memindahkan -> bān)
    Exercise(
        id = "u35_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memindahkan",
        sentenceWithBlank = "搬 (________)",
        targetHanzi = "搬",
        targetPinyin = "bān",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "搬"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari Minggu depan sekeluarga kami bersiap pindah rumah.",
        targetHanzi = "下 个 星期日 我们 全家 准备 搬家 。",
        targetPinyin = "Xià gè xīngqīrì wǒmen quánjiā zhǔnbèi bānjiā .",
        wordChips = listOf("下:xià", "个:gè", "星期日:xīngqīrì", "我们:wǒmen", "全家:quánjiā", "准备:zhǔnbèi", "搬家:bānjiā", "。:."),
        correctAnswer = "下,个,星期日,我们,全家,准备,搬家,。",
        illustrationRes = 0,
        audioToSpeak = "下个星期日我们全家准备搬家。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 们 来 帮 我们 搬 东西 。",
        targetPinyin = "Péngyou men lái bāng wǒmen bān dōngxi .",
        targetTranslation = "Teman-teman datang membantu kami memindahkan barang.",
        correctAnswer = "Péngyou men lái bāng wǒmen bān dōngxi .\n朋友 们 来 帮 我们 搬 东西 。",
        options = listOf(
            "Péngyou men lái bāng wǒmen bān dōngxi .\n朋友 们 来 帮 我们 搬 东西 。",
            "Tóngxué men lái bāng lǎoshī ná shūběn .\n同学 们 来 帮 老师 拿 书本 。",
            "Línjū men lái bāng wǒmen zhòng huācǎo .\n邻居 们 来 帮 我们 种 花草 。"
        ),
        audioToSpeak = "朋友们来帮我们搬东西。"
    ),

    // 7. Soal 7: Pilihan Gambar (搬家 -> pindah rumah)
    Exercise(
        id = "u35_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搬家",
        targetPinyin = "bānjiā",
        targetTranslation = "pindah rumah",
        correctAnswer = "pindah rumah",
        audioToSpeak = "搬家",
        pictureOptions = listOf(
            PictureOption("u35_s4_p1_opt7_1", "pindah rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s4_p1_opt7_2", "koper", "", R.drawable.art_cloth_bag, false),
            PictureOption("u35_s4_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u35_s4_p1_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (pindah rumah -> bānjiā)
    Exercise(
        id = "u35_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pindah rumah",
        sentenceWithBlank = "搬家 (________)",
        targetHanzi = "搬家",
        targetPinyin = "bānjiā",
        correctAnswer = "banjia",
        keyboardKeys = listOf("b", "a", "n", "j", "i", "e", "o", "u", "d", "g", "h", "l"),
        audioToSpeak = "搬家"
    ),

    // 9. Soal 9: Susun Kalimat (Pindah ke tempat baru butuh persiapan.)
    Exercise(
        id = "u35_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pindah rumah ke tempat baru memerlukan banyak persiapan.",
        targetHanzi = "搬家 到 新 地方 需要 很多 准备 。",
        targetPinyin = "Bānjiā dào xīn dìfang xūyào hěnduō zhǔnbèi .",
        wordChips = listOf("搬家:bānjiā", "到:dào", "新:xīn", "地方:dìfang", "需要:xūyào", "很多:hěnduō", "准备:zhǔnbèi", "。:."),
        correctAnswer = "搬家,到,新,地方,需要,很多,准备,。",
        audioToSpeak = "搬家到新地方需要很多准备。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Memindahkan & Pindah)
    Exercise(
        id = "u35_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s4_p1_m10_1", "搬", "bān", "memindahkan"),
            MatchPairItem("u35_s4_p1_m10_2", "搬家", "bānjiā", "pindah rumah"),
            MatchPairItem("u35_s4_p1_m3", "全家", "quánjiā", "seluruh keluarga"),
            MatchPairItem("u35_s4_p1_m4", "需要", "xūyào", "membutuhkan")
        )
    )
)

val bab35Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (放 -> menaruh)
    Exercise(
        id = "u35_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放",
        targetPinyin = "fàng",
        targetTranslation = "menaruh",
        correctAnswer = "menaruh",
        audioToSpeak = "放",
        pictureOptions = listOf(
            PictureOption("u35_s4_p2_opt1", "menaruh", "", R.drawable.art_fam_table, true),
            PictureOption("u35_s4_p2_opt2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u35_s4_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u35_s4_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Taruh buku kembali ke tempat semula.)
    Exercise(
        id = "u35_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong taruh buku yang sudah selesai dibaca kembali.",
        targetHanzi = "请 把 看 完 的 书本 放 回去 。",
        targetPinyin = "Qǐng bǎ kàn wán de shūběn fàng huíqù .",
        wordChips = listOf("请:qǐng", "把:bǎ", "看:kàn", "完:wán", "的:de", "书本:shūběn", "放:fàng", "回去:huíqù", "。:."),
        correctAnswer = "请,把,看,完,的,书本,放,回去,。",
        audioToSpeak = "请把看完了的书本放回原来的书架上。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menaruh & Menutup)
    Exercise(
        id = "u35_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s4_p2_m1", "放", "fàng", "meletakkan / menaruh"),
            MatchPairItem("u35_s4_p2_m2", "关", "guān", "menutup / mematikan"),
            MatchPairItem("u35_s4_p2_m3", "回去", "huíqù", "kembali"),
            MatchPairItem("u35_s4_p2_m4", "离开", "líkāi", "meninggalkan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (menaruh -> fàng)
    Exercise(
        id = "u35_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meletakkan / menaruh",
        sentenceWithBlank = "放 (________)",
        targetHanzi = "放",
        targetPinyin = "fàng",
        correctAnswer = "fang",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "放"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum meninggalkan kantor jangan lupa menutup pintu dan jendela.",
        targetHanzi = "离开 办公室 前 别 忘 了 关 门窗 。",
        targetPinyin = "Líkāi bàngōngshì qián bié wàng le guān ménchuāng .",
        wordChips = listOf("离开:líkāi", "办公室:bàngōngshì", "前:qián", "别:bié", "忘:wàng", "了:le", "关:guān", "门窗:ménchuāng", "。:."),
        correctAnswer = "离开,办公室,前,别,忘,了,关,门窗,。",
        illustrationRes = 0,
        audioToSpeak = "离开办公室前别忘了关门窗。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "走出 房间 的 时候 请 把 灯 关上 。",
        targetPinyin = "Zǒuchū fángjiān de shíhou qǐng bǎ dēng guānshang .",
        targetTranslation = "Saat keluar ruangan tolong matikan lampunya.",
        correctAnswer = "Zǒuchū fángjiān de shíhou qǐng bǎ dēng guānshang .\n走出 房间 的 时候 请 把 灯 关上 。",
        options = listOf(
            "Zǒuchū fángjiān de shíhou qǐng bǎ dēng guānshang .\n走出 房间 的 时候 请 把 灯 关上 。",
            "Líkāi jiàoshì de shíhou qǐng bǎ mén suǒshang .\n离开 教室 的 时候 请 把 门 锁上 。",
            "Shuìjiào zhīqián de shíhou qǐng bǎ chuāng guānhǎo .\n睡觉 之前 的 时候 请 把 窗 关好 。"
        ),
        audioToSpeak = "走出房间的时候请把灯关上。"
    ),

    // 7. Soal 7: Pilihan Gambar (关 -> menutup / mematikan)
    Exercise(
        id = "u35_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关",
        targetPinyin = "guān",
        targetTranslation = "menutup / mematikan",
        correctAnswer = "menutup / mematikan",
        audioToSpeak = "关",
        pictureOptions = listOf(
            PictureOption("u35_s4_p2_opt7_1", "menutup / mematikan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s4_p2_opt7_2", "toilet", "", R.drawable.ic_loc_toilet, false),
            PictureOption("u35_s4_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u35_s4_p2_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (menutup -> guān)
    Exercise(
        id = "u35_s4_p2_q8",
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

    // 9. Soal 9: Susun Kalimat (Di mana kamu menaruh kunci kamar?)
    Exercise(
        id = "u35_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu meletakkan kunci kamar di mana?",
        targetHanzi = "你 把 房间 的 钥匙 放 在 哪里 了 ？",
        targetPinyin = "Nǐ bǎ fángjiān de yàoshi fàng zài nǎlǐ le ?",
        wordChips = listOf("你:nǐ", "把:bǎ", "房间:fángjiān", "的:de", "钥匙:yàoshi", "放:fàng", "在:zài", "哪里:nǎlǐ", "了:le", "？:?"),
        correctAnswer = "你,把,房间,的,钥匙,放,在,哪里,了,？",
        audioToSpeak = "你把房间的钥匙放在哪里了？"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menaruh & Menutup)
    Exercise(
        id = "u35_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s4_p2_m10_1", "放", "fàng", "menaruh"),
            MatchPairItem("u35_s4_p2_m10_2", "关", "guān", "menutup / matikan"),
            MatchPairItem("u35_s4_p2_m3", "门窗", "ménchuāng", "pintu dan jendela"),
            MatchPairItem("u35_s4_p2_m4", "钥匙", "yàoshi", "kunci")
        )
    )
)
