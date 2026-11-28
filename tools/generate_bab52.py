#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 52 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Konstruksi Predikat 把 & Bentuk Pasif 被 (把, 被, 变成, 分开)
# =========================================================================
k1_p1_q4 = make_keys("ba")
k1_p1_q8 = make_keys("bei")
k1_p2_q4 = make_keys("biancheng")
k1_p2_q8 = make_keys("fenkai")

check_tokens("请 把 桌子 整理 擦拭 干净 。", "Qǐng bǎ zhuōzi zhěnglǐ cāshì gānjìng .")
check_tokens("自行车 不小心 被 树枝 砸伤 了 。", "Zìxíngchē bùxiǎoxīn bèi shùzhī záshāng le .")
check_tokens("请 把 这 本 作业 交到 办公室 。", "Qǐng bǎ zhè běn zuòyè jiāodào bàngōngshì .")
check_tokens("请 将 那 份 报表 送达 会议室 。", "Qǐng jiāng nà fèn bàobiǎo sòngdá huìyìshì .")
check_tokens("务 把 该 份 试卷 递呈 阅卷处 。", "Wù bǎ gāi fèn shìjuàn dìchéng yuèjuànchù .")
check_tokens("桌上 的 红 苹果 被 弟弟 吃 了 。", "Zhuōshang de hóng píngguǒ bèi dìdi chī le .")

check_tokens("经过 治理 ， 沙漠 变成 了 绿洲 。", "Jīngguò zhìlǐ , shāmò biànchéng le lǜzhōu .")
check_tokens("请 把 各类 生活 垃圾 分开 投放 。", "Qǐng bǎ gèlèi shēnghuó lājī fēnkāi tóufàng .")
check_tokens("毛毛虫 渐渐 变成 了 美丽 的 蝴蝶 。", "Máomáochóng jiànjiàn biànchéng le měilì de húdié .")
check_tokens("丑小鸭 慢慢 蜕变 为 高雅 的 天鹅 。", "Chǒuxiǎoyā mànmàn tuìbiàn wéi gāoyǎ de tiān’é .")
check_tokens("小蝌蚪 悄悄 生长 成 活泼 的 青蛙 。", "Xiǎokēdǒu qiāoqiāo shēngzhǎng chéng huópo de qīngwā .")
check_tokens("我们 应该 把 工作 和 休息 分开 。", "Wǒmen yīnggāi bǎ gōngzuò hé xiūxi fēnkāi .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (把 -> partikel disposisi)
    Exercise(
        id = "u52_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel bǎ",
        correctAnswer = "partikel bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s1_p1_opt1", "partikel bǎ", "", R.drawable.ic_edu_study, true),
            PictureOption("u52_s1_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u52_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Tolong bersihkan meja sampai rapi.)
    Exercise(
        id = "u52_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong rapikan dan bersihkan meja hingga bersih.",
        targetHanzi = "请 把 桌子 整理 擦拭 干净 。",
        targetPinyin = "Qǐng bǎ zhuōzi zhěnglǐ cāshì gānjìng .",
        wordChips = listOf("请:Qǐng", "把:bǎ", "桌子:zhuōzi", "整理:zhěnglǐ", "擦拭:cāshì", "干净:gānjìng", "。:."),
        correctAnswer = "请,把,桌子,整理,擦拭,干净,。",
        audioToSpeak = "请你先把桌子上的各类实验仪器整理擦拭干净。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Disposisi 把 & Pasif 被)
    Exercise(
        id = "u52_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s1_p1_m1", "把", "bǎ", "partikel disposisi"),
            MatchPairItem("u52_s1_p1_m2", "被", "bèi", "oleh (pasif)"),
            MatchPairItem("u52_s1_p1_m3", "整理", "zhěnglǐ", "merapikan"),
            MatchPairItem("u52_s1_p1_m4", "树枝", "shùzhī", "ranting pohon")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (partikel bǎ -> bǎ)
    Exercise(
        id = "u52_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "partikel penanganan bǎ",
        sentenceWithBlank = "把 (________)",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        correctAnswer = "ba",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "把"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepeda tak sengaja tertimpa dahan pohon jatuh.",
        targetHanzi = "自行车 不小心 被 树枝 砸伤 了 。",
        targetPinyin = "Zìxíngchē bùxiǎoxīn bèi shùzhī záshāng le .",
        wordChips = listOf("自行车:Zìxíngchē", "不小心:bùxiǎoxīn", "被:bèi", "树枝:shùzhī", "砸伤:záshāng", "了:le", "。:."),
        correctAnswer = "自行车,不小心,被,树枝,砸伤,了,。",
        illustrationRes = 0,
        audioToSpeak = "停放在树下的那辆自行车不小心被掉落的树枝砸伤了。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这 本 作业 交到 办公室 。",
        targetPinyin = "Qǐng bǎ zhè běn zuòyè jiāodào bàngōngshì .",
        targetTranslation = "Tolong bawa buku tugas ini ke kantor.",
        correctAnswer = "Qǐng bǎ zhè běn zuòyè jiāodào bàngōngshì .\\n请 把 这 本 作业 交到 办公室 。",
        options = listOf(
            "Qǐng bǎ zhè běn zuòyè jiāodào bàngōngshì .\\n请 把 这 本 作业 交到 办公室 。",
            "Qǐng jiāng nà fèn bàobiǎo sòngdá huìyìshì .\\n请 将 那 份 报表 送达 会议室 。",
            "Wù bǎ gāi fèn shìjuàn dìchéng yuèjuànchù .\\n务 把 该 份 试卷 递呈 阅卷处 。"
        ),
        audioToSpeak = "请把这本作业交到办公室。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (被 -> oleh penanda pasif)
    Exercise(
        id = "u52_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (pasif)",
        correctAnswer = "oleh (pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s1_p1_opt7_1", "oleh (pasif)", "", R.drawable.art_body_face, true),
            PictureOption("u52_s1_p1_opt7_2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u52_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u52_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (oleh penanda pasif -> bèi)
    Exercise(
        id = "u52_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "oleh (penanda pasif)",
        sentenceWithBlank = "被 (________)",
        targetHanzi = "被",
        targetPinyin = "bèi",
        correctAnswer = "bei",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "被"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Apel di meja sudah dimakan adik.)
    Exercise(
        id = "u52_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apel merah di meja telah dimakan oleh adik.",
        targetHanzi = "桌上 的 红 苹果 被 弟弟 吃 了 。",
        targetPinyin = "Zhuōshang de hóng píngguǒ bèi dìdi chī le .",
        wordChips = listOf("桌上:Zhuōshang", "的:de", "红:hóng", "苹果:píngguǒ", "被:bèi", "弟弟:dìdi", "吃:chī", "了:le", "。:."),
        correctAnswer = "桌上,的,红,苹果,被,弟弟,吃,了,。",
        audioToSpeak = "桌上的红苹果被弟弟吃了。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman 把 & 被)
    Exercise(
        id = "u52_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s1_p1_m10_1", "把", "bǎ", "disposisi objek"),
            MatchPairItem("u52_s1_p1_m10_2", "被", "bèi", "penanda pasif"),
            MatchPairItem("u52_s1_p1_m3", "苹果", "píngguǒ", "buah apel"),
            MatchPairItem("u52_s1_p1_m4", "作业", "zuòyè", "tugas sekolah")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (变成 -> berubah menjadi)
    Exercise(
        id = "u52_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变成",
        targetPinyin = "biànchéng",
        targetTranslation = "berubah jadi",
        correctAnswer = "berubah jadi",
        audioToSpeak = "变成",
        pictureOptions = listOf(
            PictureOption("u52_s1_p2_opt1", "berubah jadi", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u52_s1_p2_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u52_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Gurun pasir berubah menjadi oase hijau.)
    Exercise(
        id = "u52_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lewat pengelolaan terpadu, padang pasir berubah jadi oase.",
        targetHanzi = "经过 治理 ， 沙漠 变成 了 绿洲 。",
        targetPinyin = "Jīngguò zhìlǐ , shāmò biànchéng le lǜzhōu .",
        wordChips = listOf("经过:Jīngguò", "治理:zhìlǐ", "，:,", "沙漠:shāmò", "变成:biànchéng", "了:le", "绿洲:lǜzhōu", "。:."),
        correctAnswer = "经过,治理,，,沙漠,变成,了,绿洲,。",
        audioToSpeak = "经过科学的综合治理，原本荒芜的沙漠变成了绿油油的林田。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menjadi & Memisahkan)
    Exercise(
        id = "u52_s1_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s1_p2_m1", "变成", "biànchéng", "berubah menjadi"),
            MatchPairItem("u52_s1_p2_m2", "分开", "fēnkāi", "memisahkan / pisah"),
            MatchPairItem("u52_s1_p2_m3_1", "沙漠", "shāmò", "padang pasir"),
            MatchPairItem("u52_s1_p2_m4", "垃圾", "lājī", "sampah daur ulang")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (berubah menjadi -> biànchéng)
    Exercise(
        id = "u52_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berubah menjadi / menjelma",
        sentenceWithBlank = "变成 (________)",
        targetHanzi = "变成",
        targetPinyin = "biànchéng",
        correctAnswer = "biancheng",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "变成"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong pisahkan aneka sampah saat membuang.",
        targetHanzi = "请 把 各类 生活 垃圾 分开 投放 。",
        targetPinyin = "Qǐng bǎ gèlèi shēnghuó lājī fēnkāi tóufàng .",
        wordChips = listOf("请:Qǐng", "把:bǎ", "各类:gèlèi", "生活:shēnghuó", "垃圾:lājī", "分开:fēnkāi", "投放:tóufàng", "。:."),
        correctAnswer = "请,把,各类,生活,垃圾,分开,投放,。",
        illustrationRes = 0,
        audioToSpeak = "请大家把可回收生活垃圾与干垃圾仔细分开投放。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "毛毛虫 渐渐 变成 了 美丽 的 蝴蝶 。",
        targetPinyin = "Máomáochóng jiànjiàn biànchéng le měilì de húdié .",
        targetTranslation = "Ulat perlahan berubah menjadi kupu-kupu cantik.",
        correctAnswer = "Máomáochóng jiànjiàn biànchéng le měilì de húdié .\\n毛毛虫 渐渐 变成 了 美丽 的 蝴蝶 。",
        options = listOf(
            "Máomáochóng jiànjiàn biànchéng le měilì de húdié .\\n毛毛虫 渐渐 变成 了 美丽 的 蝴蝶 。",
            "Chǒuxiǎoyā mànmàn tuìbiàn wéi gāoyǎ de tiān’é .\\n丑小鸭 慢慢 蜕变 为 高雅 的 天鹅 。",
            "Xiǎokēdǒu qiāoqiāo shēngzhǎng chéng huópo de qīngwā .\\n小蝌蚪 悄悄 生长 成 活泼 的 青蛙 。"
        ),
        audioToSpeak = "毛毛虫渐渐变成了美丽的蝴蝶。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (分开 -> memisahkan)
    Exercise(
        id = "u52_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分开",
        targetPinyin = "fēnkāi",
        targetTranslation = "memisahkan",
        correctAnswer = "memisahkan",
        audioToSpeak = "分开",
        pictureOptions = listOf(
            PictureOption("u52_s1_p2_opt7_1", "memisahkan", "", R.drawable.ic_edu_study, true),
            PictureOption("u52_s1_p2_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u52_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u52_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (memisahkan -> fēnkāi)
    Exercise(
        id = "u52_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memisahkan / terpisah",
        sentenceWithBlank = "分开 (________)",
        targetHanzi = "分开",
        targetPinyin = "fēnkāi",
        correctAnswer = "fenkai",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "分开"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kita harus memisahkan kerja dan istirahat.)
    Exercise(
        id = "u52_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita semestinya memisahkan pekerjaan dengan istirahat.",
        targetHanzi = "我们 应该 把 工作 和 休息 分开 。",
        targetPinyin = "Wǒmen yīnggāi bǎ gōngzuò hé xiūxi fēnkāi .",
        wordChips = listOf("我们:Wǒmen", "应该:yīnggāi", "把:bǎ", "工作:gōngzuò", "和:hé", "休息:xiūxi", "分开:fēnkāi", "。:."),
        correctAnswer = "我们,应该,把,工作,和,休息,分开,。",
        audioToSpeak = "我们应该把工作和休息分开。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menjadi & Terpisah)
    Exercise(
        id = "u52_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s1_p2_m10_1", "变成", "biànchéng", "berubah menjadi"),
            MatchPairItem("u52_s1_p2_m10_2", "分开", "fēnkāi", "memisahkan"),
            MatchPairItem("u52_s1_p2_m3", "蝴蝶", "húdié", "kupu-kupu"),
            MatchPairItem("u52_s1_p2_m4", "工作", "gōngzuò", "pekerjaan")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Penuntasan Aksi, Perjumpaan & Permulaan (结束, 遇到, 遇见, 起)
# =========================================================================
k2_p1_q4 = make_keys("jieshu")
k2_p1_q8 = make_keys("yudao")
k2_p2_q4 = make_keys("yujian")
k2_p2_q8 = make_keys("qi")

check_tokens("铃声 响起 ， 期末 考试 圆满 结束 。", "Língshēng xiǎngqǐ , qīmò kǎoshì yuánmǎn jiéshù .")
check_tokens("人生 路上 难免 遇到 各种 挫折 。", "Rénshēng lùshang nánmiǎn yùdào gèzhǒng cuòzhé .")
check_tokens("这场 激烈 的 比赛 终于 正式 结束 了 。", "Zhèchǎng jīliè de bǐsài zhōngyú zhèngshì jiéshù le .")
check_tokens("那场 隆重 的 晚会 最终 顺利 落下 帷幕 。", "Nàchǎng lóngzhòng de wǎnhuì zuìzhōng shùnlì luòxià wéimù .")
check_tokens("本届 盛大 的 赛会 日前 完美 收官 闭幕 。", "Běnjiè shèngdà de sàihuì rìqián wánměi shōuguān bìmù .")
check_tokens("遇到 难题 及时 向 老师 请教 。", "Yùdào nántí jíshí xiàng lǎoshī qǐngjiào .")

check_tokens("昨天 傍晚 我 意外 遇见 了 老邻居 。", "Zuótiān bàngwǎn wǒ yìwài yùjiàn le lǎolínjū .")
check_tokens("听到 号令 他 立刻 站立 起来 。", "Tīngdào hàolìng tā lìkè zhànlì qǐlai .")
check_tokens("能 在 这里 遇见 你们 真是 缘分 。", "Néng zài zhèlǐ yùjiàn nǐmen zhēnshì yuánfèn .")
check_tokens("可 于 此时 逢着 诸君 诚乃 幸事 。", "Kě yú cǐshí féngzhe zhūjūn chéngnǎi xìngshì .")
check_tokens("幸 在 异乡 会面 尊长 实属 欣慰 。", "Xìng zài yìxiāng huìmiàn zūnzhǎng shíshǔ xīnwèi .")
check_tokens("他 每天 早起 出门 去 晨跑 锻炼 。", "Tā měitiān zǎoqǐ chūmén qù chénpǎo duànliàn .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (结束 -> selesai berakhir)
    Exercise(
        id = "u52_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结束",
        targetPinyin = "jiéshù",
        targetTranslation = "selesai",
        correctAnswer = "selesai",
        audioToSpeak = "结束",
        pictureOptions = listOf(
            PictureOption("u52_s2_p1_opt1", "selesai", "", R.drawable.ic_work_clock_out, true),
            PictureOption("u52_s2_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u52_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Bel berbunyi ujian akhir selesai sempurna.)
    Exercise(
        id = "u52_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bel berbunyi, ujian akhir semester berakhir sempurna.",
        targetHanzi = "铃声 响起 ， 期末 考试 圆满 结束 。",
        targetPinyin = "Língshēng xiǎngqǐ , qīmò kǎoshì yuánmǎn jiéshù .",
        wordChips = listOf("铃声:Língshēng", "响起:xiǎngqǐ", "，:,", "期末:qīmò", "考试:kǎoshì", "圆满:yuánmǎn", "结束:jiéshù", "。:."),
        correctAnswer = "铃声,响起,，,期末,考试,圆满,结束,。",
        audioToSpeak = "随着清脆的交卷铃声响起，全国期末统考圆满结束。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Selesai & Menjumpai)
    Exercise(
        id = "u52_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s2_p1_m1", "结束", "jiéshù", "berakhir / selesai"),
            MatchPairItem("u52_s2_p1_m2", "遇到", "yùdào", "menjumpai kendala"),
            MatchPairItem("u52_s2_p1_m3", "挫折", "cuòzhé", "rintangan hidup"),
            MatchPairItem("u52_s2_p1_m4", "铃声", "língshēng", "suara bel dering")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (berakhir -> jiéshù)
    Exercise(
        id = "u52_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berakhir / selesai",
        sentenceWithBlank = "结束 (________)",
        targetHanzi = "结束",
        targetPinyin = "jiéshù",
        correctAnswer = "jieshu",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "结束"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan hidup tak pelak menjumpai ragam rintangan.",
        targetHanzi = "人生 路上 难免 遇到 各种 挫折 。",
        targetPinyin = "Rénshēng lùshang nánmiǎn yùdào gèzhǒng cuòzhé .",
        wordChips = listOf("人生:Rénshēng", "路上:lùshang", "难免:nánmiǎn", "遇到:yùdào", "各种:gèzhǒng", "挫折:cuòzhé", "。:."),
        correctAnswer = "人生,路上,难免,遇到,各种,挫折,。",
        illustrationRes = 0,
        audioToSpeak = "在漫长的人生旅途中遇到风雨挫折是在所难免的。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这场 激烈 的 比赛 终于 正式 结束 了 。",
        targetPinyin = "Zhèchǎng jīliè de bǐsài zhōngyú zhèngshì jiéshù le .",
        targetTranslation = "Pertandingan sengit ini akhirnya telah usai.",
        correctAnswer = "Zhèchǎng jīliè de bǐsài zhōngyú zhèngshì jiéshù le .\\n这场 激烈 的 比赛 终于 正式 结束 了 。",
        options = listOf(
            "Zhèchǎng jīliè de bǐsài zhōngyú zhèngshì jiéshù le .\\n这场 激烈 的 比赛 终于 正式 结束 了 。",
            "Nàchǎng lóngzhòng de wǎnhuì zuìzhōng shùnlì luòxià wéimù .\\n那场 隆重 的 晚会 最终 顺利 落下 帷幕 。",
            "Běnjiè shèngdà de sàihuì rìqián wánměi shōuguān bìmù .\\n本届 盛大 的 赛会 日前 完美 收官 闭幕 。"
        ),
        audioToSpeak = "这场激烈的比赛终于正式结束了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (遇到 -> menjumpai masalah)
    Exercise(
        id = "u52_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遇到",
        targetPinyin = "yùdào",
        targetTranslation = "menjumpai",
        correctAnswer = "menjumpai",
        audioToSpeak = "遇到",
        pictureOptions = listOf(
            PictureOption("u52_s2_p1_opt7_1", "menjumpai", "", R.drawable.art_body_face, true),
            PictureOption("u52_s2_p1_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u52_s2_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u52_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (menjumpai -> yùdào)
    Exercise(
        id = "u52_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjumpai kendala",
        sentenceWithBlank = "遇到 (________)",
        targetHanzi = "遇到",
        targetPinyin = "yùdào",
        correctAnswer = "yudao",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "遇到"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Bila jumpa soal sulit segeralah tanya guru.)
    Exercise(
        id = "u52_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjumpai soal sulit, tepat waktu mintalah petunjuk guru.",
        targetHanzi = "遇到 难题 及时 向 老师 请教 。",
        targetPinyin = "Yùdào nántí jíshí xiàng lǎoshī qǐngjiào .",
        wordChips = listOf("遇到:Yùdào", "难题:nántí", "及时:jíshí", "向:xiàng", "老师:lǎoshī", "请教:qǐngjiào", "。:."),
        correctAnswer = "遇到,难题,及时,向,老师,请教,。",
        audioToSpeak = "遇到难题及时向老师请教。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Selesai & Menjumpai)
    Exercise(
        id = "u52_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s2_p1_m10_1", "结束", "jiéshù", "selesai"),
            MatchPairItem("u52_s2_p1_m10_2", "遇到", "yùdào", "menjumpai"),
            MatchPairItem("u52_s2_p1_m3", "难题", "nántí", "soal sulit"),
            MatchPairItem("u52_s2_p1_m4", "请教", "qǐngjiào", "meminta petunjuk")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (遇见 -> bertemu kebetulan)
    Exercise(
        id = "u52_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遇见",
        targetPinyin = "yùjiàn",
        targetTranslation = "bertemu",
        correctAnswer = "bertemu",
        audioToSpeak = "遇见",
        pictureOptions = listOf(
            PictureOption("u52_s2_p2_opt1", "bertemu", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u52_s2_p2_opt2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u52_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kemarin petang tak sengaja bertemu tetangga.)
    Exercise(
        id = "u52_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemarin petang saya tak sengaja bertemu tetangga lama.",
        targetHanzi = "昨天 傍晚 我 意外 遇见 了 老邻居 。",
        targetPinyin = "Zuótiān bàngwǎn wǒ yìwài yùjiàn le lǎolínjū .",
        wordChips = listOf("昨天:Zuótiān", "傍晚:bàngwǎn", "我:wǒ", "意外:yìwài", "遇见:yùjiàn", "了:le", "老邻居:lǎolínjū", "。:."),
        correctAnswer = "昨天,傍晚,我,意外,遇见,了,老邻居,。",
        audioToSpeak = "昨天傍晚在市中心商场门口我意外遇见了老邻居。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Berjumpa & Bangkit)
    Exercise(
        id = "u52_s2_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s2_p2_m1", "遇见", "yùjiàn", "bertemu kebetulan"),
            MatchPairItem("u52_s2_p2_m2", "起", "qǐ", "bangkit / mulai"),
            MatchPairItem("u52_s2_p2_m3_1", "晨跑", "chénpǎo", "lari pagi"),
            MatchPairItem("u52_s2_p2_m4", "意外", "yìwài", "tak sengaja")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (bertemu kebetulan -> yùjiàn)
    Exercise(
        id = "u52_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu tak sengaja",
        sentenceWithBlank = "遇见 (________)",
        targetHanzi = "遇见",
        targetPinyin = "yùjiàn",
        correctAnswer = "yujian",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "遇见"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar aba-aba dia segera berdiri bangkit.",
        targetHanzi = "听到 号令 他 立刻 站立 起来 。",
        targetPinyin = "Tīngdào hàolìng tā lìkè zhànlì qǐlai .",
        wordChips = listOf("听到:Tīngdào", "号令:hàolìng", "他:tā", "立刻:lìkè", "站立:zhànlì", "起来:qǐlai", "。:."),
        correctAnswer = "听到,号令,他,立刻,站立,起来,。",
        illustrationRes = 0,
        audioToSpeak = "听到嘹亮的军号声，全体战士立刻翻身起跑集合。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "能 在 这里 遇见 你们 真是 缘分 。",
        targetPinyin = "Néng zài zhèlǐ yùjiàn nǐmen zhēnshì yuánfèn .",
        targetTranslation = "Bisa jumpa kalian di sini sungguh berjodoh.",
        correctAnswer = "Néng zài zhèlǐ yùjiàn nǐmen zhēnshì yuánfèn .\\n能 在 这里 遇见 你们 真是 缘分 。",
        options = listOf(
            "Néng zài zhèlǐ yùjiàn nǐmen zhēnshì yuánfèn .\\n能 在 这里 遇见 你们 真是 缘分 。",
            "Kě yú cǐshí féngzhe zhūjūn chéngnǎi xìngshì .\\n可 于 此时 逢着 诸君 诚乃 幸事 。",
            "Xìng zài yìxiāng huìmiàn zūnzhǎng shíshǔ xīnwèi .\\n幸 在 异乡 会面 尊长 实属 欣慰 。"
        ),
        audioToSpeak = "能在这里遇见你们真是缘分。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (起 -> bangkit / bangun)
    Exercise(
        id = "u52_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起",
        targetPinyin = "qǐ",
        targetTranslation = "bangkit",
        correctAnswer = "bangkit",
        audioToSpeak = "起",
        pictureOptions = listOf(
            PictureOption("u52_s2_p2_opt7_1", "bangkit", "", R.drawable.ic_sun_morning, true),
            PictureOption("u52_s2_p2_opt7_2", "bulan", "", R.drawable.ic_moon_night, false),
            PictureOption("u52_s2_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u52_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (bangkit -> qǐ)
    Exercise(
        id = "u52_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangkit / mulai bangun",
        sentenceWithBlank = "起 (________)",
        targetHanzi = "起",
        targetPinyin = "qǐ",
        correctAnswer = "qi",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "起"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Tiap hari bangun pagi lari pagi berolahraga.)
    Exercise(
        id = "u52_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tiap hari bangun pagi keluar lari pagi olahraga.",
        targetHanzi = "他 每天 早起 出门 去 晨跑 锻炼 。",
        targetPinyin = "Tā měitiān zǎoqǐ chūmén qù chénpǎo duànliàn .",
        wordChips = listOf("他:Tā", "每天:měitiān", "早起:zǎoqǐ", "出门:chūmén", "去:qù", "晨跑:chénpǎo", "锻炼:duànliàn", "。:."),
        correctAnswer = "他,每天,早起,出门,去,晨跑,锻炼,。",
        audioToSpeak = "他每天早起出门去晨跑锻炼。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jumpa & Bangkit)
    Exercise(
        id = "u52_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s2_p2_m10_1", "遇见", "yùjiàn", "berjumpa tak sengaja"),
            MatchPairItem("u52_s2_p2_m10_2", "起", "qǐ", "bangun / bangkit"),
            MatchPairItem("u52_s2_p2_m3", "老邻居", "lǎolínjū", "tetangga lama"),
            MatchPairItem("u52_s2_p2_m4", "锻炼", "duànliàn", "olahraga fisik")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Tindakan Nyata, Pemanfaatan & Bantuan (干, 用, 有用, 帮助)
# =========================================================================
k3_p1_q4 = make_keys("gan")
k3_p1_q8 = make_keys("yong")
k3_p2_q4 = make_keys("youyong")
k3_p2_q8 = make_keys("bangzhu")

check_tokens("大家 齐心协力 加油 干 ， 提前 完成 。", "Dàjiā qíxīnxiélì jiāyóu gàn , tíqián wánchéng .")
check_tokens("年轻人 习惯 用 手机 管理 日程 。", "Niánqīngrén xíguàn yòng shǒujī guǎnlǐ rìchéng .")
check_tokens("这个 周末 你 打算 去 干 什么 呢 ？", "Zhège zhōumò nǐ dǎsuàn qù gàn shénme ne ?")
check_tokens("今日 晌午 尔 意欲 往 办 何事 呀 ？", "Jīnrì shǎngwǔ ěr yìyù wǎng bàn héshì ya ?")
check_tokens("此番 假期 诸位 拟定 去 作 甚么 哩 ？", "Cǐfān jiàqī zhūwèi nǐdìng qù zuò shénme li ?")
check_tokens("用 积极 心态 面对 各种 困难 考验 。", "Yòng jījí xīntài miànduì gèzhǒng kùnnan kǎoyàn .")

check_tokens("多 读 好书 对 写作 非常 有用 。", "Duō dú hǎoshū duì xiězuò fēicháng yǒuyòng .")
check_tokens("同学 遇 难题 班长 主动 帮助 。", "Tóngxué yù nántí bānzhǎng zhǔdòng bāngzhù .")
check_tokens("老师 总结 的 学习 方法 确实 很 有用 。", "Lǎoshī zǒngjié de xuéxí fāngfǎ quèshí hěn yǒuyòng .")
check_tokens("学者 归纳 的 治学 路径 当真 极 灵验 。", "Xuézhě guīnà de zhìxué lùjìng dāngzhēn jí língyàn .")
check_tokens("先贤 提炼 的 研修 门径 确实 甚 适宜 。", "Xiānxián tíliàn de yánxiū ménjìng quèshí shèn shìyí .")
check_tokens("非常 感谢 你 给 我 的 热情 帮助 。", "Fēicháng gǎnxiè nǐ gěi wǒ de rèqíng bāngzhù .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (干 -> mengerjakan / bekerja)
    Exercise(
        id = "u52_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干",
        targetPinyin = "gàn",
        targetTranslation = "mengerjakan",
        correctAnswer = "mengerjakan",
        audioToSpeak = "干",
        pictureOptions = listOf(
            PictureOption("u52_s3_p1_opt1", "mengerjakan", "", R.drawable.ic_edu_study, true),
            PictureOption("u52_s3_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u52_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Semua gotong royong giat bekerja.)
    Exercise(
        id = "u52_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua bersemangat giat bekerja, selesaikan lebih awal.",
        targetHanzi = "大家 齐心协力 加油 干 ， 提前 完成 。",
        targetPinyin = "Dàjiā qíxīnxiélì jiāyóu gàn , tíqián wánchéng .",
        wordChips = listOf("大家:Dàjiā", "齐心协力:qíxīnxiélì", "加油:jiāyóu", "干:gàn", "，:,", "提前:tíqián", "完成:wánchéng", "。:."),
        correctAnswer = "大家,齐心协力,加油,干,，,提前,完成,。",
        audioToSpeak = "大家撸起袖子齐心协力加油干，争取提前完成工程。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bekerja & Memakai)
    Exercise(
        id = "u52_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s3_p1_m1", "干", "gàn", "bekerja / bergiat"),
            MatchPairItem("u52_s3_p1_m2", "用", "yòng", "memakai / gunakan"),
            MatchPairItem("u52_s3_p1_m3", "手机", "shǒujī", "telepon genggam"),
            MatchPairItem("u52_s3_p1_m4", "工程", "gōngchéng", "proyek kerja")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (mengerjakan -> gàn)
    Exercise(
        id = "u52_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengerjakan / bergiat",
        sentenceWithBlank = "干 (________)",
        targetHanzi = "干",
        targetPinyin = "gàn",
        correctAnswer = "gan",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "干"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak muda terbiasa pakai ponsel atur agenda.",
        targetHanzi = "年轻人 习惯 用 手机 管理 日程 。",
        targetPinyin = "Niánqīngrén xíguàn yòng shǒujī guǎnlǐ rìchéng .",
        wordChips = listOf("年轻人:Niánqīngrén", "习惯:xíguàn", "用:yòng", "手机:shǒujī", "管理:guǎnlǐ", "日程:rìchéng", "。:."),
        correctAnswer = "年轻人,习惯,用,手机,管理,日程,。",
        illustrationRes = 0,
        audioToSpeak = "很多现代年轻人习惯于用手机智能软件管理日程。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 周末 你 打算 去 干 什么 呢 ？",
        targetPinyin = "Zhège zhōumò nǐ dǎsuàn qù gàn shénme ne ?",
        targetTranslation = "Akhir pekan ini kamu mau mengerjakan apa?",
        correctAnswer = "Zhège zhōumò nǐ dǎsuàn qù gàn shénme ne ?\\n这个 周末 你 打算 去 干 什么 呢 ？",
        options = listOf(
            "Zhège zhōumò nǐ dǎsuàn qù gàn shénme ne ?\\n这个 周末 你 打算 去 干 什么 呢 ？",
            "Jīnrì shǎngwǔ ěr yìyù wǎng bàn héshì ya ?\\n今日 晌午 尔 意欲 往 办 何事 呀 ？",
            "Cǐfān jiàqī zhūwèi nǐdìng qù zuò shénme li ?\\n此番 假期 诸位 拟定 去 作 甚么 哩 ？"
        ),
        audioToSpeak = "这个周末你打算去干什么呢？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (用 -> memakai / gunakan)
    Exercise(
        id = "u52_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用",
        targetPinyin = "yòng",
        targetTranslation = "menggunakan",
        correctAnswer = "menggunakan",
        audioToSpeak = "用",
        pictureOptions = listOf(
            PictureOption("u52_s3_p1_opt7_1", "menggunakan", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u52_s3_p1_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u52_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u52_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (menggunakan -> yòng)
    Exercise(
        id = "u52_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggunakan / memakai",
        sentenceWithBlank = "用 (________)",
        targetHanzi = "用",
        targetPinyin = "yòng",
        correctAnswer = "yong",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "用"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Pakai pola pikir aktif hadapi tantangan.)
    Exercise(
        id = "u52_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pakai pola pikir positif hadapi berbagai ujian tantangan.",
        targetHanzi = "用 积极 心态 面对 各种 困难 考验 。",
        targetPinyin = "Yòng jījí xīntài miànduì gèzhǒng kùnnan kǎoyàn .",
        wordChips = listOf("用:Yòng", "积极:jījí", "心态:xīntài", "面对:miànduì", "各种:gèzhǒng", "困难:kùnnan", "考验:kǎoyàn", "。:."),
        correctAnswer = "用,积极,心态,面对,各种,困难,考验,。",
        audioToSpeak = "用积极心态面对各种困难考验。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bekerja & Memakai)
    Exercise(
        id = "u52_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s3_p1_m10_1", "干", "gàn", "mengerjakan"),
            MatchPairItem("u52_s3_p1_m10_2", "用", "yòng", "memakai"),
            MatchPairItem("u52_s3_p1_m3", "心态", "xīntài", "pola pikir"),
            MatchPairItem("u52_s3_p1_m4", "日程", "rìchéng", "jadwal harian")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (帮助 -> membantu / tolong)
    Exercise(
        id = "u52_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "帮助",
        targetPinyin = "bāngzhù",
        targetTranslation = "membantu",
        correctAnswer = "membantu",
        audioToSpeak = "帮助",
        pictureOptions = listOf(
            PictureOption("u52_s3_p2_opt1", "membantu", "", R.drawable.art_rel_care, true),
            PictureOption("u52_s3_p2_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u52_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Banyak baca buku bagus amat berguna bagi menulis.)
    Exercise(
        id = "u52_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak membaca buku bagus sangat bermanfaat bagi menulis.",
        targetHanzi = "多 读 好书 对 写作 非常 有用 。",
        targetPinyin = "Duō dú hǎoshū duì xiězuò fēicháng yǒuyòng .",
        wordChips = listOf("多:Duō", "读:dú", "好书:hǎoshū", "对:duì", "写作:xiězuò", "非常:fēicháng", "有用:yǒuyòng", "。:."),
        correctAnswer = "多,读,好书,对,写作,非常,有用,。",
        audioToSpeak = "多阅读名著典籍对全面提升个人写作修养非常有用。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Berguna & Membantu)
    Exercise(
        id = "u52_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s3_p2_m1", "有用", "yǒuyòng", "berguna / faedah"),
            MatchPairItem("u52_s3_p2_m2", "帮助", "bāngzhù", "membantu"),
            MatchPairItem("u52_s3_p2_m3_1", "写作", "xiězuò", "menulis karya"),
            MatchPairItem("u52_s3_p2_m4", "主动", "zhǔdòng", "inisiatif")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (berguna -> yǒuyòng)
    Exercise(
        id = "u52_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berguna / bermanfaat",
        sentenceWithBlank = "有用 (________)",
        targetHanzi = "有用",
        targetPinyin = "yǒuyòng",
        correctAnswer = "youyong",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "有用"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teman jumpa kendala ketua kelas inisiatif bantu.",
        targetHanzi = "同学 遇 难题 班长 主动 帮助 。",
        targetPinyin = "Tóngxué yù nántí bānzhǎng zhǔdòng bāngzhù .",
        wordChips = listOf("同学:Tóngxué", "遇:yù", "难题:nántí", "班长:bānzhǎng", "主动:zhǔdòng", "帮助:bāngzhù", "。:."),
        correctAnswer = "同学,遇,难题,班长,主动,帮助,。",
        illustrationRes = 0,
        audioToSpeak = "每当同学遇到功课难题时，班长总会主动热心提供帮助。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 总结 的 学习 方法 确实 很 有用 。",
        targetPinyin = "Lǎoshī zǒngjié de xuéxí fāngfǎ quèshí hěn yǒuyòng .",
        targetTranslation = "Cara belajar rangkuman guru amat berfaedah.",
        correctAnswer = "Lǎoshī zǒngjié de xuéxí fāngfǎ quèshí hěn yǒuyòng .\\n老师 总结 的 学习 方法 确实 很 有用 。",
        options = listOf(
            "Lǎoshī zǒngjié de xuéxí fāngfǎ quèshí hěn yǒuyòng .\\n老师 总结 的 学习 方法 确实 很 有用 。",
            "Xuézhě guīnà de zhìxué lùjìng dāngzhēn jí língyàn .\\n学者 归纳 的 治学 路径 当真 极 灵验 。",
            "Xiānxián tíliàn de yánxiū ménjìng quèshí shèn shìyí .\\n先贤 提炼 的 研修 门径 确实 甚 适宜 。"
        ),
        audioToSpeak = "老师总结的学习方法确实很有用。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (有用 -> berguna)
    Exercise(
        id = "u52_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有用",
        targetPinyin = "yǒuyòng",
        targetTranslation = "berguna",
        correctAnswer = "berguna",
        audioToSpeak = "有用",
        pictureOptions = listOf(
            PictureOption("u52_s3_p2_opt7_1", "berguna", "", R.drawable.ic_story_book_open, true),
            PictureOption("u52_s3_p2_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u52_s3_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u52_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (membantu -> bāngzhù)
    Exercise(
        id = "u52_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membantu / menolong",
        sentenceWithBlank = "帮助 (________)",
        targetHanzi = "帮助",
        targetPinyin = "bāngzhù",
        correctAnswer = "bangzhu",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "帮助"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Terima kasih atas bantuan tulus darimu.)
    Exercise(
        id = "u52_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Amat terima kasih atas bantuan tulus yang kau berikan.",
        targetHanzi = "非常 感谢 你 给 我 的 热情 帮助 。",
        targetPinyin = "Fēicháng gǎnxiè nǐ gěi wǒ de rèqíng bāngzhù .",
        wordChips = listOf("非常:Fēicháng", "感谢:gǎnxiè", "你:nǐ", "给:gěi", "我:wǒ", "的:de", "热情:rèqíng", "帮助:bāngzhù", "。:."),
        correctAnswer = "非常,感谢,你,给,我,的,热情,帮助,。",
        audioToSpeak = "非常感谢你给我的热情帮助。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Berguna & Bantuan)
    Exercise(
        id = "u52_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s3_p2_m10_1", "有用", "yǒuyòng", "bermanfaat"),
            MatchPairItem("u52_s3_p2_m10_2", "帮助", "bāngzhù", "pertolongan"),
            MatchPairItem("u52_s3_p2_m3", "总结", "zǒngjié", "merangkum"),
            MatchPairItem("u52_s3_p2_m4", "感谢", "gǎnxiè", "berterima kasih")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Pertumbuhan, Solusi Metodis & Kemudahan (发展, 方法, 简单, 容易)
# =========================================================================
k4_p1_q4 = make_keys("fazhan")
k4_p1_q8 = make_keys("fangfa")
k4_p2_q4 = make_keys("jiandan")
k4_p2_q8 = make_keys("rongyi")

check_tokens("高新 科技 产业 迎来 了 快速 发展 。", "Gāoxīn kējì chǎnyè yínglái le kuàisù fāzhǎn .")
check_tokens("掌握 科学 方法 能够 提高 学习 效率 。", "Zhǎngwò kēxué fāngfǎ nénggòu tígāo xuéxí xiàolǜ .")
check_tokens("这座 城市 近年 取得 了 飞速 发展 。", "Zhèzuò chéngshì jìnnián qǔdé le fēisù fāzhǎn .")
check_tokens("那方 乡邑 近期 呈现 出 崭新 面貌 。", "Nàfāng xiāngyì jìnqī chéngxiàn chū zhǎnxīn miànmào .")
check_tokens("这处 口岸 当年 迎来 了 巨大 变迁 。", "Zhèchù kǒu’àn dāngnián yínglái le jùdà biànqiān .")
check_tokens("寻找 正确 方法 是 解决 问题 的 关键 。", "Xúnzhǎo zhèngquè fāngfǎ shì jiějué wèntí de guānjiàn .")

check_tokens("这 台 机器 操作 面板 非常 简单 。", "Zhè tái jīqì cāozuò miànbǎn fēicháng jiǎndān .")
check_tokens("潮湿 季节 ， 面包 极 容易 变质 。", "Cháoshī jìjié , miànbāo jí róngyì biànzhì .")
check_tokens("这 次 试卷 相对 简单 ， 容易 做完 。", "Zhè cì shìjuàn xiāngduì jiǎndān , róngyì zuòwán .")
check_tokens("该 套 考题 格外 浅显 ， 便于 作答 。", "Gāi tào kǎotí géwài qiǎnxiǎn , biànyú zuòdá .")
check_tokens("本 次 测验 极其 简明 ， 便捷 阅卷 。", "Běn cì cèyàn jíqí jiǎnmíng , biànjié yuèjuàn .")
check_tokens("做出 承诺 很 容易 ， 坚持 却 难 。", "Zuòchū chéngnuò hěn róngyì , jiānchí què nán .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (发展 -> berkembang / kemajuan)
    Exercise(
        id = "u52_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发展",
        targetPinyin = "fāzhǎn",
        targetTranslation = "kemajuan",
        correctAnswer = "kemajuan",
        audioToSpeak = "发展",
        pictureOptions = listOf(
            PictureOption("u52_s4_p1_opt1", "kemajuan", "", R.drawable.ic_work_office_building, true),
            PictureOption("u52_s4_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u52_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Industri teknologi menyambut kemajuan pesat.)
    Exercise(
        id = "u52_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Industri teknologi mutakhir menyambut kemajuan pesat.",
        targetHanzi = "高新 科技 产业 迎来 了 快速 发展 。",
        targetPinyin = "Gāoxīn kējì chǎnyè yínglái le kuàisù fāzhǎn .",
        wordChips = listOf("高新:Gāoxīn", "科技:kējì", "产业:chǎnyè", "迎来:yínglái", "了:le", "快速:kuàisù", "发展:fāzhǎn", "。:."),
        correctAnswer = "高新,科技,产业,迎来,了,快速,发展,。",
        audioToSpeak = "近十年来中国的高新技术产业迎来了日新月异的高速发展。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kemajuan & Metode)
    Exercise(
        id = "u52_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s4_p1_m1", "发展", "fāzhǎn", "kemajuan pesat"),
            MatchPairItem("u52_s4_p1_m2", "方法", "fāngfǎ", "metode kerja"),
            MatchPairItem("u52_s4_p1_m3", "产业", "chǎnyè", "industri sektor"),
            MatchPairItem("u52_s4_p1_m4", "效率", "xiàolǜ", "efisiensi")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (berkembang -> fāzhǎn)
    Exercise(
        id = "u52_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemajuan / berkembang",
        sentenceWithBlank = "发展 (________)",
        targetHanzi = "发展",
        targetPinyin = "fāzhǎn",
        correctAnswer = "fazhan",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "发展"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kuasai cara ilmiah bisa dongkrak efisiensi belajar.",
        targetHanzi = "掌握 科学 方法 能够 提高 学习 效率 。",
        targetPinyin = "Zhǎngwò kēxué fāngfǎ nénggòu tígāo xuéxí xiàolǜ .",
        wordChips = listOf("掌握:Zhǎngwò", "科学:kēxué", "方法:fāngfǎ", "能够:nénggòu", "提高:tígāo", "学习:xuéxí", "效率:xiàolǜ", "。:."),
        correctAnswer = "掌握,科学,方法,能够,提高,学习,效率,。",
        illustrationRes = 0,
        audioToSpeak = "掌握了科学高效的学习方法能够达到事半功倍的效果。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 城市 近年 取得 了 飞速 发展 。",
        targetPinyin = "Zhèzuò chéngshì jìnnián qǔdé le fēisù fāzhǎn .",
        targetTranslation = "Kota ini raih kemajuan kilat beberapa tahun ini.",
        correctAnswer = "Zhèzuò chéngshì jìnnián qǔdé le fēisù fāzhǎn .\\n这座 城市 近年 取得 了 飞速 发展 。",
        options = listOf(
            "Zhèzuò chéngshì jìnnián qǔdé le fēisù fāzhǎn .\\n这座 城市 近年 取得 了 飞速 发展 。",
            "Nàfāng xiāngyì jìnqī chéngxiàn chū zhǎnxīn miànmào .\\n那方 乡邑 近期 呈现 出 崭新 面貌 。",
            "Zhèchù kǒu’àn dāngnián yínglái le jùdà biànqiān .\\n这处 口岸 当年 迎来 了 巨大 变迁 。"
        ),
        audioToSpeak = "这座城市近年取得了飞速发展。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (方法 -> metode kerja)
    Exercise(
        id = "u52_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方法",
        targetPinyin = "fāngfǎ",
        targetTranslation = "metode",
        correctAnswer = "metode",
        audioToSpeak = "方法",
        pictureOptions = listOf(
            PictureOption("u52_s4_p1_opt7_1", "metode", "", R.drawable.ic_edu_study, true),
            PictureOption("u52_s4_p1_opt7_2", "kalender", "", R.drawable.ic_cal_date, false),
            PictureOption("u52_s4_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u52_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (metode -> fāngfǎ)
    Exercise(
        id = "u52_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "metode / cara kerja",
        sentenceWithBlank = "方法 (________)",
        targetHanzi = "方法",
        targetPinyin = "fāngfǎ",
        correctAnswer = "fangfa",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "方法"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Cari cara benar adalah kunci atasi masalah.)
    Exercise(
        id = "u52_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mencari metode yang tepat adalah kunci menyelesaikan masalah.",
        targetHanzi = "寻找 正确 方法 是 解决 问题 的 关键 。",
        targetPinyin = "Xúnzhǎo zhèngquè fāngfǎ shì jiějué wèntí de guānjiàn .",
        wordChips = listOf("寻找:Xúnzhǎo", "正确:zhèngquè", "方法:fāngfǎ", "是:shì", "解决:jiějué", "问题:wèntí", "的:de", "关键:guānjiàn", "。:."),
        correctAnswer = "寻找,正确,方法,是,解决,问题,的,关键,。",
        audioToSpeak = "寻找正确方法是解决问题的关键。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kemajuan & Metode)
    Exercise(
        id = "u52_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s4_p1_m10_1", "发展", "fāzhǎn", "kemajuan"),
            MatchPairItem("u52_s4_p1_m10_2", "方法", "fāngfǎ", "metode"),
            MatchPairItem("u52_s4_p1_m3", "解决", "jiějué", "mengatasi"),
            MatchPairItem("u52_s4_p1_m4", "关键", "guānjiàn", "kunci pokok")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (简单 -> sederhana ringkas)
    Exercise(
        id = "u52_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "简单",
        targetPinyin = "jiǎndān",
        targetTranslation = "sederhana",
        correctAnswer = "sederhana",
        audioToSpeak = "简单",
        pictureOptions = listOf(
            PictureOption("u52_s4_p2_opt1", "sederhana", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u52_s4_p2_opt2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u52_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Panel mesin ini sangat sederhana dioperasikan.)
    Exercise(
        id = "u52_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Panel operasi mesin ini sangat sederhana dan praktis.",
        targetHanzi = "这 台 机器 操作 面板 非常 简单 。",
        targetPinyin = "Zhè tái jīqì cāozuò miànbǎn fēicháng jiǎndān .",
        wordChips = listOf("这:Zhè", "台:tái", "机器:jīqì", "操作:cāozuò", "面板:miànbǎn", "非常:fēicháng", "简单:jiǎndān", "。:."),
        correctAnswer = "这,台,机器,操作,面板,非常,简单,。",
        audioToSpeak = "这台新家用洗碗机的操作面板非常直观简单明了。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sederhana & Mudah)
    Exercise(
        id = "u52_s4_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s4_p2_m1", "简单", "jiǎndān", "sederhana / ringkas"),
            MatchPairItem("u52_s4_p2_m2", "容易", "róngyì", "mudah / gampang"),
            MatchPairItem("u52_s4_p2_m3_1", "变质", "biànzhì", "rusak basi"),
            MatchPairItem("u52_s4_p2_m4", "面板", "miànbǎn", "panel mesin")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (sederhana -> jiǎndān)
    Exercise(
        id = "u52_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sederhana",
        sentenceWithBlank = "简单 (________)",
        targetHanzi = "简单",
        targetPinyin = "jiǎndān",
        correctAnswer = "jiandan",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "简单"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim lembab roti amat mudah basi rusak.",
        targetHanzi = "潮湿 季节 ， 面包 极 容易 变质 。",
        targetPinyin = "Cháoshī jìjié , miànbāo jí róngyì biànzhì .",
        wordChips = listOf("潮湿:Cháoshī", "季节:jìjié", "，:,", "面包:miànbāo", "极:jí", "容易:róngyì", "变质:biànzhì", "。:."),
        correctAnswer = "潮湿,季节,，,面包,极,容易,变质,。",
        illustrationRes = 0,
        audioToSpeak = "在温暖湿润的梅雨季节，放在橱柜里的面包很容易发霉变质。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 次 试卷 相对 简单 ， 容易 做完 。",
        targetPinyin = "Zhè cì shìjuàn xiāngduì jiǎndān , róngyì zuòwán .",
        targetTranslation = "Kertas ujian kali ini relatif ringkas, mudah tuntas.",
        correctAnswer = "Zhè cì shìjuàn xiāngduì jiǎndān , róngyì zuòwán .\\n这 次 试卷 相对 简单 ， 容易 做完 。",
        options = listOf(
            "Zhè cì shìjuàn xiāngduì jiǎndān , róngyì zuòwán .\\n这 次 试卷 相对 简单 ， 容易 做完 。",
            "Gāi tào kǎotí géwài qiǎnxiǎn , biànyú zuòdá .\\n该 套 考题 格外 浅显 ， 便于 作答 。",
            "Běn cì cèyàn jíqí jiǎnmíng , biànjié yuèjuàn .\\n本 次 测验 极其 简明 ， 便捷 阅卷 。"
        ),
        audioToSpeak = "这次试卷相对简单，容易做完。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (容易 -> mudah gampang)
    Exercise(
        id = "u52_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "容易",
        targetPinyin = "róngyì",
        targetTranslation = "mudah",
        correctAnswer = "mudah",
        audioToSpeak = "容易",
        pictureOptions = listOf(
            PictureOption("u52_s4_p2_opt7_1", "mudah", "", R.drawable.ic_comm_happy, true),
            PictureOption("u52_s4_p2_opt7_2", "sedih", "", R.drawable.art_body_face, false),
            PictureOption("u52_s4_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u52_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mudah -> róngyì)
    Exercise(
        id = "u52_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mudah / gampang",
        sentenceWithBlank = "容易 (________)",
        targetHanzi = "容易",
        targetPinyin = "róngyì",
        correctAnswer = "rongyi",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "容易"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Mengucap janji mudah, bertahan baru sulit.)
    Exercise(
        id = "u52_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memberi janji sangatlah mudah, gigih menepati baru sukar.",
        targetHanzi = "做出 承诺 很 容易 ， 坚持 却 难 。",
        targetPinyin = "Zuòchū chéngnuò hěn róngyì , jiānchí què nán .",
        wordChips = listOf("做出:Zuòchū", "承诺:chéngnuò", "很:hěn", "容易:róngyì", "，:,", "坚持:jiānchí", "却:què", "难:nán", "。:."),
        correctAnswer = "做出,承诺,很,容易,，,坚持,却,难,。",
        audioToSpeak = "做出承诺很容易，坚持却难。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sederhana & Mudah)
    Exercise(
        id = "u52_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s4_p2_m10_1", "简单", "jiǎndān", "sederhana"),
            MatchPairItem("u52_s4_p2_m10_2", "容易", "róngyì", "gampang mudah"),
            MatchPairItem("u52_s4_p2_m3", "承诺", "chéngnuò", "janji ikrar"),
            MatchPairItem("u52_s4_p2_m4", "试卷", "shìjuàn", "lembar ujian")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Alternatif Pilihan, Ketidakhadiran & Evaluasi Bab 52 (选择, 不见, 不行, 行)
# =========================================================================
k5_p1_q4 = make_keys("xuanze")
k5_p1_q8 = make_keys("bujian")
k5_p2_q4 = make_keys("buxing")
k5_p2_q8 = make_keys("xing")

check_tokens("填报 志愿 是 人生 的 重要 选择 。", "Tiánbào zhìyuàn shì rénshēng de zhòngyào xuǎnzé .")
check_tokens("放 口袋 的 手套 怎么 不见 了 ？", "Fàng kǒudài de shǒutào zěnme bújiàn le ?")
check_tokens("面对 诸多 选项 ， 你 要 慎重 选择 。", "Miànduì zhūduō xuǎnxiàng , nǐ yào shènzhòng xuǎnzé .")
check_tokens("逢着 各般 岔路 ， 尔 须 审慎 抉择 。", "Féngzhe gèbān chàlù , ěr xū shěnshèn juézé .")
check_tokens("临到 关键 关口 ， 咱 宜 周全 权衡 。", "Líndào guānjiàn guānkǒu , zán yí zhōuquán quánhéng .")
check_tokens("刚才 戴 的 眼镜 突然 不见 了 。", "Gāngcái dài de yǎnjìng tūrán bújiàn le .")

check_tokens("在 高速公路 随意 横穿 绝对 不行 。", "Zài gāosùgōnglù suíyì héngchuān juéduì bùxíng .")
check_tokens("明晨 时间 充裕 ， 咱们 晨跑 行不行 ？", "Míngchén shíjiān chōngyù , zánmen chénpǎo xíngbùxíng ?")
check_tokens("只 讲 理论 不 付诸 实践 是 不行 的 。", "Zhǐ jiǎng lǐlùn bù fùzhū shíjiàn shì bùxíng de .")
check_tokens("仅 谈 空理 却 脱离 操练 乃 不可 也 。", "Jǐn tán kōnglǐ què tuōlí cāoliàn nǎi bùkě yě .")
check_tokens("光 夸 宏图 竟 缺少 落实 实 不通 矣 。", "Guāng kuā hóngtú jìng quēshǎo luòshí shí bùtōng yǐ .")
check_tokens("明 天 下午 三 点 图书馆 见 ， 行 吗 ？", "Míng tiān xiàwǔ sān diǎn túshūguǎn jiàn , xíng ma ?")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (选择 -> memilih / pilihan)
    Exercise(
        id = "u52_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选择",
        targetPinyin = "xuǎnzé",
        targetTranslation = "memilih",
        correctAnswer = "memilih",
        audioToSpeak = "选择",
        pictureOptions = listOf(
            PictureOption("u52_s5_p1_opt1", "memilih", "", R.drawable.ic_edu_study, true),
            PictureOption("u52_s5_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u52_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Isi jurusan adalah pilihan penting hidup.)
    Exercise(
        id = "u52_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendaftar jurusan adalah pilihan krusial dalam hidup.",
        targetHanzi = "填报 志愿 是 人生 的 重要 选择 。",
        targetPinyin = "Tiánbào zhìyuàn shì rénshēng de zhòngyào xuǎnzé .",
        wordChips = listOf("填报:Tiánbào", "志愿:zhìyuàn", "是:shì", "人生:rénshēng", "的:de", "重要:zhòngyào", "选择:xuǎnzé", "。:."),
        correctAnswer = "填报,志愿,是,人生,的,重要,选择,。",
        audioToSpeak = "高中毕业填报志愿是人生中面临的一次关键而重大的选择。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pilihan & Raib Lenyap)
    Exercise(
        id = "u52_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s5_p1_m1", "选择", "xuǎnzé", "memilih / opsi"),
            MatchPairItem("u52_s5_p1_m2", "不见", "bújiàn", "hilang lenyap"),
            MatchPairItem("u52_s5_p1_m3", "志愿", "zhìyuàn", "pilihan jurusan"),
            MatchPairItem("u52_s5_p1_m4", "手套", "shǒutào", "sarung tangan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (memilih -> xuǎnzé)
    Exercise(
        id = "u52_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memilih / opsi pilihan",
        sentenceWithBlank = "选择 (________)",
        targetHanzi = "选择",
        targetPinyin = "xuǎnzé",
        correctAnswer = "xuanze",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "选择"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sarung tangan di saku kok mendadak lenyap?",
        targetHanzi = "放 口袋 的 手套 怎么 不见 了 ？",
        targetPinyin = "Fàng kǒudài de shǒutào zěnme bújiàn le ?",
        wordChips = listOf("放:Fàng", "口袋:kǒudài", "的:de", "手套:shǒutào", "怎么:zěnme", "不见:bújiàn", "了:le", "？:?"),
        correctAnswer = "放,口袋,的,手套,怎么,不见,了,？",
        illustrationRes = 0,
        audioToSpeak = "放在外套口袋里的那副黑色皮手套怎么突然不见了？"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面对 诸多 选项 ， 你 要 慎重 选择 。",
        targetPinyin = "Miànduì zhūduō xuǎnxiàng , nǐ yào shènzhòng xuǎnzé .",
        targetTranslation = "Menghadapi banyak opsi, kamu harus memilih cermat.",
        correctAnswer = "Miànduì zhūduō xuǎnxiàng , nǐ yào shènzhòng xuǎnzé .\\n面对 诸多 选项 ， 你 要 慎重 选择 。",
        options = listOf(
            "Miànduì zhūduō xuǎnxiàng , nǐ yào shènzhòng xuǎnzé .\\n面对 诸多 选项 ， 你 要 慎重 选择 。",
            "Féngzhe gèbān chàlù , ěr xū shěnshèn juézé .\\n逢着 各般 岔路 ， 尔 须 审慎 抉择 。",
            "Líndào guānjiàn guānkǒu , zán yí zhōuquán quánhéng .\\n临到 关键 关口 ， 咱 宜 周全 权衡 。"
        ),
        audioToSpeak = "面对诸多选项，你要慎重选择。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (不见 -> hilang lenyap)
    Exercise(
        id = "u52_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不见",
        targetPinyin = "bújiàn",
        targetTranslation = "hilang",
        correctAnswer = "hilang",
        audioToSpeak = "不见",
        pictureOptions = listOf(
            PictureOption("u52_s5_p1_opt7_1", "hilang", "", R.drawable.art_body_face, true),
            PictureOption("u52_s5_p1_opt7_2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u52_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u52_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (hilang -> bújiàn)
    Exercise(
        id = "u52_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hilang / tidak tampak",
        sentenceWithBlank = "不见 (________)",
        targetHanzi = "不见",
        targetPinyin = "bújiàn",
        correctAnswer = "bujian",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "不见"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kacamata yang tadi dipakai mendadak hilang.)
    Exercise(
        id = "u52_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kacamata yang tadi dipakai mendadak lenyap hilang.",
        targetHanzi = "刚才 戴 的 眼镜 突然 不见 了 。",
        targetPinyin = "Gāngcái dài de yǎnjìng tūrán bújiàn le .",
        wordChips = listOf("刚才:Gāngcái", "戴:dài", "的:de", "眼镜:yǎnjìng", "突然:tūrán", "不见:bújiàn", "了:le", "。:."),
        correctAnswer = "刚才,戴,的,眼镜,突然,不见,了,。",
        audioToSpeak = "刚才戴的眼镜突然不见了。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pilihan & Lenyap)
    Exercise(
        id = "u52_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s5_p1_m10_1", "选择", "xuǎnzé", "memilih"),
            MatchPairItem("u52_s5_p1_m10_2", "不见", "bújiàn", "raib hilang"),
            MatchPairItem("u52_s5_p1_m3", "眼镜", "yǎnjìng", "kacamata"),
            MatchPairItem("u52_s5_p1_m4", "慎重", "shènzhòng", "hati-hati")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (不行 -> tidak boleh / tak bisa)
    Exercise(
        id = "u52_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不行",
        targetPinyin = "bùxíng",
        targetTranslation = "tidak boleh",
        correctAnswer = "tidak boleh",
        audioToSpeak = "不行",
        pictureOptions = listOf(
            PictureOption("u52_s5_p2_opt1", "tidak boleh", "", R.drawable.ic_weather_cold, true),
            PictureOption("u52_s5_p2_opt2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u52_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Menyeberang sembarangan di tol tak boleh.)
    Exercise(
        id = "u52_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di jalan bebas hambatan sembarangan menyeberang mutlak tidak boleh.",
        targetHanzi = "在 高速公路 随意 横穿 绝对 不行 。",
        targetPinyin = "Zài gāosùgōnglù suíyì héngchuān juéduì bùxíng .",
        wordChips = listOf("在:Zài", "高速公路:gāosùgōnglù", "随意:suíyì", "横穿:héngchuān", "绝对:juéduì", "不行:bùxíng", "。:."),
        correctAnswer = "在,高速公路,随意,横穿,绝对,不行,。",
        audioToSpeak = "在没有斑马线的高速公路上随意横穿是绝对不行的。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tak Boleh & Boleh)
    Exercise(
        id = "u52_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s5_p2_m1", "不行", "bùxíng", "tak boleh / tak bisa"),
            MatchPairItem("u52_s5_p2_m2", "行", "xíng", "boleh / bisa oke"),
            MatchPairItem("u52_s5_p2_m3_1", "横穿", "héngchuān", "menyeberang"),
            MatchPairItem("u52_s5_p2_m4", "充裕", "chōngyù", "cukup luang")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tidak boleh -> bùxíng)
    Exercise(
        id = "u52_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak boleh / tak bisa",
        sentenceWithBlank = "不行 (________)",
        targetHanzi = "不行",
        targetPinyin = "bùxíng",
        correctAnswer = "buxing",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "不行"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok pagi waktu luang, kita lari pagi boleh tidak?",
        targetHanzi = "明晨 时间 充裕 ， 咱们 晨跑 行不行 ？",
        targetPinyin = "Míngchén shíjiān chōngyù , zánmen chénpǎo xíngbùxíng ?",
        wordChips = listOf("明晨:Míngchén", "时间:shíjiān", "充裕:chōngyù", "，:,", "咱们:zánmen", "晨跑:chénpǎo", "行不行:xíngbùxíng", "？:?"),
        correctAnswer = "明晨,时间,充裕,，,咱们,晨跑,行不行,？",
        illustrationRes = 0,
        audioToSpeak = "如果你明天早晨时间充裕，咱们一块儿去晨跑行不行？"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只 讲 理论 不 付诸 实践 是 不行 的 。",
        targetPinyin = "Zhǐ jiǎng lǐlùn bù fùzhū shíjiàn shì bùxíng de .",
        targetTranslation = "Hanya omong teori tanpa praktik tidaklah bisa.",
        correctAnswer = "Zhǐ jiǎng lǐlùn bù fùzhū shíjiàn shì bùxíng de .\\n只 讲 理论 不 付诸 实践 是 不行 的 。",
        options = listOf(
            "Zhǐ jiǎng lǐlùn bù fùzhū shíjiàn shì bùxíng de .\\n只 讲 理论 不 付诸 实践 是 不行 的 。",
            "Jǐn tán kōnglǐ què tuōlí cāoliàn nǎi bùkě yě .\\n仅 谈 空理 却 脱离 操练 乃 不可 也 。",
            "Guāng kuā hóngtú jìng quēshǎo luòshí shí bùtōng yǐ .\\n光 夸 宏图 竟 缺少 落实 实 不通 矣 。"
        ),
        audioToSpeak = "只讲理论不付诸实践是不行的。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (行 -> boleh / bisa)
    Exercise(
        id = "u52_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行",
        targetPinyin = "xíng",
        targetTranslation = "boleh",
        correctAnswer = "boleh",
        audioToSpeak = "行",
        pictureOptions = listOf(
            PictureOption("u52_s5_p2_opt7_1", "boleh", "", R.drawable.ic_trophy_celebration, true),
            PictureOption("u52_s5_p2_opt7_2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u52_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u52_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (boleh -> xíng)
    Exercise(
        id = "u52_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bisa / boleh",
        sentenceWithBlank = "行 (________)",
        targetHanzi = "行",
        targetPinyin = "xíng",
        correctAnswer = "xing",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "行"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Besok sore jam 3 ketemu di perpus, boleh?)
    Exercise(
        id = "u52_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Besok sore jam tiga jumpa di perpustakaan, bolehkah?",
        targetHanzi = "明 天 下午 三 点 图书馆 见 ， 行 吗 ？",
        targetPinyin = "Míng tiān xiàwǔ sān diǎn túshūguǎn jiàn , xíng ma ?",
        wordChips = listOf("明:Míng", "天:tiān", "下午:xiàwǔ", "三:sān", "点:diǎn", "图书馆:túshūguǎn", "见:jiàn", "，:,", "行:xíng", "吗:ma", "？:?"),
        correctAnswer = "明,天,下午,三,点,图书馆,见,，,行,吗,？",
        audioToSpeak = "明天下午三点图书馆见，行吗？"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Konstruksi Bab 52)
    Exercise(
        id = "u52_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s5_p2_m10_1", "把", "bǎ", "pola kalimat bǎ"),
            MatchPairItem("u52_s5_p2_m10_2", "被", "bèi", "kalimat pasif"),
            MatchPairItem("u52_s5_p2_m3", "不行", "bùxíng", "tak bisa"),
            MatchPairItem("u52_s5_p2_m4", "行", "xíng", "boleh sepakat")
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
    file_path = os.path.join(base_dir, f"Bab52Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab52Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab52Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 52 Stage 1 to 5 data files generated successfully!")
