package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 243 - Stage 1: Staf, Memimpin & Berkemajuan
 * Kosakata: 职员 (zhíyuán), 主导 (zhǔdǎo), 上进 (shàngjìn)
 */

val bab243Stage1Part1Exercises = listOf(
    Exercise(
        id = "u243_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这栋写字楼里有上千名公司职员",
        targetPinyin = "Zhèdòng xiězìlóu lǐ yǒu shàngqiān míng gōngsī zhíyuán",
        targetTranslation = "Di gedung perkantoran ini ada lebih dari seribu pegawai perusahaan.",
        dialogueSpeakerText = "这个重点项目由李经理负责主导",
        dialogueSpeakerPinyin = "Zhège zhòngdiǎn xiàngmù yóu Lǐjīnglǐ fùzé zhǔdǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("写字楼:xiězìlóu", "这栋:Zhèdòng", "职员:zhíyuán", "上千:shàngqiān", "公司:gōngsī", "有:yǒu", "名:míng", "里:lǐ"),
        correctAnswer = "这栋,写字楼,里,有,上千,名,公司,职员",
        audioToSpeak = "这栋写字楼里有上千名公司职员。"
    ),
    Exercise(
        id = "u243_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个重点项目由李经理负责主导",
        targetPinyin = "Zhège zhòngdiǎn xiàngmù yóu Lǐjīnglǐ fùzé zhǔdǎo",
        targetTranslation = "Proyek utama ini dipimpin oleh Manajer Li.",
        dialogueSpeakerText = "这栋写字楼里有上千名公司职员",
        dialogueSpeakerPinyin = "Zhèdòng xiězìlóu lǐ yǒu shàngqiān míng gōngsī zhíyuán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("项目:xiàngmù", "李经理:Lǐjīnglǐ", "负责:fùzé", "主导:zhǔdǎo", "重点:zhòngdiǎn", "这个:Zhège", "由:yóu"),
        correctAnswer = "这个,重点,项目,由,李经理,负责,主导",
        audioToSpeak = "这个重点项目由李经理负责主导。"
    ),
    Exercise(
        id = "u243_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这栋写字楼里有上千名公司职员",
        targetPinyin = "Zhèdòng xiězìlóu lǐ yǒu shàngqiān míng gōngsī zhíyuán",
        targetTranslation = "Di gedung perkantoran ini ada lebih dari seribu pegawai perusahaan.",
        sentenceWithBlank = "____ 写字楼 里 有 上千 名 公司 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这栋:Zhèdòng", "职员:zhíyuán", "写字楼:xiězìlóu", "上千:shàngqiān"),
        correctAnswer = "这栋,职员",
        audioToSpeak = "这栋写字楼里有上千名公司职员。"
    ),
    Exercise(
        id = "u243_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个重点项目由李经理负责主导",
        targetPinyin = "Zhège zhòngdiǎn xiàngmù yóu Lǐjīnglǐ fùzé zhǔdǎo",
        targetTranslation = "Proyek utama ini dipimpin oleh Manajer Li.",
        sentenceWithBlank = "____ 重点 项目 由 李经理 负责 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "主导:zhǔdǎo", "项目:xiàngmù", "李经理:Lǐjīnglǐ"),
        correctAnswer = "这个,主导",
        audioToSpeak = "这个重点项目由李经理负责主导。"
    ),
    Exercise(
        id = "u243_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s1_p1_p1_1", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true),
            PictureOption("u243_s1_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u243_s1_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u243_s1_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u243_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s1_p1_p2_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u243_s1_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u243_s1_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u243_s1_p1_p2_1", "memimpin / mendominasi", "", R.drawable.art_food_rice, true)
        )
    ),
    Exercise(
        id = "u243_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上进",
        targetPinyin = "shàngjìn",
        targetTranslation = "bersemangat maju",
        correctAnswer = "bersemangat maju",
        audioToSpeak = "上进",
        pictureOptions = listOf(
            PictureOption("u243_s1_p1_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u243_s1_p1_q3_pc1_opt4", "bersemangat maju", "", R.drawable.art_gram_future, true),
            PictureOption("u243_s1_p1_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u243_s1_p1_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u243_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拜访",
        targetPinyin = "bàifǎng",
        targetTranslation = "mengunjungi (formal)",
        correctAnswer = "mengunjungi (formal)",
        audioToSpeak = "拜访",
        pictureOptions = listOf(
            PictureOption("u243_s1_p1_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u243_s1_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u243_s1_p1_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u243_s1_p1_q3_pc2_opt3", "mengunjungi (formal)", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u243_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s1_p1_q3_1", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s1_p1_q3_2", "主导", "zhǔdǎo", "memimpin / mendominasi"),
            MatchPairItem("u243_s1_p1_q3_3", "上进", "shàngjìn", "bersemangat maju"),
            MatchPairItem("u243_s1_p1_q3_4", "拜访", "bàifǎng", "mengunjungi (formal)")
        )
    ),
    Exercise(
        id = "u243_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pegawai / staf kantor",
        sentenceWithBlank = "职员 (________)",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        correctAnswer = "zhiyuan",
        keyboardKeys = listOf("z", "h", "i", "y", "u", "a", "n", "e", "o", "b", "d", "g"),
        audioToSpeak = "职员"
    ),
    Exercise(
        id = "u243_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memimpin / mendominasi",
        sentenceWithBlank = "主导 (________)",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        correctAnswer = "zhudao",
        keyboardKeys = listOf("z", "h", "u", "d", "a", "o", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "主导"
    ),
    Exercise(
        id = "u243_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这栋 写字楼 里 有 上千 名 公司 职员",
        targetPinyin = "Zhèdòng xiězìlóu lǐ yǒu shàngqiān míng gōngsī zhíyuán",
        targetTranslation = "Di gedung perkantoran ini ada lebih dari seribu pegawai perusahaan.",
        options = listOf(
            "Di gedung perkantoran ini ada lebih dari seribu pegawai perusahaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di gedung perkantoran ini ada lebih dari seribu pegawai perusahaan.",
        audioToSpeak = "这栋写字楼里有上千名公司职员。"
    ),
    Exercise(
        id = "u243_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 重点 项目 由 李经理 负责 主导",
        targetPinyin = "Zhège zhòngdiǎn xiàngmù yóu Lǐjīnglǐ fùzé zhǔdǎo",
        targetTranslation = "Proyek utama ini dipimpin oleh Manajer Li.",
        options = listOf(
            "Proyek utama ini dipimpin oleh Manajer Li.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Proyek utama ini dipimpin oleh Manajer Li.",
        audioToSpeak = "这个重点项目由李经理负责主导。"
    ),
    Exercise(
        id = "u243_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这栋 写字楼 里 有 上千 名 公司 职员",
        targetPinyin = "Zhèdòng xiězìlóu lǐ yǒu shàngqiān míng gōngsī zhíyuán",
        targetTranslation = "Di gedung perkantoran ini ada lebih dari seribu pegawai perusahaan.",
        sentenceWithBlank = "Di gedung perkantoran ini ada lebih dari seribu ________ perusahaan.",
        options = listOf("bersemangat maju", "memimpin", "pegawai"),
        correctAnswer = "pegawai",
        audioToSpeak = "这栋写字楼里有上千名公司职员。"
    ),
    Exercise(
        id = "u243_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di gedung perkantoran ini ada lebih dari seribu pegawai perusahaan.",
        targetHanzi = "这栋 写字楼 里 有 上千 名 公司 职员",
        targetPinyin = "Zhèdòng xiězìlóu lǐ yǒu shàngqiān míng gōngsī zhíyuán",
        wordChips = listOf("写字楼:xiězìlóu", "这栋:Zhèdòng", "职员:zhíyuán", "上千:shàngqiān", "公司:gōngsī", "有:yǒu", "名:míng", "里:lǐ"),
        correctAnswer = "这栋,写字楼,里,有,上千,名,公司,职员",
        illustrationRes = 0,
        audioToSpeak = "这栋写字楼里有上千名公司职员。"
    ),
    Exercise(
        id = "u243_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Proyek utama ini dipimpin oleh Manajer Li.",
        targetHanzi = "这个 重点 项目 由 李经理 负责 主导",
        targetPinyin = "Zhège zhòngdiǎn xiàngmù yóu Lǐjīnglǐ fùzé zhǔdǎo",
        wordChips = listOf("项目:xiàngmù", "李经理:Lǐjīnglǐ", "负责:fùzé", "主导:zhǔdǎo", "重点:zhòngdiǎn", "这个:Zhège", "由:yóu"),
        correctAnswer = "这个,重点,项目,由,李经理,负责,主导",
        audioToSpeak = "这个重点项目由李经理负责主导。"
    )
)

val bab243Stage1Part2Exercises = listOf(
    Exercise(
        id = "u243_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s1_p2_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u243_s1_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u243_s1_p2_p1_1", "memimpin / mendominasi", "", R.drawable.art_food_rice, true),
            PictureOption("u243_s1_p2_p1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u243_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上进",
        targetPinyin = "shàngjìn",
        targetTranslation = "bersemangat maju",
        correctAnswer = "bersemangat maju",
        audioToSpeak = "上进",
        pictureOptions = listOf(
            PictureOption("u243_s1_p2_p2_1", "bersemangat maju", "", R.drawable.art_gram_future, true),
            PictureOption("u243_s1_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u243_s1_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u243_s1_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u243_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s1_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u243_s1_p2_q3_pc1_opt1", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true),
            PictureOption("u243_s1_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u243_s1_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u243_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拜访",
        targetPinyin = "bàifǎng",
        targetTranslation = "mengunjungi (formal)",
        correctAnswer = "mengunjungi (formal)",
        audioToSpeak = "拜访",
        pictureOptions = listOf(
            PictureOption("u243_s1_p2_q3_pc2_opt3", "mengunjungi (formal)", "", R.drawable.art_law_court, true),
            PictureOption("u243_s1_p2_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u243_s1_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u243_s1_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u243_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s1_p2_q3_1", "主导", "zhǔdǎo", "memimpin / mendominasi"),
            MatchPairItem("u243_s1_p2_q3_2", "上进", "shàngjìn", "bersemangat maju"),
            MatchPairItem("u243_s1_p2_q3_3", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s1_p2_q3_4", "拜访", "bàifǎng", "mengunjungi (formal)")
        )
    ),
    Exercise(
        id = "u243_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memimpin / mendominasi",
        sentenceWithBlank = "主导 (________)",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        correctAnswer = "zhudao",
        keyboardKeys = listOf("z", "h", "u", "d", "a", "o", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "主导"
    ),
    Exercise(
        id = "u243_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersemangat maju",
        sentenceWithBlank = "上进 (________)",
        targetHanzi = "上进",
        targetPinyin = "shàngjìn",
        correctAnswer = "shangjin",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "j", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "上进"
    ),
    Exercise(
        id = "u243_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 个 非常 上进 的 年轻人",
        targetPinyin = "Tā shì gè fēicháng shàngjìn de niánqīngrén",
        targetTranslation = "Dia adalah anak muda yang sangat bersemangat untuk maju.",
        options = listOf(
            "Dia adalah anak muda yang sangat bersemangat untuk maju.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia adalah anak muda yang sangat bersemangat untuk maju.",
        audioToSpeak = "他是个非常上进的年轻人。"
    ),
    Exercise(
        id = "u243_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 职员 入职 前 需要 参加 岗前 培训",
        targetPinyin = "Xīn zhíyuán rùzhí qián xūyào cānjiā gǎngqián péixùn",
        targetTranslation = "Pegawai baru perlu mengikuti pelatihan sebelum mulai bekerja.",
        options = listOf(
            "Pegawai baru perlu mengikuti pelatihan sebelum mulai bekerja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pegawai baru perlu mengikuti pelatihan sebelum mulai bekerja.",
        audioToSpeak = "新职员入职前需要参加岗前培训。"
    ),
    Exercise(
        id = "u243_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 是 个 非常 上进 的 年轻人",
        targetPinyin = "Tā shì gè fēicháng shàngjìn de niánqīngrén",
        targetTranslation = "Dia adalah anak muda yang sangat bersemangat untuk maju.",
        sentenceWithBlank = "Arti dari 「主导」 adalah ________.",
        options = listOf("pegawai", "memimpin", "bersemangat maju"),
        correctAnswer = "memimpin",
        audioToSpeak = "他是个非常上进的年轻人。"
    ),
    Exercise(
        id = "u243_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah anak muda yang sangat bersemangat untuk maju.",
        targetHanzi = "他 是 个 非常 上进 的 年轻人",
        targetPinyin = "Tā shì gè fēicháng shàngjìn de niánqīngrén",
        wordChips = listOf("上进:shàngjìn", "是:shì", "年轻人:niánqīngrén", "的:de", "个:gè", "他:Tā", "非常:fēicháng"),
        correctAnswer = "他,是,个,非常,上进,的,年轻人",
        illustrationRes = 0,
        audioToSpeak = "他是个非常上进的年轻人。"
    ),
    Exercise(
        id = "u243_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pegawai baru perlu mengikuti pelatihan sebelum mulai bekerja.",
        targetHanzi = "新 职员 入职 前 需要 参加 岗前 培训",
        targetPinyin = "Xīn zhíyuán rùzhí qián xūyào cānjiā gǎngqián péixùn",
        wordChips = listOf("培训:péixùn", "新:Xīn", "职员:zhíyuán", "岗前:gǎngqián", "入职:rùzhí", "参加:cānjiā", "前:qián", "需要:xūyào"),
        correctAnswer = "新,职员,入职,前,需要,参加,岗前,培训",
        audioToSpeak = "新职员入职前需要参加岗前培训。"
    )
)
