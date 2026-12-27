package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab174Stage5Part1Exercises = listOf(
    Exercise(
        id = "u174_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中期",
        targetPinyin = "zhōngqī",
        targetTranslation = "pertengahan periode",
        correctAnswer = "pertengahan periode",
        audioToSpeak = "中期",
        pictureOptions = listOf(
            PictureOption("u174_s5_p1_opt1_1", "pertengahan periode", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u174_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u174_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u174_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u174_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中药",
        targetPinyin = "zhōngyào",
        targetTranslation = "obat tradisional Tiongkok",
        correctAnswer = "obat tradisional Tiongkok",
        audioToSpeak = "中药",
        pictureOptions = listOf(
            PictureOption("u174_s5_p1_opt2_1", "obat tradisional Tiongkok", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u174_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u174_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u174_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u174_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s5_p1_m3_1", "中期", "zhōngqī", "pertengahan periode"),
            MatchPairItem("u174_s5_p1_m3_2", "中药", "zhōngyào", "obat tradisional Tiongkok"),
            MatchPairItem("u174_s5_p1_m3_3", "中医", "zhōngyī", "pengobatan tradisional (TCM)"),
            MatchPairItem("u174_s5_p1_m3_4", "族", "zú", "suku / golongan")
        )
    ),

    Exercise(
        id = "u174_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertengahan periode",
        sentenceWithBlank = "中期 (________)",
        targetHanzi = "中期",
        targetPinyin = "zhōngqī",
        correctAnswer = "zhongqi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "q", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "中期"
    ),

    Exercise(
        id = "u174_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "obat tradisional Tiongkok",
        sentenceWithBlank = "中药 (________)",
        targetHanzi = "中药",
        targetPinyin = "zhōngyào",
        correctAnswer = "zhongyao",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "y", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "中药"
    ),

    Exercise(
        id = "u174_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 古塔 建 于 明朝 中期 。",
        targetPinyin = "Zhè zuò gǔtǎ jiàn yú Míngcháo zhōngqī .",
        targetTranslation = "Pagoda kuno ini dibangun pada pertengahan Dinasti Ming.",
        correctAnswer = "Pagoda kuno ini dibangun pada pertengahan Dinasti Ming.",
        audioToSpeak = "这座古塔建于明朝中期。",
        options = listOf(
            "Pagoda kuno ini dibangun pada pertengahan Dinasti Ming.",
            "Obat tradisional Tiongkok ini rasanya memang agak pahit.",
            "Banyak orang memilih pengobatan tradisional Tiongkok untuk menjaga kesehatan.",
            "Di provinsi ini tinggal berbagai suku bangsa dengan rukun."
        )
    ),

    Exercise(
        id = "u174_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "医生 给 他 开 了 几 副 调理 身体 的 中药 。",
        targetPinyin = "Yīshēng gěi tā kāi le jǐ fù tiáolǐ shēntǐ de zhōngyào .",
        targetTranslation = "Dokter meresepkan beberapa paket obat tradisional Tiongkok untuk memulihkan tubuhnya.",
        correctAnswer = "Dokter meresepkan beberapa paket obat tradisional Tiongkok untuk memulihkan tubuhnya.",
        illustrationRes = 0,
        audioToSpeak = "医生给他开了几副调理身体的中药。",
        options = listOf(
            "Dokter meresepkan beberapa paket obat tradisional Tiongkok untuk memulihkan tubuhnya.",
            "Proyek ini sudah memasuki tahap pertengahan.",
            "Klinik pengobatan tradisional Tiongkok itu selalu ramai.",
            "Pakaian adat suku ini sangat berwarna-warni."
        )
    ),

    Exercise(
        id = "u174_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Proyek diperkirakan selesai seluruhnya pada pertengahan tahun depan.",
        targetHanzi = "工程 预计 在 明年 中期 全部 完成 。",
        targetPinyin = "Gōngchéng yùjì zài míngnián zhōngqī quánbù wánchéng .",
        wordChips = listOf("工程:Gōngchéng", "预计:yùjì", "在:zài", "明年:míngnián", "中期:zhōngqī", "全部:quánbù", "完成:wánchéng", "。:."),
        correctAnswer = "工程,预计,在,明年,中期,全部,完成,。",
        illustrationRes = 0,
        audioToSpeak = "工程预计在明年中期全部完成。"
    ),

    Exercise(
        id = "u174_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun obat tradisional Tiongkok agak pahit, tetapi khasiatnya sangat bagus.",
        targetHanzi = "虽然 中药 有点 苦 ， 但是 效果 很 不错 。",
        targetPinyin = "Suīrán zhōngyào yǒudiǎn kǔ , dànshì xiàoguǒ hěn búcuò .",
        wordChips = listOf("虽然:Suīrán", "中药:zhōngyào", "有点:yǒudiǎn", "苦:kǔ", "，:,", "但是:dànshì", "效果:xiàoguǒ", "很:hěn", "不错:búcuò", "。:."),
        correctAnswer = "虽然,中药,有点,苦,，,但是,效果,很,不错,。",
        audioToSpeak = "虽然中药有点苦，但是效果很不错。"
    ),

    Exercise(
        id = "u174_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Minggu depan kami harus mengumpulkan laporan pertengahan riset.",
        targetHanzi = "下周 我们 要 提交 课题 的 中期 报告 。",
        targetPinyin = "Xiàzhōu wǒmen yào tíjiāo kètí de zhōngqī bàogào .",
        wordChips = listOf("下周:Xiàzhōu", "我们:wǒmen", "要:yào", "提交:tíjiāo", "课题:kètí", "的:de", "中期:zhōngqī", "报告:bàogào", "。:."),
        correctAnswer = "下周,我们,要,提交,课题,的,中期,报告,。",
        audioToSpeak = "下周我们要提交课题的中期报告。"
    )
)

val bab174Stage5Part2Exercises = listOf(
    Exercise(
        id = "u174_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中医",
        targetPinyin = "zhōngyī",
        targetTranslation = "pengobatan tradisional (TCM)",
        correctAnswer = "pengobatan tradisional (TCM)",
        audioToSpeak = "中医",
        pictureOptions = listOf(
            PictureOption("u174_s5_p2_opt1_1", "pengobatan tradisional (TCM)", "", R.drawable.art_person_dokter, true),
            PictureOption("u174_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u174_s5_p2_opt1_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u174_s5_p2_opt1_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    Exercise(
        id = "u174_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "族",
        targetPinyin = "zú",
        targetTranslation = "suku / golongan",
        correctAnswer = "suku / golongan",
        audioToSpeak = "族",
        pictureOptions = listOf(
            PictureOption("u174_s5_p2_opt2_1", "suku / golongan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u174_s5_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u174_s5_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u174_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u174_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s5_p2_m3_1", "中期", "zhōngqī", "pertengahan periode"),
            MatchPairItem("u174_s5_p2_m3_2", "中药", "zhōngyào", "obat tradisional Tiongkok"),
            MatchPairItem("u174_s5_p2_m3_3", "中医", "zhōngyī", "pengobatan tradisional (TCM)"),
            MatchPairItem("u174_s5_p2_m3_4", "族", "zú", "suku / golongan")
        )
    ),

    Exercise(
        id = "u174_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengobatan tradisional (TCM)",
        sentenceWithBlank = "中医 (________)",
        targetHanzi = "中医",
        targetPinyin = "zhōngyī",
        correctAnswer = "zhongyi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "y", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "中医"
    ),

    Exercise(
        id = "u174_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suku / golongan",
        sentenceWithBlank = "族 (________)",
        targetHanzi = "族",
        targetPinyin = "zú",
        correctAnswer = "zu",
        keyboardKeys = listOf("z", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "族"
    ),

    Exercise(
        id = "u174_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中医 讲究 预防 为主 和 整体 调理 。",
        targetPinyin = "Zhōngyī jiǎngjiu yùfáng wéizhǔ hé zhěngtǐ tiáolǐ .",
        targetTranslation = "Pengobatan tradisional Tiongkok menekankan pencegahan dan perawatan menyeluruh.",
        correctAnswer = "Pengobatan tradisional Tiongkok menekankan pencegahan dan perawatan menyeluruh.",
        audioToSpeak = "中医讲究预防为主和整体调理。",
        options = listOf(
            "Pengobatan tradisional Tiongkok menekankan pencegahan dan perawatan menyeluruh.",
            "Sekarang banyak anak muda yang termasuk golongan pekerja kantoran.",
            "Laporan pertengahan semester akan dibagikan besok.",
            "Nenek sedang merebus obat herbal tradisional di dapur."
        )
    ),

    Exercise(
        id = "u174_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "云南 居住 着 很多 少数 民 族 。",
        targetPinyin = "Yúnnán jūzhù zhe hěnduō shǎoshù mín zú .",
        targetTranslation = "Di Yunnan tinggal banyak suku minoritas.",
        correctAnswer = "Di Yunnan tinggal banyak suku minoritas.",
        illustrationRes = 0,
        audioToSpeak = "云南居住着很多少数民族。",
        options = listOf(
            "Di Yunnan tinggal banyak suku minoritas.",
            "Ia pergi ke dokter pengobatan tradisional Tiongkok untuk akupunktur.",
            "Pembangunan tahap pertengahan berjalan sangat lancar.",
            "Aroma obat herbal tradisional tercium dari apotek itu."
        )
    ),

    Exercise(
        id = "u174_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek sangat percaya pada metode menjaga kesehatan ala pengobatan Tiongkok.",
        targetHanzi = "爷爷 非常 相信 中医 养生 的 方法 。",
        targetPinyin = "Yéye fēicháng xiāngxìn zhōngyī yǎngshēng de fāngfǎ .",
        wordChips = listOf("爷爷:Yéye", "非常:fēicháng", "相信:xiāngxìn", "中医:zhōngyī", "养生:yǎngshēng", "的:de", "方法:fāngfǎ", "。:."),
        correctAnswer = "爷爷,非常,相信,中医,养生,的,方法,。",
        illustrationRes = 0,
        audioToSpeak = "爷爷非常相信中医养生的方法。"
    ),

    Exercise(
        id = "u174_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang di kereta bawah tanah banyak orang yang termasuk golongan penunduk layar ponsel.",
        targetHanzi = "现在 地铁 上 很 多 人 都 是 低头 族 。",
        targetPinyin = "Xiànzài dìtiě shàng hěn duō rén dōu shì dītóu zú .",
        wordChips = listOf("现在:Xiànzài", "地铁:dìtiě", "上:shàng", "很:hěn", "多:duō", "人:rén", "都:dōu", "是:shì", "低头:dītóu", "族:zú", "。:."),
        correctAnswer = "现在,地铁,上,很,多,人,都,是,低头,族,。",
        audioToSpeak = "现在地铁上很多人都是低头族。"
    ),

    Exercise(
        id = "u174_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rakyat dari berbagai suku bersatu bersama membangun kampung halaman.",
        targetHanzi = "各 族 人民 团结 在 一起 ， 共同 建设 家园 。",
        targetPinyin = "Gè zú rénmín tuánjié zài yìqǐ , gòngtóng jiànshè jiāyuán .",
        wordChips = listOf("各:Gè", "族:zú", "人民:rénmín", "团结:tuánjié", "在:zài", "一起:yìqǐ", "，:,", "共同:gòngtóng", "建设:jiànshè", "家园:jiāyuán", "。:."),
        correctAnswer = "各,族,人民,团结,在,一起,，,共同,建设,家园,。",
        audioToSpeak = "各族人民团结在一起，共同建设家园。"
    )
)
