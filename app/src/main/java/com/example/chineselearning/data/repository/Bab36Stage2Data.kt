package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab36Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (层 -> lantai / tingkat)
    Exercise(
        id = "u36_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "层",
        targetPinyin = "céng",
        targetTranslation = "lantai / tingkat",
        correctAnswer = "lantai / tingkat",
        audioToSpeak = "层",
        pictureOptions = listOf(
            PictureOption("u36_s2_p1_opt1", "lantai / tingkat", "", R.drawable.ic_work_office_building, true),
            PictureOption("u36_s2_p1_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s2_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s2_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kantor kami ada di lantai delapan.)
    Exercise(
        id = "u36_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kantor kami berada di lantai delapan gedung ini.",
        targetHanzi = "我们 的 办公室 在 第 八 层 。",
        targetPinyin = "Wǒmen de bàngōngshì zài dì bā céng .",
        wordChips = listOf("我们:wǒmen", "的:de", "办公室:bàngōngshì", "在:zài", "第:dì", "八:bā", "层:céng", "。:."),
        correctAnswer = "我们,的,办公室,在,第,八,层,。",
        audioToSpeak = "我们的办公室位于这座大楼的第八层。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lantai & Aman)
    Exercise(
        id = "u36_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s2_p1_m1", "层", "céng", "lantai / tingkat"),
            MatchPairItem("u36_s2_p1_m2", "安全", "ānquán", "aman / selamat"),
            MatchPairItem("u36_s2_p1_m3", "办公室", "bàngōngshì", "kantor"),
            MatchPairItem("u36_s2_p1_m4", "马路", "mǎlù", "jalan raya")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (lantai -> céng)
    Exercise(
        id = "u36_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lantai / tingkat",
        sentenceWithBlank = "层 (________)",
        targetHanzi = "层",
        targetPinyin = "céng",
        correctAnswer = "ceng",
        keyboardKeys = listOf("c", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "层"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menyeberang jalan harus memperhatikan keselamatan.",
        targetHanzi = "过 马路 一定 要 注意 交通 安全 。",
        targetPinyin = "Guò mǎlù yídìng yào zhùyì jiāotōng ānquán .",
        wordChips = listOf("过:guò", "马路:mǎlù", "一定:yídìng", "要:yào", "注意:zhùyì", "交通:jiāotōng", "安全:ānquán", "。:."),
        correctAnswer = "过,马路,一定,要,注意,交通,安全,。",
        illustrationRes = 0,
        audioToSpeak = "过马路的时候一定要注意交通安全。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "住 在 这 个 楼层 非常 安全 。",
        targetPinyin = "Zhù zài zhè gè lóucéng fēicháng ānquán .",
        targetTranslation = "Tinggal di lantai ini sangat aman.",
        correctAnswer = "Zhù zài zhè gè lóucéng fēicháng ānquán .\n住 在 这 个 楼层 非常 安全 。",
        options = listOf(
            "Zhù zài zhè gè lóucéng fēicháng ānquán .\n住 在 这 个 楼层 非常 安全 。",
            "Zhù zài nà gè xiǎoqū fēicháng fāngbiàn .\n住 在 那 个 小区 非常 方便 。",
            "Zǒu zài zhè tiáo jiēdào fēicháng rènao .\n走 在 这 条 街道 非常 热闹 。"
        ),
        audioToSpeak = "住在这个楼层非常安全。"
    ),

    // 7. Soal 7: Pilihan Gambar (安全 -> aman / keselamatan)
    Exercise(
        id = "u36_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安全",
        targetPinyin = "ānquán",
        targetTranslation = "aman / keselamatan",
        correctAnswer = "aman / keselamatan",
        audioToSpeak = "安全",
        pictureOptions = listOf(
            PictureOption("u36_s2_p1_opt7_1", "aman / keselamatan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s2_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s2_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u36_s2_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (aman -> ānquán)
    Exercise(
        id = "u36_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aman / keselamatan",
        sentenceWithBlank = "安全 (________)",
        targetHanzi = "安全",
        targetPinyin = "ānquán",
        correctAnswer = "anquan",
        keyboardKeys = listOf("a", "n", "q", "u", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "安全"
    ),

    // 9. Soal 9: Susun Kalimat (Keluarga kami tinggal di lantai tiga.)
    Exercise(
        id = "u36_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keluarga kami tinggal di lantai tiga gedung ini.",
        targetHanzi = "我家 住 在 这 栋 楼 的 三 层 。",
        targetPinyin = "Wǒjiā zhù zài zhè dòng lóu de sān céng .",
        wordChips = listOf("我家:wǒjiā", "住:zhù", "在:zài", "这:zhè", "栋:dòng", "楼:lóu", "的:de", "三:sān", "层:céng", "。:."),
        correctAnswer = "我家,住,在,这,栋,楼,的,三,层,。",
        audioToSpeak = "我家住在这一栋楼的三层。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lantai & Aman)
    Exercise(
        id = "u36_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s2_p1_m10_1", "层", "céng", "lantai / tingkat"),
            MatchPairItem("u36_s2_p1_m2", "安全", "ānquán", "aman"),
            MatchPairItem("u36_s2_p1_m3", "注意", "zhùyì", "memperhatikan"),
            MatchPairItem("u36_s2_p1_m4", "交通", "jiāotōng", "lalu lintas")
        )
    )
)

val bab36Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (安静 -> tenang / sunyi)
    Exercise(
        id = "u36_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安静",
        targetPinyin = "ānjìng",
        targetTranslation = "tenang / sunyi",
        correctAnswer = "tenang / sunyi",
        audioToSpeak = "安静",
        pictureOptions = listOf(
            PictureOption("u36_s2_p2_opt1", "tenang / sunyi", "", R.drawable.art_person_murid, true),
            PictureOption("u36_s2_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u36_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Di perpustakaan tenang untuk baca buku.)
    Exercise(
        id = "u36_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam perpustakaan sangat tenang, cocok untuk membaca.",
        targetHanzi = "图书馆 里 很 安静 ， 适合 看书 。",
        targetPinyin = "Túshūguǎn lǐ hěn ānjìng , shìhé kànshū .",
        wordChips = listOf("图书馆:túshūguǎn", "里:lǐ", "很:hěn", "安静:ānjìng", "，:,", "适合:shìhé", "看书:kànshū", "。:."),
        correctAnswer = "图书馆,里,很,安静,，,适合,看书,。",
        audioToSpeak = "图书馆里非常安静，适合专心看书。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tenang & Lingkungan)
    Exercise(
        id = "u36_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s2_p2_m1", "安静", "ānjìng", "tenang / sunyi"),
            MatchPairItem("u36_s2_p2_m2", "环境", "huánjìng", "lingkungan"),
            MatchPairItem("u36_s2_p2_m3", "图书馆", "túshūguǎn", "perpustakaan"),
            MatchPairItem("u36_s2_p2_m4", "优美", "yōuměi", "indah asri")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tenang -> ānjìng)
    Exercise(
        id = "u36_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenang / sunyi",
        sentenceWithBlank = "安静 (________)",
        targetHanzi = "安静",
        targetPinyin = "ānjìng",
        correctAnswer = "anjing",
        keyboardKeys = listOf("a", "n", "j", "i", "g", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "安静"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lingkungan hidup di sini sangat indah dan asri.",
        targetHanzi = "这里 的 生活 环境 非常 优美 宜人 。",
        targetPinyin = "Zhèlǐ de shēnghuó huánjìng fēicháng yōuměi yírén .",
        wordChips = listOf("这里:zhèlǐ", "的:de", "生活:shēnghuó", "环境:huánjìng", "非常:fēicháng", "优美:yōuměi", "宜人:yírén", "。:."),
        correctAnswer = "这里,的,生活,环境,非常,优美,宜人,。",
        illustrationRes = 0,
        audioToSpeak = "这里的生活环境非常优美宜人。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 间 房间 很 安静 ， 睡 得 好 。",
        targetPinyin = "Zhè jiān fángjiān hěn ānjìng , shuì de hǎo .",
        targetTranslation = "Kamar ini sangat tenang, tidurnya nyenyak.",
        correctAnswer = "Zhè jiān fángjiān hěn ānjìng , shuì de hǎo .\n这 间 房间 很 安静 ， 睡 得 好 。",
        options = listOf(
            "Zhè jiān fángjiān hěn ānjìng , shuì de hǎo .\n这 间 房间 很 安静 ， 睡 得 好 。",
            "Nà gè jiàoshì hěn míngliàng , xué de hǎo .\n那 个 教室 很 明亮 ， 学 得 好 。",
            "Zhè suǒ yīyuàn hěn gānjìng , zhì de hǎo .\n这 所 医院 很 干净 ， 治 得 好 。"
        ),
        audioToSpeak = "这间房间很安静，睡得好。"
    ),

    // 7. Soal 7: Pilihan Gambar (环境 -> lingkungan)
    Exercise(
        id = "u36_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "环境",
        targetPinyin = "huánjìng",
        targetTranslation = "lingkungan",
        correctAnswer = "lingkungan",
        audioToSpeak = "环境",
        pictureOptions = listOf(
            PictureOption("u36_s2_p2_opt7_1", "lingkungan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s2_p2_opt7_2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s2_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s2_p2_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (lingkungan -> huánjìng)
    Exercise(
        id = "u36_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lingkungan",
        sentenceWithBlank = "环境 (________)",
        targetHanzi = "环境",
        targetPinyin = "huánjìng",
        correctAnswer = "huanjing",
        keyboardKeys = listOf("h", "u", "a", "n", "j", "i", "g", "e", "o", "b", "d", "l"),
        audioToSpeak = "环境"
    ),

    // 9. Soal 9: Susun Kalimat (Kita harus melindungi lingkungan kampus.)
    Exercise(
        id = "u36_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menjaga lingkungan kebersihan kampus.",
        targetHanzi = "我们 要 保护 校园 的 卫生 环境 。",
        targetPinyin = "Wǒmen yào bǎohù xiàoyuán de wèishēng huánjìng .",
        wordChips = listOf("我们:wǒmen", "要:yào", "保护:bǎohù", "校园:xiàoyuán", "的:de", "卫生:wèishēng", "环境:huánjìng", "。:."),
        correctAnswer = "我们,要,保护,校园,的,卫生,环境,。",
        audioToSpeak = "我们要保护校园的卫生环境。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tenang & Lingkungan)
    Exercise(
        id = "u36_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s2_p2_m10_1", "安静", "ānjìng", "tenang"),
            MatchPairItem("u36_s2_p2_m10_2", "环境", "huánjìng", "lingkungan"),
            MatchPairItem("u36_s2_p2_m3", "保护", "bǎohù", "melindungi"),
            MatchPairItem("u36_s2_p2_m4", "校园", "xiàoyuán", "kampus")
        )
    )
)
