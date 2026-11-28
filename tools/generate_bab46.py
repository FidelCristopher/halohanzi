#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 46 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Pesta Olahraga, Atlet & Lapangan Kompetisi (比赛, 运动会, 运动员, 球场)
# =========================================================================
k1_p1_q4 = make_keys("bisai")
k1_p1_q8 = make_keys("yundonghui")
k1_p2_q4 = make_keys("yundongyuan")
k1_p2_q8 = make_keys("qiuchang")

check_tokens("两 队 在 决赛 中 展开 激烈 比赛 。", "Liǎng duì zài juésài zhōng zhǎnkāi jīliè bǐsài .")
check_tokens("学校 每年 秋季 举办 盛大 运动会 。", "Xuéxiào měinián qiūjì jǔbàn shèngdà yùndònghuì .")
check_tokens("今天 下午 的 足球 比赛 非常 精彩 。", "Jīntiān xiàwǔ de zúqiú bǐsài fēicháng jīngcǎi .")
check_tokens("明天 上午 的 篮球 比赛 非常 热烈 。", "Míngtiān shàngwǔ de lánqiú bǐsài fēicháng rèliè .")
check_tokens("昨天 傍晚 的 排球 比赛 非常 紧张 。", "Zuótiān bàngwǎn de páiqiú bǐsài fēicháng jǐnzhāng .")
check_tokens("我们 积极 报名 参加 校园 运动会 。", "Wǒmen jījí bàomíng cānjiā xiàoyuán yùndònghuì .")

check_tokens("运动员 在 运动场 上 顽强 拼搏 。", "Yùndòngyuán zài yùndòngchǎng shang wánqiáng pīnbó .")
check_tokens("下课 后 篮球 场 聚满 了 学生 。", "Xiàkè hòu lánqiú chǎng jùmǎn le xuésheng .")
check_tokens("他 是 一 名 优秀 的 跑步 运动员 。", "Tā shì yì míng yōuxiù de pǎobù yùndòngyuán .")
check_tokens("她 是 一 名 出色 的 游泳 选手 员 。", "Tā shì yì míng chūsè de yóuyǒng xuǎnshǒu yuán .")
check_tokens("他 是 一 名 优秀 的 足球 前锋 手 。", "Tā shì yì míng yōuxiù de zúqiú qiánfēng shǒu .")
check_tokens("周末 我们 在 草地 球场 踢球 。", "Zhōumò wǒmen zài cǎodì qiúchǎng tīqiú .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (比赛 -> pertandingan)
    Exercise(
        id = "u46_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan",
        correctAnswer = "pertandingan",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s1_p1_opt1", "pertandingan", "", R.drawable.ic_trophy_celebration, true),
            PictureOption("u46_s1_p1_opt2", "lari", "", R.drawable.ic_sport_running, false),
            PictureOption("u46_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dua tim bertanding sengit di final.)
    Exercise(
        id = "u46_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dua tim di babak final bertanding sangat sengit.",
        targetHanzi = "两 队 在 决赛 中 展开 激烈 比赛 。",
        targetPinyin = "Liǎng duì zài juésài zhōng zhǎnkāi jīliè bǐsài .",
        wordChips = listOf("两:Liǎng", "队:duì", "在:zài", "决赛:juésài", "中:zhōng", "展开:zhǎnkāi", "激烈:jīliè", "比赛:bǐsài", "。:."),
        correctAnswer = "两,队,在,决赛,中,展开,激烈,比赛,。",
        audioToSpeak = "两支实力强劲的足球队在决赛中展开了激烈的比赛。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pertandingan & Pekan Olahraga)
    Exercise(
        id = "u46_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s1_p1_m1", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s1_p1_m2", "运动会", "yùndònghuì", "pekan olahraga"),
            MatchPairItem("u46_s1_p1_m3", "决赛", "juésài", "babak final"),
            MatchPairItem("u46_s1_p1_m4", "举办", "jǔbàn", "menyelenggarakan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (pertandingan -> bǐsài)
    Exercise(
        id = "u46_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertandingan",
        sentenceWithBlank = "比赛 (________)",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        correctAnswer = "bisai",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "比赛"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah tiap musim gugur mengadakan pekan olahraga.",
        targetHanzi = "学校 每年 秋季 举办 盛大 运动会 。",
        targetPinyin = "Xuéxiào měinián qiūjì jǔbàn shèngdà yùndònghuì .",
        wordChips = listOf("学校:Xuéxiào", "每年:měinián", "秋季:qiūjì", "举办:jǔbàn", "盛大:shèngdà", "运动会:yùndònghuì", "。:."),
        correctAnswer = "学校,每年,秋季,举办,盛大,运动会,。",
        illustrationRes = 0,
        audioToSpeak = "学校每年金秋十月都会如期举办盛大的田径运动会。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 下午 的 足球 比赛 非常 精彩 。",
        targetPinyin = "Jīntiān xiàwǔ de zúqiú bǐsài fēicháng jīngcǎi .",
        targetTranslation = "Pertandingan sepak bola sore ini sangat seru.",
        correctAnswer = "Jīntiān xiàwǔ de zúqiú bǐsài fēicháng jīngcǎi .\\n今天 下午 的 足球 比赛 非常 精彩 。",
        options = listOf(
            "Jīntiān xiàwǔ de zúqiú bǐsài fēicháng jīngcǎi .\\n今天 下午 的 足球 比赛 非常 精彩 。",
            "Míngtiān shàngwǔ de lánqiú bǐsài fēicháng rèliè .\\n明天 上午 的 篮球 比赛 非常 热烈 。",
            "Zuótiān bàngwǎn de páiqiú bǐsài fēicháng jǐnzhāng .\\n昨天 傍晚 的 排球 比赛 非常 紧张 。"
        ),
        audioToSpeak = "今天下午的足球比赛非常精彩。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (运动会 -> pekan olahraga)
    Exercise(
        id = "u46_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s1_p1_opt7_1", "pekan olahraga", "", R.drawable.ic_sport_running, true),
            PictureOption("u46_s1_p1_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u46_s1_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u46_s1_p1_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (pekan olahraga -> yùndònghuì)
    Exercise(
        id = "u46_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pekan olahraga",
        sentenceWithBlank = "运动会 (________)",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        correctAnswer = "yundonghui",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "运动会"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kami mendaftar ikut pekan olahraga kampus.)
    Exercise(
        id = "u46_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami aktif mendaftar ikut pekan olahraga sekolah.",
        targetHanzi = "我们 积极 报名 参加 校园 运动会 。",
        targetPinyin = "Wǒmen jījí bàomíng cānjiā xiàoyuán yùndònghuì .",
        wordChips = listOf("我们:Wǒmen", "积极:jījí", "报名:bàomíng", "参加:cānjiā", "校园:xiàoyuán", "运动会:yùndònghuì", "。:."),
        correctAnswer = "我们,积极,报名,参加,校园,运动会,。",
        audioToSpeak = "我们积极报名参加校园运动会。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lomba & Pekan Olahraga)
    Exercise(
        id = "u46_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s1_p1_m10_1", "比赛", "bǐsài", "pertandingan"),
            MatchPairItem("u46_s1_p1_m10_2", "运动会", "yùndònghuì", "pekan olahraga"),
            MatchPairItem("u46_s1_p1_m3", "精彩", "jīngcǎi", "seru menarik"),
            MatchPairItem("u46_s1_p1_m4", "参加", "cānjiā", "mengikuti")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (运动员 -> atlet / olahragawan)
    Exercise(
        id = "u46_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动员",
        targetPinyin = "yùndòngyuán",
        targetTranslation = "atlet",
        correctAnswer = "atlet",
        audioToSpeak = "运动员",
        pictureOptions = listOf(
            PictureOption("u46_s1_p2_opt1", "atlet", "", R.drawable.ic_sport_running, true),
            PictureOption("u46_s1_p2_opt2", "lapangan", "", R.drawable.ic_sport_soccer, false),
            PictureOption("u46_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Atlet berjuang gigih di lapangan.)
    Exercise(
        id = "u46_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para atlet berjuang gigih di lapangan olahraga.",
        targetHanzi = "运动员 在 运动场 上 顽强 拼搏 。",
        targetPinyin = "Yùndòngyuán zài yùndòngchǎng shang wánqiáng pīnbó .",
        wordChips = listOf("运动员:Yùndòngyuán", "在:zài", "运动场:yùndòngchǎng", "上:shang", "顽强:wánqiáng", "拼搏:pīnbó", "。:."),
        correctAnswer = "运动员,在,运动场,上,顽强,拼搏,。",
        audioToSpeak = "优秀运动员在运动场上顽强拼搏，为国争光。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Atlet & Lapangan Bola)
    Exercise(
        id = "u46_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s1_p2_m1", "运动员", "yùndòngyuán", "atlet / olahragawan"),
            MatchPairItem("u46_s1_p2_m2", "球场", "qiúchǎng", "lapangan bola / court"),
            MatchPairItem("u46_s1_p2_m3", "篮球", "lánqiú", "bola basket"),
            MatchPairItem("u46_s1_p2_m4", "拼搏", "pīnbó", "berjuang gigih")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (atlet -> yùndòngyuán)
    Exercise(
        id = "u46_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atlet",
        sentenceWithBlank = "运动员 (________)",
        targetHanzi = "运动员",
        targetPinyin = "yùndòngyuán",
        correctAnswer = "yundongyuan",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "运动员"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selesai kelas lapangan basket dipenuhi murid.",
        targetHanzi = "下课 后 篮球 场 聚满 了 学生 。",
        targetPinyin = "Xiàkè hòu lánqiú chǎng jùmǎn le xuésheng .",
        wordChips = listOf("下课:Xiàkè", "后:hòu", "篮球:lánqiú", "场:chǎng", "聚满:jùmǎn", "了:le", "学生:xuésheng", "。:."),
        correctAnswer = "下课,后,篮球,场,聚满,了,学生,。",
        illustrationRes = 0,
        audioToSpeak = "下课后篮球场上聚满了热情洋溢的年轻学生。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 一 名 优秀 的 跑步 运动员 。",
        targetPinyin = "Tā shì yì míng yōuxiù de pǎobù yùndòngyuán .",
        targetTranslation = "Dia adalah seorang atlet lari yang hebat.",
        correctAnswer = "Tā shì yì míng yōuxiù de pǎobù yùndòngyuán .\\n他 是 一 名 优秀 的 跑步 运动员 。",
        options = listOf(
            "Tā shì yì míng yōuxiù de pǎobù yùndòngyuán .\\n他 是 一 名 优秀 的 跑步 运动员 。",
            "Tā shì yì míng chūsè de yóuyǒng xuǎnshǒu yuán .\\n她 是 一 名 出色 的 游泳 选手 员 。",
            "Tā shì yì míng yōuxiù de zúqiú qiánfēng shǒu .\\n他 是 一 名 优秀 的 足球 前锋 手 。"
        ),
        audioToSpeak = "他是一名优秀的跑步运动员。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (球场 -> lapangan bola)
    Exercise(
        id = "u46_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "球场",
        targetPinyin = "qiúchǎng",
        targetTranslation = "lapangan bola",
        correctAnswer = "lapangan bola",
        audioToSpeak = "球场",
        pictureOptions = listOf(
            PictureOption("u46_s1_p2_opt7_1", "lapangan bola", "", R.drawable.ic_sport_soccer, true),
            PictureOption("u46_s1_p2_opt7_2", "atlet", "", R.drawable.ic_sport_running, false),
            PictureOption("u46_s1_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u46_s1_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (lapangan bola -> qiúchǎng)
    Exercise(
        id = "u46_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lapangan bola / court",
        sentenceWithBlank = "球场 (________)",
        targetHanzi = "球场",
        targetPinyin = "qiúchǎng",
        correctAnswer = "qiuchang",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "球场"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Akhir pekan kami main bola di lapangan rumput.)
    Exercise(
        id = "u46_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan kami bermain bola di lapangan rumput.",
        targetHanzi = "周末 我们 在 草地 球场 踢球 。",
        targetPinyin = "Zhōumò wǒmen zài cǎodì qiúchǎng tīqiú .",
        wordChips = listOf("周末:Zhōumò", "我们:wǒmen", "在:zài", "草地:cǎodì", "球场:qiúchǎng", "踢球:tīqiú", "。:."),
        correctAnswer = "周末,我们,在,草地,球场,踢球,。",
        audioToSpeak = "周末我们在草地球场踢球。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Atlet & Lapangan)
    Exercise(
        id = "u46_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s1_p2_m10_1", "运动员", "yùndòngyuán", "atlet"),
            MatchPairItem("u46_s1_p2_m10_2", "球场", "qiúchǎng", "lapangan bola"),
            MatchPairItem("u46_s1_p2_m3", "踢球", "tīqiú", "main bola"),
            MatchPairItem("u46_s1_p2_m4", "优秀", "yōuxiù", "unggul")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Tenis, Bulu Tangkis & Olah Kebugaran Fisik (网球, 羽毛球, 锻炼, 体育)
# =========================================================================
k2_p1_q4 = make_keys("wangqiu")
k2_p1_q8 = make_keys("yumaoqiu")
k2_p2_q4 = make_keys("duanlian")
k2_p2_q8 = make_keys("tiyu")

check_tokens("打 网球 能 有效 锻炼 身体 体能 。", "Dǎ wǎngqiú néng yǒuxiào duànliàn shēntǐ tǐnéng .")
check_tokens("周末 他 常 和 同事 打 羽毛球 。", "Zhōumò tā cháng hé tóngshì dǎ yǔmáoqiú .")
check_tokens("你 喜欢 打 网球 还是 羽毛球 ？", "Nǐ xǐhuan dǎ wǎngqiú háishi yǔmáoqiú ?")
check_tokens("他 喜欢 踢 足球 还是 篮球 ？", "Tā xǐhuan tī zúqiú háishi lánqiú ?")
check_tokens("你 爱好 游 水 还是 跑步 ？", "Nǐ àihào yóu shuǐ háishi pǎobù ?")
check_tokens("这 副 新 羽毛球 拍 很 轻便 。", "Zhè fù xīn yǔmáoqiú pāi hěn qīngbiàn .")

check_tokens("早晨 跑步 是 锻炼 身体 的 好 办法 。", "Zǎochen pǎobù shì duànliàn shēntǐ de hǎo bànfǎ .")
check_tokens("学校 非常 重视 开展 校园 体育 活动 。", "Xuéxiào fēicháng zhòngshì kāizhǎn xiàoyuán tǐyù huódòng .")
check_tokens("每天 傍晚 我们 在 操场 锻炼 身体 。", "Měitiān bàngwǎn wǒmen zài cāochǎng duànliàn shēntǐ .")
check_tokens("每天 清晨 我们 在 花园 呼吸 新鲜 。", "Měitiān qīngchén wǒmen zài huāyuán hūxī xīnxiān .")
check_tokens("每个 周末 我们 在 场馆 进行 训练 。", "Měigè zhōumò wǒmen zài chǎngguǎn jìnxíng xùnliàn .")
check_tokens("体育 老师 教 我们 正确 踢 足球 。", "Tǐyù lǎoshī jiāo wǒmen zhèngquè tī zúqiú .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (网球 -> tenis lapangan)
    Exercise(
        id = "u46_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网球",
        targetPinyin = "wǎngqiú",
        targetTranslation = "tenis lapangan",
        correctAnswer = "tenis lapangan",
        audioToSpeak = "网球",
        pictureOptions = listOf(
            PictureOption("u46_s2_p1_opt1", "tenis lapangan", "", R.drawable.ic_sport_fitness, true),
            PictureOption("u46_s2_p1_opt2", "bola", "", R.drawable.ic_sport_soccer, false),
            PictureOption("u46_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Main tenis melatih stamina tubuh.)
    Exercise(
        id = "u46_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Main tenis dapat melatih stamina tubuh dengan efektif.",
        targetHanzi = "打 网球 能 有效 锻炼 身体 体能 。",
        targetPinyin = "Dǎ wǎngqiú néng yǒuxiào duànliàn shēntǐ tǐnéng .",
        wordChips = listOf("打:Dǎ", "网球:wǎngqiú", "能:néng", "有效:yǒuxiào", "锻炼:duànliàn", "身体:shēntǐ", "体能:tǐnéng", "。:."),
        correctAnswer = "打,网球,能,有效,锻炼,身体,体能,。",
        audioToSpeak = "打网球不仅考验眼手协调，而且能有效锻炼体能。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tenis & Bulu Tangkis)
    Exercise(
        id = "u46_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s2_p1_m1", "网球", "wǎngqiú", "tenis lapangan"),
            MatchPairItem("u46_s2_p1_m2", "羽毛球", "yǔmáoqiú", "bulu tangkis"),
            MatchPairItem("u46_s2_p1_m3", "室内", "shìnèi", "dalam ruangan"),
            MatchPairItem("u46_s2_p1_m4", "场馆", "chǎngguǎn", "gedung fasilitas")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tenis -> wǎngqiú)
    Exercise(
        id = "u46_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenis lapangan",
        sentenceWithBlank = "网球 (________)",
        targetHanzi = "网球",
        targetPinyin = "wǎngqiú",
        correctAnswer = "wangqiu",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "网球"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan dia sering main bulu tangkis dengan rekan.",
        targetHanzi = "周末 他 常 和 同事 打 羽毛球 。",
        targetPinyin = "Zhōumò tā cháng hé tóngshì dǎ yǔmáoqiú .",
        wordChips = listOf("周末:Zhōumò", "他:tā", "常:cháng", "和:hé", "同事:tóngshì", "打:dǎ", "羽毛球:yǔmáoqiú", "。:."),
        correctAnswer = "周末,他,常,和,同事,打,羽毛球,。",
        illustrationRes = 0,
        audioToSpeak = "周末他经常和同事相约在室内场馆打羽毛球。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 喜欢 打 网球 还是 羽毛球 ？",
        targetPinyin = "Nǐ xǐhuan dǎ wǎngqiú háishi yǔmáoqiú ?",
        targetTranslation = "Kamu suka main tenis atau bulu tangkis?",
        correctAnswer = "Nǐ xǐhuan dǎ wǎngqiú háishi yǔmáoqiú ?\\n你 喜欢 打 网球 还是 羽毛球 ？",
        options = listOf(
            "Nǐ xǐhuan dǎ wǎngqiú háishi yǔmáoqiú ?\\n你 喜欢 打 网球 还是 羽毛球 ？",
            "Tā xǐhuan tī zúqiú háishi lánqiú ?\\n他 喜欢 踢 足球 还是 篮球 ？",
            "Nǐ àihào yóu shuǐ háishi pǎobù ?\\n你 爱好 游 水 还是 跑步 ？"
        ),
        audioToSpeak = "你喜欢打网球还是羽毛球？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (羽毛球 -> bulu tangkis)
    Exercise(
        id = "u46_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "羽毛球",
        targetPinyin = "yǔmáoqiú",
        targetTranslation = "bulu tangkis",
        correctAnswer = "bulu tangkis",
        audioToSpeak = "羽毛球",
        pictureOptions = listOf(
            PictureOption("u46_s2_p1_opt7_1", "bulu tangkis", "", R.drawable.ic_sport_fitness, true),
            PictureOption("u46_s2_p1_opt7_2", "tenis", "", R.drawable.ic_sport_soccer, false),
            PictureOption("u46_s2_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (bulu tangkis -> yǔmáoqiú)
    Exercise(
        id = "u46_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulu tangkis",
        sentenceWithBlank = "羽毛球 (________)",
        targetHanzi = "羽毛球",
        targetPinyin = "yǔmáoqiú",
        correctAnswer = "yumaoqiu",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "羽毛球"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Raket bulu tangkis baru ini sangat ringan.)
    Exercise(
        id = "u46_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Raket bulu tangkis baru ini sangat ringan.",
        targetHanzi = "这 副 新 羽毛球 拍 很 轻便 。",
        targetPinyin = "Zhè fù xīn yǔmáoqiú pāi hěn qīngbiàn .",
        wordChips = listOf("这:Zhè", "副:fù", "新:xīn", "羽毛球:yǔmáoqiú", "拍:pāi", "很:hěn", "轻便:qīngbiàn", "。:."),
        correctAnswer = "这,副,新,羽毛球,拍,很,轻便,。",
        audioToSpeak = "这副新羽毛球拍很轻便。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tenis & Badminton)
    Exercise(
        id = "u46_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s2_p1_m10_1", "网球", "wǎngqiú", "tenis"),
            MatchPairItem("u46_s2_p1_m10_2", "羽毛球", "yǔmáoqiú", "bulu tangkis"),
            MatchPairItem("u46_s2_p1_m3", "轻便", "qīngbiàn", "ringan praktis"),
            MatchPairItem("u46_s2_p1_m4", "喜欢", "xǐhuan", "menyukai")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (锻炼 -> berolahraga)
    Exercise(
        id = "u46_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "锻炼",
        targetPinyin = "duànliàn",
        targetTranslation = "berolahraga",
        correctAnswer = "berolahraga",
        audioToSpeak = "锻炼",
        pictureOptions = listOf(
            PictureOption("u46_s2_p2_opt1", "berolahraga", "", R.drawable.ic_sport_fitness, true),
            PictureOption("u46_s2_p2_opt2", "lari", "", R.drawable.ic_sport_running, false),
            PictureOption("u46_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pagi lari adalah cara baik menempa tubuh.)
    Exercise(
        id = "u46_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi hari lari adalah cara baik menempa tubuh.",
        targetHanzi = "早晨 跑步 是 锻炼 身体 的 好 办法 。",
        targetPinyin = "Zǎochen pǎobù shì duànliàn shēntǐ de hǎo bànfǎ .",
        wordChips = listOf("早晨:Zǎochen", "跑步:pǎobù", "是:shì", "锻炼:duànliàn", "身体:shēntǐ", "的:de", "好:hǎo", "办法:bànfǎ", "。:."),
        correctAnswer = "早晨,跑步,是,锻炼,身体,的,好,办法,。",
        audioToSpeak = "每天清晨坚持跑步半小时是锻炼身体的绝佳方法。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menempa & Olahraga)
    Exercise(
        id = "u46_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s2_p2_m1", "锻炼", "duànliàn", "berolahraga / menempa"),
            MatchPairItem("u46_s2_p2_m2", "体育", "tǐyù", "olahraga / penjaskes"),
            MatchPairItem("u46_s2_p2_m3", "活动", "huódòng", "kegiatan"),
            MatchPairItem("u46_s2_p2_m4", "健康", "jiànkāng", "sehat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (berolahraga -> duànliàn)
    Exercise(
        id = "u46_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berolahraga / menempa tubuh",
        sentenceWithBlank = "锻炼 (________)",
        targetHanzi = "锻炼",
        targetPinyin = "duànliàn",
        correctAnswer = "duanlian",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "锻炼"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah sangat mementingkan kegiatan olahraga.",
        targetHanzi = "学校 非常 重视 开展 校园 体育 活动 。",
        targetPinyin = "Xuéxiào fēicháng zhòngshì kāizhǎn xiàoyuán tǐyù huódòng .",
        wordChips = listOf("学校:Xuéxiào", "非常:fēicháng", "重视:zhòngshì", "开展:kāizhǎn", "校园:xiàoyuán", "体育:tǐyù", "活动:huódòng", "。:."),
        correctAnswer = "学校,非常,重视,开展,校园,体育,活动,。",
        illustrationRes = 0,
        audioToSpeak = "这所大学非常重视开展丰富多彩的校园体育活动。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 傍晚 我们 在 操场 锻炼 身体 。",
        targetPinyin = "Měitiān bàngwǎn wǒmen zài cāochǎng duànliàn shēntǐ .",
        targetTranslation = "Tiap petang kami berolahraga di lapangan.",
        correctAnswer = "Měitiān bàngwǎn wǒmen zài cāochǎng duànliàn shēntǐ .\\n每天 傍晚 我们 在 操场 锻炼 身体 。",
        options = listOf(
            "Měitiān bàngwǎn wǒmen zài cāochǎng duànliàn shēntǐ .\\n每天 傍晚 我们 在 操场 锻炼 身体 。",
            "Měitiān qīngchén wǒmen zài huāyuán hūxī xīnxiān .\\n每天 清晨 我们 在 花园 呼吸 新鲜 。",
            "Měigè zhōumò wǒmen zài chǎngguǎn jìnxíng xùnliàn .\\n每个 周末 我们 在 场馆 进行 训练 。"
        ),
        audioToSpeak = "每天傍晚我们在操场锻炼身体。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (体育 -> olahraga jasmani)
    Exercise(
        id = "u46_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体育",
        targetPinyin = "tǐyù",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "体育",
        pictureOptions = listOf(
            PictureOption("u46_s2_p2_opt7_1", "olahraga", "", R.drawable.ic_sport_fitness, true),
            PictureOption("u46_s2_p2_opt7_2", "renang", "", R.drawable.ic_sport_swim, false),
            PictureOption("u46_s2_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (olahraga -> tǐyù)
    Exercise(
        id = "u46_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "olahraga",
        sentenceWithBlank = "体育 (________)",
        targetHanzi = "体育",
        targetPinyin = "tǐyù",
        correctAnswer = "tiyu",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "体育"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Guru olahraga mengajari kami menendang bola.)
    Exercise(
        id = "u46_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru olahraga mengajar kami menendang bola yang benar.",
        targetHanzi = "体育 老师 教 我们 正确 踢 足球 。",
        targetPinyin = "Tǐyù lǎoshī jiāo wǒmen zhèngquè tī zúqiú .",
        wordChips = listOf("体育:Tǐyù", "老师:lǎoshī", "教:jiāo", "我们:wǒmen", "正确:zhèngquè", "踢:tī", "足球:zúqiú", "。:."),
        correctAnswer = "体育,老师,教,我们,正确,踢,足球,。",
        audioToSpeak = "体育老师教我们正确踢足球。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Olahraga & Bugar)
    Exercise(
        id = "u46_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s2_p2_m10_1", "锻炼", "duànliàn", "berolahraga"),
            MatchPairItem("u46_s2_p2_m10_2", "体育", "tǐyù", "olahraga"),
            MatchPairItem("u46_s2_p2_m3", "重视", "zhòngshì", "mementingkan"),
            MatchPairItem("u46_s2_p2_m4", "操场", "cāochǎng", "lapangan")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Gedung Olahraga, Aksi Lompat & Pendakian (体育馆, 跳, 爬, 得分)
# =========================================================================
k3_p1_q4 = make_keys("tiyuguan")
k3_p1_q8 = make_keys("tiao")
k3_p2_q4 = make_keys("pa")
k3_p2_q8 = make_keys("defen")

check_tokens("今晚 体育馆 将 举行 乒乓球 比赛 。", "Jīnwǎn tǐyùguǎn jiāng jǔxíng pīngpāngqiú bǐsài .")
check_tokens("小 女孩 伴随 节拍 快乐 地 跳 。", "Xiǎo nǚhái bànsuí jiépāi kuàilè de tiào .")
check_tokens("学校 的 体育馆 设施 非常 现代 齐全 。", "Xuéxiào de tǐyùguǎn shèshī fēicháng xiàndài qíquán .")
check_tokens("城市 的 博物馆 藏品 非常 丰富 珍贵 。", "Chéngshì de bówùguǎn cángpǐn fēicháng fēngfù zhēnguì .")
check_tokens("社区 的 阅览室 藏书 非常 齐备 适用 。", "Shèqū de yuèlǎnshì cángshū fēicháng qíbèi shìyòng .")
check_tokens("小 猫 动作 敏捷 地 跳 上 桌子 。", "Xiǎo māo dòngzuò mǐnjié de tiào shàng zhuōzi .")

check_tokens("周末 很多 朋友 一起 去 爬 山 。", "Zhōumò hěnduō péngyou yìqǐ qù pá shān .")
check_tokens("前锋 远投 三分 球 顺利 得分 了 。", "Qiánfēng yuǎntóu sānfēn qiú shùnlì défēn le .")
check_tokens("我们 队 在 上 半场 成功 得分 。", "Wǒmen duì zài shàng bànchǎng chénggōng défēn .")
check_tokens("他们 队 在 下 半场 连连 失误 。", "Tāmen duì zài xià bànchǎng liánlián shīwù .")
check_tokens("对方 队 在 加时赛 顽强 防守 。", "Duìfāng duì zài jiāshísài wánqiáng fángshǒu .")
check_tokens("爬 了 两 小时 终于 登上 山顶 。", "Pá le liǎng xiǎoshí zhōngyú dēngshang shāndǐng .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (体育馆 -> gedung olahraga)
    Exercise(
        id = "u46_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体育馆",
        targetPinyin = "tǐyùguǎn",
        targetTranslation = "gedung olahraga",
        correctAnswer = "gedung olahraga",
        audioToSpeak = "体育馆",
        pictureOptions = listOf(
            PictureOption("u46_s3_p1_opt1", "gedung olahraga", "", R.drawable.ic_work_office_building, true),
            PictureOption("u46_s3_p1_opt2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u46_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Malam ini di stadion digelar pertandingan.)
    Exercise(
        id = "u46_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini gedung olahraga menggelar lomba tenis meja.",
        targetHanzi = "今晚 体育馆 将 举行 乒乓球 比赛 。",
        targetPinyin = "Jīnwǎn tǐyùguǎn jiāng jǔxíng pīngpāngqiú bǐsài .",
        wordChips = listOf("今晚:Jīnwǎn", "体育馆:tǐyùguǎn", "将:jiāng", "举行:jǔxíng", "乒乓球:pīngpāngqiú", "比赛:bǐsài", "。:."),
        correctAnswer = "今晚,体育馆,将,举行,乒乓球,比赛,。",
        audioToSpeak = "今晚七点市立体育馆将举行一场国际乒乓球邀请赛。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (GOR & Lompat)
    Exercise(
        id = "u46_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s3_p1_m1", "体育馆", "tǐyùguǎn", "gedung olahraga"),
            MatchPairItem("u46_s3_p1_m2", "跳", "tiào", "melompat"),
            MatchPairItem("u46_s3_p1_m3", "举行", "jǔxíng", "menyelenggarakan"),
            MatchPairItem("u46_s3_p1_m4", "节拍", "jiépāi", "ketukan irama")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (gedung olahraga -> tǐyùguǎn)
    Exercise(
        id = "u46_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gedung olahraga",
        sentenceWithBlank = "体育馆 (________)",
        targetHanzi = "体育馆",
        targetPinyin = "tǐyùguǎn",
        correctAnswer = "tiyuguan",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "体育馆"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak perempuan melompat gembira mengikuti irama.",
        targetHanzi = "小 女孩 伴随 节拍 快乐 地 跳 。",
        targetPinyin = "Xiǎo nǚhái bànsuí jiépāi kuàilè de tiào .",
        wordChips = listOf("小:Xiǎo", "女孩:nǚhái", "伴随:bànsuí", "节拍:jiépāi", "快乐:kuàilè", "地:de", "跳:tiào", "。:."),
        correctAnswer = "小,女孩,伴随,节拍,快乐,地,跳,。",
        illustrationRes = 0,
        audioToSpeak = "小女孩伴随节拍快乐地跳。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 的 体育馆 设施 非常 现代 齐全 。",
        targetPinyin = "Xuéxiào de tǐyùguǎn shèshī fēicháng xiàndài qíquán .",
        targetTranslation = "Fasilitas GOR sekolah kami modern dan lengkap.",
        correctAnswer = "Xuéxiào de tǐyùguǎn shèshī fēicháng xiàndài qíquán .\\n学校 的 体育馆 设施 非常 现代 齐全 。",
        options = listOf(
            "Xuéxiào de tǐyùguǎn shèshī fēicháng xiàndài qíquán .\\n学校 的 体育馆 设施 非常 现代 齐全 。",
            "Chéngshì de bówùguǎn cángpǐn fēicháng fēngfù zhēnguì .\\n城市 的 博物馆 藏品 非常 丰富 珍贵 。",
            "Shèqū de yuèlǎnshì cángshū fēicháng qíbèi shìyòng .\\n社区 的 阅览室 藏书 非常 齐备 适用 。"
        ),
        audioToSpeak = "学校的体育馆设施非常现代齐全。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (跳 -> melompat)
    Exercise(
        id = "u46_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跳",
        targetPinyin = "tiào",
        targetTranslation = "melompat",
        correctAnswer = "melompat",
        audioToSpeak = "跳",
        pictureOptions = listOf(
            PictureOption("u46_s3_p1_opt7_1", "melompat", "", R.drawable.ic_sport_fitness, true),
            PictureOption("u46_s3_p1_opt7_2", "lari", "", R.drawable.ic_sport_running, false),
            PictureOption("u46_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u46_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (melompat -> tiào)
    Exercise(
        id = "u46_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melompat",
        sentenceWithBlank = "跳 (________)",
        targetHanzi = "跳",
        targetPinyin = "tiào",
        correctAnswer = "tiao",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "跳"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kucing melompat lincah ke atas meja.)
    Exercise(
        id = "u46_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kucing kecil dengan lincah melompat ke atas meja.",
        targetHanzi = "小 猫 动作 敏捷 地 跳 上 桌子 。",
        targetPinyin = "Xiǎo māo dòngzuò mǐnjié de tiào shàng zhuōzi .",
        wordChips = listOf("小:Xiǎo", "猫:māo", "动作:dòngzuò", "敏捷:mǐnjié", "地:de", "跳:tiào", "上:shàng", "桌子:zhuōzi", "。:."),
        correctAnswer = "小,猫,动作,敏捷,地,跳,上,桌子,。",
        audioToSpeak = "小猫动作敏捷地跳上桌子。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman GOR & Melompat)
    Exercise(
        id = "u46_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s3_p1_m10_1", "体育馆", "tǐyùguǎn", "gedung olahraga"),
            MatchPairItem("u46_s3_p1_m10_2", "跳", "tiào", "melompat"),
            MatchPairItem("u46_s3_p1_m3", "设施", "shèshī", "fasilitas"),
            MatchPairItem("u46_s3_p1_m4", "敏捷", "mǐnjié", "lincah cepat")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (爬 -> mendaki)
    Exercise(
        id = "u46_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爬",
        targetPinyin = "pá",
        targetTranslation = "mendaki",
        correctAnswer = "mendaki",
        audioToSpeak = "爬",
        pictureOptions = listOf(
            PictureOption("u46_s3_p2_opt1", "mendaki", "", R.drawable.ic_sport_fitness, true),
            PictureOption("u46_s3_p2_opt2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u46_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Akhir pekan banyak teman pergi naik gunung.)
    Exercise(
        id = "u46_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan banyak teman bersama pergi naik gunung.",
        targetHanzi = "周末 很多 朋友 一起 去 爬 山 。",
        targetPinyin = "Zhōumò hěnduō péngyou yìqǐ qù pá shān .",
        wordChips = listOf("周末:Zhōumò", "很多:hěnduō", "朋友:péngyou", "一起:yìqǐ", "去:qù", "爬:pá", "山:shān", "。:."),
        correctAnswer = "周末,很多,朋友,一起,去,爬,山,。",
        audioToSpeak = "周末很多朋友一起去爬山。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mendaki & Skor Poin)
    Exercise(
        id = "u46_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s3_p2_m1", "爬", "pá", "mendaki"),
            MatchPairItem("u46_s3_p2_m2", "得分", "défēn", "meraih skor"),
            MatchPairItem("u46_s3_p2_m3_1", "远投", "yuǎntóu", "tembakan jauh"),
            MatchPairItem("u46_s3_p2_m4", "登上", "dēngshang", "menaiki puncak")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (mendaki -> pá)
    Exercise(
        id = "u46_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendaki",
        sentenceWithBlank = "爬 (________)",
        targetHanzi = "爬",
        targetPinyin = "pá",
        correctAnswer = "pa",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "爬"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemain depan tembak tiga angka berhasil meraih skor.",
        targetHanzi = "前锋 远投 三分 球 顺利 得分 了 。",
        targetPinyin = "Qiánfēng yuǎntóu sānfēn qiú shùnlì défēn le .",
        wordChips = listOf("前锋:Qiánfēng", "远投:yuǎntóu", "三分:sānfēn", "球:qiú", "顺利:shùnlì", "得分:défēn", "了:le", "。:."),
        correctAnswer = "前锋,远投,三分,球,顺利,得分,了,。",
        illustrationRes = 0,
        audioToSpeak = "前锋队员在比赛最后三秒远投三分球顺利得分！"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 队 在 上 半场 成功 得分 。",
        targetPinyin = "Wǒmen duì zài shàng bànchǎng chénggōng défēn .",
        targetTranslation = "Tim kami sukses meraih skor di babak pertama.",
        correctAnswer = "Wǒmen duì zài shàng bànchǎng chénggōng défēn .\\n我们 队 在 上 半场 成功 得分 。",
        options = listOf(
            "Wǒmen duì zài shàng bànchǎng chénggōng défēn .\\n我们 队 在 上 半场 成功 得分 。",
            "Tāmen duì zài xià bànchǎng liánlián shīwù .\\n他们 队 在 下 半场 连连 失误 。",
            "Duìfāng duì zài jiāshísài wánqiáng fángshǒu .\\n对方 队 在 加时赛 顽强 防守 。"
        ),
        audioToSpeak = "我们队在上半场成功得分。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (得分 -> meraih skor)
    Exercise(
        id = "u46_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得分",
        targetPinyin = "défēn",
        targetTranslation = "meraih skor",
        correctAnswer = "meraih skor",
        audioToSpeak = "得分",
        pictureOptions = listOf(
            PictureOption("u46_s3_p2_opt7_1", "meraih skor", "", R.drawable.ic_trophy_celebration, true),
            PictureOption("u46_s3_p2_opt7_2", "bola", "", R.drawable.ic_sport_soccer, false),
            PictureOption("u46_s3_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u46_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (meraih skor -> défēn)
    Exercise(
        id = "u46_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meraih skor",
        sentenceWithBlank = "得分 (________)",
        targetHanzi = "得分",
        targetPinyin = "défēn",
        correctAnswer = "defen",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "得分"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Mendaki dua jam akhirnya sampai puncak.)
    Exercise(
        id = "u46_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendaki dua jam akhirnya sampai di puncak gunung.",
        targetHanzi = "爬 了 两 小时 终于 登上 山顶 。",
        targetPinyin = "Pá le liǎng xiǎoshí zhōngyú dēngshang shāndǐng .",
        wordChips = listOf("爬:Pá", "了:le", "两:liǎng", "小时:xiǎoshí", "终于:zhōngyú", "登上:dēngshang", "山顶:shāndǐng", "。:."),
        correctAnswer = "爬,了,两,小时,终于,登上,山顶,。",
        audioToSpeak = "爬了两个小时终于登上山顶。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mendaki & Skor)
    Exercise(
        id = "u46_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s3_p2_m10_1", "爬", "pá", "mendaki"),
            MatchPairItem("u46_s3_p2_m10_2", "得分", "défēn", "meraih poin"),
            MatchPairItem("u46_s3_p2_m3", "山顶", "shāndǐng", "puncak gunung"),
            MatchPairItem("u46_s3_p2_m4", "半场", "bànchǎng", "babak laga")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Partisipasi Laga, Kegigihan & Tambahan Kekuatan (参加, 坚持, 加, 机会)
# =========================================================================
k4_p1_q4 = make_keys("canjia")
k4_p1_q8 = make_keys("jianchi")
k4_p2_q4 = make_keys("jia")
k4_p2_q8 = make_keys("jihui")

check_tokens("我们 班 学生 积极 参加 马拉松 赛 。", "Wǒmen bān xuésheng jījí cānjiā mǎlāsōng sài .")
check_tokens("遇到 困难 只要 坚持 就 能 成功 。", "Yùdào kùnnan zhǐyào jiānchí jiù néng chénggōng .")
check_tokens("他 每天 坚持 跑步 ， 身体 很 强壮 。", "Tā měitiān jiānchí pǎobù , shēntǐ hěn qiángzhuàng .")
check_tokens("他 每天 坚持 游泳 ， 心肺 很 强大 。", "Tā měitiān jiānchí yóuyǒng , xīnfèi hěn qiángdà .")
check_tokens("他 每天 坚持 练习 ， 技巧 很 纯熟 。", "Tā měitiān jiānchí liànxí , jìqiǎo hěn chúnshú .")
check_tokens("这 次 比赛 有 多少 人 参加 ？", "Zhè cì bǐsài yǒu duōshao rén cānjiā ?")

check_tokens("教练 鼓励 队员 们 加 大 速度 。", "Jiàoliàn gǔlì duìyuán men jiā dà sùdù .")
check_tokens("面对 难得 机会 ， 我们 要 勇敢 把握 。", "Miànduì nándé jīhuì , wǒmen yào yǒnggǎn bǎwò .")
check_tokens("大家 再 加 把 劲 ， 一定 能 赢 ！", "Dàjiā zài jiā bǎ jìn , yídìng néng yíng !")
check_tokens("大家 再 努 把 力 ， 一定 能 成 ！", "Dàjiā zài nǔ bǎ lì , yídìng néng chéng !")
check_tokens("队员 再 拼 一 场 ， 一定 能 胜 ！", "Duìyuán zài pīn yì chǎng , yídìng néng shèng !")
check_tokens("这是 一 个 证明 自己 的 宝贵 机会 。", "Zhèshì yí gè zhèngmíng zìjǐ de bǎoguì jīhuì .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (参加 -> berpartisipasi)
    Exercise(
        id = "u46_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参加",
        targetPinyin = "cānjiā",
        targetTranslation = "mengikuti",
        correctAnswer = "mengikuti",
        audioToSpeak = "参加",
        pictureOptions = listOf(
            PictureOption("u46_s4_p1_opt1", "mengikuti", "", R.drawable.ic_sport_running, true),
            PictureOption("u46_s4_p1_opt2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u46_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Murid kelas kami ikut lomba maraton.)
    Exercise(
        id = "u46_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Murid kelas kami aktif berpartisipasi lomba maraton.",
        targetHanzi = "我们 班 学生 积极 参加 马拉松 赛 。",
        targetPinyin = "Wǒmen bān xuésheng jījí cānjiā mǎlāsōng sài .",
        wordChips = listOf("我们:Wǒmen", "班:bān", "学生:xuésheng", "积极:jījí", "参加:cānjiā", "马拉松:mǎlāsōng", "赛:sài", "。:."),
        correctAnswer = "我们,班,学生,积极,参加,马拉松,赛,。",
        audioToSpeak = "我们班有八名同学积极报名参加了马拉松长跑赛。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Ikut Serta & Bertahan Gigih)
    Exercise(
        id = "u46_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s4_p1_m1", "参加", "cānjiā", "mengikuti / ikut serta"),
            MatchPairItem("u46_s4_p1_m2", "坚持", "jiānchí", "bertahan / gigih"),
            MatchPairItem("u46_s4_p1_m3", "困难", "kùnnan", "kesulitan"),
            MatchPairItem("u46_s4_p1_m4", "成功", "chénggōng", "berhasil")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (berpartisipasi -> cānjiā)
    Exercise(
        id = "u46_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengikuti / ikut serta",
        sentenceWithBlank = "参加 (________)",
        targetHanzi = "参加",
        targetPinyin = "cānjiā",
        correctAnswer = "canjia",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "参加"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ada kesulitan asalkan gigih bertahan pasti berhasil.",
        targetHanzi = "遇到 困难 只要 坚持 就 能 成功 。",
        targetPinyin = "Yùdào kùnnan zhǐyào jiānchí jiù néng chénggōng .",
        wordChips = listOf("遇到:Yùdào", "困难:kùnnan", "只要:zhǐyào", "坚持:jiānchí", "就:jiù", "能:néng", "成功:chénggōng", "。:."),
        correctAnswer = "遇到,困难,只要,坚持,就,能,成功,。",
        illustrationRes = 0,
        audioToSpeak = "不管遇到多大的困难，只要咬牙坚持到底就能成功。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 每天 坚持 跑步 ， 身体 很 强壮 。",
        targetPinyin = "Tā měitiān jiānchí pǎobù , shēntǐ hěn qiángzhuàng .",
        targetTranslation = "Dia tiap hari gigih berlari, badannya sangat kuat.",
        correctAnswer = "Tā měitiān jiānchí pǎobù , shēntǐ hěn qiángzhuàng .\\n他 每天 坚持 跑步 ， 身体 很 强壮 。",
        options = listOf(
            "Tā měitiān jiānchí pǎobù , shēntǐ hěn qiángzhuàng .\\n他 每天 坚持 跑步 ， 身体 很 强壮 。",
            "Tā měitiān jiānchí yóuyǒng , xīnfèi hěn qiángdà .\\n他 每天 坚持 游泳 ， 心肺 很 强大 。",
            "Tā měitiān jiānchí liànxí , jìqiǎo hěn chúnshú .\\n他 每天 坚持 练习 ， 技巧 很 纯熟 。"
        ),
        audioToSpeak = "他每天坚持跑步，身体很强壮。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (坚持 -> konsisten gigih)
    Exercise(
        id = "u46_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚持",
        targetPinyin = "jiānchí",
        targetTranslation = "konsisten gigih",
        correctAnswer = "konsisten gigih",
        audioToSpeak = "坚持",
        pictureOptions = listOf(
            PictureOption("u46_s4_p1_opt7_1", "konsisten gigih", "", R.drawable.ic_sport_fitness, true),
            PictureOption("u46_s4_p1_opt7_2", "lari", "", R.drawable.ic_sport_running, false),
            PictureOption("u46_s4_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u46_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (konsisten gigih -> jiānchí)
    Exercise(
        id = "u46_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertahan gigih",
        sentenceWithBlank = "坚持 (________)",
        targetHanzi = "坚持",
        targetPinyin = "jiānchí",
        correctAnswer = "jianchi",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "坚持"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Berapa orang ikut pertandingan kali ini?)
    Exercise(
        id = "u46_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertandingan kali ini ada berapa orang ikut serta?",
        targetHanzi = "这 次 比赛 有 多少 人 参加 ？",
        targetPinyin = "Zhè cì bǐsài yǒu duōshao rén cānjiā ?",
        wordChips = listOf("这:Zhè", "次:cì", "比赛:bǐsài", "有:yǒu", "多少:duōshao", "人:rén", "参加:cānjiā", "？:?"),
        correctAnswer = "这,次,比赛,有,多少,人,参加,？",
        audioToSpeak = "这次比赛有多少人参加？"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Ikut & Gigih)
    Exercise(
        id = "u46_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s4_p1_m10_1", "参加", "cānjiā", "berpartisipasi"),
            MatchPairItem("u46_s4_p1_m10_2", "坚持", "jiānchí", "gigih bertahan"),
            MatchPairItem("u46_s4_p1_m3", "强壮", "qiángzhuàng", "kuat bugar"),
            MatchPairItem("u46_s4_p1_m4", "比赛", "bǐsài", "kompetisi")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (机会 -> peluang)
    Exercise(
        id = "u46_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机会",
        targetPinyin = "jīhuì",
        targetTranslation = "peluang",
        correctAnswer = "peluang",
        audioToSpeak = "机会",
        pictureOptions = listOf(
            PictureOption("u46_s4_p2_opt1", "peluang", "", R.drawable.ic_trophy_celebration, true),
            PictureOption("u46_s4_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pelatih semangati pemain tambah kecepatan.)
    Exercise(
        id = "u46_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelatih menyemangati pemain agar menambah kecepatan.",
        targetHanzi = "教练 鼓励 队员 们 加 大 速度 。",
        targetPinyin = "Jiàoliàn gǔlì duìyuán men jiā dà sùdù .",
        wordChips = listOf("教练:Jiàoliàn", "鼓励:gǔlì", "队员:duìyuán", "们:men", "加:jiā", "大:dà", "速度:sùdù", "。:."),
        correctAnswer = "教练,鼓励,队员,们,加,大,速度,。",
        audioToSpeak = "教练在场边大声鼓励队员们加大跑动防守力度。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menambah & Peluang)
    Exercise(
        id = "u46_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s4_p2_m1", "加", "jiā", "menambah / tingkatkan"),
            MatchPairItem("u46_s4_p2_m2", "机会", "jīhuì", "peluang / kesempatan"),
            MatchPairItem("u46_s4_p2_m3", "速度", "sùdù", "kecepatan"),
            MatchPairItem("u46_s4_p2_m4", "把握", "bǎwò", "meraih / genggam")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (menambah -> jiā)
    Exercise(
        id = "u46_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menambah / tingkatkan",
        sentenceWithBlank = "加 (________)",
        targetHanzi = "加",
        targetPinyin = "jiā",
        correctAnswer = "jia",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "加"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadapi peluang langka, kita harus berani meraih.",
        targetHanzi = "面对 难得 机会 ， 我们 要 勇敢 把握 。",
        targetPinyin = "Miànduì nándé jīhuì , wǒmen yào yǒnggǎn bǎwò .",
        wordChips = listOf("面对:Miànduì", "难得:nándé", "机会:jīhuì", "，:,", "我们:wǒmen", "要:yào", "勇敢:yǒnggǎn", "把握:bǎwò", "。:."),
        correctAnswer = "面对,难得,机会,，,我们,要,勇敢,把握,。",
        illustrationRes = 0,
        audioToSpeak = "面对难得的出国交流机会，青年学子要勇于把握。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 再 加 把 劲 ， 一定 能 赢 ！",
        targetPinyin = "Dàjiā zài jiā bǎ jìn , yídìng néng yíng !",
        targetTranslation = "Ayo tambah tenaga sedikit lagi, pasti bisa menang!",
        correctAnswer = "Dàjiā zài jiā bǎ jìn , yídìng néng yíng !\\n大家 再 加 把 劲 ， 一定 能 赢 ！",
        options = listOf(
            "Dàjiā zài jiā bǎ jìn , yídìng néng yíng !\\n大家 再 加 把 劲 ， 一定 能 赢 ！",
            "Dàjiā zài nǔ bǎ lì , yídìng néng chéng !\\n大家 再 努 把 力 ， 一定 能 成 ！",
            "Duìyuán zài pīn yì chǎng , yídìng néng shèng !\\n队员 再 拼 一 场 ， 一定 能 胜 ！"
        ),
        audioToSpeak = "大家再加把劲，一定能赢！"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (加 -> menambah tenaga)
    Exercise(
        id = "u46_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加",
        targetPinyin = "jiā",
        targetTranslation = "menambah",
        correctAnswer = "menambah",
        audioToSpeak = "加",
        pictureOptions = listOf(
            PictureOption("u46_s4_p2_opt7_1", "menambah", "", R.drawable.ic_sport_fitness, true),
            PictureOption("u46_s4_p2_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u46_s4_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u46_s4_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (peluang -> jīhuì)
    Exercise(
        id = "u46_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peluang / kesempatan",
        sentenceWithBlank = "机会 (________)",
        targetHanzi = "机会",
        targetPinyin = "jīhuì",
        correctAnswer = "jihui",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "机会"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Ini peluang berharga membuktikan diri.)
    Exercise(
        id = "u46_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah sebuah peluang berharga membuktikan diri.",
        targetHanzi = "这是 一 个 证明 自己 的 宝贵 机会 。",
        targetPinyin = "Zhèshì yí gè zhèngmíng zìjǐ de bǎoguì jīhuì .",
        wordChips = listOf("这是:Zhèshì", "一:yí", "个:gè", "证明:zhèngmíng", "自己:zìjǐ", "的:de", "宝贵:bǎoguì", "机会:jīhuì", "。:."),
        correctAnswer = "这是,一,个,证明,自己,的,宝贵,机会,。",
        audioToSpeak = "这是一个证明自己的宝贵机会。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tambah & Peluang)
    Exercise(
        id = "u46_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s4_p2_m10_1", "加", "jiā", "menambah"),
            MatchPairItem("u46_s4_p2_m10_2", "机会", "jīhuì", "kesempatan"),
            MatchPairItem("u46_s4_p2_m3", "宝贵", "bǎoguì", "sangat berharga"),
            MatchPairItem("u46_s4_p2_m4", "勇敢", "yǒnggǎn", "berani")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Pencapaian Prestasi, Tokoh Terkenal & Evaluasi Bab 46 (得到, 得, 有名, 马)
# =========================================================================
k5_p1_q4 = make_keys("dedao")
k5_p1_q8 = make_keys("de")
k5_p2_q4 = make_keys("youming")
k5_p2_q8 = make_keys("ma")

check_tokens("通过 努力 ， 他 终于 得到 冠军 奖杯 。", "Tōngguò nǔlì , tā zhōngyú dédào guànjūn jiǎngbēi .")
check_tokens("他 在 比赛 中 得 了 一等奖 。", "Tā zài bǐsài zhōng dé le yīděngjiǎng .")
check_tokens("他 的 努力 得到 了 大家 的 称赞 。", "Tā de nǔlì dédào le dàjiā de chēngzàn .")
check_tokens("她 的 表现 赢得 了 评委 的 肯定 。", "Tā de biǎoxiàn yíngdé le píngwěi de kěndìng .")
check_tokens("团队 的 拼搏 换来 了 观众 的 掌声 。", "Tuánduì de pīnbó huànlái le guānzhòng de zhǎngshēng .")
check_tokens("我们 队 在 比赛 中 得 了 满分 。", "Wǒmen duì zài bǐsài zhōng dé le mǎnfēn .")

check_tokens("这 位 运动员 在 国际 上 非常 有名 。", "Zhè wèi yùndòngyuán zài guójì shang fēicháng yǒumíng .")
check_tokens("骑手 骑 着 骏 马 在 草原 奔跑 。", "Qíshǒu qí zhe jùn mǎ zài cǎoyuán bēnpǎo .")
check_tokens("这 所 体育 学校 在 全国 很 有名 。", "Zhè suǒ tǐyù xuéxiào zài quánguó hěn yǒumíng .")
check_tokens("那 座 足球 场馆 在 全市 很 知名 。", "Nà zuò zúqiú chǎngguǎn zài quánshì hěn zhīmíng .")
check_tokens("这位 跳水 名将 在 体坛 很 著名 。", "Zhèwèi tiàoshuǐ míngjiàng zài tǐtán hěn zhùmíng .")
check_tokens("跑 得 像 马 一样 快 是 目标 。", "Pǎo de xiàng mǎ yíyàng kuài shì mùbiāo .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (得到 -> meraih piala)
    Exercise(
        id = "u46_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得到",
        targetPinyin = "dédào",
        targetTranslation = "meraih",
        correctAnswer = "meraih",
        audioToSpeak = "得到",
        pictureOptions = listOf(
            PictureOption("u46_s5_p1_opt1", "meraih", "", R.drawable.ic_trophy_celebration, true),
            PictureOption("u46_s5_p1_opt2", "lari", "", R.drawable.ic_sport_running, false),
            PictureOption("u46_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Lewat kerja keras dia mendapatkan piala juara.)
    Exercise(
        id = "u46_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lewat usaha keras, dia akhirnya mendapatkan piala juara.",
        targetHanzi = "通过 努力 ， 他 终于 得到 冠军 奖杯 。",
        targetPinyin = "Tōngguò nǔlì , tā zhōngyú dédào guànjūn jiǎngbēi .",
        wordChips = listOf("通过:Tōngguò", "努力:nǔlì", "，:,", "他:tā", "终于:zhōngyú", "得到:dédào", "冠军:guànjūn", "奖杯:jiǎngbēi", "。:."),
        correctAnswer = "通过,努力,，,他,终于,得到,冠军,奖杯,。",
        audioToSpeak = "经过不懈的奋斗，他终于得到了梦寐以求的冠军奖杯。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Meraih & Memperoleh)
    Exercise(
        id = "u46_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s5_p1_m1", "得到", "dédào", "meraih / mendapatkan"),
            MatchPairItem("u46_s5_p1_m2", "得", "dé", "memperoleh (skor)"),
            MatchPairItem("u46_s5_p1_m3", "冠军", "guànjūn", "juara satu"),
            MatchPairItem("u46_s5_p1_m4", "一等奖", "yīděngjiǎng", "juara pertama")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (mendapatkan -> dédào)
    Exercise(
        id = "u46_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meraih / mendapatkan",
        sentenceWithBlank = "得到 (________)",
        targetHanzi = "得到",
        targetPinyin = "dédào",
        correctAnswer = "dedao",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "得到"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia dalam pertandingan meraih juara pertama.",
        targetHanzi = "他 在 比赛 中 得 了 一等奖 。",
        targetPinyin = "Tā zài bǐsài zhōng dé le yīděngjiǎng .",
        wordChips = listOf("他:Tā", "在:zài", "比赛:bǐsài", "中:zhōng", "得:dé", "了:le", "一等奖:yīděngjiǎng", "。:."),
        correctAnswer = "他,在,比赛,中,得,了,一等奖,。",
        illustrationRes = 0,
        audioToSpeak = "他在全省中学生物理竞赛中荣得一等奖。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 努力 得到 了 大家 的 称赞 。",
        targetPinyin = "Tā de nǔlì dédào le dàjiā de chēngzàn .",
        targetTranslation = "Usaha kerasnya mendapatkan pujian dari semua orang.",
        correctAnswer = "Tā de nǔlì dédào le dàjiā de chēngzàn .\\n他 的 努力 得到 了 大家 的 称赞 。",
        options = listOf(
            "Tā de nǔlì dédào le dàjiā de chēngzàn .\\n他 的 努力 得到 了 大家 的 称赞 。",
            "Tā de biǎoxiàn yíngdé le píngwěi de kěndìng .\\n她 的 表现 赢得 了 评委 的 肯定 。",
            "Tuánduì de pīnbó huànlái le guānzhòng de zhǎngshēng .\\n团队 的 拼搏 换来 了 观众 的 掌声 。"
        ),
        audioToSpeak = "他的努力得到了大家的称赞。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (得 -> memperoleh)
    Exercise(
        id = "u46_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得",
        targetPinyin = "dé",
        targetTranslation = "memperoleh",
        correctAnswer = "memperoleh",
        audioToSpeak = "得",
        pictureOptions = listOf(
            PictureOption("u46_s5_p1_opt7_1", "memperoleh", "", R.drawable.ic_trophy_celebration, true),
            PictureOption("u46_s5_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u46_s5_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u46_s5_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (memperoleh -> dé)
    Exercise(
        id = "u46_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperoleh (skor)",
        sentenceWithBlank = "得 (________)",
        targetHanzi = "得",
        targetPinyin = "dé",
        correctAnswer = "de",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "得"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Tim kami di lomba memperoleh nilai sempurna.)
    Exercise(
        id = "u46_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim kami dalam pertandingan memperoleh nilai sempurna.",
        targetHanzi = "我们 队 在 比赛 中 得 了 满分 。",
        targetPinyin = "Wǒmen duì zài bǐsài zhōng dé le mǎnfēn .",
        wordChips = listOf("我们:Wǒmen", "队:duì", "在:zài", "比赛:bǐsài", "中:zhōng", "得:dé", "了:le", "满分:mǎnfēn", "。:."),
        correctAnswer = "我们,队,在,比赛,中,得,了,满分,。",
        audioToSpeak = "我们队在比赛中得了满分。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Prestasi & Skor)
    Exercise(
        id = "u46_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s5_p1_m10_1", "得到", "dédào", "mendapatkan"),
            MatchPairItem("u46_s5_p1_m10_2", "得", "dé", "memperoleh"),
            MatchPairItem("u46_s5_p1_m3", "满分", "mǎnfēn", "nilai sempurna"),
            MatchPairItem("u46_s5_p1_m4", "奖杯", "jiǎngbēi", "piala")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (有名 -> terkenal)
    Exercise(
        id = "u46_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有名",
        targetPinyin = "yǒumíng",
        targetTranslation = "terkenal",
        correctAnswer = "terkenal",
        audioToSpeak = "有名",
        pictureOptions = listOf(
            PictureOption("u46_s5_p2_opt1", "terkenal", "", R.drawable.ic_trophy_celebration, true),
            PictureOption("u46_s5_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Atlet ini sangat terkenal di internasional.)
    Exercise(
        id = "u46_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Atlet ini di kancah internasional sangat terkenal.",
        targetHanzi = "这 位 运动员 在 国际 上 非常 有名 。",
        targetPinyin = "Zhè wèi yùndòngyuán zài guójì shang fēicháng yǒumíng .",
        wordChips = listOf("这:Zhè", "位:wèi", "运动员:yùndòngyuán", "在:zài", "国际:guójì", "上:shang", "非常:fēicháng", "有名:yǒumíng", "。:."),
        correctAnswer = "这,位,运动员,在,国际,上,非常,有名,。",
        audioToSpeak = "这位体操运动员在国际体坛上享有极高的知名度，非常有名。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Terkenal & Kuda)
    Exercise(
        id = "u46_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s5_p2_m1", "有名", "yǒumíng", "terkenal / masyhur"),
            MatchPairItem("u46_s5_p2_m2", "马", "mǎ", "kuda"),
            MatchPairItem("u46_s5_p2_m3_1", "国际", "guójì", "internasional"),
            MatchPairItem("u46_s5_p2_m4", "草原", "cǎoyuán", "padang rumput")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (terkenal -> yǒumíng)
    Exercise(
        id = "u46_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terkenal / masyhur",
        sentenceWithBlank = "有名 (________)",
        targetHanzi = "有名",
        targetPinyin = "yǒumíng",
        correctAnswer = "youming",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "有名"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penunggang kuda menunggang kuda berlari di padang rumput.",
        targetHanzi = "骑手 骑 着 骏 马 在 草原 奔跑 。",
        targetPinyin = "Qíshǒu qí zhe jùn mǎ zài cǎoyuán bēnpǎo .",
        wordChips = listOf("骑手:Qíshǒu", "骑:qí", "着:zhe", "骏:jùn", "马:mǎ", "在:zài", "草原:cǎoyuán", "奔跑:bēnpǎo", "。:."),
        correctAnswer = "骑手,骑,着,骏,马,在,草原,奔跑,。",
        illustrationRes = 0,
        audioToSpeak = "骑手骑着骏马在草原奔跑。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 所 体育 学校 在 全国 很 有名 。",
        targetPinyin = "Zhè suǒ tǐyù xuéxiào zài quánguó hěn yǒumíng .",
        targetTranslation = "Sekolah olahraga ini sangat terkenal di seluruh negeri.",
        correctAnswer = "Zhè suǒ tǐyù xuéxiào zài quánguó hěn yǒumíng .\\n这 所 体育 学校 在 全国 很 有名 。",
        options = listOf(
            "Zhè suǒ tǐyù xuéxiào zài quánguó hěn yǒumíng .\\n这 所 体育 学校 在 全国 很 有名 。",
            "Nà zuò zúqiú chǎngguǎn zài quánshì hěn zhīmíng .\\n那 座 足球 场馆 在 全市 很 知名 。",
            "Zhèwèi tiàoshuǐ míngjiàng zài tǐtán hěn zhùmíng .\\n这位 跳水 名将 在 体坛 很 著名 。"
        ),
        audioToSpeak = "这所体育学校在全国很有名。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (马 -> kuda)
    Exercise(
        id = "u46_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "马",
        targetPinyin = "mǎ",
        targetTranslation = "kuda",
        correctAnswer = "kuda",
        audioToSpeak = "马",
        pictureOptions = listOf(
            PictureOption("u46_s5_p2_opt7_1", "kuda", "", R.drawable.art_child_boy, true),
            PictureOption("u46_s5_p2_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u46_s5_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u46_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kuda -> mǎ)
    Exercise(
        id = "u46_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuda",
        sentenceWithBlank = "马 (________)",
        targetHanzi = "马",
        targetPinyin = "mǎ",
        correctAnswer = "ma",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "马"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Lari secepat kuda adalah target kami.)
    Exercise(
        id = "u46_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berlari secepat kuda adalah targetnya.",
        targetHanzi = "跑 得 像 马 一样 快 是 目标 。",
        targetPinyin = "Pǎo de xiàng mǎ yíyàng kuài shì mùbiāo .",
        wordChips = listOf("跑:Pǎo", "得:de", "像:xiàng", "马:mǎ", "一样:yíyàng", "快:kuài", "是:shì", "目标:mùbiāo", "。:."),
        correctAnswer = "跑,得,像,马,一样,快,是,目标,。",
        audioToSpeak = "跑得像马一样快是目标。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Olahraga & Kompetisi Bab 46)
    Exercise(
        id = "u46_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s5_p2_m10_1", "比赛", "bǐsài", "perlombaan"),
            MatchPairItem("u46_s5_p2_m10_2", "体育馆", "tǐyùguǎn", "gedung olahraga"),
            MatchPairItem("u46_s5_p2_m3", "有名", "yǒumíng", "terkenal"),
            MatchPairItem("u46_s5_p2_m4", "马", "mǎ", "kuda")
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
    file_path = os.path.join(base_dir, f"Bab46Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab46Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab46Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 46 Stage 1 to 5 data files generated successfully!")
