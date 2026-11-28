#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 50 Kotlin Data Files (Stage 1 to Stage 5)
Follows docs/EXERCISE_CONTRACT.md strictly:
- Rule 10: Listening exercises must have illustrationRes = 0
- Rule 13: Zero emoji (""), zero generic placeholders
- Rule 14: Use 2D cartoon expressive illustrations (art_*) and semantic icons
- Exact 1-to-1 token symmetry between targetHanzi and targetPinyin
"""

import os

extra_distractors = ['a', 'e', 'i', 'o', 'u', 'b', 'd', 'g', 'h', 'j', 'l', 'm', 'n', 'q', 'r', 's', 't', 'w', 'x', 'y', 'z']

def make_keys(ans):
    ans_clean = ans.lower().strip()
    needed = [c for c in ans_clean if c.isalpha()]
    keys = list(dict.fromkeys(needed))
    for d in extra_distractors:
        if d not in keys:
            keys.append(d)
        if len(keys) >= 12:
            break
    return "listOf(" + ", ".join(f'"{k}"' for k in keys) + ")"

def check_tokens(h, p):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"

stages = {}

# =========================================================================
# STAGE 1: Rentang Masa Lampau, Masa Depan & Alur Kilas (以前, 以后, 后来, 过去)
# =========================================================================
k1_p1_q4 = make_keys("yiqian")
k1_p1_q8 = make_keys("yihou")
k1_p2_q4 = make_keys("houlai")
k1_p2_q8 = make_keys("guoqu")

check_tokens("来 留学 以前 ， 他 没 学过 汉字 。", "Lái liúxué yǐqián , tā méi xuéguo hànzì .")
check_tokens("大学 毕业 以后 ， 他 留 在 城市 。", "Dàxué bìyè yǐhòu , tā liú zài chéngshì .")
check_tokens("吃 晚饭 以前 ， 请 先 洗 干净 双手 。", "Chī wǎnfàn yǐqián , qǐng xiān xǐ gānjìng shuāngshǒu .")
check_tokens("出 远门 以前 ， 请 务必 关 紧 门窗 。", "Chū yuǎnmén yǐqián , qǐng wùbì guān jǐn ménchuāng .")
check_tokens("入 考场 以前 ， 请 仔细 检查 准考 证件 。", "Rù kǎochǎng yǐqián , qǐng zǐxì jiǎnchá zhǔnkǎo zhèngjiàn .")
check_tokens("完成 工作 以后 ， 我们 去 看 电影 。", "Wánchéng gōngzuò yǐhòu , wǒmen qù kàn diànyǐng .")

check_tokens("起初 不 太 习惯 ， 后来 渐渐 喜欢 。", "Qǐchū bù tài xíguàn , hòulái jiànjiàn xǐhuan .")
check_tokens("过去 的 经历 成 了 宝贵 财富 。", "Guòqù de jīnglì chéng le bǎoguì cáifù .")
check_tokens("后来 他 成为 了 一 名 优秀 医生 。", "Hòulái tā chéngwéi le yì míng yōuxiù yīshēng .")
check_tokens("后来 她 考取 了 一 所 著名 大学 。", "Hòulái tā kǎoqǔ le yì suǒ zhùmíng dàxué .")
check_tokens("后来 他 创立 了 一 家 科技 企业 。", "Hòulái tā chuànglì le yì jiā kējì qǐyè .")
check_tokens("不要 总是 留恋 过去 的 遗憾 往事 。", "Búyào zǒngshì liúliàn guòqù de yíhàn wǎngshì .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (以前 -> dahulu / sebelum)
    Exercise(
        id = "u50_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "sebelum",
        correctAnswer = "sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s1_p1_opt1", "sebelum", "", R.drawable.ic_calendar_clock, true),
            PictureOption("u50_s1_p1_opt2", "sekarang", "", R.drawable.ic_time_now, false),
            PictureOption("u50_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Sebelum datang kuliah dia belum belajar hanzi.)
    Exercise(
        id = "u50_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum kuliah, dia belum pernah belajar aksara Hanzi.",
        targetHanzi = "来 留学 以前 ， 他 没 学过 汉字 。",
        targetPinyin = "Lái liúxué yǐqián , tā méi xuéguo hànzì .",
        wordChips = listOf("来:Lái", "留学:liúxué", "以前:yǐqián", "，:,", "他:tā", "没:méi", "学过:xuéguo", "汉字:hànzì", "。:."),
        correctAnswer = "来,留学,以前,，,他,没,学过,汉字,。",
        audioToSpeak = "来中国留学以前，他完全没有接触过标准的汉语发音。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sebelum & Setelah)
    Exercise(
        id = "u50_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s1_p1_m1", "以前", "yǐqián", "sebelum / dahulu"),
            MatchPairItem("u50_s1_p1_m2", "以后", "yǐhòu", "setelah / kelak"),
            MatchPairItem("u50_s1_p1_m3", "留学", "liúxué", "kuliah luar negeri"),
            MatchPairItem("u50_s1_p1_m4", "毕业", "bìyè", "tamat lulus")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (sebelum -> yǐqián)
    Exercise(
        id = "u50_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelum / dahulu",
        sentenceWithBlank = "以前 (________)",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        correctAnswer = "yiqian",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "以前"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah tamat kuliah dia menetap di kota.",
        targetHanzi = "大学 毕业 以后 ， 他 留 在 城市 。",
        targetPinyin = "Dàxué bìyè yǐhòu , tā liú zài chéngshì .",
        wordChips = listOf("大学:Dàxué", "毕业:bìyè", "以后:yǐhòu", "，:,", "他:tā", "留:liú", "在:zài", "城市:chéngshì", "。:."),
        correctAnswer = "大学,毕业,以后,，,他,留,在,城市,。",
        illustrationRes = 0,
        audioToSpeak = "大学毕业以后，他希望能够留在这座城市从事软件开发。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃 晚饭 以前 ， 请 先 洗 干净 双手 。",
        targetPinyin = "Chī wǎnfàn yǐqián , qǐng xiān xǐ gānjìng shuāngshǒu .",
        targetTranslation = "Sebelum makan malam, cucilah kedua tangan sampai bersih.",
        correctAnswer = "Chī wǎnfàn yǐqián , qǐng xiān xǐ gānjìng shuāngshǒu .\\n吃 晚饭 以前 ， 请 先 洗 干净 双手 。",
        options = listOf(
            "Chī wǎnfàn yǐqián , qǐng xiān xǐ gānjìng shuāngshǒu .\\n吃 晚饭 以前 ， 请 先 洗 干净 双手 。",
            "Chū yuǎnmén yǐqián , qǐng wùbì guān jǐn ménchuāng .\\n出 远门 以前 ， 请 务必 关 紧 门窗 。",
            "Rù kǎochǎng yǐqián , qǐng zǐxì jiǎnchá zhǔnkǎo zhèngjiàn .\\n入 考场 以前 ， 请 仔细 检查 准考 证件 。"
        ),
        audioToSpeak = "吃晚饭以前，请先洗干净双手。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (以后 -> setelah / kelak)
    Exercise(
        id = "u50_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah",
        correctAnswer = "setelah",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s1_p1_opt7_1", "setelah", "", R.drawable.ic_gram_timeline_future, true),
            PictureOption("u50_s1_p1_opt7_2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u50_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u50_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (setelah -> yǐhòu)
    Exercise(
        id = "u50_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setelah / kelak",
        sentenceWithBlank = "以后 (________)",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        correctAnswer = "yihou",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "以后"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Setelah rampung tugas kita nonton bioskop.)
    Exercise(
        id = "u50_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah menyelesaikan pekerjaan, kami pergi nonton film.",
        targetHanzi = "完成 工作 以后 ， 我们 去 看 电影 。",
        targetPinyin = "Wánchéng gōngzuò yǐhòu , wǒmen qù kàn diànyǐng .",
        wordChips = listOf("完成:Wánchéng", "工作:gōngzuò", "以后:yǐhòu", "，:,", "我们:wǒmen", "去:qù", "看:kàn", "电影:diànyǐng", "。:."),
        correctAnswer = "完成,工作,以后,，,我们,去,看,电影,。",
        audioToSpeak = "完成工作以后，我们去看电影。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sebelum & Sesudah)
    Exercise(
        id = "u50_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s1_p1_m10_1", "以前", "yǐqián", "sebelum"),
            MatchPairItem("u50_s1_p1_m10_2", "以后", "yǐhòu", "setelah itu"),
            MatchPairItem("u50_s1_p1_m3", "完成", "wánchéng", "menyelesaikan"),
            MatchPairItem("u50_s1_p1_m4", "双手", "shuāngshǒu", "kedua tangan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (过去 -> masa lalu / lampau)
    Exercise(
        id = "u50_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过去",
        targetPinyin = "guòqù",
        targetTranslation = "masa lalu",
        correctAnswer = "masa lalu",
        audioToSpeak = "过去",
        pictureOptions = listOf(
            PictureOption("u50_s1_p2_opt1", "masa lalu", "", R.drawable.ic_cal_yesterday, true),
            PictureOption("u50_s1_p2_opt2", "sekarang", "", R.drawable.ic_time_now, false),
            PictureOption("u50_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Awalnya tidak terbiasa, kemudian lambat laun suka.)
    Exercise(
        id = "u50_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Awalnya tidak begitu terbiasa, kemudian lambat laun menyukainya.",
        targetHanzi = "起初 不 太 习惯 ， 后来 渐渐 喜欢 。",
        targetPinyin = "Qǐchū bù tài xíguàn , hòulái jiànjiàn xǐhuan .",
        wordChips = listOf("起初:Qǐchū", "不:bù", "太:tài", "习惯:xíguàn", "，:,", "后来:hòulái", "渐渐:jiànjiàn", "喜欢:xǐhuan", "。:."),
        correctAnswer = "起初,不,太,习惯,，,后来,渐渐,喜欢,。",
        audioToSpeak = "起初他不太适应这里的饮食，后来慢慢喜欢上了四川菜。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kemudian & Masa Lalu)
    Exercise(
        id = "u50_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s1_p2_m1", "后来", "hòulái", "kemudian / belakangan"),
            MatchPairItem("u50_s1_p2_m2", "过去", "guòqù", "masa lalu"),
            MatchPairItem("u50_s1_p2_m3", "起初", "qǐchū", "pada mulanya"),
            MatchPairItem("u50_s1_p2_m4", "习惯", "xíguàn", "terbiasa")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kemudian -> hòulái)
    Exercise(
        id = "u50_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemudian",
        sentenceWithBlank = "后来 (________)",
        targetHanzi = "后来",
        targetPinyin = "hòulái",
        correctAnswer = "houlai",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "后来"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengalaman masa lalu telah menjadi kekayaan berharga.",
        targetHanzi = "过去 的 经历 成 了 宝贵 财富 。",
        targetPinyin = "Guòqù de jīnglì chéng le bǎoguì cáifù .",
        wordChips = listOf("过去:Guòqù", "的:de", "经历:jīnglì", "成:chéng", "了:le", "宝贵:bǎoguì", "财富:cáifù", "。:."),
        correctAnswer = "过去,的,经历,成,了,宝贵,财富,。",
        illustrationRes = 0,
        audioToSpeak = "那些过去经历的风雨如今都已经化为了人生宝贵的财富。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "后来 他 成为 了 一 名 优秀 医生 。",
        targetPinyin = "Hòulái tā chéngwéi le yì míng yōuxiù yīshēng .",
        targetTranslation = "Kemudian dia menjadi seorang dokter yang hebat.",
        correctAnswer = "Hòulái tā chéngwéi le yì míng yōuxiù yīshēng .\\n后来 他 成为 了 一 名 优秀 医生 。",
        options = listOf(
            "Hòulái tā chéngwéi le yì míng yōuxiù yīshēng .\\n后来 他 成为 了 一 名 优秀 医生 。",
            "Hòulái tā kǎoqǔ le yì suǒ zhùmíng dàxué .\\n后来 她 考取 了 一 所 著名 大学 。",
            "Hòulái tā chuànglì le yì jiā kējì qǐyè .\\n后来 他 创立 了 一 家 科技 企业 。"
        ),
        audioToSpeak = "后来他成为了一名优秀医生。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (后来 -> kemudian / kelanjutan)
    Exercise(
        id = "u50_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后来",
        targetPinyin = "hòulái",
        targetTranslation = "kemudian",
        correctAnswer = "kemudian",
        audioToSpeak = "后来",
        pictureOptions = listOf(
            PictureOption("u50_s1_p2_opt7_1", "kemudian", "", R.drawable.ic_cal_next_year, true),
            PictureOption("u50_s1_p2_opt7_2", "timer", "", R.drawable.ic_story_timer, false),
            PictureOption("u50_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u50_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (masa lalu -> guòqù)
    Exercise(
        id = "u50_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa lalu",
        sentenceWithBlank = "过去 (________)",
        targetHanzi = "过去",
        targetPinyin = "guòqù",
        correctAnswer = "guoqu",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "过去"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Jangan selalu terikat masa lalu.)
    Exercise(
        id = "u50_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan selalu terpaku pada kenangan sesal masa lalu.",
        targetHanzi = "不要 总是 留恋 过去 的 遗憾 往事 。",
        targetPinyin = "Búyào zǒngshì liúliàn guòqù de yíhàn wǎngshì .",
        wordChips = listOf("不要:Búyào", "总是:zǒngshì", "留恋:liúliàn", "过去:guòqù", "的:de", "遗憾:yíhàn", "往事:wǎngshì", "。:."),
        correctAnswer = "不要,总是,留恋,过去,的,遗憾,往事,。",
        audioToSpeak = "不要总是留恋过去的遗憾往事。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kemudian & Masa Lalu)
    Exercise(
        id = "u50_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s1_p2_m10_1", "后来", "hòulái", "kemudian"),
            MatchPairItem("u50_s1_p2_m10_2", "过去", "guòqù", "masa lalu"),
            MatchPairItem("u50_s1_p2_m3", "经历", "jīnglì", "pengalaman"),
            MatchPairItem("u50_s1_p2_m4", "宝贵", "bǎoguì", "sangat berharga")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Kekinian, Catatan Sejarah & Liburan Kalender (最近, 历史, 新年, 周末)
# =========================================================================
k2_p1_q4 = make_keys("zuijin")
k2_p1_q8 = make_keys("lishi")
k2_p2_q4 = make_keys("xinnian")
k2_p2_q8 = make_keys("zhoumo")

check_tokens("最近 他 忙 于 准备 期末 考试 。", "Zuìjìn tā máng yú zhǔnbèi qīmò kǎoshì .")
check_tokens("长城 见证 了 数 千年 悠久 历史 。", "Chángchéng jiànzhèng le shù qiānnián yōujiǔ lìshǐ .")
check_tokens("这 本 书 记录 了 古代 历史 发展 。", "Zhè běn shū jìlù le gǔdài lìshǐ fāzhǎn .")
check_tokens("那 部 剧 展现 了 近代 革命 征程 。", "Nà bù jù zhǎnxiàn le jìndài gémìng zhēngchéng .")
check_tokens("那 份 志 记载 了 家乡 变迁 岁月 。", "Nà fèn zhì jìzǎi le jiāxiāng biànqiān suìyuè .")
check_tokens("你 最近 身体 好 吗 ， 工作 顺利 吗 ？", "Nǐ zuìjìn shēntǐ hǎo ma , gōngzuò shùnlì ma ?")

check_tokens("值此 新年 祝 大家 身体 健康 快乐 。", "Zhícǐ xīnnián zhù dàjiā shēntǐ jiànkāng kuàilè .")
check_tokens("周末 全 家人 一起 去 郊外 散心 。", "Zhōumò quán jiārén yìqǐ qù jiāowài sànxīn .")
check_tokens("新年 前夕 全家人 围坐 在 一起 聚餐 。", "Xīnnián qiánxī quánjiārén wéizuò zài yìqǐ jùcān .")
check_tokens("除夕 夜晚 邻里们 聚集 在 庭院 守岁 。", "Chúxī yèwǎn línlǐmen jùjí zài tíngyuàn shǒusuì .")
check_tokens("元宵 佳节 亲友们 相约 在 市集 观灯 。", "Yuánxiāo jiājié qīnyǒumen xiāngyuē zài shìjí guāndēng .")
check_tokens("这个 周末 我们 在 书店 度过 午后 。", "Zhège zhōumò wǒmen zài shūdiàn dùguò wǔhòu .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (最近 -> baru-baru ini)
    Exercise(
        id = "u50_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最近",
        targetPinyin = "zuìjìn",
        targetTranslation = "baru-baru ini",
        correctAnswer = "baru-baru ini",
        audioToSpeak = "最近",
        pictureOptions = listOf(
            PictureOption("u50_s2_p1_opt1", "baru-baru ini", "", R.drawable.ic_cal_today, true),
            PictureOption("u50_s2_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u50_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Akhir-akhir ini dia sibuk siapkan ujian.)
    Exercise(
        id = "u50_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir-akhir ini dia sibuk mempersiapkan ujian akhir semester.",
        targetHanzi = "最近 他 忙 于 准备 期末 考试 。",
        targetPinyin = "Zuìjìn tā máng yú zhǔnbèi qīmò kǎoshì .",
        wordChips = listOf("最近:Zuìjìn", "他:tā", "忙:máng", "于:yú", "准备:zhǔnbèi", "期末:qīmò", "考试:kǎoshì", "。:."),
        correctAnswer = "最近,他,忙,于,准备,期末,考试,。",
        audioToSpeak = "最近这段时间他忙于备战考研，每天都在图书馆自习。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kekinian & Sejarah)
    Exercise(
        id = "u50_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s2_p1_m1", "最近", "zuìjìn", "akhir-akhir ini"),
            MatchPairItem("u50_s2_p1_m2", "历史", "lìshǐ", "sejarah peradaban"),
            MatchPairItem("u50_s2_p1_m3", "长城", "chángchéng", "tembok besar"),
            MatchPairItem("u50_s2_p1_m4", "见证", "jiànzhèng", "menyaksikan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (akhir-akhir ini -> zuìjìn)
    Exercise(
        id = "u50_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir-akhir ini",
        sentenceWithBlank = "最近 (________)",
        targetHanzi = "最近",
        targetPinyin = "zuìjìn",
        correctAnswer = "zuijin",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "最近"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tembok Besar menjadi saksi ribuan tahun sejarah.",
        targetHanzi = "长城 见证 了 数 千年 悠久 历史 。",
        targetPinyin = "Chángchéng jiànzhèng le shù qiānnián yōujiǔ lìshǐ .",
        wordChips = listOf("长城:Chángchéng", "见证:jiànzhèng", "了:le", "数:shù", "千年:qiānnián", "悠久:yōujiǔ", "历史:lìshǐ", "。:."),
        correctAnswer = "长城,见证,了,数,千年,悠久,历史,。",
        illustrationRes = 0,
        audioToSpeak = "长城是一座见证了中华民族数千年灿烂文明的古老历史丰碑。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 书 记录 了 古代 历史 发展 。",
        targetPinyin = "Zhè běn shū jìlù le gǔdài lìshǐ fāzhǎn .",
        targetTranslation = "Buku ini mencatat perkembangan sejarah zaman kuno.",
        correctAnswer = "Zhè běn shū jìlù le gǔdài lìshǐ fāzhǎn .\\n这 本 书 记录 了 古代 历史 发展 。",
        options = listOf(
            "Zhè běn shū jìlù le gǔdài lìshǐ fāzhǎn .\\n这 本 书 记录 了 古代 历史 发展 。",
            "Nà bù jù zhǎnxiàn le jìndài gémìng zhēngchéng .\\n那 部 剧 展现 了 近代 革命 征程 。",
            "Nà fèn zhì jìzǎi le jiāxiāng biànqiān suìyuè .\\n那 份 志 记载 了 家乡 变迁 岁月 。"
        ),
        audioToSpeak = "这本书记录了古代历史发展。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (历史 -> sejarah)
    Exercise(
        id = "u50_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "历史",
        targetPinyin = "lìshǐ",
        targetTranslation = "sejarah",
        correctAnswer = "sejarah",
        audioToSpeak = "历史",
        pictureOptions = listOf(
            PictureOption("u50_s2_p1_opt7_1", "sejarah", "", R.drawable.ic_story_book_open, true),
            PictureOption("u50_s2_p1_opt7_2", "kalender", "", R.drawable.ic_cal_date, false),
            PictureOption("u50_s2_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u50_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (sejarah -> lìshǐ)
    Exercise(
        id = "u50_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejarah",
        sentenceWithBlank = "历史 (________)",
        targetHanzi = "历史",
        targetPinyin = "lìshǐ",
        correctAnswer = "lishi",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "历史"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Bagaimana kabarmu akhir-akhir ini?)
    Exercise(
        id = "u50_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kesehatanmu baik akhir-akhir ini, kerja lancar?",
        targetHanzi = "你 最近 身体 好 吗 ， 工作 顺利 吗 ？",
        targetPinyin = "Nǐ zuìjìn shēntǐ hǎo ma , gōngzuò shùnlì ma ?",
        wordChips = listOf("你:Nǐ", "最近:zuìjìn", "身体:shēntǐ", "好:hǎo", "吗:ma", "，:,", "工作:gōngzuò", "顺利:shùnlì", "吗:ma", "？:?"),
        correctAnswer = "你,最近,身体,好,吗,，,工作,顺利,吗,？",
        audioToSpeak = "你最近身体好吗，工作顺利吗？"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Akhir-akhir ini & Sejarah)
    Exercise(
        id = "u50_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s2_p1_m10_1", "最近", "zuìjìn", "baru-baru ini"),
            MatchPairItem("u50_s2_p1_m10_2", "历史", "lìshǐ", "sejarah"),
            MatchPairItem("u50_s2_p1_m3", "顺利", "shùnlì", "lancar sukses"),
            MatchPairItem("u50_s2_p1_m4", "发展", "fāzhǎn", "perkembangan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (新年 -> tahun baru)
    Exercise(
        id = "u50_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新年",
        targetPinyin = "xīnnián",
        targetTranslation = "tahun baru",
        correctAnswer = "tahun baru",
        audioToSpeak = "新年",
        pictureOptions = listOf(
            PictureOption("u50_s2_p2_opt1", "tahun baru", "", R.drawable.ic_cal_year, true),
            PictureOption("u50_s2_p2_opt2", "minggu", "", R.drawable.ic_cal_sunday, false),
            PictureOption("u50_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Sambut tahun baru semoga semua sehat bahagia.)
    Exercise(
        id = "u50_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di momen tahun baru mendoakan semua sehat dan bahagia.",
        targetHanzi = "值此 新年 祝 大家 身体 健康 快乐 。",
        targetPinyin = "Zhícǐ xīnnián zhù dàjiā shēntǐ jiànkāng kuàilè .",
        wordChips = listOf("值此:Zhícǐ", "新年:xīnnián", "祝:zhù", "大家:dàjiā", "身体:shēntǐ", "健康:jiànkāng", "快乐:kuàilè", "。:."),
        correctAnswer = "值此,新年,祝,大家,身体,健康,快乐,。",
        audioToSpeak = "值此辞旧迎新之际，我们满怀喜悦恭祝大家新年身体健康！"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tahun Baru & Akhir Pekan)
    Exercise(
        id = "u50_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s2_p2_m1", "新年", "xīnnián", "tahun baru"),
            MatchPairItem("u50_s2_p2_m2", "周末", "zhōumò", "akhir pekan"),
            MatchPairItem("u50_s2_p2_m3", "郊外", "jiāowài", "luar kota"),
            MatchPairItem("u50_s2_p2_m4", "散心", "sànxīn", "jalan santai")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tahun baru -> xīnnián)
    Exercise(
        id = "u50_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun baru",
        sentenceWithBlank = "新年 (________)",
        targetHanzi = "新年",
        targetPinyin = "xīnnián",
        correctAnswer = "xinnian",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "新年"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan sekeluarga pergi jalan-jalan ke luar kota.",
        targetHanzi = "周末 全 家人 一起 去 郊外 散心 。",
        targetPinyin = "Zhōumò quán jiārén yìqǐ qù jiāowài sànxīn .",
        wordChips = listOf("周末:Zhōumò", "全:quán", "家人:jiārén", "一起:yìqǐ", "去:qù", "郊外:jiāowài", "散心:sànxīn", "。:."),
        correctAnswer = "周末,全,家人,一起,去,郊外,散心,。",
        illustrationRes = 0,
        audioToSpeak = "平常工作忙碌，到了周末全家人总会一起去郊外散散心。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新年 前夕 全家人 围坐 在 一起 聚餐 。",
        targetPinyin = "Xīnnián qiánxī quánjiārén wéizuò zài yìqǐ jùcān .",
        targetTranslation = "Malam jelang tahun baru sekeluarga makan bersama.",
        correctAnswer = "Xīnnián qiánxī quánjiārén wéizuò zài yìqǐ jùcān .\\n新年 前夕 全家人 围坐 在 一起 聚餐 。",
        options = listOf(
            "Xīnnián qiánxī quánjiārén wéizuò zài yìqǐ jùcān .\\n新年 前夕 全家人 围坐 在 一起 聚餐 。",
            "Chúxī yèwǎn línlǐmen jùjí zài tíngyuàn shǒusuì .\\n除夕 夜晚 邻里们 聚集 在 庭院 守岁 。",
            "Yuánxiāo jiājié qīnyǒumen xiāngyuē zài shìjí guāndēng .\\n元宵 佳节 亲友们 相约 在 市集 观灯 。"
        ),
        audioToSpeak = "新年前夕全家人围坐在一起聚餐。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (周末 -> akhir pekan)
    Exercise(
        id = "u50_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周末",
        targetPinyin = "zhōumò",
        targetTranslation = "akhir pekan",
        correctAnswer = "akhir pekan",
        audioToSpeak = "周末",
        pictureOptions = listOf(
            PictureOption("u50_s2_p2_opt7_1", "akhir pekan", "", R.drawable.ic_cal_sunday, true),
            PictureOption("u50_s2_p2_opt7_2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u50_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u50_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (akhir pekan -> zhōumò)
    Exercise(
        id = "u50_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir pekan",
        sentenceWithBlank = "周末 (________)",
        targetHanzi = "周末",
        targetPinyin = "zhōumò",
        correctAnswer = "zhoumo",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "周末"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Akhir pekan ini kami habiskan di toko buku.)
    Exercise(
        id = "u50_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ini kami lewati sore hari di toko buku.",
        targetHanzi = "这个 周末 我们 在 书店 度过 午后 。",
        targetPinyin = "Zhège zhōumò wǒmen zài shūdiàn dùguò wǔhòu .",
        wordChips = listOf("这个:Zhège", "周末:zhōumò", "我们:wǒmen", "在:zài", "书店:shūdiàn", "度过:dùguò", "午后:wǔhòu", "。:."),
        correctAnswer = "这个,周末,我们,在,书店,度过,午后,。",
        audioToSpeak = "这个周末我们在书店度过午后。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tahun Baru & Akhir Pekan)
    Exercise(
        id = "u50_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s2_p2_m10_1", "新年", "xīnnián", "tahun baru"),
            MatchPairItem("u50_s2_p2_m10_2", "周末", "zhōumò", "akhir pekan"),
            MatchPairItem("u50_s2_p2_m3", "聚餐", "jùcān", "makan bersama"),
            MatchPairItem("u50_s2_p2_m4", "度过", "dùguò", "menghabiskan waktu")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Kuartal Jam, Durasi Panjang & Urutan Dua Hari (刻, 半天, 前天, 前年)
# =========================================================================
k3_p1_q4 = make_keys("ke")
k3_p1_q8 = make_keys("bantian")
k3_p2_q4 = make_keys("qiantian")
k3_p2_q8 = make_keys("qiannian")

check_tokens("现在 的 时间 是 七 点 一 刻 。", "Xiànzài de shíjiān shì qī diǎn yí kè .")
check_tokens("他 在 车站 焦急 等 了 大半天 。", "Tā zài chēzhàn jiāojí děng le dàbàntiān .")
check_tokens("会议 将 在 九 点 一 刻 准时 开始 。", "Huìyì jiāng zài jiǔ diǎn yí kè zhǔnshí kāishǐ .")
check_tokens("列车 将 在 八 点 三 刻 准点 进站 。", "Lièchē jiāng zài bā diǎn sān kè zhǔndiǎn jìnzhàn .")
check_tokens("比赛 将 在 十 点 一 刻 正式 开赛 。", "Bǐsài jiāng zài shí diǎn yí kè zhèngshì kāisài .")
check_tokens("我 找 这 本 资料 找 了 半天 。", "Wǒ zhǎo zhè běn zīliào zhǎo le bàntiān .")

check_tokens("前天 我 在 书店 买 了 这 本 词典 。", "Qiántiān wǒ zài shūdiàn mǎi le zhè běn cídiǎn .")
check_tokens("前年 秋天 我们 全体 同学 去 登山 。", "Qiánnián qiūtiān wǒmen quántǐ tóngxué qù dēngshān .")
check_tokens("这 封 重要 信件 前天 已经 寄出 了 。", "Zhè fēng zhòngyào xìnjiàn qiántiān yǐjīng jìchū le .")
check_tokens("那 份 合作 协议 昨天 已经 签署 了 。", "Nà fèn hézuò xiéyì zuótiān yǐjīng qiānshǔ le .")
check_tokens("那 批 研发 成果 今日 已经 揭晓 了 。", "Nà pī yánfā chéngguǒ jīnrì yǐjīng jiēxiǎo le .")
check_tokens("前年 他 开始 学习 中国 传统 国画 。", "Qiánnián tā kāishǐ xuéxí Zhōngguó chuántǒng guóhuà .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (刻 -> seperempat jam)
    Exercise(
        id = "u50_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刻",
        targetPinyin = "kè",
        targetTranslation = "seperempat jam",
        correctAnswer = "seperempat jam",
        audioToSpeak = "刻",
        pictureOptions = listOf(
            PictureOption("u50_s3_p1_opt1", "seperempat jam", "", R.drawable.ic_clock_half, true),
            PictureOption("u50_s3_p1_opt2", "kalender", "", R.drawable.ic_cal_date, false),
            PictureOption("u50_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Waktu sekarang jam tujuh lewat seperempat.)
    Exercise(
        id = "u50_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu sekarang adalah jam tujuh lewat seperempat.",
        targetHanzi = "现在 的 时间 是 七 点 一 刻 。",
        targetPinyin = "Xiànzài de shíjiān shì qī diǎn yí kè .",
        wordChips = listOf("现在:Xiànzài", "的:de", "时间:shíjiān", "是:shì", "七:qī", "点:diǎn", "一:yí", "刻:kè", "。:."),
        correctAnswer = "现在,的,时间,是,七,点,一,刻,。",
        audioToSpeak = "现在腕表上的准确时间是清晨七点一刻整。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kuartal Jam & Setengah Hari)
    Exercise(
        id = "u50_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s3_p1_m1", "刻", "kè", "seperempat jam (15 mnt)"),
            MatchPairItem("u50_s3_p1_m2", "半天", "bàntiān", "lama sekali"),
            MatchPairItem("u50_s3_p1_m3", "车站", "chēzhàn", "stasiun"),
            MatchPairItem("u50_s3_p1_m4", "等待", "děngdài", "menunggu")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (seperempat jam -> kè)
    Exercise(
        id = "u50_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seperempat jam",
        sentenceWithBlank = "刻 (________)",
        targetHanzi = "刻",
        targetPinyin = "kè",
        correctAnswer = "ke",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "刻"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia di stasiun cemas menunggu setengah hari lamanya.",
        targetHanzi = "他 在 车站 焦急 等 了 大半天 。",
        targetPinyin = "Tā zài chēzhàn jiāojí děng le dàbàntiān .",
        wordChips = listOf("他:Tā", "在:zài", "车站:chēzhàn", "焦急:jiāojí", "等:děng", "了:le", "大半天:dàbàntiān", "。:."),
        correctAnswer = "他,在,车站,焦急,等,了,大半天,。",
        illustrationRes = 0,
        audioToSpeak = "他在火车站出口处焦急地苦苦等了大半天，车才终于进站。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "会议 将 在 九 点 一 刻 准时 开始 。",
        targetPinyin = "Huìyì jiāng zài jiǔ diǎn yí kè zhǔnshí kāishǐ .",
        targetTranslation = "Rapat akan tepat waktu dimulai jam 9 lewat 15.",
        correctAnswer = "Huìyì jiāng zài jiǔ diǎn yí kè zhǔnshí kāishǐ .\\n会议 将 在 九 点 一 刻 准时 开始 。",
        options = listOf(
            "Huìyì jiāng zài jiǔ diǎn yí kè zhǔnshí kāishǐ .\\n会议 将 在 九 点 一 刻 准时 开始 。",
            "Lièchē jiāng zài bā diǎn sān kè zhǔndiǎn jìnzhàn .\\n列车 将 在 八 点 三 刻 准点 进站 。",
            "Bǐsài jiāng zài shí diǎn yí kè zhèngshì kāisài .\\n比赛 将 在 十 点 一 刻 正式 开赛 。"
        ),
        audioToSpeak = "会议将在九点一刻准时开始。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (半天 -> setengah hari / lama)
    Exercise(
        id = "u50_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "半天",
        targetPinyin = "bàntiān",
        targetTranslation = "setengah hari",
        correctAnswer = "setengah hari",
        audioToSpeak = "半天",
        pictureOptions = listOf(
            PictureOption("u50_s3_p1_opt7_1", "setengah hari", "", R.drawable.ic_story_timer, true),
            PictureOption("u50_s3_p1_opt7_2", "kalender", "", R.drawable.ic_cal_today, false),
            PictureOption("u50_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u50_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (setengah hari -> bàntiān)
    Exercise(
        id = "u50_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setengah hari / lama sekali",
        sentenceWithBlank = "半天 (________)",
        targetHanzi = "半天",
        targetPinyin = "bàntiān",
        correctAnswer = "bantian",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "半天"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Saya cari berkas ini setengah hari baru ketemu.)
    Exercise(
        id = "u50_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mencari materi berkas ini lama sekali setengah hari.",
        targetHanzi = "我 找 这 本 资料 找 了 半天 。",
        targetPinyin = "Wǒ zhǎo zhè běn zīliào zhǎo le bàntiān .",
        wordChips = listOf("我:Wǒ", "找:zhǎo", "这:zhè", "本:běn", "资料:zīliào", "找:zhǎo", "了:le", "半天:bàntiān", "。:."),
        correctAnswer = "我,找,这,本,资料,找,了,半天,。",
        audioToSpeak = "我找这本资料找了半天。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kuartal & Durasi)
    Exercise(
        id = "u50_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s3_p1_m10_1", "刻", "kè", "seperempat jam"),
            MatchPairItem("u50_s3_p1_m10_2", "半天", "bàntiān", "lama sekali"),
            MatchPairItem("u50_s3_p1_m3", "准时", "zhǔnshí", "tepat waktu"),
            MatchPairItem("u50_s3_p1_m4", "资料", "zīliào", "data materi")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (前天 -> kemarin lusa)
    Exercise(
        id = "u50_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前天",
        targetPinyin = "qiántiān",
        targetTranslation = "kemarin lusa",
        correctAnswer = "kemarin lusa",
        audioToSpeak = "前天",
        pictureOptions = listOf(
            PictureOption("u50_s3_p2_opt1", "kemarin lusa", "", R.drawable.ic_cal_yesterday, true),
            PictureOption("u50_s3_p2_opt2", "hari ini", "", R.drawable.ic_cal_today, false),
            PictureOption("u50_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kemarin lusa saya beli kamus ini di toko.)
    Exercise(
        id = "u50_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemarin lusa saya membeli kamus ini di toko buku.",
        targetHanzi = "前天 我 在 书店 买 了 这 本 词典 。",
        targetPinyin = "Qiántiān wǒ zài shūdiàn mǎi le zhè běn cídiǎn .",
        wordChips = listOf("前天:Qiántiān", "我:wǒ", "在:zài", "书店:shūdiàn", "买:mǎi", "了:le", "这:zhè", "本:běn", "词典:cídiǎn", "。:."),
        correctAnswer = "前天,我,在,书店,买,了,这,本,词典,。",
        audioToSpeak = "前天上午我在市中心新华书店买到了这本精装典籍。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kemarin Lusa & Dua Tahun Lalu)
    Exercise(
        id = "u50_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s3_p2_m1", "前天", "qiántiān", "kemarin lusa"),
            MatchPairItem("u50_s3_p2_m2", "前年", "qiánnián", "dua tahun lalu"),
            MatchPairItem("u50_s3_p2_m3_1", "泰山", "tàishān", "gunung Taishan"),
            MatchPairItem("u50_s3_p2_m4", "词典", "cídiǎn", "kamus bahasa")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kemarin lusa -> qiántiān)
    Exercise(
        id = "u50_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemarin lusa",
        sentenceWithBlank = "前天 (________)",
        targetHanzi = "前天",
        targetPinyin = "qiántiān",
        correctAnswer = "qiantian",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "前天"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dua tahun lalu musim gugur kami sekelas naik gunung.",
        targetHanzi = "前年 秋天 我们 全体 同学 去 登山 。",
        targetPinyin = "Qiánnián qiūtiān wǒmen quántǐ tóngxué qù dēngshān .",
        wordChips = listOf("前年:Qiánnián", "秋天:qiūtiān", "我们:wǒmen", "全体:quántǐ", "同学:tóngxué", "去:qù", "登山:dēngshān", "。:."),
        correctAnswer = "前年,秋天,我们,全体,同学,去,登山,。",
        illustrationRes = 0,
        audioToSpeak = "前年秋天我们全班师生共同前往泰山开展地质研学。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 封 重要 信件 前天 已经 寄出 了 。",
        targetPinyin = "Zhè fēng zhòngyào xìnjiàn qiántiān yǐjīng jìchū le .",
        targetTranslation = "Surat penting ini kemarin lusa sudah terkirim.",
        correctAnswer = "Zhè fēng zhòngyào xìnjiàn qiántiān yǐjīng jìchū le .\\n这 封 重要 信件 前天 已经 寄出 了 。",
        options = listOf(
            "Zhè fēng zhòngyào xìnjiàn qiántiān yǐjīng jìchū le .\\n这 封 重要 信件 前天 已经 寄出 了 。",
            "Nà fèn hézuò xiéyì zuótiān yǐjīng qiānshǔ le .\\n那 份 合作 协议 昨天 已经 签署 了 。",
            "Nà pī yánfā chéngguǒ jīnrì yǐjīng jiēxiǎo le .\\n那 批 研发 成果 今日 已经 揭晓 了 。"
        ),
        audioToSpeak = "这封重要信件前天已经寄出了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (前年 -> dua tahun lalu)
    Exercise(
        id = "u50_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前年",
        targetPinyin = "qiánnián",
        targetTranslation = "dua tahun lalu",
        correctAnswer = "dua tahun lalu",
        audioToSpeak = "前年",
        pictureOptions = listOf(
            PictureOption("u50_s3_p2_opt7_1", "dua tahun lalu", "", R.drawable.ic_cal_year, true),
            PictureOption("u50_s3_p2_opt7_2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u50_s3_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u50_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (dua tahun lalu -> qiánnián)
    Exercise(
        id = "u50_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dua tahun lalu",
        sentenceWithBlank = "前年 (________)",
        targetHanzi = "前年",
        targetPinyin = "qiánnián",
        correctAnswer = "qiannian",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "前年"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dua tahun lalu dia mulai belajar lukisan Tiongkok.)
    Exercise(
        id = "u50_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dua tahun lalu dia mulai belajar lukisan tradisional Tiongkok.",
        targetHanzi = "前年 他 开始 学习 中国 传统 国画 。",
        targetPinyin = "Qiánnián tā kāishǐ xuéxí Zhōngguó chuántǒng guóhuà .",
        wordChips = listOf("前年:Qiánnián", "他:tā", "开始:kāishǐ", "学习:xuéxí", "中国:Zhōngguó", "传统:chuántǒng", "国画:guóhuà", "。:."),
        correctAnswer = "前年,他,开始,学习,中国,传统,国画,。",
        audioToSpeak = "前年他开始学习中国传统国画。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Urutan Kemarin & Tahun Lalu)
    Exercise(
        id = "u50_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s3_p2_m10_1", "前天", "qiántiān", "kemarin lusa"),
            MatchPairItem("u50_s3_p2_m10_2", "前年", "qiánnián", "dua tahun lalu"),
            MatchPairItem("u50_s3_p2_m3", "信件", "xìnjiàn", "surat pos"),
            MatchPairItem("u50_s3_p2_m4", "国画", "guóhuà", "lukisan tradisi")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Penanggalan Lusa, Masa Mendatang & Baru Saja (后天, 后年, 刚才, 刚)
# =========================================================================
k4_p1_q4 = make_keys("houtian")
k4_p1_q8 = make_keys("hounian")
k4_p2_q4 = make_keys("gangcai")
k4_p2_q8 = make_keys("gang")

check_tokens("后天 下午 公司 举行 员工 培训 开幕 。", "Hòutiān xiàwǔ gōngsī jǔxíng yuángōng péixùn kāimù .")
check_tokens("他们 将 在 后年 夏天 顺利 毕业 。", "Tāmen jiāng zài hòunián xiàtiān shùnlì bìyè .")
check_tokens("后天 我们 坐 高铁 出发 去 上海 。", "Hòutiān wǒmen zuò gāotiě chūfā qù Shànghǎi .")
check_tokens("明天 他们 乘 飞机 启程 往 北京 。", "Míngtiān tāmen chéng fēijī qǐchéng wǎng Běijīng .")
check_tokens("大后天 大家 搭 邮轮 远航 赴 海南 。", "Dàhòutiān dàjiā dā yóulún yuǎnháng fù Hǎinán .")
check_tokens("新 体育馆 将 在 后年 正式 竣工 。", "Xīn tǐyùguǎn jiāng zài hòunián zhèngshì jùngōng .")

check_tokens("刚才 放在 桌上 的 信件 被 取走 。", "Gāngcái fàngzài zhuōshang de xìnjiàn bèi qǔzǒu .")
check_tokens("列车 刚 进站 ， 旅客 就 排队 下车 。", "Lièchē gāng jìnzhàn , lǚkè jiù páiduì xiàchē .")
check_tokens("刚才 是 谁 在 门 外 叫 我 ？", "Gāngcái shì shuí zài mén wài jiào wǒ ?")
check_tokens("刚才 是 谁 在 窗 前 敲 门 ？", "Gāngcái shì shuí zài chuāng qián qiāo mén ?")
check_tokens("方才 是 谁 在 楼 下 唤 他 ？", "Fāngcái shì shuí zài lóu xià huàn tā ?")
check_tokens("我 刚 到 家 ， 电话 就 响起 。", "Wǒ gāng dào jiā , diànhuà jiù xiǎngqǐ .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (后天 -> lusa)
    Exercise(
        id = "u50_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后天",
        targetPinyin = "hòutiān",
        targetTranslation = "lusa",
        correctAnswer = "lusa",
        audioToSpeak = "后天",
        pictureOptions = listOf(
            PictureOption("u50_s4_p1_opt1", "lusa", "", R.drawable.ic_cal_tomorrow, true),
            PictureOption("u50_s4_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u50_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Lusa sore perusahaan adakan pelatihan.)
    Exercise(
        id = "u50_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lusa sore perusahaan menggelar pembukaan pelatihan karyawan.",
        targetHanzi = "后天 下午 公司 举行 员工 培训 开幕 。",
        targetPinyin = "Hòutiān xiàwǔ gōngsī jǔxíng yuángōng péixùn kāimù .",
        wordChips = listOf("后天:Hòutiān", "下午:xiàwǔ", "公司:gōngsī", "举行:jǔxíng", "员工:yuángōng", "培训:péixùn", "开幕:kāimù", "。:."),
        correctAnswer = "后天,下午,公司,举行,员工,培训,开幕,。",
        audioToSpeak = "后天下午公司将举行新入职员工岗位培训开班仪式。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lusa & Dua Tahun Depan)
    Exercise(
        id = "u50_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s4_p1_m1", "后天", "hòutiān", "lusa mendatang"),
            MatchPairItem("u50_s4_p1_m2", "后年", "hòunián", "dua tahun lagi"),
            MatchPairItem("u50_s4_p1_m3", "培训", "péixùn", "pelatihan"),
            MatchPairItem("u50_s4_p1_m4", "开幕", "kāimù", "pembukaan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (lusa -> hòutiān)
    Exercise(
        id = "u50_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lusa",
        sentenceWithBlank = "后天 (________)",
        targetHanzi = "后天",
        targetPinyin = "hòutiān",
        correctAnswer = "houtian",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "后天"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka akan lulus lancar pada musim panas dua tahun depan.",
        targetHanzi = "他们 将 在 后年 夏天 顺利 毕业 。",
        targetPinyin = "Tāmen jiāng zài hòunián xiàtiān shùnlì bìyè .",
        wordChips = listOf("他们:Tāmen", "将:jiāng", "在:zài", "后年:hòunián", "夏天:xiàtiān", "顺利:shùnlì", "毕业:bìyè", "。:."),
        correctAnswer = "他们,将,在,后年,夏天,顺利,毕业,。",
        illustrationRes = 0,
        audioToSpeak = "按照学制规划，这批优秀的研究生将在后年夏天毕业。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "后天 我们 坐 高铁 出发 去 上海 。",
        targetPinyin = "Hòutiān wǒmen zuò gāotiě chūfā qù Shànghǎi .",
        targetTranslation = "Lusa kami naik kereta cepat berangkat ke Shanghai.",
        correctAnswer = "Hòutiān wǒmen zuò gāotiě chūfā qù Shànghǎi .\\n后天 我们 坐 高铁 出发 去 上海 。",
        options = listOf(
            "Hòutiān wǒmen zuò gāotiě chūfā qù Shànghǎi .\\n后天 我们 坐 高铁 出发 去 上海 。",
            "Míngtiān tāmen chéng fēijī qǐchéng wǎng Běijīng .\\n明天 他们 乘 飞机 启程 往 北京 。",
            "Dàhòutiān dàjiā dā yóulún yuǎnháng fù Hǎinán .\\n大后天 大家 搭 邮轮 远航 赴 海南 。"
        ),
        audioToSpeak = "后天我们坐高铁出发去上海。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (后年 -> dua tahun depan)
    Exercise(
        id = "u50_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后年",
        targetPinyin = "hòunián",
        targetTranslation = "dua tahun lagi",
        correctAnswer = "dua tahun lagi",
        audioToSpeak = "后年",
        pictureOptions = listOf(
            PictureOption("u50_s4_p1_opt7_1", "dua tahun lagi", "", R.drawable.ic_cal_next_year, true),
            PictureOption("u50_s4_p1_opt7_2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u50_s4_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u50_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (dua tahun depan -> hòunián)
    Exercise(
        id = "u50_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dua tahun lagi",
        sentenceWithBlank = "后年 (________)",
        targetHanzi = "后年",
        targetPinyin = "hòunián",
        correctAnswer = "hounian",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "后年"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (GOR baru akan resmi selesai dua tahun lagi.)
    Exercise(
        id = "u50_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gedung olahraga baru akan resmi selesai dua tahun mendatang.",
        targetHanzi = "新 体育馆 将 在 后年 正式 竣工 。",
        targetPinyin = "Xīn tǐyùguǎn jiāng zài hòunián zhèngshì jùngōng .",
        wordChips = listOf("新:Xīn", "体育馆:tǐyùguǎn", "将:jiāng", "在:zài", "后年:hòunián", "正式:zhèngshì", "竣工:jùngōng", "。:."),
        correctAnswer = "新,体育馆,将,在,后年,正式,竣工,。",
        audioToSpeak = "新体育馆将在后年正式竣工。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lusa & Dua Tahun Depan)
    Exercise(
        id = "u50_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s4_p1_m10_1", "后天", "hòutiān", "lusa"),
            MatchPairItem("u50_s4_p1_m10_2", "后年", "hòunián", "dua tahun lagi"),
            MatchPairItem("u50_s4_p1_m3", "高铁", "gāotiě", "kereta cepat"),
            MatchPairItem("u50_s4_p1_m4", "竣工", "jùngōng", "selesai rampung")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (刚才 -> tadi / baru saja)
    Exercise(
        id = "u50_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刚才",
        targetPinyin = "gāngcái",
        targetTranslation = "tadi",
        correctAnswer = "tadi",
        audioToSpeak = "刚才",
        pictureOptions = listOf(
            PictureOption("u50_s4_p2_opt1", "tadi", "", R.drawable.ic_time_now, true),
            PictureOption("u50_s4_p2_opt2", "kalender", "", R.drawable.ic_cal_date, false),
            PictureOption("u50_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Surat di meja tadi baru saja diambil.)
    Exercise(
        id = "u50_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Surat yang ditaruh di meja tadi diambil pergi.",
        targetHanzi = "刚才 放在 桌上 的 信件 被 取走 。",
        targetPinyin = "Gāngcái fàngzài zhuōshang de xìnjiàn bèi qǔzǒu .",
        wordChips = listOf("刚才:Gāngcái", "放在:fàngzài", "桌上:zhuōshang", "的:de", "信件:xìnjiàn", "被:bèi", "取走:qǔzǒu", "。:."),
        correctAnswer = "刚才,放在,桌上,的,信件,被,取走,。",
        audioToSpeak = "刚才放在办公桌上的那份加急信件被前台服务员取走了。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tadi & Baru Saja)
    Exercise(
        id = "u50_s4_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s4_p2_m1", "刚才", "gāngcái", "baru saja tadi"),
            MatchPairItem("u50_s4_p2_m2", "刚", "gāng", "baru saja (seketika)"),
            MatchPairItem("u50_s4_p2_m3_1", "进站", "jìnzhàn", "masuk peron"),
            MatchPairItem("u50_s4_p2_m4", "停稳", "tíngwěn", "berhenti stabil")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tadi -> gāngcái)
    Exercise(
        id = "u50_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tadi / baru saja",
        sentenceWithBlank = "刚才 (________)",
        targetHanzi = "刚才",
        targetPinyin = "gāngcái",
        correctAnswer = "gangcai",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "刚才"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kereta baru saja masuk stasiun penumpang antre turun.",
        targetHanzi = "列车 刚 进站 ， 旅客 就 排队 下车 。",
        targetPinyin = "Lièchē gāng jìnzhàn , lǚkè jiù páiduì xiàchē .",
        wordChips = listOf("列车:Lièchē", "刚:gāng", "进站:jìnzhàn", "，:,", "旅客:lǚkè", "就:jiù", "排队:páiduì", "下车:xiàchē", "。:."),
        correctAnswer = "列车,刚,进站,，,旅客,就,排队,下车,。",
        illustrationRes = 0,
        audioToSpeak = "列车刚缓缓进站停稳，旅客们就秩序井然地排队下车。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚才 是 谁 在 门 外 叫 我 ？",
        targetPinyin = "Gāngcái shì shuí zài mén wài jiào wǒ ?",
        targetTranslation = "Tadi siapa yang memanggil saya di luar pintu?",
        correctAnswer = "Gāngcái shì shuí zài mén wài jiào wǒ ?\\n刚才 是 谁 在 门 外 叫 我 ？",
        options = listOf(
            "Gāngcái shì shuí zài mén wài jiào wǒ ?\\n刚才 是 谁 在 门 外 叫 我 ？",
            "Gāngcái shì shuí zài chuāng qián qiāo mén ?\\n刚才 是 谁 在 窗 前 敲 门 ？",
            "Fāngcái shì shuí zài lóu xià huàn tā ?\\n方才 是 谁 在 楼 下 唤 他 ？"
        ),
        audioToSpeak = "刚才谁在门外叫我？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (刚 -> baru saja)
    Exercise(
        id = "u50_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刚",
        targetPinyin = "gāng",
        targetTranslation = "baru saja",
        correctAnswer = "baru saja",
        audioToSpeak = "刚",
        pictureOptions = listOf(
            PictureOption("u50_s4_p2_opt7_1", "baru saja", "", R.drawable.ic_time_moment, true),
            PictureOption("u50_s2_p1_opt1", "hari ini", "", R.drawable.ic_cal_today, false),
            PictureOption("u50_s4_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u50_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (baru saja -> gāng)
    Exercise(
        id = "u50_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru saja",
        sentenceWithBlank = "刚 (________)",
        targetHanzi = "刚",
        targetPinyin = "gāng",
        correctAnswer = "gang",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "刚"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Saya baru sampai rumah telepon berdering.)
    Exercise(
        id = "u50_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya baru saja sampai di rumah, telepon pun berdering.",
        targetHanzi = "我 刚 到 家 ， 电话 就 响起 。",
        targetPinyin = "Wǒ gāng dào jiā , diànhuà jiù xiǎngqǐ .",
        wordChips = listOf("我:Wǒ", "刚:gāng", "到:dào", "家:jiā", "，:,", "电话:diànhuà", "就:jiù", "响起:xiǎngqǐ", "。:."),
        correctAnswer = "我,刚,到,家,，,电话,就,响起,。",
        audioToSpeak = "我刚到家，电话就响起。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tadi & Baru Saja)
    Exercise(
        id = "u50_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s4_p2_m10_1", "刚才", "gāngcái", "tadi"),
            MatchPairItem("u50_s4_p2_m10_2", "刚", "gāng", "baru saja"),
            MatchPairItem("u50_s4_p2_m3", "下车", "xiàchē", "turun kendaraan"),
            MatchPairItem("u50_s4_p2_m4", "响起", "xiǎngqǐ", "berdering")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Ketepatan Menit, Urgensi Segera & Evaluasi Bab 50 (刚刚, 马上, 终于, 久)
# =========================================================================
k5_p1_q4 = make_keys("ganggang")
k5_p1_q8 = make_keys("mashang")
k5_p2_q4 = make_keys("zhongyu")
k5_p2_q8 = make_keys("jiu")

check_tokens("广播 刚刚 播送 了 比赛 决赛 战报 。", "Guǎngbō gānggāng bōsòng le bǐsài juésài zhànbào .")
check_tokens("请 系好 安全带 ， 大巴 马上 就 出发 。", "Qǐng jìhǎo ānquándài , dàbā mǎshàng jiù chūfā .")
check_tokens("稍 等 一下 ， 我 马上 就 过来 。", "Shāo děng yíxià , wǒ mǎshàng jiù guòlai .")
check_tokens("稍 候 片刻 ， 他 随后 就 赶到 。", "Shāo hòu piànkè , tā suíhòu jiù gǎndào .")
check_tokens("略 坐 稍顷 ， 门卫 立即 就 引见 。", "Lüè zuò shāoqǐng , ménwèi lìjí jiù yǐnjiàn .")
check_tokens("他 刚刚 打 完 电话 马上 出门 。", "Tā gānggāng dǎ wán diànhuà mǎshàng chūmén .")

check_tokens("经过 艰苦 努力 ， 团队 终于 攻克 难关 。", "Jīngguò jiānkǔ nǔlì , tuánduì zhōngyú gōngkè nánguān .")
check_tokens("这 张 古画 珍藏 了 相当 久 的 时间 。", "Zhè zhāng gǔhuà zhēncáng le xiāngdāng jiǔ de shíjiān .")
check_tokens("等 了 很 久 ， 列车 终于 进站 了 。", "Děng le hěn jiǔ , lièchē zhōngyú jìnzhàn le .")
check_tokens("盼 了 多 日 ， 家信 总算 寄达 了 。", "Pàn le duō rì , jiāxìn zǒngsuàn jìdá le .")
check_tokens("搜 了 数 遍 ， 线索 彻底 浮出 了 。", "Sōu le shù biàn , xiànsuǒ chèdǐ fúchū le .")
check_tokens("等待 许 久 ， 他 终于 实现 了 梦想 。", "Děngdài xǔ jiǔ , tā zhōngyú shíxiàn le mèngxiǎng .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (马上 -> segera / sekejap)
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
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Radio baru saja siarkan hasil final.)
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
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Baru Saja & Segera)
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
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (baru saja -> gānggāng)
    Exercise(
        id = "u50_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru saja",
        sentenceWithBlank = "刚刚 (________)",
        targetHanzi = "刚刚",
        targetPinyin = "gānggāng",
        correctAnswer = "ganggang",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "刚刚"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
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
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "稍 等 一下 ， 我 马上 就 过来 。",
        targetPinyin = "Shāo děng yíxià , wǒ mǎshàng jiù guòlai .",
        targetTranslation = "Tunggu sebentar, saya segera akan ke sana.",
        correctAnswer = "Shāo děng yíxià , wǒ mǎshàng jiù guòlai .\\n稍 等 一下 ， 我 马上 就 过来 。",
        options = listOf(
            "Shāo děng yíxià , wǒ mǎshàng jiù guòlai .\\n稍 等 一下 ， 我 马上 就 过来 。",
            "Shāo hòu piànkè , tā suíhòu jiù gǎndào .\\n稍 候 片刻 ， 他 随后 就 赶到 。",
            "Lüè zuò shāoqǐng , ménwèi lìjí jiù yǐnjiàn .\\n略 坐 稍顷 ， 门卫 立即 就 引见 。"
        ),
        audioToSpeak = "稍等一下，我马上就过来。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (刚刚 -> baru saja berlangsung)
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
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (segera -> mǎshàng)
    Exercise(
        id = "u50_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segera / dalam sekejap",
        sentenceWithBlank = "马上 (________)",
        targetHanzi = "马上",
        targetPinyin = "mǎshàng",
        correctAnswer = "mashang",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "马上"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia baru saja selesai telepon langsung keluar.)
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
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Baru Saja & Segera)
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
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (终于 -> akhirnya tercapai)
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
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Lewat kerja keras tim akhirnya taklukkan masalah.)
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
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Akhirnya & Rentang Lama)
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
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (akhirnya -> zhōngyú)
    Exercise(
        id = "u50_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhirnya",
        sentenceWithBlank = "终于 (________)",
        targetHanzi = "终于",
        targetPinyin = "zhōngyú",
        correctAnswer = "zhongyu",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "终于"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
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
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "等 了 很 久 ， 列车 终于 进站 了 。",
        targetPinyin = "Děng le hěn jiǔ , lièchē zhōngyú jìnzhàn le .",
        targetTranslation = "Menunggu sangat lama, kereta akhirnya masuk stasiun.",
        correctAnswer = "Děng le hěn jiǔ , lièchē zhōngyú jìnzhàn le .\\n等 了 很 久 ， 列车 终于 进站 了 。",
        options = listOf(
            "Děng le hěn jiǔ , lièchē zhōngyú jìnzhàn le .\\n等 了 很 久 ， 列车 终于 进站 了 。",
            "Pàn le duō rì , jiāxìn zǒngsuàn jìdá le .\\n盼 了 多 日 ， 家信 总算 寄达 了 。",
            "Sōu le shù biàn , xiànsuǒ chèdǐ fúchū le .\\n搜 了 数 遍 ， 线索 彻底 浮出 了 。"
        ),
        audioToSpeak = "等了很久，列车终于进站了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (久 -> lama durasi)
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
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (lama -> jiǔ)
    Exercise(
        id = "u50_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lama durasi",
        sentenceWithBlank = "久 (________)",
        targetHanzi = "久",
        targetPinyin = "jiǔ",
        correctAnswer = "jiu",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "久"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Menanti sekian lama dia akhirnya wujudkan impian.)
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
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Waktu & Sejarah Bab 50)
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
    )"""
    ]
}

# Output to files
base_dir = "/mnt/c/Users/Pongo/AndroidStudioProjects/halohanzi-part1/app/src/main/java/com/example/chineselearning/data/repository"

header = """package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption
"""

for s_num in range(1, 6):
    file_path = os.path.join(base_dir, f"Bab50Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab50Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab50Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 50 Stage 1 to 5 data files generated successfully!")
