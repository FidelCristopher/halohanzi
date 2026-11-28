package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab50Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (马上 -> segera / sekejap)
    Exercise(
        id = "u50_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "马上",
        targetPinyin = "mǎshàng",
        targetTranslation = "segera",
        correctAnswer = "segera",
        audioToSpeak = "马上",
        pictureOptions = listOf(
            PictureOption("u50_s5_p1_opt1", "segera", "", R.drawable.ic_story_timer, true),
            PictureOption("u50_s5_p1_opt2", "kalender", "", R.drawable.ic_cal_month, false),
            PictureOption("u50_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Radio baru saja siarkan hasil final.)
    Exercise(
        id = "u50_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Radio baru saja menyiarkan warta babak final lomba.",
        targetHanzi = "广播 刚刚 播送 了 比赛 决赛 战报 。",
        targetPinyin = "Guǎngbō gānggāng bōsòng le bǐsài juésài zhànbào .",
        wordChips = listOf("广播:Guǎngbō", "刚刚:gānggāng", "播送:bōsòng", "了:le", "比赛:bǐsài", "决赛:juésài", "战报:zhànbào", "。:."),
        correctAnswer = "广播,刚刚,播送,了,比赛,决赛,战报,。",
        audioToSpeak = "广播里刚刚播送了本轮国际乒乓球公开赛的最新决赛战报。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Baru Saja & Segera)
    Exercise(
        id = "u50_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s5_p1_m1", "刚刚", "gānggāng", "baru saja"),
            MatchPairItem("u50_s5_p1_m2", "马上", "mǎshàng", "segera sekejap"),
            MatchPairItem("u50_s5_p1_m3", "播送", "bōsòng", "menyiarkan"),
            MatchPairItem("u50_s5_p1_m4", "出发", "chūfā", "berangkat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (baru saja -> gānggāng)
    Exercise(
        id = "u50_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru saja",
        sentenceWithBlank = "刚刚 (________)",
        targetHanzi = "刚刚",
        targetPinyin = "gānggāng",
        correctAnswer = "ganggang",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "刚刚"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pasang sabuk pengaman, bus besar segera berangkat.",
        targetHanzi = "请 系好 安全带 ， 大巴 马上 就 出发 。",
        targetPinyin = "Qǐng jìhǎo ānquándài , dàbā mǎshàng jiù chūfā .",
        wordChips = listOf("请:Qǐng", "系好:jìhǎo", "安全带:ānquándài", "，:,", "大巴:dàbā", "马上:mǎshàng", "就:jiù", "出发:chūfā", "。:."),
        correctAnswer = "请,系好,安全带,，,大巴,马上,就,出发,。",
        illustrationRes = 0,
        audioToSpeak = "请大家立刻系好安全带，长途大巴车马上就要发动出发了。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "稍 等 一下 ， 我 马上 就 过来 。",
        targetPinyin = "Shāo děng yíxià , wǒ mǎshàng jiù guòlai .",
        targetTranslation = "Tunggu sebentar, saya segera akan ke sana.",
        correctAnswer = "Shāo děng yíxià , wǒ mǎshàng jiù guòlai .\n稍 等 一下 ， 我 马上 就 过来 。",
        options = listOf(
            "Shāo děng yíxià , wǒ mǎshàng jiù guòlai .\n稍 等 一下 ， 我 马上 就 过来 。",
            "Shāo hòu piànkè , tā suíhòu jiù gǎndào .\n稍 候 片刻 ， 他 随后 就 赶到 。",
            "Lüè zuò shāoqǐng , ménwèi lìjí jiù yǐnjiàn .\n略 坐 稍顷 ， 门卫 立即 就 引见 。"
        ),
        audioToSpeak = "稍等一下，我马上就过来。"
    ),

    // 7. Soal 7: Pilihan Gambar (刚刚 -> baru saja berlangsung)
    Exercise(
        id = "u50_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刚刚",
        targetPinyin = "gānggāng",
        targetTranslation = "baru saja",
        correctAnswer = "baru saja",
        audioToSpeak = "刚刚",
        pictureOptions = listOf(
            PictureOption("u50_s5_p1_opt7_1", "baru saja", "", R.drawable.ic_time_now, true),
            PictureOption("u50_s5_p1_opt7_2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u50_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u50_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (segera -> mǎshàng)
    Exercise(
        id = "u50_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segera / dalam sekejap",
        sentenceWithBlank = "马上 (________)",
        targetHanzi = "马上",
        targetPinyin = "mǎshàng",
        correctAnswer = "mashang",
        keyboardKeys = listOf("m", "a", "s", "h", "n", "g", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "马上"
    ),

    // 9. Soal 9: Susun Kalimat (Dia baru saja selesai telepon langsung keluar.)
    Exercise(
        id = "u50_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia baru saja selesai menelepon langsung bergegas pergi.",
        targetHanzi = "他 刚刚 打 完 电话 马上 出门 。",
        targetPinyin = "Tā gānggāng dǎ wán diànhuà mǎshàng chūmén .",
        wordChips = listOf("他:Tā", "刚刚:gānggāng", "打:dǎ", "完:wán", "电话:diànhuà", "马上:mǎshàng", "出门:chūmén", "。:."),
        correctAnswer = "他,刚刚,打,完,电话,马上,出门,。",
        audioToSpeak = "他刚刚打完电话马上出门。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Baru Saja & Segera)
    Exercise(
        id = "u50_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s5_p1_m10_1", "刚刚", "gānggāng", "baru saja"),
            MatchPairItem("u50_s5_p1_m10_2", "马上", "mǎshàng", "segera"),
            MatchPairItem("u50_s5_p1_m3", "安全带", "ānquándài", "sabuk pengaman"),
            MatchPairItem("u50_s5_p1_m4", "大巴", "dàbā", "bus besar")
        )
    )
)

val bab50Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (终于 -> akhirnya tercapai)
    Exercise(
        id = "u50_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "终于",
        targetPinyin = "zhōngyú",
        targetTranslation = "akhirnya",
        correctAnswer = "akhirnya",
        audioToSpeak = "终于",
        pictureOptions = listOf(
            PictureOption("u50_s5_p2_opt1", "akhirnya", "", R.drawable.ic_trophy_celebration, true),
            PictureOption("u50_s5_p2_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u50_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Lewat kerja keras tim akhirnya taklukkan masalah.)
    Exercise(
        id = "u50_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lewat kerja keras, tim akhirnya menaklukkan rintangan.",
        targetHanzi = "经过 艰苦 努力 ， 团队 终于 攻克 难关 。",
        targetPinyin = "Jīngguò jiānkǔ nǔlì , tuánduì zhōngyú gōngkè nánguān .",
        wordChips = listOf("经过:Jīngguò", "艰苦:jiānkǔ", "努力:nǔlì", "，:,", "团队:tuánduì", "终于:zhōngyú", "攻克:gōngkè", "难关:nánguān", "。:."),
        correctAnswer = "经过,艰苦,努力,，,团队,终于,攻克,难关,。",
        audioToSpeak = "经过历时三年的艰苦攻关，科研团队终于攻克了核心难题。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Akhirnya & Rentang Lama)
    Exercise(
        id = "u50_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s5_p2_m1", "终于", "zhōngyú", "akhirnya"),
            MatchPairItem("u50_s5_p2_m2", "久", "jiǔ", "lama durasi"),
            MatchPairItem("u50_s5_p2_m3_1", "攻克", "gōngkè", "menaklukkan"),
            MatchPairItem("u50_s5_p2_m4", "珍藏", "zhēncáng", "menyimpan rapi")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (akhirnya -> zhōngyú)
    Exercise(
        id = "u50_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhirnya",
        sentenceWithBlank = "终于 (________)",
        targetHanzi = "终于",
        targetPinyin = "zhōngyú",
        correctAnswer = "zhongyu",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "y", "u", "a", "e", "i", "b", "d"),
        audioToSpeak = "终于"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lukisan kuno ini disimpan dalam waktu yang cukup lama.",
        targetHanzi = "这 张 古画 珍藏 了 相当 久 的 时间 。",
        targetPinyin = "Zhè zhāng gǔhuà zhēncáng le xiāngdāng jiǔ de shíjiān .",
        wordChips = listOf("这:Zhè", "张:zhāng", "古画:gǔhuà", "珍藏:zhēncáng", "了:le", "相当:xiāngdāng", "久:jiǔ", "的:de", "时间:shíjiān", "。:."),
        correctAnswer = "这,张,古画,珍藏,了,相当,久,的,时间,。",
        illustrationRes = 0,
        audioToSpeak = "这本古色古香的字画在家族祠堂中珍藏了相当悠久的年月。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "等 了 很 久 ， 列车 终于 进站 了 。",
        targetPinyin = "Děng le hěn jiǔ , lièchē zhōngyú jìnzhàn le .",
        targetTranslation = "Menunggu sangat lama, kereta akhirnya masuk stasiun.",
        correctAnswer = "Děng le hěn jiǔ , lièchē zhōngyú jìnzhàn le .\n等 了 很 久 ， 列车 终于 进站 了 。",
        options = listOf(
            "Děng le hěn jiǔ , lièchē zhōngyú jìnzhàn le .\n等 了 很 久 ， 列车 终于 进站 了 。",
            "Pàn le duō rì , jiāxìn zǒngsuàn jìdá le .\n盼 了 多 日 ， 家信 总算 寄达 了 。",
            "Sōu le shù biàn , xiànsuǒ chèdǐ fúchū le .\n搜 了 数 遍 ， 线索 彻底 浮出 了 。"
        ),
        audioToSpeak = "等了很久，列车终于进站了。"
    ),

    // 7. Soal 7: Pilihan Gambar (久 -> lama durasi)
    Exercise(
        id = "u50_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "久",
        targetPinyin = "jiǔ",
        targetTranslation = "lama",
        correctAnswer = "lama",
        audioToSpeak = "久",
        pictureOptions = listOf(
            PictureOption("u50_s5_p2_opt7_1", "lama", "", R.drawable.ic_story_timer, true),
            PictureOption("u50_s5_p2_opt7_2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u50_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u50_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (lama -> jiǔ)
    Exercise(
        id = "u50_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lama durasi",
        sentenceWithBlank = "久 (________)",
        targetHanzi = "久",
        targetPinyin = "jiǔ",
        correctAnswer = "jiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "久"
    ),

    // 9. Soal 9: Susun Kalimat (Menanti sekian lama dia akhirnya wujudkan impian.)
    Exercise(
        id = "u50_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menanti sekian lama, dia akhirnya mewujudkan impiannya.",
        targetHanzi = "等待 许 久 ， 他 终于 实现 了 梦想 。",
        targetPinyin = "Děngdài xǔ jiǔ , tā zhōngyú shíxiàn le mèngxiǎng .",
        wordChips = listOf("等待:Děngdài", "许:xǔ", "久:jiǔ", "，:,", "他:tā", "终于:zhōngyú", "实现:shíxiàn", "了:le", "梦想:mèngxiǎng", "。:."),
        correctAnswer = "等待,许,久,，,他,终于,实现,了,梦想,。",
        audioToSpeak = "等待许久，他终于实现了梦想。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Waktu & Sejarah Bab 50)
    Exercise(
        id = "u50_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s5_p2_m10_1", "以前", "yǐqián", "dahulu kala"),
            MatchPairItem("u50_s5_p2_m10_2", "历史", "lìshǐ", "sejarah"),
            MatchPairItem("u50_s5_p2_m3", "终于", "zhōngyú", "akhirnya"),
            MatchPairItem("u50_s5_p2_m4", "久", "jiǔ", "durasi lama")
        )
    )
)
