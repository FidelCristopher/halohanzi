package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 72: Keuangan Pribadi, Bank & Anggaran - STAGE 5
// =========================================================================

val bab72Stage5Part1Exercises = listOf(
    Exercise(
        id = "u72_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生命",
        targetPinyin = "shēngmìng",
        targetTranslation = "kehidupan / nyawa",
        correctAnswer = "kehidupan / nyawa",
        audioToSpeak = "生命",
        pictureOptions = listOf(
            PictureOption("u72_s5_p1_opt1_1", "kehidupan / nyawa", "", R.drawable.art_med_healthy, true),
            PictureOption("u72_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u72_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u72_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u72_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Air bersih dan udara segar sangat penting bagi segala kehidupan.",
        targetHanzi = "清洁 的 水源 和 空气 对 生命 非常 重要",
        targetPinyin = "Qīngjié de shuǐyuán hé kōngqì duì shēngmìng fēicháng zhòngyào",
        wordChips = listOf("清洁:Qīngjié", "的:de", "水源:shuǐyuán", "和:hé", "空气:kōngqì", "对:duì", "生命:shēngmìng", "非常:fēicháng", "重要:zhòngyào"),
        correctAnswer = "清洁,的,水源,和,空气,对,生命,非常,重要",
        audioToSpeak = "清洁的水源和空气对生命非常重要。"
    ),

    Exercise(
        id = "u72_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s5_p1_m3_1", "生命", "shēngmìng", "kehidupan / nyawa"),
            MatchPairItem("u72_s5_p1_m3_2", "学费", "xuéfèi", "biaya pendidikan / SPP"),
            MatchPairItem("u72_s5_p1_m3_3", "珍惜", "zhēnxī", "menghargai / menyayangi"),
            MatchPairItem("u72_s5_p1_m3_4", "奖学金", "jiǎngxuéjīn", "beasiswa")
        )
    ),

    Exercise(
        id = "u72_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kehidupan / nyawa",
        sentenceWithBlank = "生命 (________)",
        targetHanzi = "生命",
        targetPinyin = "shēngmìng",
        correctAnswer = "shengming",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "m", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "生命"
    ),

    Exercise(
        id = "u72_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia membayar biaya kuliah semester ini lewat transfer bank daring.",
        targetHanzi = "她 通过 网上 银行 交 了 这学期 的 学费",
        targetPinyin = "Tā tōngguò wǎngshang yínháng jiāo le zhèxuéqī de xuéfèi",
        wordChips = listOf("她:Tā", "通过:tōngguò", "网上:wǎngshang", "银行:yínháng", "交:jiāo", "了:le", "这学期:zhèxuéqī", "的:de", "学费:xuéfèi"),
        correctAnswer = "她,通过,网上,银行,交,了,这学期,的,学费",
        illustrationRes = 0,
        audioToSpeak = "她通过网上银行交了这学期的学费。"
    ),

    Exercise(
        id = "u72_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "获得 全额 奖学金 后 她 不用 担心 学费 了 。",
        targetPinyin = "Huòdé quán'é jiǎngxuéjīn hòu tā búyòng dānxīn xuéfèi le .",
        targetTranslation = "Berkat beasiswa penuh dia tidak perlu khawatir soal biaya kuliah.",
        correctAnswer = "Huòdé quán'é jiǎngxuéjīn hòu tā búyòng dānxīn xuéfèi le .\n获得 全额 奖学金 后 她 不用 担心 学费 了 。",
        options = listOf(
            "Huòdé quán'é jiǎngxuéjīn hòu tā búyòng dānxīn xuéfèi le .\n获得 全额 奖学金 后 她 不用 担心 学费 了 。",
            "Bànlǐ chángqī huìyuánkǎ hòu tā kěyǐ miǎnfèi tíngchē le .\n办理 长期 会员卡 后 她 可以 免费 停车 了 。",
            "Xuéhuì qíxíng zìxíngchē hòu tā měitiān zhǔnshí dàoxiào le .\n学会 骑行 自行车 后 她 每天 准时 到校 了 。"
        ),
        audioToSpeak = "获得全额奖学金后她不用担心学费了。"
    ),

    Exercise(
        id = "u72_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学费",
        targetPinyin = "xuéfèi",
        targetTranslation = "biaya pendidikan / SPP",
        correctAnswer = "biaya pendidikan / SPP",
        audioToSpeak = "学费",
        pictureOptions = listOf(
            PictureOption("u72_s5_p1_opt7_1", "biaya pendidikan / SPP", "", R.drawable.art_edu_school, true),
            PictureOption("u72_s5_p1_opt7_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u72_s5_p1_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u72_s5_p1_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u72_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "biaya pendidikan / SPP",
        sentenceWithBlank = "学费 (________)",
        targetHanzi = "学费",
        targetPinyin = "xuéfèi",
        correctAnswer = "xuefei",
        keyboardKeys = listOf("x", "u", "e", "f", "i", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "学费"
    ),

    Exercise(
        id = "u72_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter berusaha sekuat tenaga menyelamatkan setiap nyawa pasien.",
        targetHanzi = "医生 尽 全力 挽救 每位 病人 的 生命",
        targetPinyin = "Yīshēng jìn quánlì wǎnjiù měiwèi bìngrén de shēngmìng",
        wordChips = listOf("医生:Yīshēng", "尽:jìn", "全力:quánlì", "挽救:wǎnjiù", "每位:měiwèi", "病人:bìngrén", "的:de", "生命:shēngmìng"),
        correctAnswer = "医生,尽,全力,挽救,每位,病人,的,生命",
        audioToSpeak = "医生尽全力挽救每位病人的生命。"
    ),

    Exercise(
        id = "u72_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s5_p1_m10_1", "生命", "shēngmìng", "kehidupan / nyawa"),
            MatchPairItem("u72_s5_p1_m10_2", "学费", "xuéfèi", "biaya pendidikan"),
            MatchPairItem("u72_s5_p1_m10_3", "医生", "yīshēng", "dokter"),
            MatchPairItem("u72_s5_p1_m10_4", "银行", "yínháng", "bank")
        )
    )
)

val bab72Stage5Part2Exercises = listOf(
    Exercise(
        id = "u72_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有趣",
        targetPinyin = "yǒuqù",
        targetTranslation = "menarik / menyenangkan",
        correctAnswer = "menarik / menyenangkan",
        audioToSpeak = "有趣",
        pictureOptions = listOf(
            PictureOption("u72_s5_p2_opt1_1", "menarik / menyenangkan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u72_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u72_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u72_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u72_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku pengantar ekonomi ini ditulis dengan gaya sangat menarik.",
        targetHanzi = "这本 经济 科普 书 写得 非常 生动 有趣",
        targetPinyin = "Zhèběn jīngjì kēpǔ shū xiěde fēicháng shēngdòng yǒuqù",
        wordChips = listOf("这本:Zhèběn", "经济:jīngjì", "科普:kēpǔ", "书:shū", "写得:xiěde", "非常:fēicháng", "生动:shēngdòng", "有趣:yǒuqù"),
        correctAnswer = "这本,经济,科普,书,写得,非常,生动,有趣",
        audioToSpeak = "这本经济科普书写得非常生动有趣。"
    ),

    Exercise(
        id = "u72_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s5_p2_m3_1", "有趣", "yǒuqù", "menarik / menyenangkan"),
            MatchPairItem("u72_s5_p2_m3_2", "准确", "zhǔnquè", "akurat / tepat"),
            MatchPairItem("u72_s5_p2_m3_3", "账目", "zhàngmù", "pembukuan / rekening"),
            MatchPairItem("u72_s5_p2_m3_4", "生动", "shēngdòng", "hidup / menarik")
        )
    ),

    Exercise(
        id = "u72_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menarik / menyenangkan",
        sentenceWithBlank = "有趣 (________)",
        targetHanzi = "有趣",
        targetPinyin = "yǒuqù",
        correctAnswer = "youqu",
        keyboardKeys = listOf("y", "o", "u", "q", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "有趣"
    ),

    Exercise(
        id = "u72_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap angka dalam laporan keuangan ini harus akurat tanpa kesalahan.",
        targetHanzi = "这份 财务 报表 里 的 数据 必须 准确 无误",
        targetPinyin = "Zhèfèn cáiwù bàobiǎo li de shùjù bìxū zhǔnquè wúwù",
        wordChips = listOf("这份:Zhèfèn", "财务:cáiwù", "报表:bàobiǎo", "里:li", "的:de", "数据:shùjù", "必须:bìxū", "准确:zhǔnquè", "无误:wúwù"),
        correctAnswer = "这份,财务,报表,里,的,数据,必须,准确,无误",
        illustrationRes = 0,
        audioToSpeak = "这份财务报表里的数据必须准确无误。"
    ),

    Exercise(
        id = "u72_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "转账 前 请 核对 银行 账号 是否 准确 。",
        targetPinyin = "Zhuǎnzhàng qián qǐng héduì yínháng zhànghào shìfǒu zhǔnquè .",
        targetTranslation = "Harap periksa kembali apakah nomor rekening bank sudah akurat.",
        correctAnswer = "Zhuǎnzhàng qián qǐng héduì yínháng zhànghào shìfǒu zhǔnquè .\n转账 前 请 核对 银行 账号 是否 准确 。",
        options = listOf(
            "Zhuǎnzhàng qián qǐng héduì yínháng zhànghào shìfǒu zhǔnquè .\n转账 前 请 核对 银行 账号 是否 准确 。",
            "Chūmén qián qǐng jiǎnchá suíshēn yǔsǎn shìfǒu dàihǎo .\n出门 前 请 检查 随身 雨伞 是否 带好 。",
            "Shuìjiào qián qǐng jìde guānbì wòshì dēngguāng xiūxi .\n睡觉 前 请 记得 关闭 卧室 灯光 休息 。"
        ),
        audioToSpeak = "转账前请核对银行账号是否准确。"
    ),

    Exercise(
        id = "u72_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "准确",
        targetPinyin = "zhǔnquè",
        targetTranslation = "akurat / tepat",
        correctAnswer = "akurat / tepat",
        audioToSpeak = "准确",
        pictureOptions = listOf(
            PictureOption("u72_s5_p2_opt7_1", "akurat / tepat", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u72_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u72_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u72_s5_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u72_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akurat / tepat",
        sentenceWithBlank = "准确 (________)",
        targetHanzi = "准确",
        targetPinyin = "zhǔnquè",
        correctAnswer = "zhunque",
        keyboardKeys = listOf("z", "h", "u", "n", "q", "e", "a", "i", "o", "b", "d", "g"),
        audioToSpeak = "准确"
    ),

    Exercise(
        id = "u72_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Permainan simulasi anggaran di kelas hari ini sangat menyenangkan.",
        targetHanzi = "今天 课堂 上 的 预算 游戏 非常 有趣",
        targetPinyin = "Jīntiān kètáng shang de yùsuàn yóuxì fēicháng yǒuqù",
        wordChips = listOf("今天:Jīntiān", "课堂:kètáng", "上:shang", "的:de", "预算:yùsuàn", "游戏:yóuxì", "非常:fēicháng", "有趣:yǒuqù"),
        correctAnswer = "今天,课堂,上,的,预算,游戏,非常,有趣",
        audioToSpeak = "今天课堂上的预算游戏非常有趣。"
    ),

    Exercise(
        id = "u72_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s5_p2_m10_1", "生命", "shēngmìng", "kehidupan"),
            MatchPairItem("u72_s5_p2_m10_2", "学费", "xuéfèi", "biaya kuliah"),
            MatchPairItem("u72_s5_p2_m10_3", "有趣", "yǒuqù", "menarik"),
            MatchPairItem("u72_s5_p2_m10_4", "准确", "zhǔnquè", "akurat / tepat")
        )
    )
)
