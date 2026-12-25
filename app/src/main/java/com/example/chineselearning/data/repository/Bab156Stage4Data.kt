package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab156Stage4Part1Exercises = listOf(
    Exercise(
        id = "u156_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如",
        targetPinyin = "rú",
        targetTranslation = "seperti / jika",
        correctAnswer = "seperti / jika",
        audioToSpeak = "如",
        pictureOptions = listOf(
            PictureOption("u156_s4_p1_opt1_1", "seperti / jika", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u156_s4_p1_opt1_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u156_s4_p1_opt1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u156_s4_p1_opt1_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u156_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上升",
        targetPinyin = "shàngshēng",
        targetTranslation = "naik / meningkat",
        correctAnswer = "naik / meningkat",
        audioToSpeak = "上升",
        pictureOptions = listOf(
            PictureOption("u156_s4_p1_opt2_1", "naik / meningkat", "", R.drawable.art_pos_up, true),
            PictureOption("u156_s4_p1_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u156_s4_p1_opt2_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u156_s4_p1_opt2_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u156_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s4_p1_m3_1", "如", "rú", "seperti / jika"),
            MatchPairItem("u156_s4_p1_m3_2", "上升", "shàngshēng", "naik / meningkat"),
            MatchPairItem("u156_s4_p1_m3_3", "失业", "shīyè", "menganggur / hilang kerja"),
            MatchPairItem("u156_s4_p1_m3_4", "提升", "tíshēng", "meningkatkan / promosi")
        )
    ),

    Exercise(
        id = "u156_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seperti / jika",
        sentenceWithBlank = "如 (________)",
        targetHanzi = "如",
        targetPinyin = "rú",
        correctAnswer = "ru",
        keyboardKeys = listOf("r", "u", "s", "h", "a", "n", "g", "e", "i", "y", "t", "o"),
        audioToSpeak = "如"
    ),

    Exercise(
        id = "u156_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik / meningkat",
        sentenceWithBlank = "上升 (________)",
        targetHanzi = "上升",
        targetPinyin = "shàngshēng",
        correctAnswer = "shangsheng",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "e", "r", "u", "i", "y", "t", "o"),
        audioToSpeak = "上升"
    ),

    Exercise(
        id = "u156_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如 有 任何 疑问 ， 欢迎 随时 联系 人事 部门 。",
        targetPinyin = "Rú yǒu rènhé yíwèn , huānyíng suíshí liánxì rénshì bùmén .",
        targetTranslation = "Jika ada pertanyaan apa pun, silakan hubungi departemen personalia kapan saja.",
        correctAnswer = "Rú yǒu rènhé yíwèn , huānyíng suíshí liánxì rénshì bùmén .\n如 有 任何 疑问 ， 欢迎 随时 联系 人事 部门 。",
        options = listOf(
            "Rú yǒu rènhé yíwèn , huānyíng suíshí liánxì rénshì bùmén .\n如 有 任何 疑问 ， 欢迎 随时 联系 人事 部门 。",
            "Wǒ hé péngyou zhōumò qù hǎibiān wán le .\n我 和 朋友 周末 去 海边 玩 了 。",
            "Zhè jiā diàn de kāfēi hé dàngāo dōu hěn xiāng .\n这 家 店 的 咖啡 和 蛋糕 都 很 香 。"
        ),
        audioToSpeak = "如有任何疑问，欢迎随时联系人事部门。"
    ),

    Exercise(
        id = "u156_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今年 以来 ， 这 家 公司 的 业绩 持续 上升 。",
        targetPinyin = "Jīnnián yǐlái , zhè jiā gōngsī de yèjì chíxù shàngshēng .",
        targetTranslation = "Sejak awal tahun ini, kinerja perusahaan ini terus meningkat.",
        correctAnswer = "Jīnnián yǐlái , zhè jiā gōngsī de yèjì chíxù shàngshēng .\n今年 以来 ， 这 家 公司 的 业绩 持续 上升 。",
        options = listOf(
            "Jīnnián yǐlái , zhè jiā gōngsī de yèjì chíxù shàngshēng .\n今年 以来 ， 这 家 公司 的 业绩 持续 上升 。",
            "Tā měitiān xiàwǔ zài cāochǎng dǎ lánqiú .\n他 每天 下午 在 操场 打 篮球 。",
            "Jīntiān wǎnshang de yuèliang yòu dà yòu yuán .\n今天 晚上 的 月亮 又 大 又 圆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "今年以来，这家公司的业绩持续上升。"
    ),

    Exercise(
        id = "u156_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kariernya sedang berada pada fase menanjak yang sangat menjanjikan.",
        targetHanzi = "她 的 职业 发展 正 处于 上升 期 。",
        targetPinyin = "Tā de zhíyè fāzhǎn zhèng chǔyú shàngshēng qī .",
        wordChips = listOf("她:Tā", "的:de", "职业:zhíyè", "发展:fāzhǎn", "正:zhèng", "处于:chǔyú", "上升:shàngshēng", "期:qī", "。:."),
        correctAnswer = "她,的,职业,发展,正,处于,上升,期,。",
        illustrationRes = 0,
        audioToSpeak = "她的职业发展正处于上升期。"
    ),

    Exercise(
        id = "u156_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika perlu menjadwal ulang wawancara, harap beri tahu satu hari sebelumnya.",
        targetHanzi = "如 需 更改 面试 时间 请 提前 通知 。",
        targetPinyin = "Rú xū gēnggǎi miànshì shíjiān qǐng tíqián tōngzhī .",
        wordChips = listOf("如:Rú", "需:xū", "更改:gēnggǎi", "面试:miànshì", "时间:shíjiān", "请:qǐng", "提前:tíqián", "通知:tōngzhī", "。:."),
        correctAnswer = "如,需,更改,面试,时间,请,提前,通知,。",
        audioToSpeak = "如需更改面试时间请提前通知。"
    ),

    Exercise(
        id = "u156_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jumlah pelamar kerja di sektor energi hijau meningkat jelas tahun ini.",
        targetHanzi = "今年 申请 绿色 行业 的 人数 明显 上升 。",
        targetPinyin = "Jīnnián shēnqǐng lǜsè hángyè de rénshù míngxiǎn shàngshēng .",
        wordChips = listOf("今年:Jīnnián", "申请:shēnqǐng", "绿色:lǜsè", "行业:hángyè", "的:de", "人数:rénshù", "明显:míngxiǎn", "上升:shàngshēng", "。:."),
        correctAnswer = "今年,申请,绿色,行业,的,人数,明显,上升,。",
        audioToSpeak = "今年申请绿色行业的人数明显上升。"
    )
)

val bab156Stage4Part2Exercises = listOf(
    Exercise(
        id = "u156_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失业",
        targetPinyin = "shīyè",
        targetTranslation = "menganggur / hilang kerja",
        correctAnswer = "menganggur / hilang kerja",
        audioToSpeak = "失业",
        pictureOptions = listOf(
            PictureOption("u156_s4_p2_opt1_1", "menganggur / hilang kerja", "", R.drawable.art_mod_wrong, true),
            PictureOption("u156_s4_p2_opt1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u156_s4_p2_opt1_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u156_s4_p2_opt1_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u156_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提升",
        targetPinyin = "tíshēng",
        targetTranslation = "meningkatkan / promosi",
        correctAnswer = "meningkatkan / promosi",
        audioToSpeak = "提升",
        pictureOptions = listOf(
            PictureOption("u156_s4_p2_opt2_1", "meningkatkan / promosi", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u156_s4_p2_opt2_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u156_s4_p2_opt2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u156_s4_p2_opt2_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u156_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s4_p2_m3_1", "失业", "shīyè", "menganggur / hilang kerja"),
            MatchPairItem("u156_s4_p2_m3_2", "提升", "tíshēng", "meningkatkan / promosi"),
            MatchPairItem("u156_s4_p2_m3_3", "如", "rú", "seperti / jika"),
            MatchPairItem("u156_s4_p2_m3_4", "上升", "shàngshēng", "naik / meningkat")
        )
    ),

    Exercise(
        id = "u156_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menganggur / hilang kerja",
        sentenceWithBlank = "失业 (________)",
        targetHanzi = "失业",
        targetPinyin = "shīyè",
        correctAnswer = "shiye",
        keyboardKeys = listOf("s", "h", "i", "y", "e", "t", "n", "g", "r", "u", "a", "o"),
        audioToSpeak = "失业"
    ),

    Exercise(
        id = "u156_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meningkatkan / promosi",
        sentenceWithBlank = "提升 (________)",
        targetHanzi = "提升",
        targetPinyin = "tíshēng",
        correctAnswer = "tisheng",
        keyboardKeys = listOf("t", "i", "s", "h", "e", "n", "g", "y", "r", "u", "a", "o"),
        audioToSpeak = "提升"
    ),

    Exercise(
        id = "u156_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "政府 推出 了 多 项 职业 培训 措施 帮助 失业 人员 。",
        targetPinyin = "Zhèngfǔ tuīchū le duō xiàng zhíyè péixùn cuòshī bāngzhù shīyè rényuán .",
        targetTranslation = "Pemerintah meluncurkan berbagai program pelatihan kerja untuk membantu para pengangguran.",
        correctAnswer = "Zhèngfǔ tuīchū le duō xiàng zhíyè péixùn cuòshī bāngzhù shīyè rényuán .\n政府 推出 了 多 项 职业 培训 措施 帮助 失业 人员 。",
        options = listOf(
            "Zhèngfǔ tuīchū le duō xiàng zhíyè péixùn cuòshī bāngzhù shīyè rényuán .\n政府 推出 了 多 项 职业 培训 措施 帮助 失业 人员 。",
            "Tā zuótiān zài túshūguǎn jiè le sān běn xiǎoshuō .\n他 昨天 在 图书馆 借 了 三 本 小说 。",
            "Wǒmen jīntiān zhōngwǔ yìqǐ qù chī huǒguō ba .\n我们 今天 中午 一起 去 吃 火锅 吧 。"
        ),
        audioToSpeak = "政府推出了多项职业培训措施帮助失业人员。"
    ),

    Exercise(
        id = "u156_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "持续 学习 新 技能 能够 显著 提升 职场 竞争力 。",
        targetPinyin = "Chíxù xuéxí xīn jìnéng nénggòu xiǎnzhù tíshēng zhíchǎng jìngzhēnglì .",
        targetTranslation = "Terus mempelajari keahlian baru mampu meningkatkan daya saing karier secara signifikan.",
        correctAnswer = "Chíxù xuéxí xīn jìnéng nénggòu xiǎnzhù tíshēng zhíchǎng jìngzhēnglì .\n持续 学习 新 技能 能够 显著 提升 职场 竞争力 。",
        options = listOf(
            "Chíxù xuéxí xīn jìnéng nénggòu xiǎnzhù tíshēng zhíchǎng jìngzhēnglì .\n持续 学习 新 技能 能够 显著 提升 职场 竞争力 。",
            "Xiàtiān de bàngwǎn qù hébiān sànbù hěn liángkuai .\n夏天 的 傍晚 去 河边 散步 很 凉快 。",
            "Tā mǎi le yì zhāng míngtiān qù Shànghǎi de huǒchēpiào .\n他 买 了 一 张 明天 去 上海 的 火车票 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "持续学习新技能能够显著提升职场竞争力。"
    ),

    Exercise(
        id = "u156_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan meningkatkan kualitas layanan pelanggan melalui pelatihan rutin.",
        targetHanzi = "公司 通过 定期 培训 提升 服务 质量 。",
        targetPinyin = "Gōngsī tōngguò dìngqī péixùn tíshēng fúwù zhìliàng .",
        wordChips = listOf("公司:Gōngsī", "通过:tōngguò", "定期:dìngqī", "培训:péixùn", "提升:tíshēng", "服务:fúwù", "质量:zhìliàng", "。:."),
        correctAnswer = "公司,通过,定期,培训,提升,服务,质量,。",
        illustrationRes = 0,
        audioToSpeak = "公司通过定期培训提升服务质量。"
    ),

    Exercise(
        id = "u156_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia tidak menyerah saat kehilangan pekerjaan, melainkan segera belajar keahlian baru.",
        targetHanzi = "短暂 失业 后 他 积极 学习 新 技能 。",
        targetPinyin = "Duǎnzàn shīyè hòu tā jījí xuéxí xīn jìnéng .",
        wordChips = listOf("短暂:Duǎnzàn", "失业:shīyè", "后:hòu", "他:tā", "积极:jījí", "学习:xuéxí", "新:xīn", "技能:jìnéng", "。:."),
        correctAnswer = "短暂,失业,后,他,积极,学习,新,技能,。",
        audioToSpeak = "短暂失业后他积极学习新技能。"
    ),

    Exercise(
        id = "u156_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena kinerjanya menonjol, ia dipromosikan menjadi manajer departemen.",
        targetHanzi = "因为 业绩 出色 ， 她 被 提升 为 部门 经理 。",
        targetPinyin = "Yīnwèi yèjì chūsè , tā bèi tíshēng wéi bùmén jīnglǐ .",
        wordChips = listOf("因为:Yīnwèi", "业绩:yèjì", "出色:chūsè", "，:,", "她:tā", "被:bèi", "提升:tíshēng", "为:wéi", "部门:bùmén", "经理:jīnglǐ", "。:."),
        correctAnswer = "因为,业绩,出色,，,她,被,提升,为,部门,经理,。",
        audioToSpeak = "因为业绩出色，她被提升为部门经理。"
    )
)
