#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 42 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Ruang Kerja Kantor, Rekan & Manajer (办公室, 同事, 经理, 工作日)
# =========================================================================
k1_p1_q4 = make_keys("bangongshi")
k1_p1_q8 = make_keys("tongshi")
k1_p2_q4 = make_keys("jingli")
k1_p2_q8 = make_keys("gongzuori")

check_tokens("经理 在 安静 的 办公室 看 文件 。", "Jīnglǐ zài ānjìng de bàngōngshì kàn wénjiàn .")
check_tokens("我 和 部门 同事 配合 很 默契 。", "Wǒ hé bùmén tóngshì pèihé hěn mòqì .")
check_tokens("办公室 的 同事 们 都 很 热情 。", "Bàngōngshì de tóngshì men dōu hěn rèqíng .")
check_tokens("学校 里 的 老师 们 都 很 和蔼 。", "Xuéxiào lǐ de lǎoshī men dōu hěn hé'ǎi .")
check_tokens("医院 里 的 医生 们 都 很 细心 。", "Yīyuàn lǐ de yīshēng men dōu hěn xìxīn .")
check_tokens("他 正 和 同事 讨论 新 项目 。", "Tā zhèng hé tóngshì tǎolùn xīn xiàngmù .")

check_tokens("部门 经理 表扬 了 大家 的 表现 。", "Bùmén jīnglǐ biǎoyáng le dàjiā de biǎoxiàn .")
check_tokens("银行 在 法定 工作日 正常 营业 。", "Yínháng zài fǎdìng gōngzuòrì zhèngcháng yíngyè .")
check_tokens("总 经理 签 了 这 份 合同 。", "Zǒng jīnglǐ qiān le zhè fèn hétong .")
check_tokens("副 经理 签 了 那 张 单据 。", "Fù jīnglǐ qiān le nà zhāng dānjù .")
check_tokens("老 领导 准 了 这 份 假期 。", "Lǎo lǐngdǎo zhǔn le zhè fèn jiàqī .")
check_tokens("周一 到 周五 是 我们 的 工作日 。", "Zhōuyī dào zhōuwǔ shì wǒmen de gōngzuòrì .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (办公室 -> ruang kantor)
    Exercise(
        id = "u42_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s1_p1_opt1", "ruang kantor", "", R.drawable.ic_work_office_building, true),
            PictureOption("u42_s1_p1_opt2", "rekan kerja", "", R.drawable.ic_two_friends, false),
            PictureOption("u42_s1_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Manajer di kantor membaca berkas.)
    Exercise(
        id = "u42_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Manajer memeriksa berkas di kantor yang tenang.",
        targetHanzi = "经理 在 安静 的 办公室 看 文件 。",
        targetPinyin = "Jīnglǐ zài ānjìng de bàngōngshì kàn wénjiàn .",
        wordChips = listOf("经理:jīnglǐ", "在:zài", "安静:ānjìng", "的:de", "办公室:bàngōngshì", "看:kàn", "文件:wénjiàn", "。:."),
        correctAnswer = "经理,在,安静,的,办公室,看,文件,。",
        audioToSpeak = "经理正在安静的办公室里认真批阅文件。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kantor & Rekan Kerja)
    Exercise(
        id = "u42_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s1_p1_m1", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s1_p1_m2", "同事", "tóngshì", "rekan kerja"),
            MatchPairItem("u42_s1_p1_m3", "安静", "ānjìng", "tenang"),
            MatchPairItem("u42_s1_p1_m4", "默契", "mòqì", "kompak serasi")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kantor -> bàngōngshì)
    Exercise(
        id = "u42_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang kantor",
        sentenceWithBlank = "办公室 (________)",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        correctAnswer = "bangongshi",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "办公室"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya dan rekan kerja sangat kompak bekerja sama.",
        targetHanzi = "我 和 部门 同事 配合 很 默契 。",
        targetPinyin = "Wǒ hé bùmén tóngshì pèihé hěn mòqì .",
        wordChips = listOf("我:wǒ", "和:hé", "部门:bùmén", "同事:tóngshì", "配合:pèihé", "很:hěn", "默契:mòqì", "。:."),
        correctAnswer = "我,和,部门,同事,配合,很,默契,。",
        illustrationRes = 0,
        audioToSpeak = "我和部门同事们平时配合得非常默契。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "办公室 的 同事 们 都 很 热情 。",
        targetPinyin = "Bàngōngshì de tóngshì men dōu hěn rèqíng .",
        targetTranslation = "Rekan-rekan kantor semuanya sangat ramah.",
        correctAnswer = "Bàngōngshì de tóngshì men dōu hěn rèqíng .\\n办公室 的 同事 们 都 很 热情 。",
        options = listOf(
            "Bàngōngshì de tóngshì men dōu hěn rèqíng .\\n办公室 的 同事 们 都 很 热情 。",
            "Xuéxiào lǐ de lǎoshī men dōu hěn hé'ǎi .\\n学校 里 的 老师 们 都 很 和蔼 。",
            "Yīyuàn lǐ de yīshēng men dōu hěn xìxīn .\\n医院 里 的 医生 们 都 很 细心 。"
        ),
        audioToSpeak = "办公室的同事们都很热情。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (同事 -> rekan kerja)
    Exercise(
        id = "u42_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s1_p1_opt7_1", "rekan kerja", "", R.drawable.ic_two_friends, true),
            PictureOption("u42_s1_p1_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u42_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (rekan kerja -> tóngshì)
    Exercise(
        id = "u42_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rekan kerja",
        sentenceWithBlank = "同事 (________)",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        correctAnswer = "tongshi",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "同事"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia berdiskusi proyek baru dengan rekan kerja.)
    Exercise(
        id = "u42_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sedang berdiskusi proyek baru dengan rekan kerja.",
        targetHanzi = "他 正 和 同事 讨论 新 项目 。",
        targetPinyin = "Tā zhèng hé tóngshì tǎolùn xīn xiàngmù .",
        wordChips = listOf("他:tā", "正:zhèng", "和:hé", "同事:tóngshì", "讨论:tǎolùn", "新:xīn", "项目:xiàngmù", "。:."),
        correctAnswer = "他,正,和,同事,讨论,新,项目,。",
        audioToSpeak = "他正和同事讨论新项目。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kantor & Rekan Kerja)
    Exercise(
        id = "u42_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s1_p1_m10_1", "办公室", "bàngōngshì", "kantor"),
            MatchPairItem("u42_s1_p1_m10_2", "同事", "tóngshì", "rekan kerja"),
            MatchPairItem("u42_s1_p1_m3", "讨论", "tǎolùn", "berdiskusi"),
            MatchPairItem("u42_s1_p1_m4", "项目", "xiàngmù", "proyek")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (经理 -> manajer)
    Exercise(
        id = "u42_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经理",
        targetPinyin = "jīnglǐ",
        targetTranslation = "manajer",
        correctAnswer = "manajer",
        audioToSpeak = "经理",
        pictureOptions = listOf(
            PictureOption("u42_s1_p2_opt1", "manajer", "", R.drawable.ic_work_gentleman, true),
            PictureOption("u42_s1_p2_opt2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u42_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Manajer memuji kinerja semua orang.)
    Exercise(
        id = "u42_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Manajer bagian memuji performa kerja semua orang.",
        targetHanzi = "部门 经理 表扬 了 大家 的 表现 。",
        targetPinyin = "Bùmén jīnglǐ biǎoyáng le dàjiā de biǎoxiàn .",
        wordChips = listOf("部门:bùmén", "经理:jīnglǐ", "表扬:biǎoyáng", "了:le", "大家:dàjiā", "的:de", "表现:biǎoxiàn", "。:."),
        correctAnswer = "部门,经理,表扬,了,大家,的,表现,。",
        audioToSpeak = "部门经理在周会上表扬了大家的工作表现。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Manajer & Hari Kerja)
    Exercise(
        id = "u42_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s1_p2_m1", "经理", "jīnglǐ", "manajer"),
            MatchPairItem("u42_s1_p2_m2", "工作日", "gōngzuòrì", "hari kerja"),
            MatchPairItem("u42_s1_p2_m3", "表扬", "biǎoyáng", "memuji"),
            MatchPairItem("u42_s1_p2_m4", "正常", "zhèngcháng", "normal")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (manajer -> jīnglǐ)
    Exercise(
        id = "u42_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "manajer",
        sentenceWithBlank = "经理 (________)",
        targetHanzi = "经理",
        targetPinyin = "jīnglǐ",
        correctAnswer = "jingli",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "经理"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bank beroperasi normal pada hari kerja resmi.",
        targetHanzi = "银行 在 法定 工作日 正常 营业 。",
        targetPinyin = "Yínháng zài fǎdìng gōngzuòrì zhèngcháng yíngyè .",
        wordChips = listOf("银行:yínháng", "在:zài", "法定:fǎdìng", "工作日:gōngzuòrì", "正常:zhèngcháng", "营业:yíngyè", "。:."),
        correctAnswer = "银行,在,法定,工作日,正常,营业,。",
        illustrationRes = 0,
        audioToSpeak = "银行在法定工作日正常办理各类柜台业务。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "总 经理 签 了 这 份 合同 。",
        targetPinyin = "Zǒng jīnglǐ qiān le zhè fèn hétong .",
        targetTranslation = "Manajer umum telah menandatangani kontrak ini.",
        correctAnswer = "Zǒng jīnglǐ qiān le zhè fèn hétong .\\n总 经理 签 了 这 份 合同 。",
        options = listOf(
            "Zǒng jīnglǐ qiān le zhè fèn hétong .\\n总 经理 签 了 这 份 合同 。",
            "Fù jīnglǐ qiān le nà zhāng dānjù .\\n副 经理 签 了 那 张 单据 。",
            "Lǎo lǐngdǎo zhǔn le zhè fèn jiàqī .\\n老 领导 准 了 这 份 假期 。"
        ),
        audioToSpeak = "总经理签了这份合同。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (工作日 -> hari kerja)
    Exercise(
        id = "u42_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作日",
        targetPinyin = "gōngzuòrì",
        targetTranslation = "hari kerja",
        correctAnswer = "hari kerja",
        audioToSpeak = "工作日",
        pictureOptions = listOf(
            PictureOption("u42_s1_p2_opt7_1", "hari kerja", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s1_p2_opt7_2", "manajer", "", R.drawable.ic_work_gentleman, false),
            PictureOption("u42_s1_p2_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u42_s1_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (hari kerja -> gōngzuòrì)
    Exercise(
        id = "u42_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari kerja",
        sentenceWithBlank = "工作日 (________)",
        targetHanzi = "工作日",
        targetPinyin = "gōngzuòrì",
        correctAnswer = "gongzuori",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "工作日"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Senin sampai Jumat adalah hari kerja kami.)
    Exercise(
        id = "u42_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Senin sampai Jumat adalah hari kerja kami.",
        targetHanzi = "周一 到 周五 是 我们 的 工作日 。",
        targetPinyin = "Zhōuyī dào zhōuwǔ shì wǒmen de gōngzuòrì .",
        wordChips = listOf("周一:zhōuyī", "到:dào", "周五:zhōuwǔ", "是:shì", "我们:wǒmen", "的:de", "工作日:gōngzuòrì", "。:."),
        correctAnswer = "周一,到,周五,是,我们,的,工作日,。",
        audioToSpeak = "周一到周五是我们的工作日。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Manajer & Hari Kerja)
    Exercise(
        id = "u42_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s1_p2_m10_1", "经理", "jīnglǐ", "manajer"),
            MatchPairItem("u42_s1_p2_m10_2", "工作日", "gōngzuòrì", "hari kerja"),
            MatchPairItem("u42_s1_p2_m3", "合同", "hétong", "kontrak"),
            MatchPairItem("u42_s1_p2_m4", "周一", "zhōuyī", "Senin")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Forum Rapat, Pertemuan & Kemampuan (会议, 开会, 会, 同意)
# =========================================================================
k2_p1_q4 = make_keys("huiyi")
k2_p1_q8 = make_keys("kaihui")
k2_p2_q4 = make_keys("hui")
k2_p2_q8 = make_keys("tongyi")

check_tokens("今天 下午 两 点 召开 紧急 会议 。", "Jīntiān xiàwǔ liǎng diǎn zhàokāi jǐnjí huìyì .")
check_tokens("主管 们 正在 会议室 开会 讨论 。", "Zhǔguǎn men zhèngzài huìyìshì kāihuì tǎolùn .")
check_tokens("全体 团队 成员 都 参加 了 会议 。", "Quántǐ tuánduì chéngyuán dōu cānjiā le huìyì .")
check_tokens("全体 部门 同事 都 参加 了 培训 。", "Quántǐ bùmén tóngshì dōu cānjiā le péixùn .")
check_tokens("全体 研发 员工 都 参加 了 考核 。", "Quántǐ yánfā yuángōng dōu cānjiā le kǎohé .")
check_tokens("开会 的 时候 请 不要 看 手机 。", "Kāihuì de shíhou qǐng búyào kàn shǒujī .")

check_tokens("只要 努力 ， 这 件 事 一定 会 成功 。", "Zhǐyào nǔlì , zhè jiàn shì yídìng huì chénggōng .")
check_tokens("大多数 人 都 同意 这个 创新 方案 。", "Dàduōshù rén dōu tóngyì zhège chuàngxīn fāng'àn .")
check_tokens("领导 已经 同意 了 他 的 申请 。", "Lǐngdǎo yǐjīng tóngyì le tā de shēnqǐng .")
check_tokens("主管 已经 批准 了 他 的 假期 。", "Zhǔguǎn yǐjīng pīzhǔn le tā de jiàqī .")
check_tokens("经理 已经 肯定 了 他 的 业绩 。", "Jīnglǐ yǐjīng kěndìng le tā de yèjì .")
check_tokens("大家 都 表示 同意 这个 好 建议 。", "Dàjiā dōu biǎoshì tóngyì zhège hǎo jiànyì .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (会议 -> rapat)
    Exercise(
        id = "u42_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会议",
        targetPinyin = "huìyì",
        targetTranslation = "rapat",
        correctAnswer = "rapat",
        audioToSpeak = "会议",
        pictureOptions = listOf(
            PictureOption("u42_s2_p1_opt1", "rapat", "", R.drawable.ic_work_office_building, true),
            PictureOption("u42_s2_p1_opt2", "tugas", "", R.drawable.ic_work_clipboard_task, false),
            PictureOption("u42_s2_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s2_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Jam dua siang diadakan rapat darurat.)
    Exercise(
        id = "u42_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Siang ini jam dua diadakan rapat penting.",
        targetHanzi = "今天 下午 两 点 召开 紧急 会议 。",
        targetPinyin = "Jīntiān xiàwǔ liǎng diǎn zhàokāi jǐnjí huìyì .",
        wordChips = listOf("今天:jīntiān", "下午:xiàwǔ", "两:liǎng", "点:diǎn", "召开:zhàokāi", "紧急:jǐnjí", "会议:huìyì", "。:."),
        correctAnswer = "今天,下午,两,点,召开,紧急,会议,。",
        audioToSpeak = "今天下午两点召开关于新项目的紧急会议。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Rapat & Berapat)
    Exercise(
        id = "u42_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s2_p1_m1", "会议", "huìyì", "rapat dinas"),
            MatchPairItem("u42_s2_p1_m2", "开会", "kāihuì", "mengadakan rapat"),
            MatchPairItem("u42_s2_p1_m3", "紧急", "jǐnjí", "darurat"),
            MatchPairItem("u42_s2_p1_m4", "讨论", "tǎolùn", "berdiskusi")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (rapat -> huìyì)
    Exercise(
        id = "u42_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rapat",
        sentenceWithBlank = "会议 (________)",
        targetHanzi = "会议",
        targetPinyin = "huìyì",
        correctAnswer = "huiyi",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "会议"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para pimpinan sedang rapat diskusi di ruang rapat.",
        targetHanzi = "主管 们 正在 会议室 开会 讨论 。",
        targetPinyin = "Zhǔguǎn men zhèngzài huìyìshì kāihuì tǎolùn .",
        wordChips = listOf("主管:zhǔguǎn", "们:men", "正在:zhèngzài", "会议室:huìyìshì", "开会:kāihuì", "讨论:tǎolùn", "。:."),
        correctAnswer = "主管,们,正在,会议室,开会,讨论,。",
        illustrationRes = 0,
        audioToSpeak = "主管人员正在二楼的大会议室里开会讨论。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全体 团队 成员 都 参加 了 会议 。",
        targetPinyin = "Quántǐ tuánduì chéngyuán dōu cānjiā le huìyì .",
        targetTranslation = "Seluruh anggota tim menghadiri rapat.",
        correctAnswer = "Quántǐ tuánduì chéngyuán dōu cānjiā le huìyì .\\n全体 团队 成员 都 参加 了 会议 。",
        options = listOf(
            "Quántǐ tuánduì chéngyuán dōu cānjiā le huìyì .\\n全体 团队 成员 都 参加 了 会议 。",
            "Quántǐ bùmén tóngshì dōu cānjiā le péixùn .\\n全体 部门 同事 都 参加 了 培训 。",
            "Quántǐ yánfā yuángōng dōu cānjiā le kǎohé .\\n全体 研发 员工 都 参加 了 考核 。"
        ),
        audioToSpeak = "全体团队成员都参加了会议。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (开会 -> mengadakan rapat)
    Exercise(
        id = "u42_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开会",
        targetPinyin = "kāihuì",
        targetTranslation = "mengadakan rapat",
        correctAnswer = "mengadakan rapat",
        audioToSpeak = "开会",
        pictureOptions = listOf(
            PictureOption("u42_s2_p1_opt7_1", "mengadakan rapat", "", R.drawable.ic_work_office_building, true),
            PictureOption("u42_s2_p1_opt7_2", "manajer", "", R.drawable.ic_work_gentleman, false),
            PictureOption("u42_s2_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u42_s2_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (berapat -> kāihuì)
    Exercise(
        id = "u42_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengadakan rapat",
        sentenceWithBlank = "开会 (________)",
        targetHanzi = "开会",
        targetPinyin = "kāihuì",
        correctAnswer = "kaihui",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "开会"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Saat rapat tolong jangan melihat ponsel.)
    Exercise(
        id = "u42_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat rapat tolong jangan melihat ponsel.",
        targetHanzi = "开会 的 时候 请 不要 看 手机 。",
        targetPinyin = "Kāihuì de shíhou qǐng búyào kàn shǒujī .",
        wordChips = listOf("开会:kāihuì", "的:de", "时候:shíhou", "请:qǐng", "不要:búyào", "看:kàn", "手机:shǒujī", "。:."),
        correctAnswer = "开会,的,时候,请,不要,看,手机,。",
        audioToSpeak = "开会的时候请不要看手机。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rapat & Berapat)
    Exercise(
        id = "u42_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s2_p1_m10_1", "会议", "huìyì", "rapat"),
            MatchPairItem("u42_s2_p1_m10_2", "开会", "kāihuì", "berapat"),
            MatchPairItem("u42_s2_p1_m3", "参加", "cānjiā", "menghadiri"),
            MatchPairItem("u42_s2_p1_m4", "手机", "shǒujī", "ponsel")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (同意 -> setuju)
    Exercise(
        id = "u42_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同意",
        targetPinyin = "tóngyì",
        targetTranslation = "setuju",
        correctAnswer = "setuju",
        audioToSpeak = "同意",
        pictureOptions = listOf(
            PictureOption("u42_s2_p2_opt1", "setuju", "", R.drawable.ic_handshake, true),
            PictureOption("u42_s2_p2_opt2", "manajer", "", R.drawable.ic_work_gentleman, false),
            PictureOption("u42_s2_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u42_s2_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Asalkan berusaha hal ini pasti akan sukses.)
    Exercise(
        id = "u42_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asalkan berusaha, hal ini pasti akan berhasil.",
        targetHanzi = "只要 努力 ， 这 件 事 一定 会 成功 。",
        targetPinyin = "Zhǐyào nǔlì , zhè jiàn shì yídìng huì chénggōng .",
        wordChips = listOf("只要:zhǐyào", "努力:nǔlì", "，:,", "这:zhè", "件:jiàn", "事:shì", "一定:yídìng", "会:huì", "成功:chénggōng", "。:."),
        correctAnswer = "只要,努力,，,这,件,事,一定,会,成功,。",
        audioToSpeak = "只要大家共同努力，这件事情一定会圆满成功。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Akan/Bisa & Setuju)
    Exercise(
        id = "u42_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s2_p2_m1", "会", "huì", "akan / bisa"),
            MatchPairItem("u42_s2_p2_m2", "同意", "tóngyì", "setuju"),
            MatchPairItem("u42_s2_p2_m3", "方案", "fāng'àn", "rancangan"),
            MatchPairItem("u42_s2_p2_m4", "成功", "chénggōng", "berhasil")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (akan/bisa -> huì)
    Exercise(
        id = "u42_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akan / bisa",
        sentenceWithBlank = "会 (________)",
        targetHanzi = "会",
        targetPinyin = "huì",
        correctAnswer = "hui",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "会"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mayoritas orang setuju dengan rancangan baru ini.",
        targetHanzi = "大多数 人 都 同意 这个 创新 方案 。",
        targetPinyin = "Dàduōshù rén dōu tóngyì zhège chuàngxīn fāng'àn .",
        wordChips = listOf("大多数:dàduōshù", "人:rén", "都:dōu", "同意:tóngyì", "这个:zhège", "创新:chuàngxīn", "方案:fāng'àn", "。:."),
        correctAnswer = "大多数,人,都,同意,这个,创新,方案,。",
        illustrationRes = 0,
        audioToSpeak = "大多数与会人员都同意了这个创新的方案。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "领导 已经 同意 了 他 的 申请 。",
        targetPinyin = "Lǐngdǎo yǐjīng tóngyì le tā de shēnqǐng .",
        targetTranslation = "Pimpinan sudah menyetujui permohonannya.",
        correctAnswer = "Lǐngdǎo yǐjīng tóngyì le tā de shēnqǐng .\\n领导 已经 同意 了 他 的 申请 。",
        options = listOf(
            "Lǐngdǎo yǐjīng tóngyì le tā de shēnqǐng .\\n领导 已经 同意 了 他 的 申请 。",
            "Zhǔguǎn yǐjīng pīzhǔn le tā de jiàqī .\\n主管 已经 批准 了 他 的 假期 。",
            "Jīnglǐ yǐjīng kěndìng le tā de yèjì .\\n经理 已经 肯定 了 他 的 业绩 。"
        ),
        audioToSpeak = "领导已经同意了他的申请。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (会 -> akan / bisa)
    Exercise(
        id = "u42_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会",
        targetPinyin = "huì",
        targetTranslation = "akan / bisa",
        correctAnswer = "akan / bisa",
        audioToSpeak = "会",
        pictureOptions = listOf(
            PictureOption("u42_s2_p2_opt7_1", "akan / bisa", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s2_p2_opt7_2", "rekan", "", R.drawable.ic_two_friends, false),
            PictureOption("u42_s2_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s2_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (setuju -> tóngyì)
    Exercise(
        id = "u42_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setuju / menyetujui",
        sentenceWithBlank = "同意 (________)",
        targetHanzi = "同意",
        targetPinyin = "tóngyì",
        correctAnswer = "tongyi",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "同意"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Semua orang setuju saran baik ini.)
    Exercise(
        id = "u42_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang menyatakan setuju saran baik ini.",
        targetHanzi = "大家 都 表示 同意 这个 好 建议 。",
        targetPinyin = "Dàjiā dōu biǎoshì tóngyì zhège hǎo jiànyì .",
        wordChips = listOf("大家:dàjiā", "都:dōu", "表示:biǎoshì", "同意:tóngyì", "这个:zhège", "好:hǎo", "建议:jiànyì", "。:."),
        correctAnswer = "大家,都,表示,同意,这个,好,建议,。",
        audioToSpeak = "大家都表示同意这个好建议。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Akan & Setuju)
    Exercise(
        id = "u42_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s2_p2_m10_1", "会", "huì", "bisa / akan"),
            MatchPairItem("u42_s2_p2_m10_2", "同意", "tóngyì", "setuju"),
            MatchPairItem("u42_s2_p2_m3", "领导", "lǐngdǎo", "pimpinan"),
            MatchPairItem("u42_s2_p2_m4", "建议", "jiànyì", "saran")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Pengambilan Keputusan, Target & Standar Kerja (决定, 完成, 要求, 努力)
# =========================================================================
k3_p1_q4 = make_keys("jueding")
k3_p1_q8 = make_keys("wancheng")
k3_p2_q4 = make_keys("yaoqiu")
k3_p2_q8 = make_keys("nuli")

check_tokens("公司 最终 决定 采纳 他 的 建议 。", "Gōngsī zuìzhōng juédìng cǎinà tā de jiànyì .")
check_tokens("团队 提前 完成 了 这 项 任务 。", "Tuánduì tíqián wánchéng le zhè xiàng rènwu .")
check_tokens("我 决定 从 今天 开始 学习 汉语 。", "Wǒ juédìng cóng jīntiān kāishǐ xuéxí Hànyǔ .")
check_tokens("他 决定 从 明天 开始 锻炼 身体 。", "Tā juédìng cóng míngtiān kāishǐ duànliàn shēntǐ .")
check_tokens("大家 决定 从 下周 开始 整理 档案 。", "Dàjiā juédìng cóng xiàzhōu kāishǐ zhěnglǐ dàng'àn .")
check_tokens("他 按时 完成 了 今天的 部门 工作 。", "Tā ànshí wánchéng le jīntiānde bùmén gōngzuò .")

check_tokens("这 份 工作 对 语言 有 高 要求 。", "Zhè fèn gōngzuò duì yǔyán yǒu gāo yāoqiú .")
check_tokens("年轻 人 应该 在 岗位 努力 工作 。", "Niánqīng rén yīnggāi zài gǎngwèi nǔlì gōngzuò .")
check_tokens("老师 要求 同学 们 按时 到 教室 。", "Lǎoshī yāoqiú tóngxué men ànshí dào jiàoshì .")
check_tokens("领导 要求 员工 们 按时 到 会议室 。", "Lǐngdǎo yāoqiú yuángōng men ànshí dào huìyìshì .")
check_tokens("教练 要求 队员 们 准时 到 体育馆 。", "Jiàoliàn yāoqiú duìyuán men zhǔnshí dào tǐyùguǎn .")
check_tokens("只要 我们 努力 ， 梦想 就能 实现 。", "Zhǐyào wǒmen nǔlì , mèngxiǎng jiùnéng shíxiàn .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (决定 -> memutuskan)
    Exercise(
        id = "u42_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "决定",
        targetPinyin = "juédìng",
        targetTranslation = "memutuskan",
        correctAnswer = "memutuskan",
        audioToSpeak = "决定",
        pictureOptions = listOf(
            PictureOption("u42_s3_p1_opt1", "memutuskan", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s3_p1_opt2", "pimpinan", "", R.drawable.ic_work_gentleman, false),
            PictureOption("u42_s3_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u42_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Perusahaan memutuskan menerima sarannya.)
    Exercise(
        id = "u42_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan memutuskan menerima sarannya.",
        targetHanzi = "公司 最终 决定 采纳 他 的 建议 。",
        targetPinyin = "Gōngsī zuìzhōng juédìng cǎinà tā de jiànyì .",
        wordChips = listOf("公司:gōngsī", "最终:zuìzhōng", "决定:juédìng", "采纳:cǎinà", "他:tā", "的:de", "建议:jiànyì", "。:."),
        correctAnswer = "公司,最终,决定,采纳,他,的,建议,。",
        audioToSpeak = "经过慎重考虑，公司最终决定采纳他的建议。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Memutuskan & Menyelesaikan)
    Exercise(
        id = "u42_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s3_p1_m1", "决定", "juédìng", "memutuskan"),
            MatchPairItem("u42_s3_p1_m2", "完成", "wánchéng", "menyelesaikan"),
            MatchPairItem("u42_s3_p1_m3", "任务", "rènwu", "tugas dinas"),
            MatchPairItem("u42_s3_p1_m4", "提前", "tíqián", "lebih awal")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (memutuskan -> juédìng)
    Exercise(
        id = "u42_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memutuskan",
        sentenceWithBlank = "决定 (________)",
        targetHanzi = "决定",
        targetPinyin = "juédìng",
        correctAnswer = "jueding",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "决定"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim menyelesaikan tugas ini lebih awal.",
        targetHanzi = "团队 提前 完成 了 这 项 任务 。",
        targetPinyin = "Tuánduì tíqián wánchéng le zhè xiàng rènwu .",
        wordChips = listOf("团队:tuánduì", "提前:tíqián", "完成:wánchéng", "了:le", "这:zhè", "项:xiàng", "任务:rènwu", "。:."),
        correctAnswer = "团队,提前,完成,了,这,项,任务,。",
        illustrationRes = 0,
        audioToSpeak = "项目团队提前两天高质量完成了这项重要任务。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 决定 从 今天 开始 学习 汉语 。",
        targetPinyin = "Wǒ juédìng cóng jīntiān kāishǐ xuéxí Hànyǔ .",
        targetTranslation = "Saya memutuskan mulai hari ini belajar bahasa Mandarin.",
        correctAnswer = "Wǒ juédìng cóng jīntiān kāishǐ xuéxí Hànyǔ .\\n我 决定 从 今天 开始 学习 汉语 。",
        options = listOf(
            "Wǒ juédìng cóng jīntiān kāishǐ xuéxí Hànyǔ .\\n我 决定 从 今天 开始 学习 汉语 。",
            "Tā juédìng cóng míngtiān kāishǐ duànliàn shēntǐ .\\n他 决定 从 明天 开始 锻炼 身体 。",
            "Dàjiā juédìng cóng xiàzhōu kāishǐ zhěnglǐ dàng'àn .\\n大家 决定 从 下周 开始 整理 档案 。"
        ),
        audioToSpeak = "我决定从今天开始学习汉语。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (完成 -> menyelesaikan)
    Exercise(
        id = "u42_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完成",
        targetPinyin = "wánchéng",
        targetTranslation = "menyelesaikan",
        correctAnswer = "menyelesaikan",
        audioToSpeak = "完成",
        pictureOptions = listOf(
            PictureOption("u42_s3_p1_opt7_1", "menyelesaikan", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s3_p1_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s3_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u42_s3_p1_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (menyelesaikan -> wánchéng)
    Exercise(
        id = "u42_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelesaikan",
        sentenceWithBlank = "完成 (________)",
        targetHanzi = "完成",
        targetPinyin = "wánchéng",
        correctAnswer = "wancheng",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "完成"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia tepat waktu menyelesaikan pekerjaan hari ini.)
    Exercise(
        id = "u42_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menyelesaikan pekerjaan departemen hari ini tepat waktu.",
        targetHanzi = "他 按时 完成 了 今天的 部门 工作 。",
        targetPinyin = "Tā ànshí wánchéng le jīntiānde bùmén gōngzuò .",
        wordChips = listOf("他:tā", "按时:ànshí", "完成:wánchéng", "了:le", "今天的:jīntiānde", "部门:bùmén", "工作:gōngzuò", "。:."),
        correctAnswer = "他,按时,完成,了,今天的,部门,工作,。",
        audioToSpeak = "他按时完成了今天的部门工作。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Putus & Selesai)
    Exercise(
        id = "u42_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s3_p1_m10_1", "决定", "juédìng", "keputusan"),
            MatchPairItem("u42_s3_p1_m10_2", "完成", "wánchéng", "menyelesaikan"),
            MatchPairItem("u42_s3_p1_m3", "按时", "ànshí", "tepat waktu"),
            MatchPairItem("u42_s3_p1_m4", "团队", "tuánduì", "tim kerja")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (努力 -> berusaha keras)
    Exercise(
        id = "u42_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "努力",
        targetPinyin = "nǔlì",
        targetTranslation = "berusaha keras",
        correctAnswer = "berusaha keras",
        audioToSpeak = "努力",
        pictureOptions = listOf(
            PictureOption("u42_s3_p2_opt1", "berusaha keras", "", R.drawable.ic_work_busy, true),
            PictureOption("u42_s3_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s3_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u42_s3_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pekerjaan ini syarat bahasanya tinggi.)
    Exercise(
        id = "u42_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pekerjaan ini menuntut kemampuan bahasa yang tinggi.",
        targetHanzi = "这 份 工作 对 语言 有 高 要求 。",
        targetPinyin = "Zhè fèn gōngzuò duì yǔyán yǒu gāo yāoqiú .",
        wordChips = listOf("这:zhè", "份:fèn", "工作:gōngzuò", "对:duì", "语言:yǔyán", "有:yǒu", "高:gāo", "要求:yāoqiú", "。:."),
        correctAnswer = "这,份,工作,对,语言,有,高,要求,。",
        audioToSpeak = "这份工作对应聘者的英语交流能力有很高要求。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Syarat & Berusaha)
    Exercise(
        id = "u42_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s3_p2_m1", "要求", "yāoqiú", "syarat / tuntutan"),
            MatchPairItem("u42_s3_p2_m2", "努力", "nǔlì", "berusaha keras"),
            MatchPairItem("u42_s3_p2_m3", "岗位", "gǎngwèi", "posisi kerja"),
            MatchPairItem("u42_s3_p2_m4", "奋斗", "fèndòu", "berjuang")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (syarat -> yāoqiú)
    Exercise(
        id = "u42_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "syarat / tuntutan",
        sentenceWithBlank = "要求 (________)",
        targetHanzi = "要求",
        targetPinyin = "yāoqiú",
        correctAnswer = "yaoqiu",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "要求"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kaum muda harus berusaha keras di posisinya.",
        targetHanzi = "年轻 人 应该 在 岗位 努力 工作 。",
        targetPinyin = "Niánqīng rén yīnggāi zài gǎngwèi nǔlì gōngzuò .",
        wordChips = listOf("年轻:niánqīng", "人:rén", "应该:yīnggāi", "在:zài", "岗位:gǎngwèi", "努力:nǔlì", "工作:gōngzuò", "。:."),
        correctAnswer = "年轻,人,应该,在,岗位,努力,工作,。",
        illustrationRes = 0,
        audioToSpeak = "年轻人应该立足本职岗位，努力奋斗拼搏。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 要求 同学 们 按时 到 教室 。",
        targetPinyin = "Lǎoshī yāoqiú tóngxué men ànshí dào jiàoshì .",
        targetTranslation = "Guru menuntut agar semua murid datang tepat waktu ke kelas.",
        correctAnswer = "Lǎoshī yāoqiú tóngxué men ànshí dào jiàoshì .\\n老师 要求 同学 们 按时 到 教室 。",
        options = listOf(
            "Lǎoshī yāoqiú tóngxué men ànshí dào jiàoshì .\\n老师 要求 同学 们 按时 到 教室 。",
            "Lǐngdǎo yāoqiú yuángōng men ànshí dào huìyìshì .\\n领导 要求 员工 们 按时 到 会议室 。",
            "Jiàoliàn yāoqiú duìyuán men zhǔnshí dào tǐyùguǎn .\\n教练 要求 队员 们 准时 到 体育馆 。"
        ),
        audioToSpeak = "老师要求同学们按时到教室。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (要求 -> syarat / tuntutan)
    Exercise(
        id = "u42_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要求",
        targetPinyin = "yāoqiú",
        targetTranslation = "syarat",
        correctAnswer = "syarat",
        audioToSpeak = "要求",
        pictureOptions = listOf(
            PictureOption("u42_s3_p2_opt7_1", "syarat", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s3_p2_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s3_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u42_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (berusaha keras -> nǔlì)
    Exercise(
        id = "u42_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berusaha keras",
        sentenceWithBlank = "努力 (________)",
        targetHanzi = "努力",
        targetPinyin = "nǔlì",
        correctAnswer = "nuli",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "努力"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Asalkan kita berusaha impian bisa terwujud.)
    Exercise(
        id = "u42_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asalkan kita berusaha, cita-cita bisa terwujud.",
        targetHanzi = "只要 我们 努力 ， 梦想 就能 实现 。",
        targetPinyin = "Zhǐyào wǒmen nǔlì , mèngxiǎng jiùnéng shíxiàn .",
        wordChips = listOf("只要:zhǐyào", "我们:wǒmen", "努力:nǔlì", "，:,", "梦想:mèngxiǎng", "就能:jiùnéng", "实现:shíxiàn", "。:."),
        correctAnswer = "只要,我们,努力,，,梦想,就能,实现,。",
        audioToSpeak = "只要我们努力，梦想就能实现。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Syarat & Usaha)
    Exercise(
        id = "u42_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s3_p2_m10_1", "要求", "yāoqiú", "persyaratan"),
            MatchPairItem("u42_s3_p2_m10_2", "努力", "nǔlì", "rajin berusaha"),
            MatchPairItem("u42_s3_p2_m3", "梦想", "mèngxiǎng", "cita-cita"),
            MatchPairItem("u42_s3_p2_m4", "实现", "shíxiàn", "terwujud")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Administrasi Cuti, Libur Kerja & Layanan (请假, 休假, 服务, 发)
# =========================================================================
k4_p1_q4 = make_keys("qingjia")
k4_p1_q8 = make_keys("xiujia")
k4_p2_q4 = make_keys("fuwu")
k4_p2_q8 = make_keys("fa")

check_tokens("因为 家里 有事 ， 他 请假 一 天 。", "Yīnwèi jiālǐ yǒushì , tā qǐngjià yì tiān .")
check_tokens("工作 辛苦 ， 他 打算 去 海边 休假 。", "Gōngzuò xīnkǔ , tā dǎsuàn qù hǎibiān xiūjià .")
check_tokens("他 生病 发烧 ， 向 经理 请假 两 天 。", "Tā shēngbìng fāshāo , xiàng jīnglǐ qǐngjià liǎng tiān .")
check_tokens("他 身体 不适 ， 向 老师 请假 一 天 。", "Tā shēntǐ búshì , xiàng lǎoshī qǐngjià yì tiān .")
check_tokens("他 家中 有急 ， 向 领导 请假 三 天 。", "Tā jiāzhōng yǒují , xiàng lǐngdǎo qǐngjià sān tiān .")
check_tokens("员工 每 年 都 享有 带薪 休假 。", "Yuángōng měi nián dōu xiǎngyǒu dàixīn xiūjià .")

check_tokens("这家 公司 的 客户 服务 非常 周到 。", "Zhèjiā gōngsī de kèhù fúwù fēicháng zhōudào .")
check_tokens("公司 给 每 位 员工 发 了 手册 。", "Gōngsī gěi měi wèi yuángōng fā le shǒucè .")
check_tokens("经理 给 同事 们 发 了 邮件 。", "Jīnglǐ gěi tóngshì men fā le yóujiàn .")
check_tokens("老师 给 学生 们 发 了 试卷 。", "Lǎoshī gěi xuésheng men fā le shìjuàn .")
check_tokens("领导 给 团队 们 发 了 奖金 。", "Lǐngdǎo gěi tuánduì men fā le jiǎngjīn .")
check_tokens("服务员 的 服务 态度 非常 热情 礼貌 。", "Fúwùyuán de fúwù tàidu fēicháng rèqíng lǐmào .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (请假 -> izin cuti)
    Exercise(
        id = "u42_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请假",
        targetPinyin = "qǐngjià",
        targetTranslation = "izin cuti",
        correctAnswer = "izin cuti",
        audioToSpeak = "请假",
        pictureOptions = listOf(
            PictureOption("u42_s4_p1_opt1", "izin cuti", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s4_p1_opt2", "pimpinan", "", R.drawable.ic_work_gentleman, false),
            PictureOption("u42_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u42_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Karena ada urusan dia izin cuti sehari.)
    Exercise(
        id = "u42_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena di rumah ada urusan, dia izin cuti satu hari.",
        targetHanzi = "因为 家里 有事 ， 他 请假 一 天 。",
        targetPinyin = "Yīnwèi jiālǐ yǒushì , tā qǐngjià yì tiān .",
        wordChips = listOf("因为:yīnwèi", "家里:jiālǐ", "有事:yǒushì", "，:,", "他:tā", "请假:qǐngjià", "一:yì", "天:tiān", "。:."),
        correctAnswer = "因为,家里,有事,，,他,请假,一,天,。",
        audioToSpeak = "因为家里临时有急事，他向领导请假一天。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Izin Cuti & Berlibur Cuti)
    Exercise(
        id = "u42_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s4_p1_m1", "请假", "qǐngjià", "izin cuti"),
            MatchPairItem("u42_s4_p1_m2", "休假", "xiūjià", "berlibur cuti"),
            MatchPairItem("u42_s4_p1_m3", "海边", "hǎibiān", "pantai"),
            MatchPairItem("u42_s4_p1_m4", "生病", "shēngbìng", "jatuh sakit")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (izin cuti -> qǐngjià)
    Exercise(
        id = "u42_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "izin cuti",
        sentenceWithBlank = "请假 (________)",
        targetHanzi = "请假",
        targetPinyin = "qǐngjià",
        correctAnswer = "qingjia",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "请假"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kerja keras, dia berencana cuti ke pantai.",
        targetHanzi = "工作 辛苦 ， 他 打算 去 海边 休假 。",
        targetPinyin = "Gōngzuò xīnkǔ , tā dǎsuàn qù hǎibiān xiūjià .",
        wordChips = listOf("工作:gōngzuò", "辛苦:xīnkǔ", "，:,", "他:tā", "打算:dǎsuàn", "去:qù", "海边:hǎibiān", "休假:xiūjià", "。:."),
        correctAnswer = "工作,辛苦,，,他,打算,去,海边,休假,。",
        illustrationRes = 0,
        audioToSpeak = "辛苦工作了大半年，他打算下周休假去海边。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 生病 发烧 ， 向 经理 请假 两 天 。",
        targetPinyin = "Tā shēngbìng fāshāo , xiàng jīnglǐ qǐngjià liǎng tiān .",
        targetTranslation = "Dia sakit demam, izin cuti dua hari ke manajer.",
        correctAnswer = "Tā shēngbìng fāshāo , xiàng jīnglǐ qǐngjià liǎng tiān .\\n他 生病 发烧 ， 向 经理 请假 两 天 。",
        options = listOf(
            "Tā shēngbìng fāshāo , xiàng jīnglǐ qǐngjià liǎng tiān .\\n他 生病 发烧 ， 向 经理 请假 两 天 。",
            "Tā shēntǐ búshì , xiàng lǎoshī qǐngjià yì tiān .\\n他 身体 不适 ， 向 老师 请假 一 天 。",
            "Tā jiāzhōng yǒují , xiàng lǐngdǎo qǐngjià sān tiān .\\n他 家中 有急 ， 向 领导 请假 三 天 。"
        ),
        audioToSpeak = "他生病发烧，向经理请假两天。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (休假 -> berlibur cuti)
    Exercise(
        id = "u42_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "休假",
        targetPinyin = "xiūjià",
        targetTranslation = "berlibur cuti",
        correctAnswer = "berlibur cuti",
        audioToSpeak = "休假",
        pictureOptions = listOf(
            PictureOption("u42_s4_p1_opt7_1", "berlibur cuti", "", R.drawable.art_fam_home, true),
            PictureOption("u42_s4_p1_opt7_2", "stasiun", "", R.drawable.ic_trans_train_station, false),
            PictureOption("u42_s4_p1_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s4_p1_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (berlibur cuti -> xiūjià)
    Exercise(
        id = "u42_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlibur cuti",
        sentenceWithBlank = "休假 (________)",
        targetHanzi = "休假",
        targetPinyin = "xiūjià",
        correctAnswer = "xiujia",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "休假"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Karyawan tiap tahun berhak cuti berbayar.)
    Exercise(
        id = "u42_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karyawan tiap tahun berhak menikmati masa cuti berbayar.",
        targetHanzi = "员工 每 年 都 享有 带薪 休假 。",
        targetPinyin = "Yuángōng měi nián dōu xiǎngyǒu dàixīn xiūjià .",
        wordChips = listOf("员工:yuángōng", "每:měi", "年:nián", "都:dōu", "享有:xiǎngyǒu", "带薪:dàixīn", "休假:xiūjià", "。:."),
        correctAnswer = "员工,每,年,都,享有,带薪,休假,。",
        audioToSpeak = "员工每年都享有带薪休假。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Izin & Cuti)
    Exercise(
        id = "u42_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s4_p1_m10_1", "请假", "qǐngjià", "izin cuti"),
            MatchPairItem("u42_s4_p1_m10_2", "休假", "xiūjià", "berlibur cuti"),
            MatchPairItem("u42_s4_p1_m3", "辛苦", "xīnkǔ", "jerih payah"),
            MatchPairItem("u42_s4_p1_m4", "经理", "jīnglǐ", "manajer")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (服务 -> pelayanan)
    Exercise(
        id = "u42_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "服务",
        targetPinyin = "fúwù",
        targetTranslation = "pelayanan",
        correctAnswer = "pelayanan",
        audioToSpeak = "服务",
        pictureOptions = listOf(
            PictureOption("u42_s4_p2_opt1", "pelayanan", "", R.drawable.ic_etq_welcome, true),
            PictureOption("u42_s4_p2_opt2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s4_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u42_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pelayanan pelanggan perusahaan ini sangat baik.)
    Exercise(
        id = "u42_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelayanan pelanggan perusahaan ini sangat baik.",
        targetHanzi = "这家 公司 的 客户 服务 非常 周到 。",
        targetPinyin = "Zhèjiā gōngsī de kèhù fúwù fēicháng zhōudào .",
        wordChips = listOf("这家:zhèjiā", "公司:gōngsī", "的:de", "客户:kèhù", "服务:fúwù", "非常:fēicháng", "周到:zhōudào", "。:."),
        correctAnswer = "这家,公司,的,客户,服务,非常,周到,。",
        audioToSpeak = "这家公司的售后客户服务态度非常真诚周到。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Layanan & Mengirim)
    Exercise(
        id = "u42_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s4_p2_m1", "服务", "fúwù", "pelayanan"),
            MatchPairItem("u42_s4_p2_m2", "发", "fā", "mengirim / bagi"),
            MatchPairItem("u42_s4_p2_m3", "手册", "shǒucè", "buku panduan"),
            MatchPairItem("u42_s4_p2_m4", "周到", "zhōudào", "sangat baik")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (pelayanan -> fúwù)
    Exercise(
        id = "u42_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelayanan",
        sentenceWithBlank = "服务 (________)",
        targetHanzi = "服务",
        targetPinyin = "fúwù",
        correctAnswer = "fuwu",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "服务"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan membagikan buku panduan kepada tiap karyawan.",
        targetHanzi = "公司 给 每 位 员工 发 了 手册 。",
        targetPinyin = "Gōngsī gěi měi wèi yuángōng fā le shǒucè .",
        wordChips = listOf("公司:gōngsī", "给:gěi", "每:měi", "位:wèi", "员工:yuángōng", "发:fā", "了:le", "手册:shǒucè", "。:."),
        correctAnswer = "公司,给,每,位,员工,发,了,手册,。",
        illustrationRes = 0,
        audioToSpeak = "人事部给每位入职员工发了一份手册。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经理 给 同事 们 发 了 邮件 。",
        targetPinyin = "Jīnglǐ gěi tóngshì men fā le yóujiàn .",
        targetTranslation = "Manajer mengirimkan email kepada rekan-rekan.",
        correctAnswer = "Jīnglǐ gěi tóngshì men fā le yóujiàn .\\n经理 给 同事 们 发 了 邮件 。",
        options = listOf(
            "Jīnglǐ gěi tóngshì men fā le yóujiàn .\\n经理 给 同事 们 发 了 邮件 。",
            "Lǎoshī gěi xuésheng men fā le shìjuàn .\\n老师 给 学生 们 发 了 试卷 。",
            "Lǐngdǎo gěi tuánduì men fā le jiǎngjīn .\\n领导 给 团队 们 发 了 奖金 。"
        ),
        audioToSpeak = "经理给同事们发了邮件。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (发 -> mengirimkan)
    Exercise(
        id = "u42_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发",
        targetPinyin = "fā",
        targetTranslation = "mengirim",
        correctAnswer = "mengirim",
        audioToSpeak = "发",
        pictureOptions = listOf(
            PictureOption("u42_s4_p2_opt7_1", "mengirim", "", R.drawable.ic_work_give, true),
            PictureOption("u42_s4_p2_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s4_p2_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u42_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mengirim -> fā)
    Exercise(
        id = "u42_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengirim / bagi",
        sentenceWithBlank = "发 (________)",
        targetHanzi = "发",
        targetPinyin = "fā",
        correctAnswer = "fa",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "发"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Sikap pelayanan pelayan sangat ramah dan sopan.)
    Exercise(
        id = "u42_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sikap pelayanan pelayan sangat ramah dan sopan.",
        targetHanzi = "服务员 的 服务 态度 非常 热情 礼貌 。",
        targetPinyin = "Fúwùyuán de fúwù tàidu fēicháng rèqíng lǐmào .",
        wordChips = listOf("服务员:fúwùyuán", "的:de", "服务:fúwù", "态度:tàidu", "非常:fēicháng", "热情:rèqíng", "礼貌:lǐmào", "。:."),
        correctAnswer = "服务员,的,服务,态度,非常,热情,礼貌,。",
        audioToSpeak = "服务员的服务态度非常热情礼貌。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pelayanan & Kirim)
    Exercise(
        id = "u42_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s4_p2_m10_1", "服务", "fúwù", "pelayanan"),
            MatchPairItem("u42_s4_p2_m10_2", "发", "fā", "mengirim"),
            MatchPairItem("u42_s4_p2_m3", "邮件", "yóujiàn", "email"),
            MatchPairItem("u42_s4_p2_m4", "员工", "yuángōng", "karyawan")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Penerimaan Dokumen, Roster Kerja & Evaluasi Bab 42 (收, 名单, 员, 解决)
# =========================================================================
k5_p1_q4 = make_keys("shou")
k5_p1_q8 = make_keys("mingdan")
k5_p2_q4 = make_keys("yuan")
k5_p2_q8 = make_keys("jiejue")

check_tokens("上课 前 请 把 所有 作业 收齐 。", "Shàngkè qián qǐng bǎ suǒyǒu zuòyè shōuqí .")
check_tokens("获奖 人员 名单 已经 正式 公布 了 。", "Huòjiǎng rényuán míngdān yǐjīng zhèngshì gōngbù le .")
check_tokens("我 已经 收到 了 你 发 的 文件 。", "Wǒ yǐjīng shōudào le nǐ fā de wénjiàn .")
check_tokens("他 已经 接到 了 部门 给 的 任务 。", "Tā yǐjīng jiēdào le bùmén gěi de rènwu .")
check_tokens("大家 已经 看到 了 公司 出 的 通知 。", "Dàjiā yǐjīng kàndào le gōngsī chū de tōngzhī .")
check_tokens("请 确认 名单 上 是否 有 你 。", "Qǐng quèrèn míngdān shang shìfǒu yǒu nǐ .")

check_tokens("大楼 的 服务员 微笑 着 迎接 大家 。", "Dàlóu de fúwùyuán wēixiào zhe yíngjiē dàjiā .")
check_tokens("大家 齐心 ， 一切 难题 都 能 解决 。", "Dàjiā qíxīn , yíqiè nántí dōu néng jiějué .")
check_tokens("经理 带领 团队 解决 了 这个 难题 。", "Jīnglǐ dàilǐng tuánduì jiějué le zhège nántí .")
check_tokens("老师 带领 同学 攻克 了 这 道 试题 。", "Lǎoshī dàilǐng tóngxué gōngkè le zhè dào shìtí .")
check_tokens("队长 带领 队员 赢得 了 这 场 比赛 。", "Duìzhǎng dàilǐng duìyuán yíngdé le zhè chǎng bǐsài .")
check_tokens("要 找到 合适 的 方法 去 解决 。", "Yào zhǎodào héshì de fāngfǎ qù jiějué .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (名单 -> daftar nama)
    Exercise(
        id = "u42_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名单",
        targetPinyin = "míngdān",
        targetTranslation = "daftar nama",
        correctAnswer = "daftar nama",
        audioToSpeak = "名单",
        pictureOptions = listOf(
            PictureOption("u42_s5_p1_opt1", "daftar nama", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s5_p1_opt2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s5_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u42_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kumpulkan semua PR sebelum kelas.)
    Exercise(
        id = "u42_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum kelas tolong kumpulkan semua PR.",
        targetHanzi = "上课 前 请 把 所有 作业 收齐 。",
        targetPinyin = "Shàngkè qián qǐng bǎ suǒyǒu zuòyè shōuqí .",
        wordChips = listOf("上课:shàngkè", "前:qián", "请:qǐng", "把:bǎ", "所有:suǒyǒu", "作业:zuòyè", "收齐:shōuqí", "。:."),
        correctAnswer = "上课,前,请,把,所有,作业,收齐,。",
        audioToSpeak = "请课代表在明天上课前把所有作业收齐。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menerima & Daftar Nama)
    Exercise(
        id = "u42_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s5_p1_m1", "收", "shōu", "menerima / kumpul"),
            MatchPairItem("u42_s5_p1_m2", "名单", "míngdān", "daftar nama"),
            MatchPairItem("u42_s5_p1_m3", "正式", "zhèngshì", "resmi"),
            MatchPairItem("u42_s5_p1_m4", "公布", "gōngbù", "mengumumkan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (menerima/kumpul -> shōu)
    Exercise(
        id = "u42_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima / kumpul",
        sentenceWithBlank = "收 (________)",
        targetHanzi = "收",
        targetPinyin = "shōu",
        correctAnswer = "shou",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "收"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Daftar nama pemenang sudah resmi diumumkan.",
        targetHanzi = "获奖 人员 名单 已经 正式 公布 了 。",
        targetPinyin = "Huòjiǎng rényuán míngdān yǐjīng zhèngshì gōngbù le .",
        wordChips = listOf("获奖:huòjiǎng", "人员:rényuán", "名单:míngdān", "已经:yǐjīng", "正式:zhèngshì", "公布:gōngbù", "了:le", "。:."),
        correctAnswer = "获奖,人员,名单,已经,正式,公布,了,。",
        illustrationRes = 0,
        audioToSpeak = "获奖人员名单已经正式公布在公司官网上。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 已经 收到 了 你 发 的 文件 。",
        targetPinyin = "Wǒ yǐjīng shōudào le nǐ fā de wénjiàn .",
        targetTranslation = "Saya sudah menerima berkas yang kamu kirim.",
        correctAnswer = "Wǒ yǐjīng shōudào le nǐ fā de wénjiàn .\\n我 已经 收到 了 你 发 的 文件 。",
        options = listOf(
            "Wǒ yǐjīng shōudào le nǐ fā de wénjiàn .\\n我 已经 收到 了 你 发 的 文件 。",
            "Tā yǐjīng jiēdào le bùmén gěi de rènwu .\\n他 已经 接到 了 部门 给 的 任务 。",
            "Dàjiā yǐjīng kàndào le gōngsī chū de tōngzhī .\\n大家 已经 看到 了 公司 出 的 通知 。"
        ),
        audioToSpeak = "我已经收到了你发的文件。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (收 -> menerima)
    Exercise(
        id = "u42_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收",
        targetPinyin = "shōu",
        targetTranslation = "menerima",
        correctAnswer = "menerima",
        audioToSpeak = "收",
        pictureOptions = listOf(
            PictureOption("u42_s5_p1_opt7_1", "menerima", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s5_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s5_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u42_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (daftar nama -> míngdān)
    Exercise(
        id = "u42_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daftar nama",
        sentenceWithBlank = "名单 (________)",
        targetHanzi = "名单",
        targetPinyin = "míngdān",
        correctAnswer = "mingdan",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "名单"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Konfirmasi apakah namamu ada di daftar nama.)
    Exercise(
        id = "u42_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong konfirmasi apakah namamu ada di daftar nama.",
        targetHanzi = "请 确认 名单 上 是否 有 你 。",
        targetPinyin = "Qǐng quèrèn míngdān shang shìfǒu yǒu nǐ .",
        wordChips = listOf("请:qǐng", "确认:quèrèn", "名单:míngdān", "上:shang", "是否:shìfǒu", "有:yǒu", "你:nǐ", "。:."),
        correctAnswer = "请,确认,名单,上,是否,有,你,。",
        audioToSpeak = "请确认名单上是否有你。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menerima & Daftar)
    Exercise(
        id = "u42_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s5_p1_m10_1", "收", "shōu", "mengumpulkan"),
            MatchPairItem("u42_s5_p1_m10_2", "名单", "míngdān", "daftar nama"),
            MatchPairItem("u42_s5_p1_m3", "确认", "quèrèn", "memastikan"),
            MatchPairItem("u42_s5_p1_m4", "文件", "wénjiàn", "dokumen")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (员 -> staf / pegawai)
    Exercise(
        id = "u42_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "员",
        targetPinyin = "yuán",
        targetTranslation = "pegawai",
        correctAnswer = "pegawai",
        audioToSpeak = "员",
        pictureOptions = listOf(
            PictureOption("u42_s5_p2_opt1", "pegawai", "", R.drawable.ic_work_gentleman, true),
            PictureOption("u42_s5_p2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u42_s5_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s5_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pelayan gedung tersenyum menyambut semua.)
    Exercise(
        id = "u42_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelayan gedung tersenyum menyambut semua orang.",
        targetHanzi = "大楼 的 服务员 微笑 着 迎接 大家 。",
        targetPinyin = "Dàlóu de fúwùyuán wēixiào zhe yíngjiē dàjiā .",
        wordChips = listOf("大楼:dàlóu", "的:de", "服务员:fúwùyuán", "微笑:wēixiào", "着:zhe", "迎接:yíngjiē", "大家:dàjiā", "。:."),
        correctAnswer = "大楼,的,服务员,微笑,着,迎接,大家,。",
        audioToSpeak = "这栋大楼里的服务员每天都微笑着迎接大家。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Staf & Menyelesaikan Masalah)
    Exercise(
        id = "u42_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s5_p2_m1", "员", "yuán", "pegawai / staf"),
            MatchPairItem("u42_s5_p2_m2", "解决", "jiějué", "menyelesaikan"),
            MatchPairItem("u42_s5_p2_m3", "难题", "nántí", "soal sulit"),
            MatchPairItem("u42_s5_p2_m4", "齐心", "qíxīn", "kompak sehati")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (staf -> yuán)
    Exercise(
        id = "u42_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pegawai / staf",
        sentenceWithBlank = "员 (________)",
        targetHanzi = "员",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "员"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua kompak, segala kesulitan bisa diatasi.",
        targetHanzi = "大家 齐心 ， 一切 难题 都 能 解决 。",
        targetPinyin = "Dàjiā qíxīn , yíqiè nántí dōu néng jiějué .",
        wordChips = listOf("大家:dàjiā", "齐心:qíxīn", "，:,", "一切:yíqiè", "难题:nántí", "都:dōu", "能:néng", "解决:jiějué", "。:."),
        correctAnswer = "大家,齐心,，,一切,难题,都,能,解决,。",
        illustrationRes = 0,
        audioToSpeak = "只要大家齐心协力，一切技术难题都能解决。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经理 带领 团队 解决 了 这个 难题 。",
        targetPinyin = "Jīnglǐ dàilǐng tuánduì jiějué le zhège nántí .",
        targetTranslation = "Manajer memimpin tim menyelesaikan kesulitan ini.",
        correctAnswer = "Jīnglǐ dàilǐng tuánduì jiějué le zhège nántí .\\n经理 带领 团队 解决 了 这个 难题 。",
        options = listOf(
            "Jīnglǐ dàilǐng tuánduì jiějué le zhège nántí .\\n经理 带领 团队 解决 了 这个 难题 。",
            "Lǎoshī dàilǐng tóngxué gōngkè le zhè dào shìtí .\\n老师 带领 同学 攻克 了 这 道 试题 。",
            "Duìzhǎng dàilǐng duìyuán yíngdé le zhè chǎng bǐsài .\\n队长 带领 队员 赢得 了 这 场 比赛 。"
        ),
        audioToSpeak = "经理带领团队解决了这个难题。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (解决 -> menyelesaikan)
    Exercise(
        id = "u42_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解决",
        targetPinyin = "jiějué",
        targetTranslation = "menyelesaikan",
        correctAnswer = "menyelesaikan",
        audioToSpeak = "解决",
        pictureOptions = listOf(
            PictureOption("u42_s5_p2_opt7_1", "menyelesaikan", "", R.drawable.ic_work_no_problem, true),
            PictureOption("u42_s5_p2_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s5_p2_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u42_s5_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (menyelesaikan -> jiějué)
    Exercise(
        id = "u42_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelesaikan",
        sentenceWithBlank = "解决 (________)",
        targetHanzi = "解决",
        targetPinyin = "jiějué",
        correctAnswer = "jiejue",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "解决"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Cari cara yang cocok untuk menyelesaikan masalah.)
    Exercise(
        id = "u42_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harus mencari cara yang cocok untuk menyelesaikan.",
        targetHanzi = "要 找到 合适 的 方法 去 解决 。",
        targetPinyin = "Yào zhǎodào héshì de fāngfǎ qù jiějué .",
        wordChips = listOf("要:yào", "找到:zhǎodào", "合适:héshì", "的:de", "方法:fāngfǎ", "去:qù", "解决:jiějué", "。:."),
        correctAnswer = "要,找到,合适,的,方法,去,解决,。",
        audioToSpeak = "要找到合适的方法去解决。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kantor & Solusi Bab 42)
    Exercise(
        id = "u42_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s5_p2_m10_1", "办公室", "bàngōngshì", "kantor"),
            MatchPairItem("u42_s5_p2_m10_2", "会议", "huìyì", "rapat"),
            MatchPairItem("u42_s5_p2_m3", "经理", "jīnglǐ", "manajer"),
            MatchPairItem("u42_s5_p2_m4", "解决", "jiějué", "menyelesaikan")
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
    file_path = os.path.join(base_dir, f"Bab42Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab42Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab42Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 42 Stage 1 to 5 data files generated successfully!")
