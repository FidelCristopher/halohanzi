package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab53Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (除了 -> selain di samping itu)
    Exercise(
        id = "u53_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "除了",
        targetPinyin = "chúle",
        targetTranslation = "selain",
        correctAnswer = "selain",
        audioToSpeak = "除了",
        pictureOptions = listOf(
            PictureOption("u53_s5_p1_opt1", "selain", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u53_s5_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u53_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Selain izin sakit semua hadir tepat waktu.)
    Exercise(
        id = "u53_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selain izin sakit, seluruh siswa tepat waktu hadir lengkap.",
        targetHanzi = "除了 生病 请假 ， 同学 全部 准时 到齐 。",
        targetPinyin = "Chúle shēngbìng qǐngjià , tóngxué quánbù zhǔnshí dàoqí .",
        wordChips = listOf("除了:Chúle", "生病:shēngbìng", "请假:qǐngjià", "，:,", "同学:tóngxué", "全部:quánbù", "准时:zhǔnshí", "到齐:dàoqí", "。:."),
        correctAnswer = "除了,生病,请假,，,同学,全部,准时,到齐,。",
        audioToSpeak = "除了极少数几位生病的同学请假，全班大部分人都到齐了。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Selain & Mengira Keliru)
    Exercise(
        id = "u53_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s5_p1_m1", "除了", "chúle", "selain"),
            MatchPairItem("u53_s5_p1_m2", "以为", "yǐwéi", "mengira keliru"),
            MatchPairItem("u53_s5_p1_m3", "到齐", "dàoqí", "hadir lengkap"),
            MatchPairItem("u53_s5_p1_m4", "轻松", "qīngsōng", "santai rileks")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (selain -> chúle)
    Exercise(
        id = "u53_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selain / di samping itu",
        sentenceWithBlank = "除了 (________)",
        targetHanzi = "除了",
        targetPinyin = "chúle",
        correctAnswer = "chule",
        keyboardKeys = listOf("c", "h", "u", "l", "e", "a", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "除了"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia kira wawancara sulit, faktanya amat santai.",
        targetHanzi = "他 以为 面试 很 难 ， 实际 挺 轻松 。",
        targetPinyin = "Tā yǐwéi miànshì hěn nán , shíjì tǐng qīngsōng .",
        wordChips = listOf("他:Tā", "以为:yǐwéi", "面试:miànshì", "很:hěn", "难:nán", "，:,", "实际:shíjì", "挺:tǐng", "轻松:qīngsōng", "。:."),
        correctAnswer = "他,以为,面试,很,难,，,实际,挺,轻松,。",
        illustrationRes = 0,
        audioToSpeak = "他原本以为这次面试题目会非常难，没想到实际氛围很轻松。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 原来 以为 你 已经 坐 车 回家 了 。",
        targetPinyin = "Wǒ yuánlái yǐwéi nǐ yǐjīng zuò chē huíjiā le .",
        targetTranslation = "Saya kira tadinya kamu sudah naik mobil pulang.",
        correctAnswer = "Wǒ yuánlái yǐwéi nǐ yǐjīng zuò chē huíjiā le .\n我 原来 以为 你 已经 坐 车 回家 了 。",
        options = listOf(
            "Wǒ yuánlái yǐwéi nǐ yǐjīng zuò chē huíjiā le .\n我 原来 以为 你 已经 坐 车 回家 了 。",
            "Wú qǐchū liàoxiǎng géxià yèyǐ chéng chē fǎnshè yǐ .\n吾 起初 料想 阁下 业已 乘 车 返舍 矣 。",
            "Yú běnlái cāiduó zhūgōng jìnjiē tà tú guījiā ba .\n余 本来 猜度 诸公 尽皆 踏 途 归家 罢 。"
        ),
        audioToSpeak = "我原来以为你已经坐车回家了。"
    ),

    // 7. Soal 7: Pilihan Gambar (以为 -> mengira keliru asumsi)
    Exercise(
        id = "u53_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以为",
        targetPinyin = "yǐwéi",
        targetTranslation = "mengira",
        correctAnswer = "mengira",
        audioToSpeak = "以为",
        pictureOptions = listOf(
            PictureOption("u53_s5_p1_opt7_1", "mengira", "", R.drawable.art_body_face, true),
            PictureOption("u53_s5_p1_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u53_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u53_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mengira -> yǐwéi)
    Exercise(
        id = "u53_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengira keliru / menyangka",
        sentenceWithBlank = "以为 (________)",
        targetHanzi = "以为",
        targetPinyin = "yǐwéi",
        correctAnswer = "yiwei",
        keyboardKeys = listOf("y", "i", "w", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "以为"
    ),

    // 9. Soal 9: Susun Kalimat (Selain libur resmi toko ini buka tiap hari.)
    Exercise(
        id = "u53_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selain hari libur resmi, toko ini beroperasi setiap hari.",
        targetHanzi = "除了 法定 节日 ， 这 家 商店 每天 营业 。",
        targetPinyin = "Chúle fǎdìng jiérì , zhè jiā shāngdiàn měitiān yíngyè .",
        wordChips = listOf("除了:Chúle", "法定:fǎdìng", "节日:jiérì", "，:,", "这:zhè", "家:jiā", "商店:shāngdiàn", "每天:měitiān", "营业:yíngyè", "。:."),
        correctAnswer = "除了,法定,节日,，,这,家,商店,每天,营业,。",
        audioToSpeak = "除了法定节日，这家商店每天营业。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Selain & Menyangka)
    Exercise(
        id = "u53_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s5_p1_m10_1", "除了", "chúle", "selain itu"),
            MatchPairItem("u53_s5_p1_m10_2", "以为", "yǐwéi", "mengira salah"),
            MatchPairItem("u53_s5_p1_m3", "营业", "yíngyè", "beroperasi buka"),
            MatchPairItem("u53_s5_p1_m4", "节日", "jiérì", "hari libur raya")
        )
    )
)

val bab53Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (其实 -> sebenarnya faktanya)
    Exercise(
        id = "u53_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其实",
        targetPinyin = "qíshí",
        targetTranslation = "sebenarnya",
        correctAnswer = "sebenarnya",
        audioToSpeak = "其实",
        pictureOptions = listOf(
            PictureOption("u53_s5_p2_opt1", "sebenarnya", "", R.drawable.ic_edu_study, true),
            PictureOption("u53_s5_p2_opt2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u53_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kira tata bahasa rumit padahal kaidah hidup.)
    Exercise(
        id = "u53_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengira tata bahasa rumit, nyatanya kaidahnya cukup hidup.",
        targetHanzi = "以为 语法 复杂 ， 其实 规律 相当 生动 。",
        targetPinyin = "Yǐwéi yǔfǎ fùzá , qíshí guīlǜ xiāngdāng shēngdòng .",
        wordChips = listOf("以为:Yǐwéi", "语法:yǔfǎ", "复杂:fùzá", "，:,", "其实:qíshí", "规律:guīlǜ", "相当:xiāngdāng", "生动:shēngdòng", "。:."),
        correctAnswer = "以为,语法,复杂,，,其实,规律,相当,生动,。",
        audioToSpeak = "很多人以为汉语语法复杂难学，其实掌握了核心规律就非常生动。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Faktanya & Yang Lain)
    Exercise(
        id = "u53_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s5_p2_m1", "其实", "qíshí", "sebenarnya"),
            MatchPairItem("u53_s5_p2_m2", "其他", "qítā", "yang lainnya"),
            MatchPairItem("u53_s5_p2_m3_1", "规律", "guīlǜ", "kaidah pola"),
            MatchPairItem("u53_s5_p2_m4", "锁门", "suǒmén", "kunci pintu")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (sebenarnya -> qíshí)
    Exercise(
        id = "u53_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebenarnya / faktanya",
        sentenceWithBlank = "其实 (________)",
        targetHanzi = "其实",
        targetPinyin = "qíshí",
        correctAnswer = "qishi",
        keyboardKeys = listOf("q", "i", "s", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "其实"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua kantor lain di gedung sudah padam dan kunci pintu.",
        targetHanzi = "大楼 其他 办公室 都 已经 熄灯 锁门 。",
        targetPinyin = "Dàlóu qítā bàngōngshì dōu yǐjīng xīdēng suǒmén .",
        wordChips = listOf("大楼:Dàlóu", "其他:qítā", "办公室:bàngōngshì", "都:dōu", "已经:yǐjīng", "熄灯:xīdēng", "锁门:suǒmén", "。:."),
        correctAnswer = "大楼,其他,办公室,都,已经,熄灯,锁门,。",
        illustrationRes = 0,
        audioToSpeak = "除了一号会议室正在研讨，大楼其他所有的办公室都已经熄灯锁门。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看着 复杂 ， 其实 掌握 起来 非常 容易 。",
        targetPinyin = "Kànzhe fùzá , qíshí zhǎngwò qǐlai fēicháng róngyì .",
        targetTranslation = "Tampak rumit, sebenarnya dikuasai sangatlah mudah.",
        correctAnswer = "Kànzhe fùzá , qíshí zhǎngwò qǐlai fēicháng róngyì .\n看着 复杂 ， 其实 掌握 起来 非常 容易 。",
        options = listOf(
            "Kànzhe fùzá , qíshí zhǎngwò qǐlai fēicháng róngyì .\n看着 复杂 ， 其实 掌握 起来 非常 容易 。",
            "Shìzhī fēnluàn , shízé lǐnghuì kāilái jíqí shùndang .\n视之 纷乱 ， 实则 领会 开来 极其 顺当 。",
            "Guānqí fánsuǒ , shíqíng cāntòu qījiān fènwài jiǎnyì .\n观其 繁琐 ， 实情 参透 期间 分外 简易 。"
        ),
        audioToSpeak = "看着复杂，其实掌握起来非常容易。"
    ),

    // 7. Soal 7: Pilihan Gambar (其他 -> yang lain / lainnya)
    Exercise(
        id = "u53_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其他",
        targetPinyin = "qítā",
        targetTranslation = "lainnya",
        correctAnswer = "lainnya",
        audioToSpeak = "其他",
        pictureOptions = listOf(
            PictureOption("u53_s5_p2_opt7_1", "lainnya", "", R.drawable.ic_tour_flight_ticket, true),
            PictureOption("u53_s5_p2_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u53_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u53_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (yang lain -> qítā)
    Exercise(
        id = "u53_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang lain / lainnya",
        sentenceWithBlank = "其他 (________)",
        targetHanzi = "其他",
        targetPinyin = "qítā",
        correctAnswer = "qita",
        keyboardKeys = listOf("q", "i", "t", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "其他"
    ),

    // 9. Soal 9: Susun Kalimat (Apakah kamu masih ada pertanyaan lain?)
    Exercise(
        id = "u53_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu apakah masih ada keraguan lain yang ingin ditanyakan?",
        targetHanzi = "你 还有 其他 的 疑问 想 提问 吗 ？",
        targetPinyin = "Nǐ háiyǒu qítā de yíwèn xiǎng tíwèn ma ?",
        wordChips = listOf("你:Nǐ", "还有:háiyǒu", "其他:qítā", "的:de", "疑问:yíwèn", "想:xiǎng", "提问:tíwèn", "吗:ma", "？:?"),
        correctAnswer = "你,还有,其他,的,疑问,想,提问,吗,？",
        audioToSpeak = "你还有其他的疑问想提问吗？"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Hubungan Logika Bab 53)
    Exercise(
        id = "u53_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s5_p2_m10_1", "不但", "búdàn", "bukan hanya"),
            MatchPairItem("u53_s5_p2_m10_2", "而且", "érqiě", "bahkan serta"),
            MatchPairItem("u53_s5_p2_m3", "其实", "qíshí", "sebenarnya"),
            MatchPairItem("u53_s5_p2_m4", "其他", "qítā", "yang lain")
        )
    )
)
